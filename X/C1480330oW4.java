package X;

import io.reactivex.disposables.Disposable;

/* renamed from: X.0oW4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480330oW4 implements C07VH, InterfaceC1610706Cg {
    public long a;
    public Disposable b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
    }
}
