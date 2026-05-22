import java.util.ArrayList;

class LivroNaoEncontradoException extends Exception {
    public LivroNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}

class EmprestimoInvalidoException extends Exception {
    public EmprestimoInvalidoException(String mensagem) {
        super(mensagem);
    }
}

class LimiteAcervoException extends Exception {
    public LimiteAcervoException(String mensagem) {
        super(mensagem);
    }
}

class Livro {

    int id;
    String titulo;
    String autor;
    boolean estaEmprestado;

    public Livro(int id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.estaEmprestado = false;
    }
}

class Biblioteca {

    ArrayList<Livro> livros = new ArrayList<>();
    final int LIMITE = 100;

    public void adicionarLivro(Livro livro) throws LimiteAcervoException {

        if (livros.size() >= LIMITE) {
            throw new LimiteAcervoException(
                    "Erro: O limite do acervo atingido.");
        }

        livros.add(livro);

        System.out.println("Livro adicionado: " + livro.titulo);
    }

    public Livro buscarLivro(int id)
            throws LivroNaoEncontradoException {

        for (Livro livro : livros) {

            if (livro.id == id) {
                return livro;
            }
        }

        throw new LivroNaoEncontradoException(
                "Erro: O liivro que você deseja não foi encontrado.");
    }

    public void emprestarLivro(int id)
            throws LivroNaoEncontradoException,
            EmprestimoInvalidoException {

        Livro livro = buscarLivro(id);

        if (livro.estaEmprestado) {
            throw new EmprestimoInvalidoException(
                    "Erro: O livro que você deseja já está emprestado.");
        }

        livro.estaEmprestado = true;

        System.out.println("O livro foi emprestado com sucesso!");
    }

    public void devolverLivro(int id)
            throws LivroNaoEncontradoException {

        Livro livro = buscarLivro(id);

        livro.estaEmprestado = false;

        System.out.println("O livro foi devolvido com sucesso!");
    }
}

public class questao4 {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        try {

            biblioteca.adicionarLivro(
                    new Livro(1, "A Bela e a Fera", "Lucas Raian"));

            biblioteca.adicionarLivro(
                    new Livro(2, "Chapeuzinho Vermelho", "Bruna Eduardo"));

        } catch (LimiteAcervoException e) {

            System.out.println(e.getMessage());
        }

        try {

            biblioteca.emprestarLivro(1);

        } catch (LivroNaoEncontradoException |
                 EmprestimoInvalidoException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println("Sua sessão de atendimento foi finalizada.");
        }

        try {

            biblioteca.emprestarLivro(1);

        } catch (LivroNaoEncontradoException |
                 EmprestimoInvalidoException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println("Sua sessão de atendimento foi finalizada com sucesso.");
        }

        try {

            biblioteca.buscarLivro(99);

        } catch (LivroNaoEncontradoException e) {

            System.out.println(e.getMessage());
        }
    }
}