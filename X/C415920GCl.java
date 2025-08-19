package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415920GCl extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C415920GCl(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1G59.LJIIIIZZ(C0GHI.LIZIZ, "PublishTitleTemplateComponent CoroutineExceptionHandler", th);
    }
}
