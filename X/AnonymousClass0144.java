package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_mall_memory_opt")
/* renamed from: X.0144, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0144 {
    public static Integer LIZ;

    public static boolean LIZ() {
        if (LIZ == null) {
            LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_mall_memory_opt", 31744, 0));
        }
        Integer num = LIZ;
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }
}
