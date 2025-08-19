package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0LYZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LYZ extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0LYZ(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("querySplitBillInfo error: ");
        sb.append(th.getMessage());
        C0MRZ.LIZIZ("GroupSplitBillViewHolder", StringBuilderCache.release(sb));
    }
}
