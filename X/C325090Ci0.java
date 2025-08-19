package X;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ci0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325090Ci0 {
    public static final void LIZIZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
    }

    public static final void LIZ(Disposable disposable, InterfaceC325100Ci1 disposableScope) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        disposableScope.add(disposable);
    }
}
