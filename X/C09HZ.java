package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.09HZ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09HZ extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C09HZ(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(th);
        CrashlyticsWrapper.log("BaseTheaterDataVM", StringBuilderCache.release(sb));
    }
}
