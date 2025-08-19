package X;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sYT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635580sYT {
    public static final void LIZ(Object obj, Continuation continuation) {
        Intrinsics.checkNotNullParameter(continuation, "<this>");
        CoroutineContext context = continuation.getContext();
        Intrinsics.checkNotNullParameter(context, "<this>");
        C1635590sYU c1635590sYU = (C1635590sYU) context.get(C1635590sYU.b);
        if (c1635590sYU != null && c1635590sYU.a) {
            Object objCreateFailure = ResultKt.createFailure(new CancellationException("Continuation is cancelled"));
            Result.m1866constructorimpl(objCreateFailure);
            continuation.resumeWith(objCreateFailure);
        } else {
            Result.m1866constructorimpl(obj);
            continuation.resumeWith(obj);
        }
    }
}
