package com.bytedance.android.livesdk.gift.platform.business.effect.utils;

import X.C1641790siU;
import X.C2354311Gz4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class VideoGiftLinkMonitor {

    public enum Event {
        receive_message,
        consume_message,
        load_resource_success,
        consume_effect_message,
        playcontroller_receive,
        playcontroller_start,
        playcontroller_end
    }

    public static void LIZ(Event event, long j, long j2, long j3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("event", event.name());
            C2354311Gz4.LIZLLL().getClass();
            int i = 1;
            if (C2354311Gz4.LIZIZ.get(C2354311Gz4.LIZJ) == null) {
                i = 0;
            }
            jSONObject.put("player_state", i);
            jSONObject.put("message_id", j);
            jSONObject.put("gift_id", j2);
            jSONObject.put("effect_id", j3);
            C1641790siU.LJ(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.ut.vid117", "mo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
