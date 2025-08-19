package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sVH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1633600sVH<T, U extends Collection<? super T>> extends AbstractC1633650sVM<T, U, U> implements Runnable, Disposable {
    public CallbackRunnable _d_p;
    public final Callable<U> g;
    public final long h;
    public final TimeUnit i;
    public final Scheduler j;
    public Disposable k;
    public U l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReference<Disposable> f3519m;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.dispose(this.f3519m);
        this.k.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.f3519m.get() == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        U u;
        synchronized (this) {
            u = this.l;
            this.l = null;
        }
        if (u != null) {
            this.c.offer(u);
            this.e = true;
            if (LIZIZ()) {
                C1633510sV8.LIZIZ(this.c, this.b, null, this);
            }
        }
        DisposableHelper.dispose(this.f3519m);
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        U u;
        try {
            U uCall = this.g.call();
            ObjectHelper.requireNonNull(uCall, "The bufferSupplier returned a null buffer");
            U u2 = uCall;
            synchronized (this) {
                u = this.l;
                if (u != null) {
                    this.l = u2;
                }
            }
            if (u == null) {
                DisposableHelper.dispose(this.f3519m);
            } else {
                LIZLLL(u, this);
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.b.onError(th);
            dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        synchronized (this) {
            U u = this.l;
            if (u == null) {
                return;
            }
            u.add(t2);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        synchronized (this) {
            this.l = null;
        }
        this.b.onError(th);
        DisposableHelper.dispose(this.f3519m);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) throws Throwable {
        if (DisposableHelper.validate(this.k, disposable)) {
            this.k = disposable;
            try {
                U uCall = this.g.call();
                ObjectHelper.requireNonNull(uCall, "The buffer supplied is null");
                this.l = uCall;
                this.b.onSubscribe(this);
                if (!this.d) {
                    Scheduler scheduler = this.j;
                    long j = this.h;
                    Disposable disposableSchedulePeriodicallyDirect = scheduler.schedulePeriodicallyDirect(this, j, j, this.i);
                    AtomicReference<Disposable> atomicReference = this.f3519m;
                    while (!atomicReference.compareAndSet(null, disposableSchedulePeriodicallyDirect)) {
                        if (atomicReference.get() != null) {
                            disposableSchedulePeriodicallyDirect.dispose();
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                dispose();
                EmptyDisposable.error(th, this.b);
            }
        }
    }

    @Override // X.AbstractC1633650sVM, X.InterfaceC1633520sV9
    public final void LIZ(Observer observer, Object obj) {
        this.b.onNext(obj);
    }

    public RunnableC1633600sVH(C1633020sUL c1633020sUL, Callable callable, long j, TimeUnit timeUnit, Scheduler scheduler) {
        super(c1633020sUL, new MpscLinkedQueue());
        this.f3519m = new AtomicReference<>();
        this.g = callable;
        this.h = j;
        this.i = timeUnit;
        this.j = scheduler;
    }
}
