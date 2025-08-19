package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.08yB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2332008yB extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C2332008yB(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1BNP c1bnp = C1BNP.LIZIZ;
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        c1bnp.LIZIZ("TopTabAntiBurnManager", message, th);
    }
}
