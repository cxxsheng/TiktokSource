package X;

import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sW7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634120sW7 extends Scheduler {
    public static final RxThreadFactory c;
    public static final RxThreadFactory d;
    public static final C1634150sWA g;
    public static final RunnableC1634140sW9 h;
    public final ThreadFactory a = c;
    public final AtomicReference<RunnableC1634140sW9> b = new AtomicReference<>(h);
    public static final TimeUnit f = TimeUnit.SECONDS;
    public static final long e = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    @Override // io.reactivex.Scheduler
    public final AbstractC1633840sVf createWorker() {
        final RunnableC1634140sW9 runnableC1634140sW9 = this.b.get();
        return new AbstractC1633840sVf(runnableC1634140sW9) { // from class: X.0sW8
            public final RunnableC1634140sW9 b;
            public final C1634150sWA c;
            public final AtomicBoolean d = new AtomicBoolean();
            public final CompositeDisposable a = new CompositeDisposable();

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return this.d.get();
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                if (this.d.compareAndSet(false, true)) {
                    this.a.dispose();
                    RunnableC1634140sW9 runnableC1634140sW92 = this.b;
                    C1634150sWA c1634150sWA = this.c;
                    runnableC1634140sW92.getClass();
                    c1634150sWA.c = System.nanoTime() + runnableC1634140sW92.a;
                    runnableC1634140sW92.b.offer(c1634150sWA);
                }
            }

            {
                C1634150sWA c1634150sWA;
                this.b = runnableC1634140sW9;
                if (!runnableC1634140sW9.c.isDisposed()) {
                    while (true) {
                        if (!runnableC1634140sW9.b.isEmpty()) {
                            c1634150sWA = runnableC1634140sW9.b.poll();
                            if (c1634150sWA != null) {
                                break;
                            }
                        } else {
                            c1634150sWA = new C1634150sWA(runnableC1634140sW9.f);
                            runnableC1634140sW9.c.add(c1634150sWA);
                            break;
                        }
                    }
                } else {
                    c1634150sWA = C1634120sW7.g;
                }
                this.c = c1634150sWA;
            }

            @Override // X.AbstractC1633840sVf
            public final Disposable LIZJ(Runnable runnable, long j, TimeUnit timeUnit) {
                if (this.a.isDisposed()) {
                    return EmptyDisposable.INSTANCE;
                }
                return this.c.LJ(runnable, j, timeUnit, this.a);
            }
        };
    }

    public C1634120sW7() {
        start();
    }

    @Override // io.reactivex.Scheduler
    public final void shutdown() {
        while (true) {
            RunnableC1634140sW9 runnableC1634140sW9 = this.b.get();
            RunnableC1634140sW9 runnableC1634140sW92 = h;
            if (runnableC1634140sW9 == runnableC1634140sW92) {
                return;
            }
            AtomicReference<RunnableC1634140sW9> atomicReference = this.b;
            while (!atomicReference.compareAndSet(runnableC1634140sW9, runnableC1634140sW92)) {
                if (atomicReference.get() != runnableC1634140sW9) {
                    break;
                }
            }
            runnableC1634140sW9.LIZ();
            return;
        }
    }

    @Override // io.reactivex.Scheduler
    public final void start() {
        RunnableC1634140sW9 runnableC1634140sW9 = new RunnableC1634140sW9(e, this.a, f);
        AtomicReference<RunnableC1634140sW9> atomicReference = this.b;
        RunnableC1634140sW9 runnableC1634140sW92 = h;
        while (!atomicReference.compareAndSet(runnableC1634140sW92, runnableC1634140sW9)) {
            if (atomicReference.get() != runnableC1634140sW92) {
                runnableC1634140sW9.LIZ();
                return;
            }
        }
    }

    static {
        C1634150sWA c1634150sWA = new C1634150sWA(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        g = c1634150sWA;
        c1634150sWA.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        c = new RxThreadFactory("RxCachedThreadScheduler", iMax);
        d = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax);
        RunnableC1634140sW9 runnableC1634140sW9 = new RunnableC1634140sW9(0L, c, null);
        h = runnableC1634140sW9;
        runnableC1634140sW9.LIZ();
    }
}
