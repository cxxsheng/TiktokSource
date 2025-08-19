package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.metrics.SearchLivePatchMonitorEvent;

/* renamed from: X.0YeU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883470YeU {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static void LIZ(JsonObject jsonObject, boolean z) {
        JsonElement jsonElement;
        int asInt;
        try {
            if (z) {
                if (jsonObject != null && (jsonElement = jsonObject.get("first_screen_156_aweme_live_lynx_num")) != null && (asInt = jsonElement.getAsInt()) > 0) {
                    LIZIZ = true;
                    SearchLivePatchMonitorEvent searchLivePatchMonitorEvent = new SearchLivePatchMonitorEvent();
                    searchLivePatchMonitorEvent.LJLJL("ack_live");
                    searchLivePatchMonitorEvent.LJJI("is_brief", String.valueOf(LIZ ? 1 : 0));
                    searchLivePatchMonitorEvent.LJJI("live_num", String.valueOf(asInt));
                    searchLivePatchMonitorEvent.post();
                    return;
                }
                return;
            }
            LIZ = false;
            LIZIZ = false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.met2.sea401", "ack", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
