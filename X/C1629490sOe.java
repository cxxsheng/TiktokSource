package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629490sOe<T> implements InterfaceC1629260sOH, Disposable {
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

    @Override // X.InterfaceC1629260sOH
    public final void onComplete() {
        this.b = DisposableHelper.DISPOSED;
        this.a.onComplete();
    }

    public C1629490sOe(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a = interfaceC1629370sOS;
    }

    @Override // X.InterfaceC1629260sOH
    public final void onError(Throwable th) {
        this.b = DisposableHelper.DISPOSED;
        this.a.onError(th);
    }

    @Override // X.InterfaceC1629260sOH
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }
}
