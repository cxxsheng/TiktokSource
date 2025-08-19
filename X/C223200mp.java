package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ug_donation_trigger_optimize_exp")
/* renamed from: X.00mp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C223200mp {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ug_donation_trigger_optimize_exp", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
