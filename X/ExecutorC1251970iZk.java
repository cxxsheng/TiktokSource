package X;

import android.os.Process;
import bytekn.foundation.logger.Log;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ExemptThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.InstrumentationProvider;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.PrestartableExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.ThreadPoolInstrumentation;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadWorker;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class ExecutorC1251970iZk implements Executor, InstrumentationProvider, PrestartableExecutor {
    public final String a;
    public final Executor b;
    public final int c;
    public final AtomicInteger d;
    public final boolean e;
    public final ThreadPoolExecutor f;

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.InstrumentationProvider
    public final Instrumentation getInstrumentation() {
        return new ThreadPoolInstrumentation(this.a, this.f, this.d, true);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (this.e && (runnable instanceof IThreadWorker)) {
            ((IThreadWorker) runnable).setPriorityEnable(false);
        }
        this.f.execute(runnable);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.PrestartableExecutor
    public final void prestart(int i) {
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prestart: ");
        sb.append(i);
        log.d("ThreadConvergence2AB", StringBuilderCache.release(sb));
        for (int i2 = 0; i2 < i && this.f.prestartCoreThread(); i2++) {
        }
    }

    public ExecutorC1251970iZk(String name, int i, Executor backup, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(backup, "backup");
        this.a = name;
        this.b = backup;
        this.c = i2;
        this.d = new AtomicInteger();
        if (-21 <= i2 && i2 < 20) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = NewThreadPoolHelper.INSTANCE.newThreadPool(i, i, 60000L, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: X.0iZo
            public final ExemptThreadFactory a;

            {
                this.a = new ExemptThreadFactory(this.b.a, false, true);
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                this.b.d.incrementAndGet();
                return this.a.newThread(new Runnable(this, runnable) { // from class: X.0iZm
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Runnable b;

                    {
                        this.b = runnable;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ExecutorC1251970iZk executorC1251970iZk = this.a;
                        if (executorC1251970iZk.e) {
                            try {
                                Process.setThreadPriority(executorC1251970iZk.c);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.thr2.BufferExecutor$threadFactory$1$newThread$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        if (C1252040iZr.LIZ(4)) {
                            JatoXL.bindBigCore();
                        }
                        Runnable runnable2 = this.b;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                });
            }
        }, new RejectedExecutionHandler() { // from class: X.0iZq
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                if (this.LIZ.e && (runnable instanceof IThreadWorker)) {
                    ((IThreadWorker) runnable).setPriorityEnable(true);
                }
                this.LIZ.b.execute(runnable);
            }
        });
    }
}
