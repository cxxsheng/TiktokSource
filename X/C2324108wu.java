package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.08wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2324108wu extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C2324108wu(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchList fail ");
        sb.append(th.getMessage());
        CrashlyticsWrapper.log(6, "VideoCutDataExtension", StringBuilderCache.release(sb));
    }
}
