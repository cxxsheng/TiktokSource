package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("saas_lynx_optimization_switch")
/* renamed from: X.01Ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C333201Ax {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "saas_lynx_optimization_switch", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
