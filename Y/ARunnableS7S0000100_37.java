package Y;

import X.C1879580yu1;
import com.bytedance.creationkit.jni.NPRunnable;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ARunnableS7S0000100_37 implements Runnable {
    public final int $t;
    public long j0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS7S0000100_37 aRunnableS7S0000100_37) {
        NPRunnable nPRunnableRemove;
        long j = aRunnableS7S0000100_37.j0;
        ScheduledExecutorService threadPool = C1879580yu1.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(threadPool, "threadPool");
        synchronized (threadPool) {
            nPRunnableRemove = C1879580yu1.LIZJ.remove(Long.valueOf(j));
        }
        NPRunnable nPRunnable = nPRunnableRemove;
        if (nPRunnable != null) {
            nPRunnable.run();
        }
    }

    public static final void run$1(ARunnableS7S0000100_37 aRunnableS7S0000100_37) {
        NPRunnable nPRunnableRemove;
        long j = aRunnableS7S0000100_37.j0;
        ScheduledExecutorService threadPool = C1879580yu1.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(threadPool, "threadPool");
        synchronized (threadPool) {
            nPRunnableRemove = C1879580yu1.LIZJ.remove(Long.valueOf(j));
        }
        NPRunnable nPRunnable = nPRunnableRemove;
        if (nPRunnable != null) {
            nPRunnable.run();
        }
    }

    public ARunnableS7S0000100_37(long j, int i) {
        this.$t = i;
        this.j0 = j;
    }
}
