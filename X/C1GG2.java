package X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.TrustedListenableFutureTask;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1GG2, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GG2 extends C1218440hhf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public C1GG2(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        Preconditions.checkNotNull(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        TrustedListenableFutureTask trustedListenableFutureTask = new TrustedListenableFutureTask(Executors.callable(runnable, null));
        return new C1GG3(trustedListenableFutureTask, this.b.schedule(trustedListenableFutureTask, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        TrustedListenableFutureTask trustedListenableFutureTask = new TrustedListenableFutureTask(callable);
        return new C1GG3(trustedListenableFutureTask, this.b.schedule(trustedListenableFutureTask, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        RunnableC2333481GFr runnableC2333481GFr = new RunnableC2333481GFr(runnable);
        return new C1GG3(runnableC2333481GFr, this.b.scheduleAtFixedRate(runnableC2333481GFr, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        RunnableC2333481GFr runnableC2333481GFr = new RunnableC2333481GFr(runnable);
        return new C1GG3(runnableC2333481GFr, this.b.scheduleWithFixedDelay(runnableC2333481GFr, j, j2, timeUnit));
    }
}
