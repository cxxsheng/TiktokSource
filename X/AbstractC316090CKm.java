package X;

import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0CKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC316090CKm implements InterfaceC316480CLz {
    public final CompositeDisposable LIZ = new CompositeDisposable();

    @Override // X.InterfaceC316480CLz
    public void LIZIZ() {
    }

    @Override // X.InterfaceC316480CLz
    public void LJ(C0CLC c0clc) {
        if (!this.LIZ.isDisposed()) {
            this.LIZ.dispose();
        }
    }
}
