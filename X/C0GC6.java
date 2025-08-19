package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GC6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GC6 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0GC6(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C970540bFp c970540bFp = C970540bFp.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coroutineScope receive exception ");
        sb.append(th.getMessage());
        C1G59.LJI(c970540bFp, StringBuilderCache.release(sb));
    }
}
