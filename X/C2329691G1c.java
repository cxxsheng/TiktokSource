package X;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: X.1G1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329691G1c {
    public static void LIZ(Map<String, String> map) {
        InterfaceC2329681G1b interfaceC2329681G1bLIZJ = C1G1S.LIZJ();
        if (interfaceC2329681G1bLIZJ != null) {
            interfaceC2329681G1bLIZJ.getAppId();
            if (!map.containsKey("aid")) {
                map.put("aid", String.valueOf(1128));
            }
            String deviceId = interfaceC2329681G1bLIZJ.getDeviceId();
            if (!map.containsKey("device_id") && !TextUtils.isEmpty(deviceId)) {
                map.put("device_id", deviceId);
            }
        }
    }
}
