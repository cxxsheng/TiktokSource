package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("app_link_handler_finish_optimize_ab")
/* renamed from: X.07uR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2054007uR {

    @Group(isDefault = true, value = "默认关闭 AppLinkHandler finish 优化开关")
    public static final C2053907uQ LIZ = C2053907uQ.LIZJ;

    @JvmStatic
    public static final boolean LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C2053907uQ c2053907uQ = LIZ;
        C2053907uQ c2053907uQ2 = (C2053907uQ) aBManager.getValueSafely(true, "app_link_handler_finish_optimize_ab", 31744, C2053907uQ.class, c2053907uQ);
        if (c2053907uQ2 != null) {
            c2053907uQ = c2053907uQ2;
        }
        return c2053907uQ.LIZ();
    }

    public static long LIZIZ() {
        ABManager aBManager = ABManager.getInstance();
        C2053907uQ c2053907uQ = LIZ;
        C2053907uQ c2053907uQ2 = (C2053907uQ) aBManager.getValueSafely(true, "app_link_handler_finish_optimize_ab", 31744, C2053907uQ.class, c2053907uQ);
        if (c2053907uQ2 != null) {
            c2053907uQ = c2053907uQ2;
        }
        return c2053907uQ.LIZIZ();
    }
}
