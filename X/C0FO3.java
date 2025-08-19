package X;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FO3, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FO3 {
    public static final Object LIZ(Continuation continuation, Function1 function1) {
        C0FO6 c0fo6 = (C0FO6) continuation.getContext().get(C0FO6.LIZLLL);
        if (c0fo6 != null) {
            return c0fo6.LIZ(continuation, function1);
        }
        "A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString();
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }
}
