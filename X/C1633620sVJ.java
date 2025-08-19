package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sVJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633620sVJ<T, U extends Collection<? super T>, B> extends AbstractC1633650sVM<T, U, U> implements Disposable {
    public final Callable<U> g;
    public final Callable<? extends ObservableSource<B>> h;
    public Disposable i;
    public final AtomicReference<Disposable> j;
    public U k;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (!this.d) {
            this.d = true;
            this.i.dispose();
            DisposableHelper.dispose(this.j);
            if (LIZIZ()) {
                this.c.clear();
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        synchronized (this) {
            U u = this.k;
            if (u == null) {
                return;
            }
            this.k = null;
            this.c.offer(u);
            this.e = true;
            if (LIZIZ()) {
                C1633510sV8.LIZIZ(this.c, this.b, this, this);
            }
        }
    }

    public final void LJI() {
        try {
            U uCall = this.g.call();
            ObjectHelper.requireNonNull(uCall, "The buffer supplied is null");
            U u = uCall;
            try {
                ObservableSource<B> observableSourceCall = this.h.call();
                ObjectHelper.requireNonNull(observableSourceCall, "The boundary ObservableSource supplied is null");
                ObservableSource<B> observableSource = observableSourceCall;
                C1633690sVQ c1633690sVQ = new C1633690sVQ(this);
                if (DisposableHelper.replace(this.j, c1633690sVQ)) {
                    synchronized (this) {
                        U u2 = this.k;
                        if (u2 == null) {
                            return;
                        }
                        this.k = u;
                        observableSource.subscribe(c1633690sVQ);
                        LIZLLL(u2, this);
                    }
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.d = true;
                this.i.dispose();
                this.b.onError(th);
            }
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            dispose();
            this.b.onError(th2);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        dispose();
        this.b.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        synchronized (this) {
            U u = this.k;
            if (u == null) {
                return;
            }
            u.add(t2);
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) throws Throwable {
        if (DisposableHelper.validate(this.i, disposable)) {
            this.i = disposable;
            Observer<? super V> observer = this.b;
            try {
                U uCall = this.g.call();
                ObjectHelper.requireNonNull(uCall, "The buffer supplied is null");
                this.k = uCall;
                try {
                    ObservableSource<B> observableSourceCall = this.h.call();
                    ObjectHelper.requireNonNull(observableSourceCall, "The boundary ObservableSource supplied is null");
                    ObservableSource<B> observableSource = observableSourceCall;
                    C1633690sVQ c1633690sVQ = new C1633690sVQ(this);
                    this.j.set(c1633690sVQ);
                    observer.onSubscribe(this);
                    if (!this.d) {
                        observableSource.subscribe(c1633690sVQ);
                    }
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    this.d = true;
                    disposable.dispose();
                    EmptyDisposable.error(th, observer);
                }
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                this.d = true;
                disposable.dispose();
                EmptyDisposable.error(th2, observer);
            }
        }
    }

    @Override // X.AbstractC1633650sVM, X.InterfaceC1633520sV9
    public final void LIZ(Observer observer, Object obj) {
        this.b.onNext(obj);
    }

    public C1633620sVJ(C1633020sUL c1633020sUL, Callable callable, Callable callable2) {
        super(c1633020sUL, new MpscLinkedQueue());
        this.j = new AtomicReference<>();
        this.g = callable;
        this.h = callable2;
    }
}
