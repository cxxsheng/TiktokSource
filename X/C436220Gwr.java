package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0Gwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436220Gwr {
    public static final C436250Gwu LIZ;
    public static final C436250Gwu LIZIZ;
    public static final C436250Gwu LIZJ;
    public static final ScheduledExecutorService LIZLLL;
    public static final ThreadFactoryC435980GwT LJ;

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0Gws] */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0Gwu, java.util.concurrent.ThreadPoolExecutor] */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.0Gwu, java.util.concurrent.ThreadPoolExecutor] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0GwT] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.0Gwu, java.util.concurrent.ThreadPoolExecutor] */
    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = 1;
        }
        int i = iAvailableProcessors - 1;
        final int iMax = Math.max(2, Math.min(i, 6)) * 2;
        final int i2 = (iMax * 2) + 1;
        final int iMax2 = Math.max(2, Math.min(i, 3));
        final int i3 = (iAvailableProcessors * 2) + 1;
        final String str = "TTDefaultExecutors";
        new ThreadFactory(str) { // from class: X.0GwT
            public static final AtomicInteger d = new AtomicInteger(1);
            public final ThreadGroup a;
            public final AtomicInteger b = new AtomicInteger(1);
            public final String c;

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
                sb.append(str);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(d.getAndIncrement());
                sb.append("-Thread-");
                this.c = StringBuilderCache.release(sb);
            }
        };
        final String str2 = "TTCpuExecutors";
        new ThreadFactory(str2) { // from class: X.0GwT
            public static final AtomicInteger d = new AtomicInteger(1);
            public final ThreadGroup a;
            public final AtomicInteger b = new AtomicInteger(1);
            public final String c;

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
                sb.append(str2);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(d.getAndIncrement());
                sb.append("-Thread-");
                this.c = StringBuilderCache.release(sb);
            }
        };
        final String str3 = "TTScheduledExecutors";
        LJ = new ThreadFactory(str3) { // from class: X.0GwT
            public static final AtomicInteger d = new AtomicInteger(1);
            public final ThreadGroup a;
            public final AtomicInteger b = new AtomicInteger(1);
            public final String c;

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
                sb.append(str3);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(d.getAndIncrement());
                sb.append("-Thread-");
                this.c = StringBuilderCache.release(sb);
            }
        };
        final String str4 = "TTDownLoadExecutors";
        new ThreadFactory(str4) { // from class: X.0GwT
            public static final AtomicInteger d = new AtomicInteger(1);
            public final ThreadGroup a;
            public final AtomicInteger b = new AtomicInteger(1);
            public final String c;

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
                sb.append(str4);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(d.getAndIncrement());
                sb.append("-Thread-");
                this.c = StringBuilderCache.release(sb);
            }
        };
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        final LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        final LinkedBlockingQueue linkedBlockingQueue3 = new LinkedBlockingQueue();
        final ?? r10 = new RejectedExecutionHandler() { // from class: X.0Gws
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool().execute(runnable);
            }
        };
        final TimeUnit timeUnit = TimeUnit.SECONDS;
        ?? r5 = new TransmitThreadPoolExecutor(iMax, i2, timeUnit, linkedBlockingQueue, r10) { // from class: X.0Gwu
            @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
            public final void shutdown() {
            }

            static {
                new ThreadPoolExecutor.AbortPolicy();
            }

            @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
            public final List<Runnable> shutdownNow() {
                return new ArrayList();
            }

            {
                ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
            }
        };
        LIZ = r5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(r5, true);
        ?? r11 = new TransmitThreadPoolExecutor(iMax2, i3, timeUnit, linkedBlockingQueue2, r10) { // from class: X.0Gwu
            @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
            public final void shutdown() {
            }

            static {
                new ThreadPoolExecutor.AbortPolicy();
            }

            @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
            public final List<Runnable> shutdownNow() {
                return new ArrayList();
            }

            {
                ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
            }
        };
        LIZIZ = r11;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(r11, true);
        LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(3, LJ);
        final int i4 = 2;
        ?? r13 = new TransmitThreadPoolExecutor(i4, i4, timeUnit, linkedBlockingQueue3, r10) { // from class: X.0Gwu
            @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
            public final void shutdown() {
            }

            static {
                new ThreadPoolExecutor.AbortPolicy();
            }

            @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
            public final List<Runnable> shutdownNow() {
                return new ArrayList();
            }

            {
                ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
            }
        };
        LIZJ = r13;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(r13, true);
    }
}
