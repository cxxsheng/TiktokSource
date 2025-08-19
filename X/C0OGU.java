package X;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OGU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OGU {
    public static final void LIZIZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
    }

    public static final void LIZ(Disposable disposable, C0OGQ disposableScope) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        disposableScope.add(disposable);
    }
}
