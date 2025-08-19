package com.bytedance.android.ec.yata.common.executor;

import X.AbstractC20326314Yo;
import X.C14Z0;
import X.C20326414Yp;
import X.InterfaceC20326614Yr;
import X.RunnableC20326514Yq;
import com.bytedance.android.ec.yata.common.executor.TaskRunner;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TaskRunner {
    public static final TaskRunner LJI;
    public boolean LIZ;
    public long LIZIZ;
    public final List<TaskQueue> LIZJ = new ArrayList();
    public final List<TaskQueue> LIZLLL = new ArrayList();
    public final RunnableC20326514Yq LJ = new Runnable() { // from class: X.14Yq
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC20326314Yo abstractC20326314YoLIZIZ;
            while (true) {
                synchronized (this.a) {
                    abstractC20326314YoLIZIZ = this.a.LIZIZ();
                }
                if (abstractC20326314YoLIZIZ != null) {
                    try {
                        this.a.LJ(abstractC20326314YoLIZIZ);
                    } catch (Throwable th) {
                        this.a.LJFF.execute(this);
                        throw th;
                    }
                } else {
                    return;
                }
            }
        }
    };
    public final InterfaceC20326614Yr LJFF;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.ec.yata.common.executor.TaskRunnerKt$threadFactory$1] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.14Z0] */
    static {
        final ?? r0 = new ThreadFactory() { // from class: com.bytedance.android.ec.yata.common.executor.TaskRunnerKt$threadFactory$1
            public final /* synthetic */ String a = "TaskRunner";
            public final /* synthetic */ boolean b = true;

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                C20326414Yp.LIZ.incrementAndGet();
                TransmitThread transmitThread = new TransmitThread(runnable, AFLambdaS399S0000000_41.get$arr$(2).invoke$0(this.a));
                transmitThread.setDaemon(this.b);
                return transmitThread;
            }
        };
        LJI = new TaskRunner(new InterfaceC20326614Yr(r0) { // from class: X.14Z0
            public final TransmitThreadPoolExecutor LIZ;

            @Override // X.InterfaceC20326614Yr
            public final long LIZIZ() {
                return System.nanoTime();
            }

            @Override // X.InterfaceC20326614Yr
            public final void execute(Runnable runnable) {
                this.LIZ.execute(runnable);
            }

            @Override // X.InterfaceC20326614Yr
            public final void LIZ(TaskRunner taskRunner) {
                if (taskRunner != null) {
                    taskRunner.notify();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type java.lang.Object");
            }

            {
                this.LIZ = new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), r0);
            }

            @Override // X.InterfaceC20326614Yr
            public final void LIZJ(TaskRunner taskRunner, long j) throws InterruptedException {
                long j2 = j / 1000000;
                long j3 = j - (1000000 * j2);
                if (j2 > 0 || j > 0) {
                    taskRunner.wait(j2, (int) j3);
                }
            }
        });
    }

    public final void LIZJ() {
        YaTaLog.INSTANCE.d("TaskRunner", AFLambdaS339S0000000_41.get$arr$(10));
        synchronized (this) {
            for (int size = ((ArrayList) this.LIZJ).size() - 1; size >= 0; size--) {
                ((TaskQueue) ((ArrayList) this.LIZJ).get(size)).LIZJ();
            }
            for (int size2 = ((ArrayList) this.LIZLLL).size() - 1; size2 >= 0; size2--) {
                TaskQueue taskQueue = (TaskQueue) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, size2);
                if (taskQueue != null) {
                    taskQueue.LIZJ();
                    if (((ArrayList) taskQueue.LIZJ).isEmpty()) {
                        try {
                            Result.m1866constructorimpl((TaskQueue) ((ArrayList) this.LIZLLL).remove(size2));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.exe.TaskRunner", "cancelAll", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        if (r2 != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        if (r15.LIZ == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
    
        if (r3 >= (r15.LIZIZ - r6)) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
    
        r15.LJFF.LIZ(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0085, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cb, code lost:
    
        r15.LIZ = true;
        r15.LIZIZ = r6 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d0, code lost:
    
        r15.LJFF.LIZJ(r15, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d6, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d7, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.a.e.y.com.exe.TaskRunner", "awaitTaskToRun", "java/lang/InterruptedException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.ec.yata.common.log.YaTaLog.INSTANCE.getClass();
        com.bytedance.android.ec.yata.common.log.YaTaLog.LJ("TaskRunner", "awaitTaskToRun interruptedException Crash", r4);
        LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f6, code lost:
    
        r15.LIZ = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f8, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC20326314Yo LIZIZ() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.common.executor.TaskRunner.LIZIZ():X.14Yo");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.14Yq] */
    public TaskRunner(C14Z0 c14z0) {
        this.LJFF = c14z0;
    }

    public final void LIZLLL(TaskQueue taskQueue) {
        C20326414Yp.LIZ(this);
        if (taskQueue.LIZIZ == null) {
            if (!taskQueue.LIZJ.isEmpty()) {
                ArrayList arrayList = (ArrayList) this.LIZLLL;
                if (!arrayList.contains(taskQueue)) {
                    arrayList.add(taskQueue);
                }
            } else {
                ((ArrayList) this.LIZLLL).remove(taskQueue);
            }
        }
        if (this.LIZ) {
            this.LJFF.LIZ(this);
        } else {
            this.LJFF.execute(this.LJ);
        }
    }

    public final void LJ(AbstractC20326314Yo abstractC20326314Yo) {
        if (!Thread.holdsLock(this)) {
            try {
                abstractC20326314Yo.LIZ();
                synchronized (this) {
                    LIZ(abstractC20326314Yo, -1L);
                }
                return;
            } catch (Throwable th) {
                synchronized (this) {
                    LIZ(abstractC20326314Yo, -1L);
                    throw th;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Thread ");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" must NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(StringBuilderCache.release(sb));
    }

    public final void LIZ(AbstractC20326314Yo abstractC20326314Yo, long j) {
        TaskQueue taskQueue = abstractC20326314Yo.LIZ;
        if (taskQueue == null) {
            Intrinsics.throwNpe();
        }
        taskQueue.LIZIZ = null;
        ((ArrayList) this.LIZJ).remove(taskQueue);
        if (j != -1 && !taskQueue.LIZ) {
            taskQueue.LIZ(abstractC20326314Yo, j);
        }
        if (!((ArrayList) taskQueue.LIZJ).isEmpty()) {
            ((ArrayList) this.LIZLLL).add(taskQueue);
        }
    }
}
