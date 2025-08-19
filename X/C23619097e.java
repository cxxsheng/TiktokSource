package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.097e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23619097e extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C23619097e(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        th.getMessage();
    }
}
