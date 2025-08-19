package X;

import android.util.Log;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267090iy8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("data_uri", str);
            jSONObject.put("status_code", i);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str2);
            jSONObject.put("flag", 0);
            jSONObject.put("desc", Log.getStackTraceString(new Exception()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.leg2.sto14", "mo", "java/lang/Exception", ProfileManager.VERSION);
        }
        ApmAgent.monitorCommonLog("migrate_err", jSONObject);
    }
}
