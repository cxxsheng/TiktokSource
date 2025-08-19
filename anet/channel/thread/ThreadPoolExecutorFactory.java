package anet.channel.thread;

import anet.channel.util.ALog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class ThreadPoolExecutorFactory {
    public static final ScheduledThreadPoolExecutor a = new TransmitScheduledThreadPoolExecutor(1, new a("AWCN Scheduler"));

    public static void removeScheduleTask(Runnable runnable) {
        a.remove(runnable);
    }

    public static Future<?> submitScheduledTask(Runnable runnable) {
        return a.submit(runnable);
    }

    public static class a implements ThreadFactory {
        public AtomicInteger a = new AtomicInteger(0);
        public String b;

        public a(String str) {
            this.b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(this.a.incrementAndGet());
            TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
            ALog.i("awcn.ThreadPoolExecutorFactory", "thread created!", null, "name", transmitThread.getName());
            ThreadMethodProxy.setPriority(transmitThread, 5);
            return transmitThread;
        }
    }

    public static Future<?> submitScheduledTask(Runnable runnable, long j, TimeUnit timeUnit) {
        return a.schedule(runnable, j, timeUnit);
    }
}
