package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.depend.log.ILogDepend;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0ee4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100890ee4 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C1100700edl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1100890ee4(CoroutineExceptionHandler.Key key, C1100700edl c1100700edl) {
        super(key);
        this.a = c1100700edl;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        ILogDepend logDepend = this.a.getLogDepend();
        if (logDepend != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("context is ");
            sb.append(coroutineContext);
            logDepend.e("coroutineError", StringBuilderCache.release(sb), th);
        }
    }
}
