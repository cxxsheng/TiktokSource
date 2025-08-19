package X;

import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0Bi9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC299700Bi9 implements InterfaceC299870BiQ {
    public final CompositeDisposable LIZ = new CompositeDisposable();

    @Override // X.InterfaceC299870BiQ
    public void LIZIZ() {
    }

    @Override // X.InterfaceC299870BiQ
    public void detach() {
        if (!this.LIZ.isDisposed()) {
            this.LIZ.dispose();
        }
    }
}
