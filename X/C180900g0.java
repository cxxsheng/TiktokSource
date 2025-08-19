package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("mall_popup_resource_access_manager")
/* renamed from: X.00g0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C180900g0 {
    public static Boolean LIZ;

    public static boolean LIZ() {
        if (LIZ == null) {
            LIZ = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mall_popup_resource_access_manager", 31744, false));
        }
        Boolean bool = LIZ;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
