package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("full_screen_show_page")
/* renamed from: X.0VH0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VH0 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "full_screen_show_page", 31744, 0);
        if (intValue != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (z && intValue == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if (z && intValue == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZJ = z3;
        if (z && intValue == 4) {
            z4 = true;
        } else {
            z4 = false;
        }
        LIZLLL = z4;
        if (!z || intValue != 5) {
            z5 = false;
        }
        LJ = z5;
    }
}
