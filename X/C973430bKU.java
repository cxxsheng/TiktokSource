package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0bKU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973430bKU extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C973430bKU(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        new ALambdaS854S0100000_23(th, 126);
    }
}
