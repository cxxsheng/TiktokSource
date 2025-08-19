package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.08wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2324208wv extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C2324208wv(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coroutine err: ");
        sb.append(th.getMessage());
        ALog.e("LongPressPanelContext", StringBuilderCache.release(sb));
    }
}
