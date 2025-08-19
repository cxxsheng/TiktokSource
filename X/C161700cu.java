package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_search_filter_need_force_update")
/* renamed from: X.00cu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C161700cu {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_filter_need_force_update", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
