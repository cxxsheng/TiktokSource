package Y;

import X.C1894860zIf;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import java.util.concurrent.Executor;

/* loaded from: classes32.dex */
public class AContinuationS74S0400000_37 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS74S0400000_37 aContinuationS74S0400000_37, Task task) {
        Task.completeImmediately((TaskCompletionSource) aContinuationS74S0400000_37.l0, (Continuation) aContinuationS74S0400000_37.l1, task, (Executor) aContinuationS74S0400000_37.l2, (C1894860zIf) aContinuationS74S0400000_37.l3);
        return null;
    }

    public static final Object then$1(AContinuationS74S0400000_37 aContinuationS74S0400000_37, Task task) {
        Task.completeAfterTask((TaskCompletionSource) aContinuationS74S0400000_37.l0, (Continuation) aContinuationS74S0400000_37.l1, task, (Executor) aContinuationS74S0400000_37.l2, (C1894860zIf) aContinuationS74S0400000_37.l3);
        return null;
    }

    public AContinuationS74S0400000_37(TaskCompletionSource taskCompletionSource, Continuation continuation, Executor executor, C1894860zIf c1894860zIf, int i) {
        this.$t = i;
        this.l0 = taskCompletionSource;
        this.l1 = continuation;
        this.l2 = executor;
        this.l3 = c1894860zIf;
    }
}
