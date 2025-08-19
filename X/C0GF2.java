package X;

import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GF2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GF2 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0GF2(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendRequest exception ");
        sb.append(th.getMessage());
        log.d("aigc_sync", StringBuilderCache.release(sb));
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scopeIo receive exception ");
        sb2.append(th.getMessage());
        C1G59.LJIILJJIL(aIGCSyncEffect, "aigc_sync", StringBuilderCache.release(sb2));
    }
}
