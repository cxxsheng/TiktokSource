package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Kwf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538020Kwf extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C538020Kwf(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkEntranceMarqueeOnLoad useLocalShowMarquee error:");
        sb.append(th.getMessage());
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.d("LiveDrawerLog", msg);
    }
}
