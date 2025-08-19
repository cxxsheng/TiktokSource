package X;

import com.bytedance.services.apm.api.EnsureManager;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Ecl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372800Ecl extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C372800Ecl(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        EnsureManager.ensureNotReachHere(th);
    }
}
