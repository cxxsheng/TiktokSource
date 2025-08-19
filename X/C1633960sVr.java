package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.schedulers.ScheduledRunnable;
import io.reactivex.internal.schedulers.SchedulerPoolFactory;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1633960sVr extends AbstractC1633840sVf {
    public final ScheduledExecutorService a;
    public volatile boolean b;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (!this.b) {
            this.b = true;
            this.a.shutdownNow();
        }
    }

    @Override // X.AbstractC1633840sVf
    public final Disposable LIZIZ(Runnable runnable) {
        return LIZJ(runnable, 0L, null);
    }

    public C1633960sVr(ThreadFactory threadFactory) {
        this.a = SchedulerPoolFactory.create(threadFactory);
    }

    @Override // X.AbstractC1633840sVf
    public final Disposable LIZJ(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.b) {
            return EmptyDisposable.INSTANCE;
        }
        return LJ(runnable, j, timeUnit, null);
    }

    public final ScheduledRunnable LJ(Runnable runnable, long j, TimeUnit timeUnit, InterfaceC1633950sVq interfaceC1633950sVq) {
        Future<?> futureSchedule;
        ObjectHelper.requireNonNull(runnable, "run is null");
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(runnable, interfaceC1633950sVq);
        if (interfaceC1633950sVq != null && !interfaceC1633950sVq.add(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            if (j <= 0) {
                futureSchedule = this.a.submit((Callable) scheduledRunnable);
            } else {
                futureSchedule = this.a.schedule((Callable) scheduledRunnable, j, timeUnit);
            }
            scheduledRunnable.setFuture(futureSchedule);
            return scheduledRunnable;
        } catch (RejectedExecutionException e) {
            if (interfaceC1633950sVq != null) {
                interfaceC1633950sVq.remove(scheduledRunnable);
            }
            RxJavaPlugins.LIZJ(e);
            return scheduledRunnable;
        }
    }
}
