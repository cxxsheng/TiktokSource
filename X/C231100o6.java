package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("manual_btm_chaining_enabled")
/* renamed from: X.00o6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C231100o6 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "manual_btm_chaining_enabled", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
