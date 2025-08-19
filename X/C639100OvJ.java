package X;

import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0OvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639100OvJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Integer num, String str) {
        int iIntValue;
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_PREVIEW_USER_PERMISSION, null, null, "preview");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        c944660aa5LIZJ.LJIILIIL(iIntValue);
        c944660aa5LIZJ.LJIIIIZZ(str, "err_msg");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LIZIZ(String str, String str2, String str3) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CLICK_OPEN_LIVE_FAILED, null, null, null);
        c944660aa5LIZJ.LJIILIIL(-999);
        c944660aa5LIZJ.LIZJ(str);
        c944660aa5LIZJ.LIZLLL(str2);
        c944660aa5LIZJ.LJIIIIZZ(str3, MiPushCommandMessage.KEY_REASON);
        c944660aa5LIZJ.LJIIIIZZ(str2, "err_msg");
        c944660aa5LIZJ.LIZ().LIZ();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[4];
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("live_type", str);
        pairArr[1] = TuplesKt.to("status", "fail");
        if (str3 == null) {
            str3 = "";
        }
        pairArr[2] = TuplesKt.to("err_msg", str3);
        pairArr[3] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, str2);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_take_button_verify", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }
}
