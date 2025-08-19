package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0Gwc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436070Gwc {
    public static final TransmitThreadPoolExecutor LIZ;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = 1;
        }
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 6)) * 2;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(iMax, (iMax * 2) + 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0Gwb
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
                sb.append("TTDefaultExecutors");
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
        }, new RejectedExecutionHandler() { // from class: X.0Gwd
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool().execute(runnable);
            }
        });
        LIZ = transmitThreadPoolExecutor;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
    }
}
