package X;

import com.bytedance.ies.popviewmanager.IExceptionHandlerKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0LWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548420LWb extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C548420LWb(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        IExceptionHandlerKt.LIZIZ("PopViewManagerDelegate Coroutine Scope error", th, false);
    }
}
