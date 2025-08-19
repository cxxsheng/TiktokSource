package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("dmt_sliding_panel_fix_white")
/* renamed from: X.0jzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306540jzl {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2;
        boolean z3 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "dmt_sliding_panel_fix_white", 31744, 1);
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
        if (intValue != 3) {
            z3 = false;
        }
        LIZJ = z3;
    }
}
