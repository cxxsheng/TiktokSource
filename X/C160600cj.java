package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("compilation_panel_gesture_opt")
/* renamed from: X.00cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C160600cj {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "compilation_panel_gesture_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
