package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_search_snapboost_boot_finish")
/* renamed from: X.00cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C159400cX {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ecom_search_snapboost_boot_finish", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
