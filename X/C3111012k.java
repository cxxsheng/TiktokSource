package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("progress_animation_curve_opt")
/* renamed from: X.012k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3111012k {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "progress_animation_curve_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
