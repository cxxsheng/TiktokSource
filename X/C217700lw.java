package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("progress_continue_animation_opt")
/* renamed from: X.00lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C217700lw {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "progress_continue_animation_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
