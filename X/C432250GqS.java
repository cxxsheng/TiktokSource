package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432250GqS extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C432250GqS(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadResources failed, error=");
        sb.append(th.getMessage());
        C0LCI.LIZ(StringBuilderCache.release(sb));
    }
}
