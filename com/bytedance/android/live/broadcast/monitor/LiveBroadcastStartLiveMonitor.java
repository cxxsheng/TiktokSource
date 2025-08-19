package com.bytedance.android.live.broadcast.monitor;

import X.C2359291HGy;
import X.C944660aa5;
import android.os.Build;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class LiveBroadcastStartLiveMonitor {
    @JvmStatic
    public static final void LIZJ(String continueType) {
        Intrinsics.checkNotNullParameter(continueType, "continueType");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CONTINUE_DIALOG_CONFIRM, null, null, null);
        c944660aa5LIZJ.LIZJ(continueType);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static String LIZ(int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            switch (i) {
                case 0:
                    return "unknown";
                case 1:
                    return "exit self";
                case 2:
                    return "signal";
                case 3:
                    return "low memory";
                case 4:
                    return "crash";
                case 5:
                    return "native crash";
                case 6:
                    return "anr";
                case 7:
                    return "initial failure";
                case 8:
                    return "permission change";
                case 9:
                    return "excessive resource usage";
                case 10:
                    return "user request";
                case 11:
                    return "user stopped";
                case 12:
                    return "dependency died";
                case 13:
                    return "other";
                default:
                    return String.valueOf(i);
            }
        }
        return "low version";
    }

    @JvmStatic
    public static final void LIZIZ(String str, String str2, String str3) throws JSONException {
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

    @JvmStatic
    public static final void LIZLLL(int i, long j, Map logExtra) throws JSONException {
        int i2;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CONTINUE_DIALOG_SHOW, null, null, null);
        if (Build.VERSION.SDK_INT >= 30 && i != 0) {
            if (i != 10) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        i2 = 5;
                        if (i != 5) {
                            i2 = 6;
                            if (i != 6) {
                                i2 = 7;
                            }
                        }
                    }
                }
            } else {
                i2 = 1;
            }
        } else {
            i2 = 0;
        }
        c944660aa5LIZJ.LJIILIIL(i2);
        c944660aa5LIZJ.LIZJ(String.valueOf(j));
        c944660aa5LIZJ.LIZLLL(String.valueOf(i));
        c944660aa5LIZJ.LJIIIIZZ(LIZ(i), "status_msg");
        for (Map.Entry entry : logExtra.entrySet()) {
            c944660aa5LIZJ.LJIIIIZZ(entry.getValue(), (String) entry.getKey());
        }
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
