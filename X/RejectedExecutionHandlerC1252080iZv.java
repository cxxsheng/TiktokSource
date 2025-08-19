package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.CommonDredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RejectedExecutionHandlerC1252080iZv implements RejectedExecutionHandler {
    public final C1252060iZt LIZ;
    public final BlockingQueueC1276250jCu<Runnable> LIZIZ;
    public final ThreadPoolExecutor LIZJ;

    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        final RunnableC1252110iZy runnableC1252110iZy;
        long jIncrementAndGet;
        if (!(runnable instanceof RunnableC1252110iZy) || (runnableC1252110iZy = (RunnableC1252110iZy) runnable) == null) {
            BlockingQueueC1276250jCu<Runnable> blockingQueueC1276250jCu = this.LIZIZ;
            if (blockingQueueC1276250jCu.a.offer(runnable)) {
                jIncrementAndGet = blockingQueueC1276250jCu.b.incrementAndGet();
            } else {
                jIncrementAndGet = -1;
            }
            runnableC1252110iZy = new RunnableC1252110iZy(jIncrementAndGet, this.LIZIZ);
        }
        long j = this.LIZ.LIZIZ;
        if (this.LIZJ.getQueue().offer(runnableC1252110iZy)) {
            return;
        }
        if (j <= 0) {
            if (this.LIZIZ.c.get() < runnableC1252110iZy.a) {
                this.LIZJ.execute(runnableC1252110iZy);
                return;
            }
            return;
        }
        CommonDredgeHandler.INSTANCE.getHandler().postDelayed(new Runnable() { // from class: X.0iZx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RejectedExecutionHandlerC1252080iZv rejectedExecutionHandlerC1252080iZv = this.a;
                RunnableC1252110iZy runnableC1252110iZy2 = runnableC1252110iZy;
                BlockingQueueC1276250jCu<Runnable> blockingQueueC1276250jCu2 = rejectedExecutionHandlerC1252080iZv.LIZIZ;
                if (blockingQueueC1276250jCu2.c.get() < runnableC1252110iZy2.a) {
                    rejectedExecutionHandlerC1252080iZv.LIZJ.execute(runnableC1252110iZy2);
                }
            }
        }, j);
    }

    public RejectedExecutionHandlerC1252080iZv(C1252060iZt config, ThreadFactoryC1252120iZz threadFactory, RejectedExecutionHandler rejectedExecutionHandler, BlockingQueueC1276250jCu successor) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
        Intrinsics.checkNotNullParameter(rejectedExecutionHandler, "rejectedExecutionHandler");
        Intrinsics.checkNotNullParameter(successor, "successor");
        this.LIZ = config;
        this.LIZIZ = successor;
        ThreadPoolExecutor threadPoolExecutorNewThreadPool = NewThreadPoolHelper.INSTANCE.newThreadPool(0, config.LIZ, config.LIZJ, TimeUnit.MILLISECONDS, new SynchronousQueue(), threadFactory, rejectedExecutionHandler);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(threadPoolExecutorNewThreadPool, true);
        this.LIZJ = threadPoolExecutorNewThreadPool;
    }
}
