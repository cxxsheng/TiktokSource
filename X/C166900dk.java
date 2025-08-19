package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("bdx_bridge_intercept_json_opt")
/* renamed from: X.00dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C166900dk {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bdx_bridge_intercept_json_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
