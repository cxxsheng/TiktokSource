package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0GwO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435930GwO {
    public static final TransmitThreadPoolExecutor LIZIZ = new C435930GwO().LIZ;
    public final TransmitThreadPoolExecutor LIZ;

    public C435930GwO() {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(C435940GwP.LIZ, C435940GwP.LIZIZ, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0GwM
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
                sb.append("pool-");
                sb.append(d.getAndIncrement());
                sb.append("-thread-");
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
                ThreadMethodProxy.setPriority(transmitThread, 10);
                return transmitThread;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        this.LIZ = transmitThreadPoolExecutor;
    }
}
