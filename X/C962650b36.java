package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("im_share_long_press_support_share_text")
/* renamed from: X.0b36, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962650b36 {

    @Group(isDefault = true, value = "线上")
    public static final C961420b17 LIZ;
    public static final C961420b17 LIZIZ;

    public static boolean LIZ() {
        C961420b17 c961420b17 = LIZIZ;
        if (c961420b17 == null) {
            c961420b17 = LIZ;
        }
        return c961420b17.LIZ();
    }

    public static boolean LIZIZ() {
        C961420b17 c961420b17 = LIZIZ;
        if (c961420b17 == null) {
            c961420b17 = LIZ;
        }
        return c961420b17.LIZIZ();
    }

    static {
        C961420b17 c961420b17 = new C961420b17(false, false);
        LIZ = c961420b17;
        LIZIZ = (C961420b17) ABManager.getInstance().getValueSafely(true, "im_share_long_press_support_share_text", 31744, C961420b17.class, c961420b17);
    }
}
