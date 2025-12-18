package com.mycompany.compilerproject;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Scanner;

public class CompilerProject {
    
    private final Map<String, Map<Character, String>> transitions;
    private final Set<String> finalStates;
    private final String startState = "1";
    public CompilerProject()
    {
     
        this.transitions = new HashMap<>();
        this.finalStates = new HashSet<>();
        
        
        finalStates.add("1,5");
        finalStates.add("1,2,5");
        finalStates.add("1,2,3,5");
        finalStates.add("1,2,3,4,5");
        
        addTransition("1", 'a', "1,2");
        addTransition("1", 'b', "1");
        
        addTransition("1,2", 'a', "1,2,3");
        addTransition("1,2", 'b', "1");
        
        addTransition("1,2,3", 'a', "1,2,3,4");
        addTransition("1,2,3", 'b', "1");
        
        addTransition("1,2,3,4", 'a', "1,2,3,4");
        addTransition("1,2,3,4", 'b', "1,5");
        
        addTransition("1,5", 'a', "1,2,5");
        addTransition("1,5", 'b', "1,5");
        
        addTransition("1,2,5", 'a', "1,2,3,5");
        addTransition("1,2,5", 'b', "1,5");
        
        addTransition("1,2,3,5", 'a', "1,2,3,4,5");
        addTransition("1,2,3,5", 'b', "1,5");
        
        addTransition("1,2,3,4,5", 'a', "1,2,3,4,5");
        addTransition("1,2,3,4,5", 'b', "1,5");
    }
    
    private void addTransition(String currentState, char input, String nextState) {
        transitions.putIfAbsent(currentState, new HashMap<>());
        transitions.get(currentState).put(input, nextState);
    }
    
    public boolean accepts(String inputString) {
        
        String currentState = startState;
        System.out.println("Starting state: " + startState);
        
        for (char input : inputString.toCharArray()) {
            if (transitions.get(currentState) == null ||
                !transitions.get(currentState).containsKey(input)) {
        
                System.out.println("No transition from state "
                        + currentState + " on input '" + input + "'");
                return false;
            }
            
            String nextState = transitions.get(currentState).get(input);
            System.out.println("Move from " + currentState
                    + " on '" + input + "' to " + nextState);
            currentState = nextState;
        }
        boolean accepted = finalStates.contains(currentState);
        System.out.println("Final state reached: " + currentState);
        System.out.println("Is final state? " + accepted);
        return accepted;
    }
    
    public static void main(String[] args) {
        CompilerProject dfa = new CompilerProject();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("\nEnter input string: ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Program terminated.");
                break;
            }
            
            boolean result = dfa.accepts(input);
            if (result) {
                System.out.println("ACCEPTED");
            } else {
                System.out.println("REJECTED");
            }
        }
    }
}