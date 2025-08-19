package Y;

import X.InterfaceC546680LPj;
import bolts.Continuation;
import bolts.Task;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AContinuationS664S0100000_13 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task<Integer> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public AContinuationS664S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$0(AContinuationS664S0100000_13 aContinuationS664S0100000_13, Task task) {
        if (task != null && task.getResult() != null) {
            InterfaceC546680LPj interfaceC546680LPj = (InterfaceC546680LPj) aContinuationS664S0100000_13.l0;
            if (interfaceC546680LPj != null) {
                Object result = task.getResult();
                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                interfaceC546680LPj.LIZ(((Number) result).intValue());
                return null;
            }
            return null;
        }
        InterfaceC546680LPj interfaceC546680LPj2 = (InterfaceC546680LPj) aContinuationS664S0100000_13.l0;
        if (interfaceC546680LPj2 == null) {
            return null;
        }
        interfaceC546680LPj2.onFailed();
        return null;
    }

    public static final Object then$1(AContinuationS664S0100000_13 aContinuationS664S0100000_13, Task task) {
        if (task != null && task.getResult() != null) {
            InterfaceC546680LPj interfaceC546680LPj = (InterfaceC546680LPj) aContinuationS664S0100000_13.l0;
            if (interfaceC546680LPj != null) {
                Object result = task.getResult();
                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                interfaceC546680LPj.LIZ(((Number) result).intValue());
                return null;
            }
            return null;
        }
        InterfaceC546680LPj interfaceC546680LPj2 = (InterfaceC546680LPj) aContinuationS664S0100000_13.l0;
        if (interfaceC546680LPj2 == null) {
            return null;
        }
        interfaceC546680LPj2.onFailed();
        return null;
    }

    public static final Object then$2(AContinuationS664S0100000_13 aContinuationS664S0100000_13, Task task) {
        if (task != null && task.getResult() != null && ((Number) task.getResult()).intValue() >= 0) {
            InterfaceC546680LPj interfaceC546680LPj = (InterfaceC546680LPj) aContinuationS664S0100000_13.l0;
            if (interfaceC546680LPj != null) {
                Object result = task.getResult();
                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                interfaceC546680LPj.LIZ(((Number) result).intValue());
                return null;
            }
            return null;
        }
        InterfaceC546680LPj interfaceC546680LPj2 = (InterfaceC546680LPj) aContinuationS664S0100000_13.l0;
        if (interfaceC546680LPj2 == null) {
            return null;
        }
        interfaceC546680LPj2.onFailed();
        return null;
    }
}
