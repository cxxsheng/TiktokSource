package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.095g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23569095g extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C23569095g(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(th.getMessage());
        sb.append("");
        RelationLog.i("relation_coroutine", StringBuilderCache.release(sb));
    }
}
