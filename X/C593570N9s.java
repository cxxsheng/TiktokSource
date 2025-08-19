package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("mall_multi_tab")
/* renamed from: X.0N9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593570N9s {
    public static Boolean LIZ;

    public static boolean LIZ() {
        if (LIZ == null) {
            LIZ = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mall_multi_tab", 31744, false));
        }
        Boolean bool = LIZ;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
