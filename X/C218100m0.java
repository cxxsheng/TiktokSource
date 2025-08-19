package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_gold_ecom_qpon_bonus")
/* renamed from: X.00m0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C218100m0 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_gold_ecom_qpon_bonus", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
