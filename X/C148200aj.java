package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("account_update_user_info_opt")
/* renamed from: X.00aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C148200aj {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "account_update_user_info_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
