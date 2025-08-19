package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1HAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357531HAe {
    public final ThreadFactory LIZ;
    public final long LIZIZ;
    public final ConcurrentLinkedQueue<C2357641HAp> LIZJ;
    public final C2356191H5a LIZLLL;
    public final ScheduledExecutorService LJ;
    public final Future<?> LJFF;

    public final void LIZ() throws Throwable {
        try {
            Future<?> future = this.LJFF;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.LJ;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        } finally {
            this.LIZLLL.unsubscribe();
        }
    }

    public C2357531HAe(long j, final ThreadFactory threadFactory, TimeUnit timeUnit) throws SecurityException {
        long nanos;
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        this.LIZ = threadFactory;
        if (timeUnit != null) {
            nanos = timeUnit.toNanos(j);
        } else {
            nanos = 0;
        }
        this.LIZIZ = nanos;
        this.LIZJ = new ConcurrentLinkedQueue<>();
        this.LIZLLL = new C2356191H5a();
        if (timeUnit != null) {
            scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1, new ThreadFactory() { // from class: X.0Gyb
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    Thread threadNewThread = threadFactory.newThread(runnable);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(threadNewThread.getName());
                    sb.append(" (Evictor)");
                    ThreadMethodProxy.setName(threadNewThread, StringBuilderCache.release(sb));
                    return threadNewThread;
                }
            });
            C2357491HAa.LJII(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool);
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool.scheduleWithFixedDelay(new Runnable() { // from class: X.1HAi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2357531HAe c2357531HAe = this.a;
                    if (!c2357531HAe.LIZJ.isEmpty()) {
                        long jNanoTime = System.nanoTime();
                        Iterator<C2357641HAp> it = c2357531HAe.LIZJ.iterator();
                        while (it.hasNext()) {
                            C2357641HAp next = it.next();
                            if (next.i <= jNanoTime) {
                                if (c2357531HAe.LIZJ.remove(next)) {
                                    c2357531HAe.LIZLLL.LIZIZ(next);
                                }
                            } else {
                                return;
                            }
                        }
                    }
                }
            }, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        this.LJ = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        this.LJFF = scheduledFutureScheduleWithFixedDelay;
    }
}
