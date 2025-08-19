package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sR4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630990sR4<T> implements Observer<T>, Disposable {
    public final InterfaceC1629370sOS<? super T> a;
    public final BiFunction<T, T, T> b;
    public boolean c;
    public T d;
    public Disposable e;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.e.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        T t2 = this.d;
        this.d = null;
        if (t2 != null) {
            this.a.onSuccess(t2);
        } else {
            this.a.onComplete();
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.e, disposable)) {
            this.e = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.c) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.c = true;
        this.d = null;
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        if (!this.c) {
            T t3 = this.d;
            if (t3 == null) {
                this.d = t2;
                return;
            }
            try {
                T tApply = this.b.apply(t3, t2);
                ObjectHelper.requireNonNull(tApply, "The reducer returned a null value");
                this.d = tApply;
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.e.dispose();
                onError(th);
            }
        }
    }

    public C1630990sR4(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, BiFunction<T, T, T> biFunction) {
        this.a = interfaceC1629370sOS;
        this.b = biFunction;
    }
}
