package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0FVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395520FVz extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C395520FVz(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C559630LqQ.LJI(th, false, false, 14);
    }
}
