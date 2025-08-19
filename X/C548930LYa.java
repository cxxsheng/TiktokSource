package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0LYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548930LYa extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C548930LYa(CoroutineExceptionHandler.Key key) {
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
