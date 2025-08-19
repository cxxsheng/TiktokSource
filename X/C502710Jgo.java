package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Jgo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502710Jgo extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C502710Jgo(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coroutineScope error msg = ");
        sb.append(th.getMessage());
        ALog.e("DialogMonitorSDKV2", StringBuilderCache.release(sb));
    }
}
