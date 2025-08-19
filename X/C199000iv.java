package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_mall_na_header_card")
/* renamed from: X.00iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C199000iv {
    public static Integer LIZ;

    public static boolean LIZ() {
        if (LIZ == null) {
            LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_mall_na_header_card", 31744, 0));
        }
        Integer num = LIZ;
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }
}
