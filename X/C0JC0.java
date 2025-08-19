package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.0JC0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JC0 {
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;

    public C0JC0() {
    }

    public C0JC0(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.LIZ = jSONObject.optString(MiPushMessage.KEY_TITLE);
            this.LIZIZ = jSONObject.optString("sub_title");
            this.LIZJ = jSONObject.optBoolean("show_always");
        }
    }
}
