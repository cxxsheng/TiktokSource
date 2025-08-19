package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("prefix_onboarding_panel_screen_type")
/* renamed from: X.0WUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828230WUg {
    public static boolean LIZ() {
        if (!C8284035j.LIZ() || 1 != ABManager.getInstance().getIntValue(true, "prefix_onboarding_panel_screen_type", 31744, 0)) {
            return false;
        }
        return true;
    }
}
