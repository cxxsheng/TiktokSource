package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0wbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791100wbJ extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C1791100wbJ(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exception occur in coroutineScopeIO ");
        sb.append(th.getMessage());
        c1as2.LIZ("FeedTabGuideDataManager", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
    }
}
