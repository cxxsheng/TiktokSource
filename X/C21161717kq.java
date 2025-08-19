package X;

import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.17kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21161717kq implements InterfaceC21163717lA, C07VH {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.a.clear();
    }
}
