package X;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1904840zYl {
    public final CompositeDisposable LIZ = new CompositeDisposable();

    public final void LIZIZ() {
        this.LIZ.clear();
    }

    public final void LIZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.LIZ.add(disposable);
    }
}
