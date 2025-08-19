package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("sub_account_close_recommend")
/* renamed from: X.00ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C148800ap {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "sub_account_close_recommend", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
