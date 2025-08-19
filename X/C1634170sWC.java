package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0sWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634170sWC extends AbstractC1633840sVf {
    public final PriorityBlockingQueue<C1634180sWD> a = new PriorityBlockingQueue<>();
    public final AtomicInteger b = new AtomicInteger();
    public final AtomicInteger c = new AtomicInteger();
    public volatile boolean d;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d = true;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // X.AbstractC1633840sVf
    public final Disposable LIZIZ(Runnable runnable) {
        return LJ(LIZ(TimeUnit.MILLISECONDS), runnable);
    }

    public final Disposable LJ(long j, Runnable runnable) {
        if (this.d) {
            return EmptyDisposable.INSTANCE;
        }
        final C1634180sWD c1634180sWD = new C1634180sWD(runnable, Long.valueOf(j), this.c.incrementAndGet());
        this.a.add(c1634180sWD);
        if (this.b.getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.d) {
                C1634180sWD c1634180sWDPoll = this.a.poll();
                if (c1634180sWDPoll == null) {
                    iAddAndGet = this.b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!c1634180sWDPoll.d) {
                    c1634180sWDPoll.a.run();
                }
            }
            this.a.clear();
            return EmptyDisposable.INSTANCE;
        }
        return Disposables.LIZIZ(new Runnable(c1634180sWD) { // from class: X.0sWE
            public CallbackRunnable _d_p;
            public final C1634180sWD a;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d = true;
                this.b.a.remove(this.a);
            }

            {
                this.a = c1634180sWD;
            }
        });
    }

    @Override // X.AbstractC1633840sVf
    public final Disposable LIZJ(final Runnable runnable, long j, TimeUnit timeUnit) {
        final long jLIZ = LIZ(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
        return LJ(jLIZ, new Runnable(runnable, this, jLIZ) { // from class: X.0sWB
            public CallbackRunnable _d_p;
            public final Runnable a;
            public final C1634170sWC b;
            public final long c;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                if (!this.b.d) {
                    long jLIZ2 = this.b.LIZ(TimeUnit.MILLISECONDS);
                    long j2 = this.c;
                    if (j2 > jLIZ2) {
                        try {
                            Thread.sleep(j2 - jLIZ2);
                        } catch (InterruptedException e) {
                            ThreadMethodProxy.currentThread().interrupt();
                            RxJavaPlugins.LIZJ(e);
                            return;
                        }
                    }
                    if (!this.b.d) {
                        this.a.run();
                    }
                }
            }

            {
                this.a = runnable;
                this.b = this;
                this.c = jLIZ;
            }
        });
    }
}
