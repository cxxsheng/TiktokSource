package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497170JUy {
    public final String LIZ;
    public final String LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("device_platform", this.LIZ);
        jSONObject.put("device_type", this.LIZIZ);
        Long l = this.LIZJ;
        if (l != null) {
            jSONObject.put(Constants.APP_ID, l.longValue());
        }
        Long l2 = this.LIZLLL;
        if (l2 != null) {
            jSONObject.put("client_version", l2.longValue());
        }
        return jSONObject;
    }

    public C497170JUy(String devicetype) {
        Intrinsics.checkNotNullParameter(devicetype, "devicetype");
        this.LIZ = "android";
        this.LIZIZ = devicetype;
    }
}
