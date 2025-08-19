package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("push_banner_opt_exit_strategy")
/* renamed from: X.15Hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20536215Hh {
    public static boolean LIZ() {
        if (!C20536315Hi.LIZ() || !ABManager.getInstance().getBooleanValue(true, "push_banner_opt_exit_strategy", 31744, false)) {
            return false;
        }
        return true;
    }
}
