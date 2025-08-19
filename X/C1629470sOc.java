package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629470sOc<T> implements SingleObserver<T>, Disposable {
    public final InterfaceC1629370sOS<? super T> a;
    public Disposable b;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
        this.b = DisposableHelper.DISPOSED;
    }

    public C1629470sOc(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a = interfaceC1629370sOS;
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        this.b = DisposableHelper.DISPOSED;
        this.a.onError(th);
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
        this.b = DisposableHelper.DISPOSED;
        this.a.onSuccess(t2);
    }
}
