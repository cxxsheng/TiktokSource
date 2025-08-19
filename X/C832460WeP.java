package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0WeP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832460WeP extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C832460WeP(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) throws Throwable {
        Exception exc;
        new C832390WeI("err");
        if ((th instanceof Exception) && (exc = (Exception) th) != null) {
            CrashlyticsWrapper.catchException(exc);
            return;
        }
        throw th;
    }
}
