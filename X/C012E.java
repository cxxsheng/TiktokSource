package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("create_account_random_name")
/* renamed from: X.012E, reason: invalid class name */
/* loaded from: classes.dex */
public final class C012E {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "create_account_random_name", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
