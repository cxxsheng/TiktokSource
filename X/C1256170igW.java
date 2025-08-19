package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("double_color_ball_invalidate_delay_ab")
/* renamed from: X.0igW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256170igW {
    public static boolean LIZ = true;

    @JvmStatic
    public static final boolean LIZ() {
        int intValue = ABManager.getInstance().getIntValue(true, "double_color_ball_invalidate_delay_ab", 31744, 0);
        if (intValue != 1) {
            if (intValue == 2) {
                return true;
            }
            return false;
        }
        return LIZ;
    }
}
