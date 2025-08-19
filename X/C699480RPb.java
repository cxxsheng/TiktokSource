package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("opti_effect_download_progress")
/* renamed from: X.0RPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699480RPb {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "opti_effect_download_progress", 31744, 0);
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
