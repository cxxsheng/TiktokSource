package X;

import com.bytedance.geckox.net.Response;
import java.util.Map;

/* renamed from: X.0qaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559990qaY {
    public static String LIZ(Response response) {
        boolean z;
        Map<String, String> map = response.headers;
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        String str = map.get("x-tt-logid");
        if (str != null && str.length() != 0) {
            return str;
        }
        String str2 = map.get("X-Tt-Logid");
        if (str2 != null && str2.length() != 0) {
            return str2;
        }
        String str3 = map.get("X-TT-LOGID");
        if (str3 == null || str3.length() == 0) {
            return "";
        }
        return str3;
    }
}
