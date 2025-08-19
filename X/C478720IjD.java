package X;

import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478720IjD {
    public String LIZ;
    public Long LIZIZ;
    public Boolean LIZJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", 3L);
        jSONObject.put("page_no", 1L);
        String str = this.LIZ;
        if (str != null) {
            jSONObject.put(Constants.APP_ID, str);
        }
        Long l = this.LIZIZ;
        if (l != null) {
            jSONObject.put("user_id", l.longValue());
        }
        Boolean bool = this.LIZJ;
        if (bool != null) {
            jSONObject.put("need_count", bool.booleanValue());
        }
        return jSONObject;
    }
}
