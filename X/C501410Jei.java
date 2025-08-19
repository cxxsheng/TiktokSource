package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Jei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501410Jei extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C501410Jei(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scope error: ");
        sb.append(th.getMessage());
        RelationLog.i("recommend_post", StringBuilderCache.release(sb));
    }
}
