package X;

import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.schedulers.RxThreadFactory;
import io.reactivex.internal.schedulers.ScheduledDirectPeriodicTask;
import io.reactivex.internal.schedulers.ScheduledDirectTask;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633990sVu extends Scheduler {
    public static final C1634000sVv c;
    public static final RxThreadFactory d;
    public static final int e;
    public static final C1633980sVt f;
    public final ThreadFactory a = d;
    public final AtomicReference<C1634000sVv> b = new AtomicReference<>(c);

    public C1633990sVu() {
        start();
    }

    @Override // io.reactivex.Scheduler
    public final AbstractC1633840sVf createWorker() {
        final C1633980sVt c1633980sVtLIZ = this.b.get().LIZ();
        return new AbstractC1633840sVf(c1633980sVtLIZ) { // from class: X.0sVo
            public final C1633910sVm a;
            public final CompositeDisposable b;
            public final C1633910sVm c;
            public final C1633980sVt d;
            public volatile boolean e;

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return this.e;
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() throws Throwable {
                if (!this.e) {
                    this.e = true;
                    this.c.dispose();
                }
            }

            @Override // X.AbstractC1633840sVf
            public final Disposable LIZIZ(Runnable runnable) {
                if (this.e) {
                    return EmptyDisposable.INSTANCE;
                }
                return this.d.LJ(runnable, 0L, TimeUnit.MILLISECONDS, this.a);
            }

            {
                this.d = c1633980sVtLIZ;
                C1633910sVm c1633910sVm = new C1633910sVm();
                this.a = c1633910sVm;
                CompositeDisposable compositeDisposable = new CompositeDisposable();
                this.b = compositeDisposable;
                C1633910sVm c1633910sVm2 = new C1633910sVm();
                this.c = c1633910sVm2;
                c1633910sVm2.add(c1633910sVm);
                c1633910sVm2.add(compositeDisposable);
            }

            @Override // X.AbstractC1633840sVf
            public final Disposable LIZJ(Runnable runnable, long j, TimeUnit timeUnit) {
                if (this.e) {
                    return EmptyDisposable.INSTANCE;
                }
                return this.d.LJ(runnable, j, timeUnit, this.b);
            }
        };
    }

    @Override // io.reactivex.Scheduler
    public final void shutdown() {
        while (true) {
            C1634000sVv c1634000sVv = this.b.get();
            C1634000sVv c1634000sVv2 = c;
            if (c1634000sVv == c1634000sVv2) {
                return;
            }
            AtomicReference<C1634000sVv> atomicReference = this.b;
            do {
                if (atomicReference.compareAndSet(c1634000sVv, c1634000sVv2)) {
                    for (C1633980sVt c1633980sVt : c1634000sVv.LIZIZ) {
                        c1633980sVt.dispose();
                    }
                    return;
                }
            } while (atomicReference.get() == c1634000sVv);
        }
    }

    @Override // io.reactivex.Scheduler
    public final void start() {
        int i;
        C1634000sVv c1634000sVv = new C1634000sVv(e, this.a);
        AtomicReference<C1634000sVv> atomicReference = this.b;
        C1634000sVv c1634000sVv2 = c;
        do {
            if (atomicReference.compareAndSet(c1634000sVv2, c1634000sVv)) {
                return;
            }
        } while (atomicReference.get() == c1634000sVv2);
        for (C1633980sVt c1633980sVt : c1634000sVv.LIZIZ) {
            c1633980sVt.dispose();
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        e = iAvailableProcessors;
        C1633980sVt c1633980sVt = new C1633980sVt(new RxThreadFactory("RxComputationShutdown"));
        f = c1633980sVt;
        c1633980sVt.dispose();
        d = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        C1634000sVv c1634000sVv = new C1634000sVv(0, d);
        c = c1634000sVv;
        for (C1633980sVt c1633980sVt2 : c1634000sVv.LIZIZ) {
            c1633980sVt2.dispose();
        }
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        C1633980sVt c1633980sVtLIZ = this.b.get().LIZ();
        c1633980sVtLIZ.getClass();
        ObjectHelper.requireNonNull(runnable, "run is null");
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnable);
        try {
            if (j <= 0) {
                futureSchedule = c1633980sVtLIZ.a.submit(scheduledDirectTask);
            } else {
                futureSchedule = c1633980sVtLIZ.a.schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.setFuture(futureSchedule);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e2) {
            RxJavaPlugins.LIZJ(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.Scheduler
    public final Disposable schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        C1633980sVt c1633980sVtLIZ = this.b.get().LIZ();
        c1633980sVtLIZ.getClass();
        ObjectHelper.requireNonNull(runnable, "run is null");
        if (j2 <= 0) {
            CallableC1281430jLG callableC1281430jLG = new CallableC1281430jLG(runnable, c1633980sVtLIZ.a);
            try {
                if (j <= 0) {
                    futureSchedule = c1633980sVtLIZ.a.submit(callableC1281430jLG);
                } else {
                    futureSchedule = c1633980sVtLIZ.a.schedule(callableC1281430jLG, j, timeUnit);
                }
                callableC1281430jLG.LIZ(futureSchedule);
                return callableC1281430jLG;
            } catch (RejectedExecutionException e2) {
                RxJavaPlugins.LIZJ(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnable);
        try {
            scheduledDirectPeriodicTask.setFuture(c1633980sVtLIZ.a.scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e3) {
            RxJavaPlugins.LIZJ(e3);
            return EmptyDisposable.INSTANCE;
        }
    }
}
