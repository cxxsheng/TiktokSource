package Y;

import X.C2322311FoY;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.alog.Alog;

/* loaded from: classes47.dex */
public class AContinuationS272S0000000_50 implements Continuation {
    public final int $t;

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

    public AContinuationS272S0000000_50(int i) {
        this.$t = i;
    }

    public static final Object then$1(AContinuationS272S0000000_50 aContinuationS272S0000000_50, Task task) {
        Alog.LJIILLIIL(-1);
        return null;
    }

    public static final Object then$0(AContinuationS272S0000000_50 aContinuationS272S0000000_50, Task task) {
        boolean z;
        if (!task.isCancelled() && !task.isFaulted()) {
            if (task.getResult() != null && ((C2322311FoY) task.getResult()).LIZ != null) {
                z = ((C2322311FoY) task.getResult()).LIZ.LIZ;
            } else {
                z = false;
            }
            return Task.forResult(Boolean.valueOf(z));
        }
        return Task.forResult(Boolean.FALSE);
    }
}
