package X;

import com.ss.android.ugc.aweme.basic.experiment.setting.NearbyGrouponTabIdToBtmcConfig;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0bb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983690bb2 {
    public static Map<String, Object> LIZ;

    public static String LIZ(InterfaceC980900bWX interfaceC980900bWX) {
        if (interfaceC980900bWX == null) {
            return null;
        }
        HashMap map = (HashMap) NearbyGrouponTabIdToBtmcConfig.LIZIZ.getValue();
        if (map.isEmpty()) {
            return null;
        }
        return (String) map.get(String.valueOf(interfaceC980900bWX.SC()));
    }
}
