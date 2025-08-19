package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0EeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373690EeC extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C373690EeC(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryTabPostDataManager scope error, ");
        sb.append(th.getMessage());
        C2253271D1e.LJ("post_data", StringBuilderCache.release(sb));
    }
}
