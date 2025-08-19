package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.09H4, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09H4 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C09H4(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C761090Tma.LIZJ.LJI("[ILASDKModelFetcher]", th);
    }
}
