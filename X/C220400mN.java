package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_search_filter_not_clear")
/* renamed from: X.00mN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C220400mN {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_filter_not_clear", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
