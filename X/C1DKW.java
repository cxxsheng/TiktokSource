package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.msg.utils.MainTaskScheduler;
import com.ss.ugc.live.sdk.msg.utils.task.TaskState;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DKW, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DKW {
    public final ReentrantLock LIZ;
    public final AtomicReference<RunnableC2258171DKa> LIZIZ;
    public final ConcurrentLinkedQueue<RunnableC2258171DKa> LIZJ;
    public final ExecutorService LIZLLL;

    public final void LIZ() {
        try {
            this.LIZJ.clear();
            RunnableC2258171DKa andSet = this.LIZIZ.getAndSet(null);
            if (andSet != null) {
                TaskState<?, ?, C1DKR<?, ?>> taskState = andSet.b.LIZ;
                C1607260ron result = C19865812hJ.LIZ(new Throwable("Task cancel"));
                taskState.getClass();
                Intrinsics.checkNotNullParameter(result, "result");
                taskState.LIZLLL.LIZLLL(new C1DKS(result));
                Future<?> future = andSet.a;
                if (future != null) {
                    future.cancel(true);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.l.sd.ms.ut.ta.tas13", "rel", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C1DKW(ExecutorService executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LIZLLL = executor;
        this.LIZ = new ReentrantLock();
        this.LIZIZ = new AtomicReference<>();
        this.LIZJ = new ConcurrentLinkedQueue<>();
    }

    public final void LIZJ(RunnableC2258171DKa runnableC2258171DKa) {
        this.LIZ.lock();
        if (runnableC2258171DKa != null) {
            try {
                this.LIZJ.offer(runnableC2258171DKa);
            } finally {
                try {
                } finally {
                }
            }
        }
        RunnableC2258171DKa runnableC2258171DKaPoll = this.LIZJ.poll();
        if (runnableC2258171DKaPoll != null) {
            this.LIZIZ.getAndSet(runnableC2258171DKaPoll);
            runnableC2258171DKaPoll.a = this.LIZLLL.submit(runnableC2258171DKaPoll);
        }
    }

    public final void LIZIZ(AbstractC2258091DJs task, Object obj, C1DHS resultHandler) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(resultHandler, "resultHandler");
        MainTaskScheduler.LIZ(new C1DKY(this, task, resultHandler, obj));
    }
}
