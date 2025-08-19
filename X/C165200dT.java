package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flow_decoupling_entrance_and_plugin")
/* renamed from: X.00dT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C165200dT {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "flow_decoupling_entrance_and_plugin", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
