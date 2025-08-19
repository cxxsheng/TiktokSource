package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.08wZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2322008wZ extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C2322008wZ(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        CrashlyticsWrapper.logException(th);
    }
}
