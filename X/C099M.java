package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.099M, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C099M extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C099M(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_unify: submitAigcProcessTask exception ");
        sb.append(th.getMessage());
        C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
    }
}
