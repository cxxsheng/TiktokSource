package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.08y9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2331808y9 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C2331808y9(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1BUJ c1buj = C1BUJ.LIZIZ;
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        c1buj.LIZIZ("BottomTabBadgeAntiBurnCheck", message, th);
    }
}
