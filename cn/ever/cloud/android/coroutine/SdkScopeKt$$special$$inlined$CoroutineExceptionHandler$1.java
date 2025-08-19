package cn.ever.cloud.android.coroutine;

import cn.ever.cloud.utils.LogHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes6.dex */
public final class SdkScopeKt$$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public SdkScopeKt$$special$$inlined$CoroutineExceptionHandler$1(CoroutineContext.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext coroutineContext, Throwable th) {
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Global handler catch error: ");
        sb.append(th);
        logHelper.e("SdkScope", StringBuilderCache.release(sb));
    }
}
