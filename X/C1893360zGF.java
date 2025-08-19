package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;

/* renamed from: X.0zGF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1893360zGF {
    public static Boolean LIZ;

    public static boolean LIZ() {
        if (LIZ == null) {
            IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
            if (iHybridHostABServiceAbService == null) {
                return false;
            }
            LIZ = (Boolean) iHybridHostABServiceAbService.getValue("ec_hybrid_image_draw_opt_enable", Boolean.FALSE);
        }
        return Boolean.TRUE.equals(LIZ);
    }
}
