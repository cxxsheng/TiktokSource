package X;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oET, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469420oET {
    public final int LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = this.LIZJ;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        jSONObject2.put("errCode", this.LIZ);
        jSONObject.put("data", jSONObject2);
        jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, this.LIZ);
        return jSONObject;
    }

    public C1469420oET(int i, String errMsg, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.LIZ = i;
        this.LIZIZ = errMsg;
        this.LIZJ = jSONObject;
    }
}
