package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("gov_category_side_bar_enabled")
/* renamed from: X.086l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21052086l {
    public static final boolean LIZ;
    public static final String LIZIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "gov_category_side_bar_enabled", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
        LIZIZ = "gov_category_side_bar_enabled";
    }
}
