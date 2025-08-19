package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("lock_opt_screen_info")
/* renamed from: X.02fC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C685502fC {
    public static final boolean LIZ;

    static {
        boolean booleanValue = true;
        if (!C1IIL.LJ()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "lock_opt_screen_info", 31744, false);
        }
        LIZ = booleanValue;
    }
}
