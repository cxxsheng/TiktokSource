package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sRV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631260sRV implements InterfaceC1629260sOH, Disposable {
    public final InterfaceC1629260sOH a;
    public Disposable b;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // X.InterfaceC1629260sOH
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
        this.b = DisposableHelper.DISPOSED;
    }

    public C1631260sRV(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a = interfaceC1629260sOH;
    }

    @Override // X.InterfaceC1629260sOH
    public final void onError(Throwable th) {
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
