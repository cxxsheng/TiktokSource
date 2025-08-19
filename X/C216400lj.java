package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("social_count_control_opt")
/* renamed from: X.00lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C216400lj {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "social_count_control_opt", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
