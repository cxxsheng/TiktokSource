package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.097I, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C097I extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C097I(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1240920iHv.LIZLLL(th);
    }
}
