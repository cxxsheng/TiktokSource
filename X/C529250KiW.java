package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0KiW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529250KiW extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C529250KiW(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1387700m6f.LJFF(th);
    }
}
