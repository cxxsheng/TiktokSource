package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0T1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744240T1f extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C744240T1f(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C0T1D c0t1dLIZIZ = C728670SbO.LIZIZ();
        if (c0t1dLIZIZ != null) {
            c0t1dLIZIZ.LIZ(th);
        }
    }
}
