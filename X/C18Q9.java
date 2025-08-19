package X;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Q9, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18Q9 {
    public static final void LIZ(Object obj, Continuation continuation) {
        Intrinsics.checkNotNullParameter(continuation, "<this>");
        Result.m1866constructorimpl(obj);
        continuation.resumeWith(obj);
    }
}
