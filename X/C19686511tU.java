package X;

import com.bytedance.android.gamecp.business.gamedetail.PageVideoAndLiveProcessor;
import java.util.HashMap;

/* renamed from: X.11tU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19686511tU {
    public static HashMap LIZ() {
        HashMap map = new HashMap();
        map.put("position_type", "3");
        map.put("ratio", "0.8");
        map.put("horizontal_live_max_height", "90");
        if (PageVideoAndLiveProcessor.LJIILLIIL) {
            int iLJII = C826900WPd.LJII();
            int i = 325;
            if (iLJII > 0) {
                float fLJIIL = C826900WPd.LJIIL(iLJII);
                if (fLJIIL > 0.0f) {
                    i = (int) ((325 / 812.0f) * fLJIIL);
                }
            }
            map.put("margin", String.valueOf(i));
            return map;
        }
        int iLJII2 = C826900WPd.LJII();
        int i2 = 253;
        if (iLJII2 > 0) {
            float fLJIIL2 = C826900WPd.LJIIL(iLJII2);
            if (fLJIIL2 > 0.0f) {
                i2 = (int) ((253 / 812.0f) * fLJIIL2);
            }
        }
        map.put("margin", String.valueOf(i2));
        return map;
    }
}
