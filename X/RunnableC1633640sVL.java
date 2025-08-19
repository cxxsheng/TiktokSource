package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sVL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1633640sVL<T, U extends Collection<? super T>> extends AbstractC1633650sVM<T, U, U> implements Runnable, Disposable {
    public CallbackRunnable _d_p;
    public final Callable<U> g;
    public final long h;
    public final TimeUnit i;
    public final int j;
    public final boolean k;
    public final AbstractC1633840sVf l;

    /* renamed from: m, reason: collision with root package name */
    public U f3521m;
    public Disposable n;
    public Disposable o;
    public long p;
    public long q;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (!this.d) {
            this.d = true;
            this.o.dispose();
            this.l.dispose();
            synchronized (this) {
                this.f3521m = null;
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        U u;
        this.l.dispose();
        synchronized (this) {
            u = this.f3521m;
            this.f3521m = null;
        }
        this.c.offer(u);
        this.e = true;
        if (LIZIZ()) {
            C1633510sV8.LIZIZ(this.c, this.b, this, this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        try {
            U uCall = this.g.call();
            ObjectHelper.requireNonNull(uCall, "The bufferSupplier returned a null buffer");
            U u = uCall;
            synchronized (this) {
                U u2 = this.f3521m;
                if (u2 != null && this.p == this.q) {
                    this.f3521m = u;
                    LJ(u2, this);
                }
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            dispose();
            this.b.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        synchronized (this) {
            this.f3521m = null;
        }
        this.b.onError(th);
        this.l.dispose();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) throws Throwable {
        if (DisposableHelper.validate(this.o, disposable)) {
            this.o = disposable;
            try {
                U uCall = this.g.call();
                ObjectHelper.requireNonNull(uCall, "The buffer supplied is null");
                this.f3521m = uCall;
                this.b.onSubscribe(this);
                AbstractC1633840sVf abstractC1633840sVf = this.l;
                long j = this.h;
                this.n = abstractC1633840sVf.LIZLLL(this, j, j, this.i);
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                disposable.dispose();
                EmptyDisposable.error(th, this.b);
                this.l.dispose();
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        synchronized (this) {
            U u = this.f3521m;
            if (u == null) {
                return;
            }
            u.add(t2);
            if (u.size() < this.j) {
                return;
            }
            this.f3521m = null;
            this.p++;
            if (this.k) {
                this.n.dispose();
            }
            LJ(u, this);
            try {
                U uCall = this.g.call();
                ObjectHelper.requireNonNull(uCall, "The buffer supplied is null");
                U u2 = uCall;
                synchronized (this) {
                    this.f3521m = u2;
                    this.q++;
                }
                if (this.k) {
                    AbstractC1633840sVf abstractC1633840sVf = this.l;
                    long j = this.h;
                    this.n = abstractC1633840sVf.LIZLLL(this, j, j, this.i);
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.b.onError(th);
                dispose();
            }
        }
    }

    @Override // X.AbstractC1633650sVM, X.InterfaceC1633520sV9
    public final void LIZ(Observer observer, Object obj) {
        observer.onNext(obj);
    }

    public RunnableC1633640sVL(C1633020sUL c1633020sUL, Callable callable, long j, TimeUnit timeUnit, int i, boolean z, AbstractC1633840sVf abstractC1633840sVf) {
        super(c1633020sUL, new MpscLinkedQueue());
        this.g = callable;
        this.h = j;
        this.i = timeUnit;
        this.j = i;
        this.k = z;
        this.l = abstractC1633840sVf;
    }
}
