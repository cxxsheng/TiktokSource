package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.LIVE_ENTER_ROOM_REQUEST_RETROFIT_OPT;
import com.bytedance.android.livesdk.config.LiveEnterPerformanceOpt;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;

/* renamed from: X.0Bo2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303350Bo2 {
    public static void LIZ(long j, long j2, String str) {
        try {
            if (LiveEnterPerformanceOpt.enableLoggerOpt()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - j2;
            HashMap map = new HashMap();
            map.put("api_time_cost", String.valueOf(jCurrentTimeMillis));
            map.put("api_status", str);
            map.put("room_id", String.valueOf(j));
            map.put("business_type", "room_enter");
            String str2 = "old";
            if (LIVE_ENTER_ROOM_REQUEST_RETROFIT_OPT.INSTANCE.getValue().booleanValue()) {
                str2 = "new";
            }
            map.put("api_version", str2);
            MiddlewareLiveLogger.inst().sendLog("livesdk_room_interface_request_duration", map, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ut.roo22", "roencosr", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("enterRoom", O.C("error report ", th.toString()));
        }
    }
}
