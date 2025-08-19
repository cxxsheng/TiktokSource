package X;

import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0wce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791930wce extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C1791930wce(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coroutineContext: ");
        sb.append(coroutineContext);
        sb.append(", throwable: ");
        sb.append(th);
        XrRtcLogger.LIZ.LJFF("XrRingToneMediratorViewModel", StringBuilderCache.release(sb), null);
    }
}
