package X;

import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ijp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479100Ijp {
    public final long LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public JSONObject LJII;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("host_id", this.LIZ);
        jSONObject.put(Constants.APP_ID, this.LIZIZ);
        String str = this.LIZJ;
        if (str != null) {
            jSONObject.put("session", str);
        }
        String str2 = this.LIZLLL;
        if (str2 != null) {
            jSONObject.put(MiPushMessage.KEY_TITLE, str2);
        }
        String str3 = this.LJ;
        if (str3 != null) {
            jSONObject.put("channel", str3);
        }
        String str4 = this.LJFF;
        if (str4 != null) {
            jSONObject.put("uid", str4);
        }
        String str5 = this.LJI;
        if (str5 != null) {
            jSONObject.put("sec_uid", str5);
        }
        JSONObject jSONObject2 = this.LJII;
        if (jSONObject2 != null) {
            jSONObject.put("share_extra", jSONObject2);
        }
        return jSONObject;
    }

    public C479100Ijp(long j, String appid) {
        Intrinsics.checkNotNullParameter(appid, "appid");
        this.LIZ = j;
        this.LIZIZ = appid;
    }
}
