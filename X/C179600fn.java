package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_search_snapboost")
/* renamed from: X.00fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C179600fn {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ecom_search_snapboost", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
