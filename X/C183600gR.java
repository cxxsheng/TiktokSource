package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_preview_tab_clean_anim_switch")
/* renamed from: X.00gR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C183600gR {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "live_preview_tab_clean_anim_switch", 31744, false)) {
            return true;
        }
        return false;
    }
}
