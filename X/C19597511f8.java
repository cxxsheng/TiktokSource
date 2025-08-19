package X;

import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11f8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19597511f8 {
    @JvmStatic
    public static final void LIZ(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", String.valueOf(i));
        C19598111fE c19598111fE = new C19598111fE(LiveTracingMonitor.EventModule.REAL_NAME);
        if (c19598111fE.LIZJ == null) {
            c19598111fE.LIZJ = new JSONObject();
        }
        try {
            c19598111fE.LIZJ.put("status_code", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.mon.liv78", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
        c19598111fE.LJ = jSONObject;
        if (c19598111fE.LIZJ == null) {
            c19598111fE.LIZJ = new JSONObject();
        }
        try {
            c19598111fE.LIZJ.put("category_1", str);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.com.mon.liv78", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
        c19598111fE.LIZ().LIZ();
    }
}
