package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631240sRT implements InterfaceC1629260sOH, Disposable {
    public InterfaceC1629260sOH a;
    public Disposable b;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a = null;
        this.b.dispose();
        this.b = DisposableHelper.DISPOSED;
    }

    @Override // X.InterfaceC1629260sOH
    public final void onComplete() {
        this.b = DisposableHelper.DISPOSED;
        InterfaceC1629260sOH interfaceC1629260sOH = this.a;
        if (interfaceC1629260sOH != null) {
            this.a = null;
            interfaceC1629260sOH.onComplete();
        }
    }

    public C1631240sRT(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a = interfaceC1629260sOH;
    }

    @Override // X.InterfaceC1629260sOH
    public final void onError(Throwable th) {
        this.b = DisposableHelper.DISPOSED;
        InterfaceC1629260sOH interfaceC1629260sOH = this.a;
        if (interfaceC1629260sOH != null) {
            this.a = null;
            interfaceC1629260sOH.onError(th);
        }
    }

    @Override // X.InterfaceC1629260sOH
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }
}
