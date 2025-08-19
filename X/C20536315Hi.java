package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("push_banner_opt_ui_strategy")
/* renamed from: X.15Hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20536315Hi {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        int intValue;
        int intValue2 = ABManager.getInstance().getIntValue(true, "push_banner_opt_ui_strategy", 31744, 0);
        if (1 == intValue2 || 3 == intValue2 || 2 == (intValue = ABManager.getInstance().getIntValue(true, "push_banner_opt_ui_strategy", 31744, 0)) || 3 == intValue) {
            return true;
        }
        return false;
    }
}
