/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package KanbanTaskManager;

/**
 *
 * @author yolan
 */
import java.util.Scanner;
//import javax.swing.JOptionPane;

public class KanbanTaskManager {

    public static void main(String[] args) {
        Login login = new Login();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Welcome to EasyKanban");
        
        // Attempt login
        boolean loginSuccessful = false;
        do {
            // Prompt user for login
            System.out.print("Enter your username: ");
            String loginUname = sc.nextLine();
            System.out.print("Enter your password: ");
            String loginPword = sc.nextLine();
            loginSuccessful = login.LoginUser(loginUname, loginPword);
            
            if (!loginSuccessful) {
                System.out.println("Login failed. Please try again.");
            }
        } while (!loginSuccessful);
        
        // Menu options
        int choice;
        do {
            System.out.println("\nMenu:");
            System.out.println("1) Add tasks");
            System.out.println("2) Show report");
            System.out.println("3) Quit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 
            
            switch (choice) {
                case 1:
                    addTasks(login);
                    break;
                case 2:
                    System.out.println("Coming Soon");
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter again.");
                    break;
            }
        } while (choice != 3);
    }
    
    // Method to add tasks
    private static void addTasks(Login login) {
        Scanner sc = new Scanner(System.in);
        
        // Prompt user for number of tasks
        System.out.print("Enter the number of tasks you wish to add: ");
        int numTasks = sc.nextInt();
        sc.nextLine(); 
        
        Task[] tasks = new Task[numTasks];
        int totalHours = 0;
        
        for (int i = 0; i < numTasks; i++) {
            System.out.println("\nTask " + (i + 1) + ":");
            System.out.print("Enter task name: ");
            String name = sc.nextLine();
            System.out.print("Enter task description: ");
            String description = sc.nextLine();
            System.out.print("Enter developer first name: ");
            String firstName = sc.nextLine();
            System.out.print("Enter developer last name: ");
            String lastName = sc.nextLine();
            System.out.print("Enter task duration (in hours): ");
            int duration = sc.nextInt();
            sc.nextLine(); // Consume newline
            
            // Create task
            Task task = new Task(name, description, firstName, lastName, duration);
            tasks[i] = task;
            totalHours += duration;
            
            // Print task details
            task.printTaskDetails();
        }
        
        // Print total hours
        System.out.println("\nTotal hours across all tasks: " + totalHours);
    }
}

class Login {
    
    public boolean LoginUser(String uname, String pword) {
        return true;
    }
}

class Task {
    private String name;
    private String description;
    private String firstName;
    private String lastName;
    private int duration;
    
    public Task(String name, String description, String firstName, String lastName, int duration) {
        this.name = name;
        this.description = description;
        this.firstName = firstName;
        this.lastName = lastName;
        this.duration = duration;
    }
    
    // Method to check task description length
    public boolean checkTaskDescription() {
        return description.length() <= 50;
    }
    
    // Method to create task ID
    public String createTaskID(int taskNumber) {
        String taskID = name.substring(0, 2).toUpperCase() + ":" + taskNumber + ":" + lastName.substring(lastName.length() - 3).toUpperCase();
        return taskID;
    }
    
    // Method to print task details
    public void printTaskDetails() {
        System.out.println("\nTask Status: To Do");
        System.out.println("Developer Details: " + firstName + " " + lastName);
        System.out.println("Task Name: " + name);
        System.out.println("Task Description: " + description);
        System.out.println("Task ID: " + createTaskID(0)); 
        System.out.println("Task Duration: " + duration + " hours");
    }
}