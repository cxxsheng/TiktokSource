package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.article.common.monitor.stack.Stack;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352810Dlc {
    public static void LIZ(C353740Dn7 c353740Dn7, String errorType, String str) {
        Map params = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(params, "params");
        C351190Dj0.LIZ(c353740Dn7, errorType, str, params);
    }

    public static final void LIZJ(C353740Dn7 c353740Dn7, String str, Throwable th) {
        String message;
        Throwable cause;
        Pair[] pairArr = new Pair[3];
        String string = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        pairArr[0] = TuplesKt.to("msg", message);
        if (th != null && (cause = th.getCause()) != null) {
            string = cause.toString();
        }
        pairArr[1] = TuplesKt.to("name", string);
        if (th == null) {
            th = new Throwable();
        }
        pairArr[2] = TuplesKt.to("stack", Stack.getExceptionStack(th));
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        if (c353740Dn7 != null) {
            c353740Dn7.LIZ("buynow_error_monitor", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "runtime_error"), TuplesKt.to("desc", C337620D5h.LJIIIZ(str)), TuplesKt.to("detail", mapMapOf.toString())));
        }
    }

    public static final void LIZLLL(C353740Dn7 c353740Dn7, String desc, String msg, C0E62 c0e62) {
        Map<String, Object> mapLJJII;
        C0E6Y c0e6yLJIJI;
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("msg", msg);
        String strLJIJJ = null;
        if (c0e62 != null) {
            mapLJJII = c0e62.LJJII();
        } else {
            mapLJJII = null;
        }
        pairArr[1] = TuplesKt.to("fields", mapLJJII);
        if (c0e62 != null && (c0e6yLJIJI = c0e62.LJIJI()) != null) {
            strLJIJJ = c0e6yLJIJI.LJIJJ();
        }
        pairArr[2] = TuplesKt.to("node_id", strLJIJJ);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        if (c353740Dn7 != null) {
            c353740Dn7.LIZ("buynow_error_monitor", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "self_event_error"), TuplesKt.to("desc", desc), TuplesKt.to("detail", mapMapOf.toString())));
        }
    }

    public static final void LJ(C353740Dn7 c353740Dn7, String errorType, String str, Function0 task) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(task, "task");
        AFLambdaS303S0000000_7 errorCatchTask = AFLambdaS303S0000000_7.get$arr$(340);
        Intrinsics.checkNotNullParameter(errorCatchTask, "errorCatchTask");
        try {
            task.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.buy.mon.er.buy5", "rucat1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": ");
            sb.append(th.getMessage());
            C351190Dj0.LIZ(c353740Dn7, errorType, StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
            if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Yata提单页组件化-");
                sb2.append(errorType);
                ECExceptionMonitor.ensureNotReachHere(th, StringBuilderCache.release(sb2));
                errorCatchTask.invoke();
                return;
            }
            throw th;
        }
    }

    public static final void LIZIZ(C353740Dn7 c353740Dn7, String msg, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("msg", msg);
        if (str == null) {
            str = "empty";
        }
        pairArr[1] = TuplesKt.to("status_code", str);
        if (str2 == null) {
            str2 = "empty";
        }
        pairArr[2] = TuplesKt.to("log_id", str2);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        if (c353740Dn7 != null) {
            c353740Dn7.LIZ("buynow_error_monitor", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "network_error"), TuplesKt.to("desc", C337620D5h.LJIIIZ(str3)), TuplesKt.to("detail", mapMapOf.toString())));
        }
    }
}
