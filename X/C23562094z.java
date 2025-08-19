package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.094z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23562094z extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C23562094z(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C743850Szs.LIZJ.LJII(th);
    }
}
