package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0951, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0951 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public AnonymousClass0951(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C743850Szs.LIZJ.LJII(th);
    }
}
