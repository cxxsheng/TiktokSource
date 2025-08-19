package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("placeholder_update_by_native")
/* renamed from: X.00ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C210100ki {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "placeholder_update_by_native", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
