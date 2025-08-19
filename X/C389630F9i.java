package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0F9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389630F9i extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C389630F9i(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        CoroutineScope coroutineScope = C0F81.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentCoroutineScope exception ");
        sb.append(th.getMessage());
        C0F81.LIZIZ(StringBuilderCache.release(sb), true);
    }
}
