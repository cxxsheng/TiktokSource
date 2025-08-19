package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.09H1, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09H1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C09H1(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1387700m6f.LJFF(th);
    }
}
