package X;

import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sS6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631630sS6<T, R> implements Observer<T>, Disposable {
    public final SingleObserver<? super R> a;
    public final BiFunction<R, ? super T, R> b;
    public R c;
    public Disposable d;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        R r = this.c;
        if (r != null) {
            this.c = null;
            this.a.onSuccess(r);
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.d, disposable)) {
            this.d = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.c != null) {
            this.c = null;
            this.a.onError(th);
        } else {
            RxJavaPlugins.LIZJ(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        R r = this.c;
        if (r != null) {
            try {
                R rApply = this.b.apply(r, t2);
                ObjectHelper.requireNonNull(rApply, "The reducer returned a null value");
                this.c = rApply;
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.d.dispose();
                onError(th);
            }
        }
    }

    public C1631630sS6(SingleObserver<? super R> singleObserver, BiFunction<R, ? super T, R> biFunction, R r) {
        this.a = singleObserver;
        this.c = r;
        this.b = biFunction;
    }
}
