package X;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ow4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639570Ow4 {
    public final CompositeDisposable LIZ = new CompositeDisposable();

    public final void LIZIZ() {
        this.LIZ.clear();
    }

    public final void LIZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.LIZ.add(disposable);
    }

    public final void LIZJ(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.LIZ.remove(d);
    }
}
