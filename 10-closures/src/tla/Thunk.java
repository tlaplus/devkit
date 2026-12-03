package tla;

import java.util.List;

record Thunk(Expr expression, Environment closure) implements TlaCallable {
  @Override
  public int arity() {
    return 0;
  }
  
  @Override
  public Object call(Interpreter interpreter, List<Object> arguments) {
    return interpreter.executeBlock(expression, closure);
  }
}
