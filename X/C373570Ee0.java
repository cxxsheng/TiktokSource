package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Ee0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373570Ee0 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C373570Ee0(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        th.getMessage();
    }
}
