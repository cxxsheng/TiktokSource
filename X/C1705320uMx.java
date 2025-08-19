package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("im_interactive_emoji_quick_reply")
/* renamed from: X.0uMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705320uMx {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2;
        boolean z3 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "im_interactive_emoji_quick_reply", 31744, 0);
        if (intValue > 0) {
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
