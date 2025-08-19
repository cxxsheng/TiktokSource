package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.0ND8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ND8 {
    public static final C0ND8 LIZ = new C0ND8();

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "mall_enable_first_screen_straight_out", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
