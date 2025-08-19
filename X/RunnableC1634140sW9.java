package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1634140sW9 implements Runnable {
    public CallbackRunnable _d_p;
    public final long a;
    public final ConcurrentLinkedQueue<C1634150sWA> b;
    public final CompositeDisposable c;
    public final ScheduledExecutorService d;
    public final Future<?> e;
    public final ThreadFactory f;

    public final void LIZ() {
        this.c.dispose();
        Future<?> future = this.e;
        if (future != null) {
            future.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = this.d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.b.isEmpty()) {
            long jNanoTime = System.nanoTime();
            Iterator<C1634150sWA> it = this.b.iterator();
            while (it.hasNext()) {
                C1634150sWA next = it.next();
                if (next.c <= jNanoTime) {
                    if (this.b.remove(next)) {
                        this.c.remove(next);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public RunnableC1634140sW9(long j, ThreadFactory threadFactory, TimeUnit timeUnit) {
        long nanos;
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        if (timeUnit != null) {
            nanos = timeUnit.toNanos(j);
        } else {
            nanos = 0;
        }
        this.a = nanos;
        this.b = new ConcurrentLinkedQueue<>();
        this.c = new CompositeDisposable();
        this.f = threadFactory;
        if (timeUnit != null) {
            scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1, C1634120sW7.d);
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        this.d = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        this.e = scheduledFutureScheduleWithFixedDelay;
    }
}
