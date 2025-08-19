package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_tab_landing_strategy")
/* renamed from: X.00ar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C149000ar {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "nearby_tab_landing_strategy", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
