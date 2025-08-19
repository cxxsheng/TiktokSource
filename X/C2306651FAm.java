package X;

import com.bytedance.ies.abmock.ABManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306651FAm {
    public static String LIZ = "";

    public static boolean LIZ() {
        if (!Intrinsics.areEqual(LIZ, "v4") && !Intrinsics.areEqual(LIZ, "v1")) {
            if (C2306661FAn.LIZ == null) {
                C2306661FAn.LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "mall_tab_bubble_badge_compensable", 31744, 0));
            }
            Integer num = C2306661FAn.LIZ;
            if (num == null || num.intValue() != 1) {
                return false;
            }
        }
        return true;
    }
}
