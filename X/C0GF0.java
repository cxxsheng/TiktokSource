package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GF0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GF0 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0GF0(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scopeIo receive exception ");
        sb.append(th.getMessage());
        C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
    }
}
