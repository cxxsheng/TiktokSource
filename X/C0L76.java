package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0L76, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L76 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0L76(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coroutineScope exception: ");
        sb.append(th);
        C1091280eOZ.LIZIZ(StringBuilderCache.release(sb));
    }
}
