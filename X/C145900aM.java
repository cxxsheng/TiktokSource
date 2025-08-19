package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ug_donation_with_widget_active_exp")
/* renamed from: X.00aM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C145900aM {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ug_donation_with_widget_active_exp", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
