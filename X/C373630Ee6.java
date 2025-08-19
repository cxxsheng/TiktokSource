package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Ee6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373630Ee6 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C373630Ee6(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        th.getMessage();
    }
}
