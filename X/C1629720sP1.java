package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sP1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629720sP1 extends AbstractC1629680sOx<Void> implements InterfaceC1629260sOH {
    public final Observer<?> a;
    public Disposable b;

    @Override // X.InterfaceC1630070sPa
    public final void clear() {
    }

    @Override // X.InterfaceC1630070sPa
    public final boolean isEmpty() {
        return true;
    }

    @Override // X.InterfaceC1630070sPa
    public final /* bridge */ /* synthetic */ Object poll() {
        return null;
    }

    @Override // X.InterfaceC1632100sSr
    public final int requestFusion(int i) {
        return i & 2;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // X.InterfaceC1629260sOH
    public final void onComplete() {
        this.a.onComplete();
    }

    public C1629720sP1(Observer<?> observer) {
        this.a = observer;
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
