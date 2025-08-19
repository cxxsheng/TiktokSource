package X;

import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JAG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JAG {
    public String LIZ;
    public Long LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.LIZ;
        if (str != null) {
            jSONObject.put(Constants.APP_ID, str);
        }
        Long l = this.LIZIZ;
        if (l != null) {
            jSONObject.put("discount_type", l.longValue());
        }
        String str2 = this.LIZJ;
        if (str2 != null) {
            jSONObject.put("app_path", str2);
        }
        String str3 = this.LIZLLL;
        if (str3 != null) {
            jSONObject.put("entrance_form", str3);
        }
        String str4 = this.LJ;
        if (str4 != null) {
            jSONObject.put("enter_from_merge", str4);
        }
        String str5 = this.LJFF;
        if (str5 != null) {
            jSONObject.put("promotion_params", str5);
        }
        String str6 = this.LJI;
        if (str6 != null) {
            jSONObject.put("ad_pos_id", str6);
        }
        return jSONObject;
    }
}
