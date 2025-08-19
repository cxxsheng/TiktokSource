package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.monitor.AdComponentMonitor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.194Q, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C194Q {
    public final /* synthetic */ AdComponentMonitor LIZ;

    public static void LIZIZ() {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        StringBuilder sb = new StringBuilder();
        if (stackTrace.length > 4) {
            int length = stackTrace.length;
            for (int i = 4; i < length; i++) {
                sb.append(stackTrace[i].toString());
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AdALogHelper.LJIIIIZZ("AdCM:S", string);
    }

    public C194Q(AdComponentMonitor adComponentMonitor) {
        this.LIZ = adComponentMonitor;
    }

    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ(msg);
        if (this.LIZ.LIZIZ) {
            LIZIZ();
        }
    }

    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(']');
        sb.append(str);
        AdALogHelper.LJIIIIZZ("AdCM:L", StringBuilderCache.release(sb));
    }
}
