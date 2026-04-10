import java.util.Random;

public class ProcessoSeletivo {
    public static void main(String[] args) {
        String [] candidatosSelecionados = {"FELIPE", "MARCIA", "JULIA", "PAULO", "AUGUSTO"};
        
        // Caso 3: Imprimindo a lista com FOR
        System.out.println("### LISTA DE SELECIONADOS ###");
        for(int indice=0; indice < candidatosSelecionados.length; indice++) {
            System.out.println("O candidato nº " + (indice+1) + " é " + candidatosSelecionados[indice]);
        }

        // Caso 4: Tentando contato
        System.out.println("\n### INICIANDO CONTATO ###");
        for(String candidato: candidatosSelecionados) {
            entrandoEmContato(candidato);
        }
    }

    static void entrandoEmContato(String candidato) {
        int tentativasRealizadas = 1;
        boolean continuarTentando = true;
        boolean atendeu = false;
        do {
            atendeu = atender();
            continuarTentando = !atendeu;
            if(continuarTentando)
                tentativasRealizadas++;
            else
                System.out.println("CONTATO REALIZADO COM SUCESSO");
            
        } while(continuarTentando && tentativasRealizadas < 3);

        if(atendeu)
            System.out.println("CONSEGUIMOS CONTATO COM " + candidato + " NA " + tentativasRealizadas + " TENTATIVA");
        else
            System.out.println("NÃO CONSEGUIMOS CONTATO COM " + candidato + ", NÚMERO MAXIMO TENTATIVAS " + tentativasRealizadas + " REALIZADA");
    }

    // Método auxiliar que simula se o candidato atende (Dica: não precisa mexer aqui)
    static boolean atender() {
        return new Random().nextInt(3)==1;	
    }
}