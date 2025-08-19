package com.bytedance.android.live.core.activity;

import X.C274780Aj3;
import X.C459601jr;
import X.C944720aaB;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class BannerFullMonitor {

    /* loaded from: classes27.dex */
    public enum BannerType {
        TOP_RIGHT("top_right"),
        BOTTOM_RIGHT("bottom_right"),
        TOP_RIGHT_TASK("top_right_task"),
        OTHER("other");

        public String type;

        BannerType(String str) {
            this.type = str;
        }
    }

    public static void LIZIZ(int i, String str, String str2, BannerType bannerType, String str3) {
        LIZ("ttlive_in_room_banner_fetch_result", i, str2, null, str, bannerType, str3);
    }

    public static void LIZ(String str, int i, String str2, String str3, String str4, BannerType bannerType, String str5) {
        String str6;
        if (TextUtils.isEmpty(str) || !ActivityMonitor.enableSLReport()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (str2 != null) {
                jSONObject.put("room_id", str2);
            }
            if (str3 != null) {
                jSONObject.put("url", str3);
            }
            if (str4 != null) {
                jSONObject.put("status_msg", str4);
            }
            C944720aaB c944720aaB = new C944720aaB(str, LiveTracingMonitor.EventModule.ACTIVITY);
            c944720aaB.LJIILIIL(i);
            c944720aaB.LJ = jSONObject;
            c944720aaB.LIZJ(bannerType.type);
            c944720aaB.LJIIIIZZ = true;
            c944720aaB.LIZ().LIZ();
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter == null || filter.getMap() == null || !filter.getMap().containsKey("enter_from_merge")) {
                str6 = "";
            } else {
                str6 = filter.getMap().get("enter_from_merge");
            }
            if (!C459601jr.LIZ(str6)) {
                str6 = "";
            }
            ActivityMonitor.report(str, i, jSONObject, bannerType.type, str6, null, str5);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.act.ban5", "banmo", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("BannerFullMonitor", e);
        }
    }
}
