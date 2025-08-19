package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("opt_im_camera_first_frame")
/* renamed from: X.01AB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AB {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "opt_im_camera_first_frame", 31744, 0);
        if ((intValue & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if ((intValue & 2) == 0) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
