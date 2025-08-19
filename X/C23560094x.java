package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.094x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23560094x extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C23560094x(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1776240wDL.LIZJ.LJII(th);
    }
}
