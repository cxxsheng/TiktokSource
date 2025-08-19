package X;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;

/* renamed from: X.0nbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445280nbX {
    public static void LIZ(int i) {
        String str;
        HashMap map = new HashMap();
        map.put("status", "0");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "unknown";
                    } else {
                        str = "no_context";
                    }
                } else {
                    str = "net_2g";
                }
            } else {
                str = "no_net";
            }
        } else {
            str = "user_cancel";
        }
        map.put(MiPushCommandMessage.KEY_REASON, str);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_resources_loading", map, new Object[0]);
    }
}
