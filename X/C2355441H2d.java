package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1H2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355441H2d {
    public static final AtomicInteger LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final C1892840zFP LIZLLL;
    public static final C1892840zFP LJ;
    public static long LJFF;
    public static long LJI;
    public static final long LJII;
    public static final RejectedExecutionHandlerC2355421H2b LJIIIIZZ;
    public static final RejectedExecutionHandlerC2355431H2c LJIIIZ;

    /* JADX WARN: Type inference failed for: r0v16, types: [X.1H2b] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1H2c] */
    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        LIZ = new AtomicInteger(0);
        int i = iAvailableProcessors + 1;
        int i2 = iAvailableProcessors - 1;
        int iMax = Math.max(2, Math.min(i2, 6)) * 2;
        int iMax2 = Math.max(2, Math.min(i2, 4));
        LIZIZ = iMax2;
        LIZJ = (iMax2 * 2) + 1;
        LIZLLL = LIZIZ(iMax, ThreadPoolType.IO, "tp-reject");
        LJ = LIZIZ(i, ThreadPoolType.DEFAULT, "tp-default-reject");
        LJII = TimeUnit.SECONDS.toMillis(3L);
        LJIIIIZZ = new RejectedExecutionHandler() { // from class: X.1H2b
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                C2355441H2d.LIZLLL.execute(runnable);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - C2355441H2d.LJFF >= C2355441H2d.LJII) {
                    C2355441H2d.LJFF = jElapsedRealtime;
                    C2355411H2a.LIZ.getClass();
                    if (ThreadPoolHelper.getThreadPoolMonitor().LJ()) {
                        C1H2V.LIZLLL.execute(new C1H2T(runnable, threadPoolExecutor, new Exception()));
                        return;
                    }
                    return;
                }
                C2355441H2d.LJFF = jElapsedRealtime;
            }
        };
        LJIIIZ = new RejectedExecutionHandler() { // from class: X.1H2c
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                C2355441H2d.LJ.execute(runnable);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - C2355441H2d.LJI < C2355441H2d.LJII && !ThreadPoolHelper.getConfig().LIZ) {
                    C2355441H2d.LJI = jElapsedRealtime;
                    return;
                }
                C2355441H2d.LJI = jElapsedRealtime;
                C2355411H2a.LIZ.getClass();
                if (!ThreadPoolHelper.getThreadPoolMonitor().LJ()) {
                    return;
                }
                C1H2V.LIZLLL.execute(new C1H2T(runnable, threadPoolExecutor, new Exception()));
            }
        };
    }

    public static C1892840zFP LIZ(ThreadPoolOptions threadPoolOptions) {
        int i;
        if (threadPoolOptions == null || (i = threadPoolOptions.LJII) <= 0 || i > 128) {
            i = 128;
        }
        return new C1892840zFP(ThreadPoolType.IO, 0, i, ThreadPoolHelper.KEEP_ALIVE_SECONDS, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC21328818Sd(0, "tp-io", false), LJIIIIZZ);
    }

    public static C1892840zFP LIZIZ(int i, ThreadPoolType threadPoolType, String str) {
        C1892840zFP c1892840zFP = new C1892840zFP(threadPoolType, i, i, ThreadPoolHelper.KEEP_ALIVE_SECONDS, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC21328818Sd(0, str, false));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(c1892840zFP, true);
        return c1892840zFP;
    }
}
