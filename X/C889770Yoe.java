package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_search_long_press_opt")
/* renamed from: X.0Yoe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889770Yoe {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "ec_search_long_press_opt", 31744, 0);

    public static boolean LIZ(boolean z) {
        int i = LIZ;
        if (i != 1) {
            if (i == 2) {
                return true;
            }
            return false;
        }
        return z;
    }
}
