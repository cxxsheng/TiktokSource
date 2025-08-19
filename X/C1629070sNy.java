package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sNy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629070sNy<T, R> implements Observer<T>, Disposable {
    public final Observer<? super R> a;
    public final Function<? super T, ? extends Iterable<? extends R>> b;
    public Disposable c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
        this.c = DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        Disposable disposable = this.c;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable == disposableHelper) {
            return;
        }
        this.c = disposableHelper;
        this.a.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        Disposable disposable = this.c;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable == disposableHelper) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.c = disposableHelper;
            this.a.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        if (this.c == DisposableHelper.DISPOSED) {
            return;
        }
        try {
            Observer<? super R> observer = this.a;
            for (R r : this.b.apply(t2)) {
                try {
                    try {
                        ObjectHelper.requireNonNull(r, "The iterator returned a null value");
                        observer.onNext(r);
                    } catch (Throwable th) {
                        C19882812k3.LIZ(th);
                        this.c.dispose();
                        onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    this.c.dispose();
                    onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            C19882812k3.LIZ(th3);
            this.c.dispose();
            onError(th3);
        }
    }

    public C1629070sNy(Observer<? super R> observer, Function<? super T, ? extends Iterable<? extends R>> function) {
        this.a = observer;
        this.b = function;
    }
}
