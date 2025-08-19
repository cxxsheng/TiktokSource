package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0H2L, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H2L {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final BlockingQueue<Runnable> LIZJ;
    public static final ThreadFactoryC435990GwU LIZLLL;
    public static final RejectedExecutionHandlerC436380Gx7 LJ;
    public static final C0H2M LJFF;

    public static ExecutorService LIZ() {
        return LJFF.LIZIZ(new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Gx7] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0H2M] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0GwU] */
    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = 1;
        }
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 6)) * 2;
        LIZ = iMax;
        LIZIZ = (iMax * 2) + 1;
        LIZJ = new LinkedBlockingQueue();
        LIZLLL = new ThreadFactory() { // from class: X.0GwU
            public static final AtomicInteger d = new AtomicInteger(1);
            public final ThreadGroup a;
            public final AtomicInteger b = new AtomicInteger(1);
            public final String c;

            {
                ThreadGroup threadGroup;
                SecurityManager securityManager = System.getSecurityManager();
                if (securityManager != null) {
                    threadGroup = securityManager.getThreadGroup();
                } else {
                    threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
                }
                this.a = threadGroup;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AppLogDefaultExecutors");
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(d.getAndIncrement());
                sb.append("-Thread-");
                this.c = StringBuilderCache.release(sb);
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                ThreadGroup threadGroup = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.c);
                sb.append(this.b.getAndIncrement());
                TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
                if (transmitThread.isDaemon()) {
                    transmitThread.setDaemon(false);
                }
                if (transmitThread.getPriority() != 5) {
                    ThreadMethodProxy.setPriority(transmitThread, 5);
                }
                return transmitThread;
            }
        };
        LJ = new RejectedExecutionHandler() { // from class: X.0Gx7
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool().execute(runnable);
            }
        };
        LJFF = new C0H2N<C436370Gx6>() { // from class: X.0H2M
            @Override // X.C0H2N
            public final C436370Gx6 LIZ(Object[] objArr) {
                C436370Gx6 c436370Gx6 = new C436370Gx6(1, C0H2L.LIZIZ, 1L, TimeUnit.SECONDS, C0H2L.LIZJ, C0H2L.LIZLLL, C0H2L.LJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(c436370Gx6, true);
                return c436370Gx6;
            }
        };
    }
}
