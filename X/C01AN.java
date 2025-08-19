package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_account_credential_guide")
/* renamed from: X.01AN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AN {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_account_credential_guide", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
