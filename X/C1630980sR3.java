package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;

/* renamed from: X.0sR3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630980sR3<T, R> implements SingleObserver<T>, Disposable {
    public final InterfaceC1629370sOS<? super R> a;
    public final Function<? super T, C1631820sSP<R>> b;
    public Disposable c;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t2) throws Throwable {
        try {
            C1631820sSP<R> c1631820sSPApply = this.b.apply(t2);
            ObjectHelper.requireNonNull(c1631820sSPApply, "The selector returned a null Notification");
            C1631820sSP<R> c1631820sSP = c1631820sSPApply;
            if (c1631820sSP.LJ()) {
                this.a.onSuccess(c1631820sSP.LIZJ());
            } else if (c1631820sSP.LIZ == null) {
                this.a.onComplete();
            } else {
                this.a.onError(c1631820sSP.LIZIZ());
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.a.onError(th);
        }
    }

    public C1630980sR3(InterfaceC1629370sOS<? super R> interfaceC1629370sOS, Function<? super T, C1631820sSP<R>> function) {
        this.a = interfaceC1629370sOS;
        this.b = function;
    }
}
