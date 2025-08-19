package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_hiding_dynamic_tab")
/* renamed from: X.0Yfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884250Yfk {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "enable_hiding_dynamic_tab", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
