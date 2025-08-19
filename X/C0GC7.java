package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GC7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GC7 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0GC7(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C970550bFq c970550bFq = C970550bFq.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coroutineScope receive exception ");
        sb.append(th.getMessage());
        C1G59.LJI(c970550bFq, StringBuilderCache.release(sb));
    }
}
