package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21727119tq {
    public static String LIZIZ(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("UGLog_");
        sb.append(str);
        if (str2 != null && !TextUtils.isEmpty(str2)) {
            sb.append("_");
            sb.append(str2);
        }
        return sb.toString();
    }

    public static String LIZ(String str, JSONObject jSONObject, C21728119u0 c21728119u0) throws JSONException {
        if ((jSONObject == null || jSONObject.length() == 0) && c21728119u0 == null) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        if (jSONObject != null && jSONObject.length() != 0) {
            stringBuffer.append("|xParam:");
            stringBuffer.append(jSONObject);
        }
        if (c21728119u0 != null && c21728119u0.LIZ != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                c21728119u0.LIZ.getClass();
                jSONObject2.put("session", c21728119u0.LIZ.LIZ);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("stages", jSONObject2);
                stringBuffer.append("|xContext:");
                stringBuffer.append(jSONObject3);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.UGLogger", "forme", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return stringBuffer.toString();
    }

    public static void LIZJ(String str, String str2, JSONObject jSONObject, C21728119u0 c21728119u0) {
        C462750HyY.LIZJ(new RunnableC21727019tp(str2, str, jSONObject, c21728119u0));
    }
}
