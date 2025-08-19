package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sS3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631600sS3<T, R> implements Observer<T>, Disposable {
    public final Observer<? super R> a;
    public final Function<? super T, ? extends C1631820sSP<R>> b;
    public boolean c;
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
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.onComplete();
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
        if (this.c) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.c = true;
            this.a.onError(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        if (this.c) {
            if (t2 instanceof C1631820sSP) {
                C1631820sSP c1631820sSP = (C1631820sSP) t2;
                if (c1631820sSP.LIZLLL()) {
                    RxJavaPlugins.LIZJ(c1631820sSP.LIZIZ());
                    return;
                }
                return;
            }
            return;
        }
        try {
            C1631820sSP<R> c1631820sSPApply = this.b.apply(t2);
            ObjectHelper.requireNonNull(c1631820sSPApply, "The selector returned a null Notification");
            C1631820sSP<R> c1631820sSP2 = c1631820sSPApply;
            if (c1631820sSP2.LIZLLL()) {
                this.d.dispose();
                onError(c1631820sSP2.LIZIZ());
            } else if (c1631820sSP2.LIZ == null) {
                this.d.dispose();
                onComplete();
            } else {
                this.a.onNext(c1631820sSP2.LIZJ());
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.d.dispose();
            onError(th);
        }
    }

    public C1631600sS3(Observer<? super R> observer, Function<? super T, ? extends C1631820sSP<R>> function) {
        this.a = observer;
        this.b = function;
    }
}
