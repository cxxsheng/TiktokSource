package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("disable_general_performance_opt_from_client")
/* renamed from: X.0gUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171890gUa {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_general_performance_opt_from_client", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
