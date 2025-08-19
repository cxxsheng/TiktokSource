package X;

import com.bytedance.webx.seclink.SecLinkFacade;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0qWE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557310qWE {
    public static Map<String, String> LIZ() {
        String str;
        C1571620qtJ c1571620qtJ;
        C1557180qW1 c1557180qW1 = SecLinkFacade.LIZIZ;
        HashMap map = new HashMap();
        map.put("device_platform", "android");
        map.put("os_name", "android");
        map.put("seclink_version", "1.1.0");
        C1557320qWF c1557320qWFLIZIZ = C1571500qt7.LIZJ().LIZIZ();
        if (c1557320qWFLIZIZ != null && (c1571620qtJ = c1557320qWFLIZIZ.LIZ) != null) {
            str = c1571620qtJ.LIZIZ;
        } else {
            str = "";
        }
        map.put("seclink_settings_version", str);
        if (c1557180qW1 == null) {
            return map;
        }
        map.put(Constants.APP_ID, c1557180qW1.LIZ);
        map.put(Constants.EXTRA_KEY_APP_VERSION, c1557180qW1.LIZLLL);
        map.put("did", c1557180qW1.LIZ());
        map.put("channel", c1557180qW1.LJ);
        map.put("lang", c1557180qW1.LIZIZ);
        return map;
    }
}
