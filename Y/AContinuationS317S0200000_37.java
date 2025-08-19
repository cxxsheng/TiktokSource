package Y;

import X.C1894860zIf;
import X.C1900660zS1;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.creativex.stickpoint.core.CXStickPointMusic;
import com.facebook.cache.common.CacheKey;
import com.facebook.imagepipeline.core.ImagePipeline;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes32.dex */
public class AContinuationS317S0200000_37 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$0(task);
            default:
                return null;
        }
    }

    public Task<Boolean> then$0(Task<Boolean> task) {
        if (!task.isCancelled() && !task.isFaulted() && task.getResult().booleanValue()) {
            return Task.forResult(Boolean.TRUE);
        }
        return ((ImagePipeline) this.l1).mSmallImageBufferedDiskCache.contains((CacheKey) this.l0);
    }

    public static final Object then$2(AContinuationS317S0200000_37 aContinuationS317S0200000_37, Task task) {
        if (((AtomicBoolean) aContinuationS317S0200000_37.l0).compareAndSet(false, true)) {
            ((TaskCompletionSource) aContinuationS317S0200000_37.l1).LIZJ(task);
            return null;
        }
        task.getError();
        return null;
    }

    public static final Object then$0(AContinuationS317S0200000_37 aContinuationS317S0200000_37, Task task) {
        C1894860zIf c1894860zIf = (C1894860zIf) aContinuationS317S0200000_37.l0;
        if (c1894860zIf != null && c1894860zIf.LIZ()) {
            return Task.cancelled();
        }
        if (task.isFaulted()) {
            return Task.forError(task.getError());
        }
        if (task.isCancelled()) {
            return Task.cancelled();
        }
        return task.continueWith((Continuation) aContinuationS317S0200000_37.l1);
    }

    public static final Object then$1(AContinuationS317S0200000_37 aContinuationS317S0200000_37, Task task) {
        C1894860zIf c1894860zIf = (C1894860zIf) aContinuationS317S0200000_37.l0;
        if (c1894860zIf != null && c1894860zIf.LIZ()) {
            return Task.cancelled();
        }
        if (task.isFaulted()) {
            return Task.forError(task.getError());
        }
        if (task.isCancelled()) {
            return Task.cancelled();
        }
        return task.continueWithTask((Continuation) aContinuationS317S0200000_37.l1);
    }

    public static final Object then$3(AContinuationS317S0200000_37 aContinuationS317S0200000_37, Task task) {
        if (task != null && ((Boolean) task.getResult()).booleanValue()) {
            C1900660zS1 c1900660zS1 = (C1900660zS1) aContinuationS317S0200000_37.l0;
            if (c1900660zS1 != null) {
                c1900660zS1.LIZIZ((CXStickPointMusic) aContinuationS317S0200000_37.l1, true);
                return null;
            }
            return null;
        }
        C1900660zS1 c1900660zS12 = (C1900660zS1) aContinuationS317S0200000_37.l0;
        if (c1900660zS12 == null) {
            return null;
        }
        c1900660zS12.LIZIZ((CXStickPointMusic) aContinuationS317S0200000_37.l1, false);
        return null;
    }

    public AContinuationS317S0200000_37(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
