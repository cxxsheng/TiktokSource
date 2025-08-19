package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("detail_bottom_tool_bar_style")
/* renamed from: X.1CXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236241CXr {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2;
        boolean z3 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "detail_bottom_tool_bar_style", 31744, 0);
        if (intValue != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (intValue == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if (intValue != 2) {
            z3 = false;
        }
        LIZJ = z3;
    }
}
