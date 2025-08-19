package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPoolImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.1HBW, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HBW<V> extends FutureTask<V> implements Comparable<C1HBW<?>> {
    public static final AtomicLong c = new AtomicLong(0);
    public CallbackRunnable _d_p;
    public final BdpTask a;
    public final long b;

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        super.setException(th);
        if (!this.a.tryCatch) {
            BdpPoolImpl.LJI.uncaughtException(ThreadMethodProxy.currentThread(), th);
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1HBW<?> c1hbw) {
        BdpTask bdpTask = this.a;
        boolean z = bdpTask.queueHead;
        if (z && !c1hbw.a.queueHead) {
            return -1;
        }
        if (!z && c1hbw.a.queueHead) {
            return 1;
        }
        int i = bdpTask.priorityLevel.level;
        BdpTask bdpTask2 = c1hbw.a;
        int i2 = bdpTask2.priorityLevel.level;
        if (i < i2) {
            if (i < BdpTask.Priority.MEDIUM.level) {
                return -1;
            }
            BdpTask.TaskType taskType = bdpTask.taskType;
            BdpTask.TaskType taskType2 = BdpTask.TaskType.OWN;
            if ((taskType == taskType2 && bdpTask2.taskType != taskType2) || taskType == taskType2 || bdpTask2.taskType != taskType2) {
                return -1;
            }
            return 1;
        }
        if (i > i2) {
            if (i2 < BdpTask.Priority.MEDIUM.level) {
                return 1;
            }
            BdpTask.TaskType taskType3 = bdpTask.taskType;
            BdpTask.TaskType taskType4 = BdpTask.TaskType.OWN;
            if (taskType3 == taskType4 && bdpTask2.taskType != taskType4) {
                return -1;
            }
            return 1;
        }
        BdpTask.TaskType taskType5 = bdpTask.taskType;
        BdpTask.TaskType taskType6 = BdpTask.TaskType.OWN;
        if (taskType5 == taskType6 && bdpTask2.taskType != taskType6) {
            return -1;
        }
        if (taskType5 != taskType6 && bdpTask2.taskType == taskType6) {
            return 1;
        }
        long j = this.b;
        long j2 = c1hbw.b;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1HBW(Runnable runnable, BdpTask bdpTask) {
        super(runnable, null);
        this.b = c.getAndIncrement();
        this.a = bdpTask;
        bdpTask.futureTask = this;
    }
}
