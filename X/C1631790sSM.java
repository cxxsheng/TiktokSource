package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sSM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631790sSM<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public final BiFunction<T, T, T> b;
    public Disposable c;
    public T d;
    public boolean e;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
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
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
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

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object] */
    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        if (this.e) {
            return;
        }
        Observer<? super T> observer = this.a;
        T t3 = this.d;
        if (t3 == null) {
            this.d = t2;
            observer.onNext(t2);
            return;
        }
        try {
            T tApply = this.b.apply(t3, t2);
            ObjectHelper.requireNonNull(tApply, "The value returned by the accumulator is null");
            this.d = tApply;
            observer.onNext(tApply);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.c.dispose();
            onError(th);
        }
    }

    public C1631790sSM(Observer<? super T> observer, BiFunction<T, T, T> biFunction) {
        this.a = observer;
        this.b = biFunction;
    }
}
