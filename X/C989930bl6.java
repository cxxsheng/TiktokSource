package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("groupon_page_tti_opt_collection")
/* renamed from: X.0bl6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989930bl6 {
    public static final C989920bl5 LIZ = (C989920bl5) ABManager.getInstance().getValueSafely(true, "groupon_page_tti_opt_collection", 31744, C989920bl5.class, new C989920bl5(null, null, null, null, null, null, null, null, null, null, null));

    public static boolean LIZ() {
        Integer numLJFF;
        C989920bl5 c989920bl5 = LIZ;
        if (c989920bl5 != null && (numLJFF = c989920bl5.LJFF()) != null && numLJFF.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Integer numLJIIIZ;
        C989920bl5 c989920bl5 = LIZ;
        if (c989920bl5 != null && (numLJIIIZ = c989920bl5.LJIIIZ()) != null && numLJIIIZ.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        Integer numLJIIJ;
        C989920bl5 c989920bl5 = LIZ;
        if (c989920bl5 != null && (numLJIIJ = c989920bl5.LJIIJ()) != null && numLJIIJ.intValue() == 1) {
            return true;
        }
        return false;
    }
}
