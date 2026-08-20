import java.util.Scanner;
import java.util.Random;

public class GuessTheNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        
        System.out.println("Select Game Mode:");
        System.out.println("1: Single Guess Game");
        System.out.println("2: Multi-Turn Changing Number (New)");
        System.out.println("3: Classic Infinite Guessing Game");
        System.out.println("4: Limited Attempts Game (5 Tries)");
        System.out.print("Enter choice (1-4): ");
        int choice = sc.nextInt();
        System.out.println(); // Blank line for spacing
        
        if (choice == 1) {
            // ----Type 1 -----
            System.out.print("Enter your guessing number between 1-6 : ");
            int guess = sc.nextInt();
            int randomNum = rand.nextInt(6) + 1;
            System.out.println("Random number is: " + randomNum);
            if(guess == randomNum){
                System.out.println("Congratulations! You guessed it right.");
            }else{
                System.out.println("Sorry, try again.");
            }
        } 
        else if (choice == 2) {
            // ---- Type 2 (Updated): Changing Number Every Turn -----
            int guess;
            int attempts = 0;
            int randomNum; 
            
            do {
                randomNum = rand.nextInt(6) + 1; // Changes every turn
                System.out.print("Enter your guessing number between 1-6 : ");
                guess = sc.nextInt();
                attempts++;
                System.out.println("Random number for this turn was: " + randomNum);
                
                if (guess != randomNum) {
                    System.out.println("Missed! The number has changed.\n");
                }
            } while(guess != randomNum);
            
            System.out.println("Congratulations! You guessed it right🎉. Final number: " + randomNum);
            System.out.println("Number of attempts: " + attempts);
        }
        else if (choice == 3) {
            // ---- Type 3: Classic Infinite Guessing Game -----
            int randomNum = rand.nextInt(6) + 1;
            int guess;
            int attempts = 0;
            do{
                System.out.print("Enter your guessing number between 1-6 : ");
                guess = sc.nextInt();
                attempts++;
            }while(guess!=randomNum);
            
            System.out.println("Congratulations! You guessed it right🎉. The number was: " + randomNum);
            System.out.println("Number of attempts: " + attempts);
        } 
        else if (choice == 4) {
            // ---- Type 4: Limited Attempts Game -----
            int randomNum = rand.nextInt(6) + 1;
            int guess;
            int attempts = 0;
            int maxAttempts = 5;
            boolean guessedCorrectly = false;
           
            while(attempts < maxAttempts && !guessedCorrectly){
                System.out.print("Enter your guessing number between 1-6 : ");
                guess = sc.nextInt();
                attempts++;
               
                if(guess == randomNum){
                    guessedCorrectly = true;
                    System.out.println("Congratulations! You guessed it right🎉.");
                }else{
                    System.out.println("Sorry, try again. Attempts left: " + (maxAttempts - attempts));
                }
            }
            
            if (!guessedCorrectly) {
                System.out.println("Game Over! You ran out of tries. The number was: " + randomNum);
            }
        } 
        else {
            System.out.println("Invalid choice. Exiting game.");
        }

        sc.close();
    }
}
