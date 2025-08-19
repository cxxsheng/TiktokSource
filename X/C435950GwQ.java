package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435950GwQ {
    public static final TransmitThreadPoolExecutor LIZ;

    static {
        LIZ = new TransmitThreadPoolExecutor(Math.max(2, Math.min(Math.min(Runtime.getRuntime().availableProcessors(), 1) - 1, 6)) * 2, (r1 * 2) - 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0Gv3
            public static final AtomicInteger c = new AtomicInteger(1);
            public final AtomicInteger a = new AtomicInteger(1);
            public final String b;

            {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMCResource_thread");
                sb.append('-');
                sb.append(c.getAndIncrement());
                sb.append("-Thread");
                this.b = StringBuilderCache.release(sb);
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable r) {
                Intrinsics.checkNotNullParameter(r, "r");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.b);
                sb.append(this.a.getAndIncrement());
                TransmitThread transmitThread = new TransmitThread(r, StringBuilderCache.release(sb));
                if (transmitThread.isDaemon()) {
                    transmitThread.setDaemon(false);
                }
                if (transmitThread.getPriority() != 5) {
                    ThreadMethodProxy.setPriority(transmitThread, 5);
                }
                return transmitThread;
            }
        }, new RejectedExecutionHandler() { // from class: X.0GwR
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool().execute(runnable);
            }
        });
    }
}
