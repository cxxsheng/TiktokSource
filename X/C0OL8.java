package X;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OL8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OL8 implements Disposable {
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
        if (disposable != null) {
            return disposable.isDisposed();
        }
        return true;
    }

    public final void LIZ(Disposable inner) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        if (Intrinsics.areEqual(inner, this)) {
            return;
        }
        this.a = inner;
    }
}
