package X;

import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0InK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481270InK {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public C481290InM LJFF;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mp_id", this.LIZ);
        jSONObject.put("indicator_type", this.LIZIZ);
        jSONObject.put("device_id", this.LIZJ);
        jSONObject.put("os_name", this.LIZLLL);
        jSONObject.put("resource_id", this.LJ);
        C481290InM c481290InM = this.LJFF;
        if (c481290InM != null) {
            JSONObject jSONObject2 = new JSONObject();
            String str = c481290InM.LIZ;
            if (str != null) {
                jSONObject2.put("video_exception_type", str);
            }
            String str2 = c481290InM.LIZIZ;
            if (str2 != null) {
                jSONObject2.put("page_path", str2);
            }
            C481330InQ c481330InQ = c481290InM.LIZJ;
            if (c481330InQ != null) {
                JSONObject jSONObject3 = new JSONObject();
                String str3 = c481330InQ.LIZ;
                if (str3 != null) {
                    jSONObject3.put("tile", str3);
                }
                String str4 = c481330InQ.LIZIZ;
                if (str4 != null) {
                    jSONObject3.put(MiPushMessage.KEY_CONTENT, str4);
                }
                jSONObject2.put("popup_msg", jSONObject3);
            }
            C481320InP c481320InP = c481290InM.LIZLLL;
            if (c481320InP != null) {
                JSONObject jSONObject4 = new JSONObject();
                String str5 = c481320InP.LIZ;
                if (str5 != null) {
                    jSONObject4.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str5);
                }
                String str6 = c481320InP.LIZIZ;
                if (str6 != null) {
                    jSONObject4.put("status_code", str6);
                }
                jSONObject2.put("net_voucher", jSONObject4);
            }
            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
        }
        return jSONObject;
    }

    public C481270InK(String mpid, long j, String deviceid, String resourceid) {
        Intrinsics.checkNotNullParameter(mpid, "mpid");
        Intrinsics.checkNotNullParameter(deviceid, "deviceid");
        Intrinsics.checkNotNullParameter(resourceid, "resourceid");
        this.LIZ = mpid;
        this.LIZIZ = j;
        this.LIZJ = deviceid;
        this.LIZLLL = "android";
        this.LJ = resourceid;
    }
}
