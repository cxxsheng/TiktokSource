package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0GwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435880GwJ {
    public final TransmitThreadPoolExecutor LIZ = new TransmitThreadPoolExecutor(3, 5, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0GwI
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
            this.c = "live-sdk-";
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
    });
}
