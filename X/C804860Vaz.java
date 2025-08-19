package X;

import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: X.0Vaz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804860Vaz {
    public static volatile C804860Vaz LIZIZ;
    public final InterfaceC802610VTs LIZ = (InterfaceC802610VTs) C0VY2.LIZ(InterfaceC802610VTs.class);

    public final JSONObject LIZ(String str) {
        JSONObject jSONObjectLIZ;
        InterfaceC802610VTs interfaceC802610VTs = this.LIZ;
        if (interfaceC802610VTs != null && (jSONObjectLIZ = interfaceC802610VTs.LIZ()) != null) {
            return jSONObjectLIZ.optJSONObject(str);
        }
        return null;
    }

    public final long LIZIZ(String str) {
        JSONObject jSONObjectLIZ;
        if (TextUtils.isEmpty(str) || (jSONObjectLIZ = LIZ(str)) == null) {
            return 4000L;
        }
        return jSONObjectLIZ.optLong("timeout_sec", 4L) * 1000;
    }
}
