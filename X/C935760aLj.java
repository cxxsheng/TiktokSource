package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.diagnose.DiagnoseEngine;
import com.bytedance.android.livesdk.diagnose.DiagnoseResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935760aLj {
    public static boolean LIZ(DiagnoseEngine diagnoseEngine, DiagnoseResult diagnoseResult) throws JSONException {
        boolean z = false;
        try {
            C935770aLk c935770aLk = diagnoseEngine.LJI;
            if (c935770aLk != null && diagnoseEngine.LIZ.size() > 0) {
                StringBuilder sb = new StringBuilder();
                int size = diagnoseEngine.LIZ.size();
                float f = 0.0f;
                for (int i = 0; i < size; i++) {
                    int iOptInt = diagnoseEngine.LIZ.get(i).optInt("net_quality", 6);
                    f += iOptInt;
                    if (iOptInt <= c935770aLk.LJ) {
                        sb.append(iOptInt);
                        sb.append("#");
                    }
                }
                if (f / size < c935770aLk.LJ) {
                    z = true;
                    JSONObject jSONObjectOptJSONObject = diagnoseResult.monitorInfo.optJSONObject("assistant_performance_info");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    jSONObjectOptJSONObject.put("net_status_over_list", sb.toString());
                    diagnoseResult.monitorInfo.put("assistant_performance_info", jSONObjectOptJSONObject);
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dia1.dia41", "att5", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return z;
    }
}
