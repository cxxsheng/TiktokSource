package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629090sO0<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public Disposable b;
    public boolean c;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() throws Throwable {
        if (this.c) {
            return;
        }
        this.c = true;
        if (this.b == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.a.onSubscribe(EmptyDisposable.INSTANCE);
                try {
                    this.a.onError(nullPointerException);
                    return;
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    RxJavaPlugins.LIZJ(new CompositeException(nullPointerException, th));
                    return;
                }
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                RxJavaPlugins.LIZJ(new CompositeException(nullPointerException, th2));
                return;
            }
        }
        try {
            this.a.onComplete();
        } catch (Throwable th3) {
            C19882812k3.LIZ(th3);
            RxJavaPlugins.LIZJ(th3);
        }
    }

    public C1629090sO0(Observer<? super T> observer) {
        this.a = observer;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) throws Throwable {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            try {
                this.a.onSubscribe(this);
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.c = true;
                try {
                    disposable.dispose();
                    RxJavaPlugins.LIZJ(th);
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    RxJavaPlugins.LIZJ(new CompositeException(th, th2));
                }
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) throws Throwable {
        if (this.c) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.c = true;
        if (this.b == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.a.onSubscribe(EmptyDisposable.INSTANCE);
                try {
                    this.a.onError(new CompositeException(th, nullPointerException));
                    return;
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    RxJavaPlugins.LIZJ(new CompositeException(th, nullPointerException, th2));
                    return;
                }
            } catch (Throwable th3) {
                C19882812k3.LIZ(th3);
                RxJavaPlugins.LIZJ(new CompositeException(th, nullPointerException, th3));
                return;
            }
        }
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        try {
            this.a.onError(th);
        } catch (Throwable th4) {
            C19882812k3.LIZ(th4);
            RxJavaPlugins.LIZJ(new CompositeException(th, th4));
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        if (this.c) {
            return;
        }
        if (this.b == null) {
            this.c = true;
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.a.onSubscribe(EmptyDisposable.INSTANCE);
                try {
                    this.a.onError(nullPointerException);
                    return;
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    RxJavaPlugins.LIZJ(new CompositeException(nullPointerException, th));
                    return;
                }
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                RxJavaPlugins.LIZJ(new CompositeException(nullPointerException, th2));
                return;
            }
        }
        if (t2 == null) {
            NullPointerException nullPointerException2 = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.b.dispose();
                onError(nullPointerException2);
                return;
            } catch (Throwable th3) {
                C19882812k3.LIZ(th3);
                onError(new CompositeException(nullPointerException2, th3));
                return;
            }
        }
        try {
            this.a.onNext(t2);
        } catch (Throwable th4) {
            C19882812k3.LIZ(th4);
            try {
                this.b.dispose();
                onError(th4);
            } catch (Throwable th5) {
                C19882812k3.LIZ(th5);
                onError(new CompositeException(th4, th5));
            }
        }
    }
}
