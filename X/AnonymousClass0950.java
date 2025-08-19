package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0950, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0950 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public AnonymousClass0950(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1776240wDL.LIZJ.LJII(th);
    }
}
