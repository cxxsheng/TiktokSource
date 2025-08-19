package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("speed_panel_switch_height")
/* renamed from: X.00bI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C151700bI {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "speed_panel_switch_height", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
