package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("live_mg_live_window_exp_v2")
/* renamed from: X.0lT0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363110lT0 {

    @Group(isDefault = true, value = "default")
    public static final C1363100lSz LIZ = new C1363100lSz(null, null);

    public static C1363100lSz LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C1363100lSz c1363100lSz = LIZ;
        C1363100lSz c1363100lSz2 = (C1363100lSz) aBManager.getValueSafely(true, "live_mg_live_window_exp_v2", 31744, C1363100lSz.class, c1363100lSz);
        if (c1363100lSz2 != null) {
            return c1363100lSz2;
        }
        return c1363100lSz;
    }

    public static boolean LIZIZ() {
        if (LIZ().LIZ() != null && LIZ().LIZIZ() != null) {
            return true;
        }
        return false;
    }
}
