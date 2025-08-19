package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("AWEHangoutTwoTabType")
/* renamed from: X.14Lg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20291714Lg {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2;
        boolean z3 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "AWEHangoutTwoTabType", 31744, 0);
        if (intValue == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (intValue == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if (!z && !z2) {
            z3 = false;
        }
        LIZJ = z3;
    }
}
