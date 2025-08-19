package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801630VPy {
    public final JSONObject LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;

    public static C801630VPy LIZ(String str) {
        long jOptLong;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("message");
            int iOptInt = jSONObject.optInt("protocol_type");
            String strOptString2 = jSONObject.optString("log_id");
            boolean zOptBoolean = jSONObject.optBoolean("degrade");
            boolean zOptBoolean2 = jSONObject.optBoolean("allow_login");
            boolean zOptBoolean3 = jSONObject.optBoolean("kick_new_text_switch");
            String strOptString3 = jSONObject.optString(MiPushCommandMessage.KEY_REASON);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.optString("device_name");
                jSONObjectOptJSONObject.optString("user_name");
                jOptLong = jSONObjectOptJSONObject.optLong("user_id");
            } else {
                jOptLong = 0;
            }
            return new C801630VPy(jSONObject, strOptString, iOptInt, jOptLong, strOptString2, zOptBoolean, zOptBoolean2, zOptBoolean3, strOptString3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.SessionMessage", "pame", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public C801630VPy(JSONObject jSONObject, String str, int i, long j, String str2, boolean z, boolean z2, boolean z3, String str3) {
        this.LIZ = jSONObject;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = j;
        this.LJ = str2;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = str3;
    }
}
