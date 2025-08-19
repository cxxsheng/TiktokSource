package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sS8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631650sS8<T, R> implements Observer<T>, Disposable {
    public final Observer<? super R> a;
    public final BiFunction<R, ? super T, R> b;
    public R c;
    public Disposable d;
    public boolean e;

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
        if (this.e) {
            return;
        }
        this.e = true;
        this.a.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.e) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.e = true;
            this.a.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.d, disposable)) {
            this.d = disposable;
            this.a.onSubscribe(this);
            this.a.onNext(this.c);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        if (this.e) {
            return;
        }
        try {
            R rApply = this.b.apply(this.c, t2);
            ObjectHelper.requireNonNull(rApply, "The accumulator returned a null value");
            this.c = rApply;
            this.a.onNext(rApply);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.d.dispose();
            onError(th);
        }
    }

    public C1631650sS8(Observer<? super R> observer, BiFunction<R, ? super T, R> biFunction, R r) {
        this.a = observer;
        this.b = biFunction;
        this.c = r;
    }
}
