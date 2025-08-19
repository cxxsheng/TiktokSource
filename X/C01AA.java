package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_camera_brightness_mob")
/* renamed from: X.01AA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AA {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "enable_camera_brightness_mob", 31744, 0);
        if (intValue != 1 && intValue != 2) {
            z = false;
        } else {
            z = true;
        }
        LIZ = z;
        if (intValue != 2) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
