package X;

import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0bLK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973950bLK extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C973950bLK(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        PandaLog.LIZJ("PandaPerformanceMonitor", "report error", th);
    }
}
