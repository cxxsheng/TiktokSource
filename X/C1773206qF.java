package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.HashMap;

/* renamed from: X.06qF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1773206qF {
    public static void LIZ(String str, String str2, LiveMode liveMode) {
        HashMap map = new HashMap();
        map.put("anchor_id", str);
        map.put("live_type", C1773706qK.LIZ(liveMode));
        map.put("room_id", str2);
        map.put("_param_live_platform", "live");
        map.put("event_belong", "live");
        map.put("event_page", "live_take_detail");
        map.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_back_record_button_click", map, new Object[0]);
    }

    public static void LIZIZ(boolean z, long j, String str, String str2, LiveMode liveMode) {
        if (z) {
            HashMap map = new HashMap();
            map.put("anchor_id", str);
            map.put("live_type", C1773706qK.LIZ(liveMode));
            map.put("room_id", str2);
            map.put("duration", String.valueOf(j));
            map.put("_param_live_platform", "live");
            map.put("event_belong", "live");
            map.put("event_page", "live_take_detail");
            map.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_back_record_video_download", map, new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("anchor_id", str);
        map2.put("live_type", C1773706qK.LIZ(liveMode));
        map2.put("room_id", str2);
        map2.put("duration", String.valueOf(j));
        map2.put("_param_live_platform", "live");
        map2.put("event_belong", "live");
        map2.put("event_page", "live_take_detail");
        map2.put("save_type", "download");
        map2.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_back_record_video_save_fail", map2, new Object[0]);
    }

    public static void LIZJ(boolean z, long j, String str, String str2, LiveMode liveMode) {
        if (z) {
            HashMap map = new HashMap();
            map.put("anchor_id", str);
            map.put("live_type", C1773706qK.LIZ(liveMode));
            map.put("room_id", str2);
            map.put("duration", String.valueOf(j));
            map.put("_param_live_platform", "live");
            map.put("event_belong", "live");
            map.put("event_page", "live_take_detail");
            map.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_back_record_video_save", map, new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("anchor_id", str);
        map2.put("live_type", C1773706qK.LIZ(liveMode));
        map2.put("room_id", str2);
        map2.put("duration", String.valueOf(j));
        map2.put("_param_live_platform", "live");
        map2.put("event_belong", "live");
        map2.put("event_page", "live_take_detail");
        map2.put("save_type", "save");
        map2.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_back_record_video_save_fail", map2, new Object[0]);
    }
}
