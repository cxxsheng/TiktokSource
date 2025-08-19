package X;

import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479550IkY {
    public final long LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public JSONObject LJIIJ;
    public JSONObject LJIIJJI;
    public JSONObject LJIIL;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("host_id", this.LIZ);
        String str = this.LIZIZ;
        if (str != null) {
            jSONObject.put(Constants.APP_ID, str);
        }
        String str2 = this.LIZJ;
        if (str2 != null) {
            jSONObject.put(MiPushMessage.KEY_TITLE, str2);
        }
        String str3 = this.LIZLLL;
        if (str3 != null) {
            jSONObject.put("image_url", str3);
        }
        String str4 = this.LJ;
        if (str4 != null) {
            jSONObject.put(MiPushMessage.KEY_DESC, str4);
        }
        String str5 = this.LJFF;
        if (str5 != null) {
            jSONObject.put("channel", str5);
        }
        String str6 = this.LJI;
        if (str6 != null) {
            jSONObject.put("share_channel", str6);
        }
        String str7 = this.LJII;
        if (str7 != null) {
            jSONObject.put("token", str7);
        }
        String str8 = this.LJIIIIZZ;
        if (str8 != null) {
            jSONObject.put("query", str8);
        }
        String str9 = this.LJIIIZ;
        if (str9 != null) {
            jSONObject.put("share_task_ids", str9);
        }
        JSONObject jSONObject2 = this.LJIIJ;
        if (jSONObject2 != null) {
            jSONObject.put("bdp_log", jSONObject2);
        }
        JSONObject jSONObject3 = this.LJIIJJI;
        if (jSONObject3 != null) {
            jSONObject.put("share_extra", jSONObject3);
        }
        JSONObject jSONObject4 = this.LJIIL;
        if (jSONObject4 != null) {
            jSONObject.put("log_info", jSONObject4);
        }
        return jSONObject;
    }

    public C479550IkY(long j) {
        this.LIZ = j;
    }
}
