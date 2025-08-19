package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("disable_search_pre_layout_opt_in_low_memory")
/* renamed from: X.00n0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C224300n0 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_search_pre_layout_opt_in_low_memory", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
