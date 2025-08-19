package X;

import com.bytedance.ies.popviewmanager.IExceptionHandlerKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0LWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548430LWc extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C548430LWc(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        IExceptionHandlerKt.LIZIZ("CForcePopViewManagerTask Coroutine Scope error", th, false);
    }
}
