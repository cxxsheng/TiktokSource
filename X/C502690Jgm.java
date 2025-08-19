package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Jgm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502690Jgm extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C502690Jgm(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coroutineScope error msg = ");
        sb.append(th.getMessage());
        ALog.e("TaskPageMemoryOptComponent", StringBuilderCache.release(sb));
    }
}
