package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479480IkR {
    public final long LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("host_id", this.LIZ);
        String str = this.LIZIZ;
        if (str != null) {
            jSONObject.put("session", str);
        }
        String str2 = this.LIZJ;
        if (str2 != null) {
            jSONObject.put(MiPushMessage.KEY_TITLE, str2);
        }
        String str3 = this.LIZLLL;
        if (str3 != null) {
            jSONObject.put(MiPushMessage.KEY_DESC, str3);
        }
        String str4 = this.LJ;
        if (str4 != null) {
            jSONObject.put("uri", str4);
        }
        String str5 = this.LJFF;
        if (str5 != null) {
            jSONObject.put("query", str5);
        }
        String str6 = this.LJI;
        if (str6 != null) {
            jSONObject.put("channel", str6);
        }
        String str7 = this.LJII;
        if (str7 != null) {
            jSONObject.put("template_id", str7);
        }
        return jSONObject;
    }

    public C479480IkR(long j) {
        this.LIZ = j;
    }
}
