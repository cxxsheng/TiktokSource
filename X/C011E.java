package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_post_apply_flash_mob")
/* renamed from: X.011E, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011E {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "enable_post_apply_flash_mob", 31744, 0);
        if (intValue == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (intValue != 2) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
