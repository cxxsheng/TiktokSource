package X;

import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: X.0jKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281140jKn {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile InterfaceC1281080jKh LIZJ;

    public static boolean LIZ(Object obj) {
        JSONObject jSONObject;
        if (obj instanceof String) {
            if (((String) obj).length() > 0) {
                return true;
            }
            return false;
        }
        if (obj instanceof JSONObject) {
            if (((JSONObject) obj).length() > 0) {
                return true;
            }
            return false;
        }
        if (!(obj instanceof C1281150jKo)) {
            return false;
        }
        C1281150jKo c1281150jKo = (C1281150jKo) obj;
        if (!TextUtils.isEmpty(c1281150jKo.LIZ) || ((jSONObject = c1281150jKo.LIZIZ) != null && jSONObject.length() > 0)) {
            return true;
        }
        return false;
    }
}
