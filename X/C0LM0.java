package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0LM0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LM0 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0LM0(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1G59.LJIIIIZZ(C1776250wDM.LIZIZ, "extract", th);
    }
}
