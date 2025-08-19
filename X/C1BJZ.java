package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("c2_inner_jato_opt")
/* renamed from: X.1BJZ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BJZ {
    public static final C1BJY LIZ;

    public static boolean LIZ() {
        if (LIZ.LJ() == 1) {
            return true;
        }
        return false;
    }

    static {
        C1BJY c1bjy = new C1BJY();
        C1BJY c1bjy2 = (C1BJY) ABManager.getInstance().getValueSafely(true, "c2_inner_jato_opt", 31744, C1BJY.class, c1bjy);
        if (c1bjy2 != null) {
            c1bjy = c1bjy2;
        }
        LIZ = c1bjy;
    }
}
