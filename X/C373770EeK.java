package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0EeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373770EeK extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C373770EeK(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C558760Lp1 c558760Lp1 = C558760Lp1.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scope receive exception ");
        sb.append(th.getMessage());
        C1G59.LJIILIIL(c558760Lp1, StringBuilderCache.release(sb));
    }
}
