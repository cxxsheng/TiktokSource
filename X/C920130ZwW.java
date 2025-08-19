package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_preview_cautious_interact_exp")
/* renamed from: X.0ZwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920130ZwW {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "live_preview_cautious_interact_exp", 31744, false) || !C916650Zqu.LIZ) {
            z = false;
        }
        LIZ = z;
    }
}
