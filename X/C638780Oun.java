package X;

import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638780Oun {
    @JvmStatic
    public static final void LIZ(Integer num, String method, String str, String str2, String str3) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(method, "method");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_CLARITY_CHANGE, null, null, null);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        c944660aa5LIZJ.LJIILIIL(iIntValue);
        c944660aa5LIZJ.LIZJ(method);
        c944660aa5LIZJ.LIZLLL(str2);
        c944660aa5LIZJ.LJIIIIZZ("清晰度切换途径", str2);
        c944660aa5LIZJ.LJIIIIZZ("选择的清晰度", str2);
        c944660aa5LIZJ.LJIIIIZZ(str, "error_msg");
        c944660aa5LIZJ.LJIIIIZZ(str3, "room_id");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LIZIZ(Boolean bool, String method, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(method, "method");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_CLARITY_CHANGE, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LIZJ(method);
        c944660aa5LIZJ.LIZLLL(str);
        c944660aa5LIZJ.LJIIIIZZ("清晰度切换途径", str);
        c944660aa5LIZJ.LJIIIIZZ("选择的清晰度", str);
        c944660aa5LIZJ.LJIIIIZZ(str2, "log_id");
        c944660aa5LIZJ.LJIIIIZZ(bool, "wnableDowngrade");
        c944660aa5LIZJ.LJIIIIZZ(str3, "key");
        c944660aa5LIZJ.LJIIIIZZ(str4, "sdkParams");
        c944660aa5LIZJ.LJIIIIZZ(str5, "room_id");
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
