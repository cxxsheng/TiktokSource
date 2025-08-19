package X;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* renamed from: X.0QZ2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QZ2 {
    public static final <T> void LIZ(CancellableContinuation<? super T> cancellableContinuation, T t2) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        if (cancellableContinuation.isActive()) {
            Result.m1866constructorimpl(t2);
            cancellableContinuation.resumeWith(t2);
        }
    }
}
