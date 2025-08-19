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

/* renamed from: X.0sVK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633630sVK<T, U extends Collection<? super T>, B> extends AbstractC1633650sVM<T, U, U> implements Disposable {
    public final Callable<U> g;
    public final ObservableSource<B> h;
    public Disposable i;
    public C1633670sVO j;
    public U k;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (!this.d) {
            this.d = true;
            dispose();
            this.i.dispose();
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
            try {
                U uCall = this.g.call();
                ObjectHelper.requireNonNull(uCall, "The buffer supplied is null");
                this.k = uCall;
                AbstractC1630430sQA<B> abstractC1630430sQA = new AbstractC1630430sQA<B>(this) { // from class: X.0sVO
                    public final C1633630sVK<T, U, B> b;

                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                        this.b.onComplete();
                    }

                    {
                        this.b = this;
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable th) {
                        this.b.onError(th);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(B b) throws Throwable {
                        C1633630sVK<T, U, B> c1633630sVK = this.b;
                        c1633630sVK.getClass();
                        try {
                            U uCall2 = c1633630sVK.g.call();
                            ObjectHelper.requireNonNull(uCall2, "The buffer supplied is null");
                            U u = uCall2;
                            synchronized (c1633630sVK) {
                                U u2 = c1633630sVK.k;
                                if (u2 == null) {
                                    return;
                                }
                                c1633630sVK.k = u;
                                c1633630sVK.LIZLLL(u2, c1633630sVK);
                            }
                        } catch (Throwable th) {
                            C19882812k3.LIZ(th);
                            c1633630sVK.dispose();
                            c1633630sVK.b.onError(th);
                        }
                    }
                };
                this.j = abstractC1630430sQA;
                this.b.onSubscribe(this);
                if (!this.d) {
                    this.h.subscribe(abstractC1630430sQA);
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.d = true;
                disposable.dispose();
                EmptyDisposable.error(th, this.b);
            }
        }
    }

    @Override // X.AbstractC1633650sVM, X.InterfaceC1633520sV9
    public final void LIZ(Observer observer, Object obj) {
        this.b.onNext(obj);
    }

    public C1633630sVK(C1633020sUL c1633020sUL, Callable callable, ObservableSource observableSource) {
        super(c1633020sUL, new MpscLinkedQueue());
        this.g = callable;
        this.h = observableSource;
    }
}
