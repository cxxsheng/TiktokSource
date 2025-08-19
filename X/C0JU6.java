package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JU6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JU6 {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public String LIZLLL;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.APP_ID, this.LIZ);
        jSONObject.put("aid", this.LIZIZ);
        jSONObject.put("device_id", this.LIZJ);
        String str = this.LIZLLL;
        if (str != null) {
            jSONObject.put("open_id", str);
        }
        return jSONObject;
    }

    public C0JU6(String appid, String aid, long j) {
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = appid;
        this.LIZIZ = aid;
        this.LIZJ = j;
    }
}
