package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fVC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133830fVC {
    public static void LIZ(boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("result", i);
            MonitorUtils.monitorEvent("lucky_cat_dy_lite_process_bar", jSONObject, null, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.pol.ut.gol4", "moprbar", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("result", i);
            MonitorUtils.monitorEvent("lucky_cat_dy_lite_read_task", jSONObject, null, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.pol.ut.gol4", "moreata", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
