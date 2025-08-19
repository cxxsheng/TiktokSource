package Y;

import X.C1GAV;
import X.C2333821GGz;
import bolts.Continuation;
import bolts.Task;
import java.util.List;

/* loaded from: classes47.dex */
public class AContinuationS694S0100000_50 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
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

    public AContinuationS694S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$0(AContinuationS694S0100000_50 aContinuationS694S0100000_50, Task task) {
        C2333821GGz c2333821GGz = (C2333821GGz) aContinuationS694S0100000_50.l0;
        c2333821GGz.getClass();
        if (task.getResult() != null) {
            c2333821GGz.LIZ.LIZ((List) task.getResult());
            return null;
        }
        return null;
    }

    public static final Object then$1(AContinuationS694S0100000_50 aContinuationS694S0100000_50, Task task) {
        C2333821GGz c2333821GGz = (C2333821GGz) aContinuationS694S0100000_50.l0;
        c2333821GGz.getClass();
        if (task.getResult() != null) {
            c2333821GGz.LIZ.LIZ((List) task.getResult());
            return null;
        }
        return null;
    }

    public static final Object then$2(AContinuationS694S0100000_50 aContinuationS694S0100000_50, Task task) {
        C1GAV c1gav = (C1GAV) aContinuationS694S0100000_50.l0;
        c1gav.getClass();
        if (task.getResult() != null) {
            c1gav.LIZ.b.lambda$put$1("data_save_back_record_preview_info", task.getResult());
            return null;
        }
        return null;
    }
}
