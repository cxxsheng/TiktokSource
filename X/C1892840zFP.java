package X;

import android.os.Build;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.HeapGCOptimizer;
import com.ss.android.ugc.aweme.ab.OutOfMemoryErrorHeapGCExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0zFP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892840zFP extends TransmitThreadPoolExecutor {
    public static volatile Field d;
    public final ThreadPoolType c;

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public final void shutdown() {
        if (ThreadPoolHelper.isCommonThreadPool(this)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        if (ThreadPoolHelper.isCommonThreadPool(this)) {
            return Collections.emptyList();
        }
        return super.shutdownNow();
    }

    public static void LIZ() throws IllegalAccessException, IllegalArgumentException {
        try {
            if (d == null) {
                synchronized (C1892840zFP.class) {
                    if (d == null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            d = Thread.class.getDeclaredField("threadLocals");
                        } else {
                            d = Thread.class.getDeclaredField("localValues");
                        }
                        d.setAccessible(true);
                    }
                }
            }
            d.set(ThreadMethodProxy.currentThread(), null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.BaseThreadPoolExecutor", "cleanThreadLocals", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor, com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            if (ThreadPoolHelper.getConfig().LIZIZ.contains(this.c)) {
                super.execute(new C1H2W(this, runnable));
            } else {
                super.execute(runnable);
            }
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.BaseThreadPoolExecutor", "com_ss_android_ugc_aweme_thread_BaseThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_OutOfMemoryErrorHeapGCLancet_execute", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            int iLIZ = OutOfMemoryErrorHeapGCExperiment.LIZ();
            if (iLIZ > 0) {
                HeapGCOptimizer.VssConfig vssConfig = new HeapGCOptimizer.VssConfig();
                vssConfig.periodOfCheck = -1;
                vssConfig.periodOfShrink = -1.0f;
                vssConfig.shrinkStep = iLIZ;
                HeapGCOptimizer.optimizeRegionSpaceVSS(AppContextManager.INSTANCE.getApplicationContext(), vssConfig);
                if (ThreadPoolHelper.getConfig().LIZIZ.contains(this.c)) {
                    super.execute(new C1H2W(this, runnable));
                    return;
                } else {
                    super.execute(runnable);
                    return;
                }
            }
            throw e;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        try {
            if (Looper.myLooper() != null) {
                LIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.BaseThreadPoolExecutor", "afterExecute", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C1892840zFP(ThreadPoolType threadPoolType, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactoryC21328818Sd threadFactoryC21328818Sd) {
        super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) blockingQueue, threadFactoryC21328818Sd);
        this.c = threadPoolType;
    }

    public C1892840zFP(ThreadPoolType threadPoolType, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.c = threadPoolType;
    }
}
