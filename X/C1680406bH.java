package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.06bH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1680406bH extends AbstractC1711206gF {
    public static boolean LJIILL() {
        boolean z = !C1680506bI.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click interceptor: ");
        sb.append(z);
        ALogger.i("ReplayDoubleDialogInterceptorUIState", StringBuilderCache.release(sb));
        return z;
    }
}
