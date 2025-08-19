package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ug_donation_with_active_optimize_exp")
/* renamed from: X.00du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C167900du {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ug_donation_with_active_optimize_exp", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
