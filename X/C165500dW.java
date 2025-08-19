package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flow_silent_auth_cold_start_preload")
/* renamed from: X.00dW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C165500dW {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "flow_silent_auth_cold_start_preload", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
