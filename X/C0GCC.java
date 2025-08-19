package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GCC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GCC extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0GCC(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("got an ");
        sb.append(th);
        sb.append('.');
        CrashlyticsWrapper.log(6, "TeenNetworkVideoDownloader", StringBuilderCache.release(sb));
    }
}
