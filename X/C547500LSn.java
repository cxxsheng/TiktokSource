package X;

import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0LSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547500LSn extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C547500LSn(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteConfigProcessor error = ");
        sb.append(th.getMessage());
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
    }
}
