package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GC2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GC2 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0GC2(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lora preload catch e=");
        sb.append(th);
        C1G59.LJII(c1339120kqJ, "ai_creation_async", StringBuilderCache.release(sb));
    }
}
