package X;

import java.util.HashMap;

/* renamed from: X.06QK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06QK {
    public static void LIZ(String str, String str2) {
        HashMap map = new HashMap();
        if (str != null) {
            map.put("anchor_id", str);
        }
        map.put("request_page", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announcement_click", map, new Object[0]);
    }

    public static void LIZIZ(String str, String str2) {
        HashMap map = new HashMap();
        if (str != null) {
            map.put("anchor_id", str);
        }
        map.put("request_page", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announcement_submit", map, new Object[0]);
    }
}
