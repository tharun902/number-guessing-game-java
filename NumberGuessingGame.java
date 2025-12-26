
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Random random = new Random();
        Scanner scan = new Scanner(System.in);

        int numbertoGuess = random.nextInt(100) + 1;
        int userGuess = 0;
        int attempts = 0;

        System.out.println("Welcome to Number Guessing Game");
        System.out.println("Guess the Number between 1 to 100");

        while (userGuess != numbertoGuess) {
            System.out.println("Enter the Guessing Number:");
            userGuess = scan.nextInt();
            attempts++;

            if (userGuess < numbertoGuess) {
                System.out.println("Too Low! Try again; ");
            } else if (userGuess > numbertoGuess) {
                System.out.println("Too High! Try again; ");
            } else {
                System.out.println("Congratulations! You guessed the number in " + attempts + " attempts.");
            }
        }

    }
}
