package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0f8U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119750f8U extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C1119750f8U(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1119880f8h.LIZ("CloseFriendsWidgetManager", " widgetCoroutineScope error ", th);
    }
}
