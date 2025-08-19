package X;

import io.reactivex.disposables.Disposable;

/* renamed from: X.07Hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1878407Hf implements Disposable {
    public Disposable a = null;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        Disposable disposable = this.a;
        boolean z = false;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        }
        return !z;
    }

    public final void LIZ(Disposable disposable) {
        Disposable disposable2;
        Disposable disposable3 = this.a;
        if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = this.a) != null) {
            disposable2.dispose();
        }
        this.a = disposable;
    }
}
