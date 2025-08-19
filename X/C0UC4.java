package X;

import io.reactivex.disposables.Disposable;

/* renamed from: X.0UC4, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UC4 {
    public Disposable LIZ;

    public final void LIZ() {
        Disposable disposable = this.LIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.LIZ = null;
    }
}
