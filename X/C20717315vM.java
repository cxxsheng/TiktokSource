package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15vM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20717315vM {
    public final JSONObject LIZ;

    public final String toString() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZ);
    }

    public C20717315vM() {
        this.LIZ = new JSONObject();
    }

    public final void LIZ(String str, String str2) throws JSONException {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.LIZ.put(str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.wttsharesdk.ent1.par22", "bu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C20717315vM(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.LIZ = jSONObject;
        try {
            jSONObject.put("sdk_version", "2.0.0");
            jSONObject.put("sdk_source", str);
            jSONObject.put("sdk_app_key", str2);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("event_extra", str3);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.wttsharesdk.ent1.par22", "<i", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
