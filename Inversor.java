package caotico;
import java.util.Scanner;
public class Inversor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Scanner sc = new Scanner(System.in);
	        double dinero = 1;
	        int diasGanando = 0;

	        for(int dia = 1; dia <= 30; dia++) {
	            System.out.print("Día " + dia + " - Ingresa ganancia (puede ser 0): ");
	            double ganancia = sc.nextDouble();

	            if(ganancia > 0) {
	                diasGanando++;
	                dinero += ganancia;
	                if(diasGanando == 3) {
	                    dinero /= 2; // comisión
	                    diasGanando = 0;
	                    System.out.println("¡Comisión automática! Dinero reducido a " + dinero);
	                }
	            } else {
	                diasGanando = 0;
	                dinero += ganancia;
	            }
	            System.out.println("Total acumulado: " + dinero);
	        }

	        System.out.println("Al final de 30 días tienes $" + dinero);
	}

}
