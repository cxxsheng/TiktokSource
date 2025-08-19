package X;

import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0InJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481260InJ {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public C481280InL LJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mp_id", this.LIZ);
        jSONObject.put("indicator_type", this.LIZIZ);
        jSONObject.put("device_id", this.LIZJ);
        jSONObject.put("os_name", this.LIZLLL);
        C481280InL c481280InL = this.LJ;
        if (c481280InL != null) {
            JSONObject jSONObject2 = new JSONObject();
            String str = c481280InL.LIZ;
            if (str != null) {
                jSONObject2.put("video_exception_type", str);
            }
            String str2 = c481280InL.LIZIZ;
            if (str2 != null) {
                jSONObject2.put("page_path", str2);
            }
            C481310InO c481310InO = c481280InL.LIZJ;
            if (c481310InO != null) {
                JSONObject jSONObject3 = new JSONObject();
                String str3 = c481310InO.LIZ;
                if (str3 != null) {
                    jSONObject3.put(MiPushMessage.KEY_TITLE, str3);
                }
                String str4 = c481310InO.LIZIZ;
                if (str4 != null) {
                    jSONObject3.put(MiPushMessage.KEY_CONTENT, str4);
                }
                jSONObject2.put("popup_msg", jSONObject3);
            }
            C481300InN c481300InN = c481280InL.LIZLLL;
            if (c481300InN != null) {
                JSONObject jSONObject4 = new JSONObject();
                String str5 = c481300InN.LIZ;
                if (str5 != null) {
                    jSONObject4.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str5);
                }
                String str6 = c481300InN.LIZIZ;
                if (str6 != null) {
                    jSONObject4.put("status_code", str6);
                }
                jSONObject2.put("net_voucher", jSONObject4);
            }
            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
        }
        return jSONObject;
    }

    public C481260InJ(String mpid, long j, String deviceid) {
        Intrinsics.checkNotNullParameter(mpid, "mpid");
        Intrinsics.checkNotNullParameter(deviceid, "deviceid");
        this.LIZ = mpid;
        this.LIZIZ = j;
        this.LIZJ = deviceid;
        this.LIZLLL = "android";
    }
}
