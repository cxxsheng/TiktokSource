package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flow_silent_auth_not_expired_launch_enable")
/* renamed from: X.00dZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C165800dZ {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "flow_silent_auth_not_expired_launch_enable", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
