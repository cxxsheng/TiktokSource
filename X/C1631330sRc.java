package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;

/* renamed from: X.0sRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631330sRc<T> implements SingleObserver<T>, InterfaceC1629370sOS<T>, InterfaceC1629260sOH, Disposable {
    public final SingleObserver<? super C1631820sSP<T>> a;
    public Disposable b;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // X.InterfaceC1629370sOS
    public final void onComplete() {
        this.a.onSuccess(C1631820sSP.LIZIZ);
    }

    public C1631330sRc(SingleObserver<? super C1631820sSP<T>> singleObserver) {
        this.a = singleObserver;
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        this.a.onSuccess(C1631820sSP.LIZ(th));
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t2) {
        SingleObserver<? super C1631820sSP<T>> singleObserver = this.a;
        ObjectHelper.requireNonNull(t2, "value is null");
        singleObserver.onSuccess(new C1631820sSP(t2));
    }
}
