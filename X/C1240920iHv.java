package X;

import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240920iHv {
    public static final /* synthetic */ int LIZ = 0;

    @Deprecated(message = "use i() instead")
    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJ(msg);
    }

    public static void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJFF("I", msg);
    }

    public static void LIZLLL(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        LJFF("E", e.toString());
        MonitorManager.getAppEnsureManager().LIZLLL(e, e.toString(), null, ThreadMethodProxy.currentThread().getName(), "EnsureNotReachHere", "FluxException");
    }

    public static void LIZIZ(String subtag, String msg) {
        Intrinsics.checkNotNullParameter(subtag, "subtag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(subtag);
        sb.append('|');
        sb.append(msg);
        LIZJ(StringBuilderCache.release(sb), null);
    }

    public static void LIZJ(String msg, Map map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extra = ");
        sb.append(map);
        sb.append(", ");
        sb.append(msg);
        LJFF("E", StringBuilderCache.release(sb));
        MonitorManager.getAppEnsureManager().LIZLLL(new RuntimeException(msg), msg, map, ThreadMethodProxy.currentThread().getName(), "EnsureNotReachHere", "FluxException");
    }

    public static void LJFF(String str, String str2) {
        int iHashCode = str.hashCode();
        if (iHashCode != 68) {
            if (iHashCode != 69) {
                if (iHashCode != 73) {
                    if (iHashCode == 87 && str.equals("W")) {
                        FeedCommonLogger.LIZ.w("FluxLog", str2);
                        return;
                    }
                    return;
                }
                if (!str.equals("I")) {
                    return;
                }
                FeedCommonLogger.LIZ.i("FluxLog", str2);
                return;
            }
            if (!str.equals("E")) {
                return;
            }
            FeedCommonLogger.LIZ.e("FluxLog", str2, null);
            return;
        }
        if (!str.equals("D")) {
            return;
        }
        FeedCommonLogger.LIZ.d("FluxLog", str2);
    }
}
