package X;

import com.bytedance.crash.Ensure;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0wa9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790380wa9 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C1790380wa9(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        Ensure.ensureNotReachHereWithLogType("PizzaException", th, "PzConfigDataManager");
    }
}
