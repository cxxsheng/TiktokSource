package X;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nAG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428370nAG {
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
