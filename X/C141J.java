package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("skylight_paging_style")
/* renamed from: X.141J, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C141J {
    public static final C141J LIZ = new C141J();
    public static final int LIZIZ;

    public static boolean LIZ() {
        if (LIZIZ != 0) {
            return true;
        }
        return false;
    }

    static {
        ABManager aBManager = ABManager.getInstance();
        int intValue = 0;
        if (aBManager != null) {
            intValue = aBManager.getIntValue(true, "skylight_paging_style", 31744, 0);
        }
        LIZIZ = intValue;
    }
}
