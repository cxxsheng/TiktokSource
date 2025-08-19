package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("sub_account_guide_set_password")
/* renamed from: X.00al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C148400al {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "sub_account_guide_set_password", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
