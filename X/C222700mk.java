package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flow_plugin_load_ab")
/* renamed from: X.00mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C222700mk {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flow_plugin_load_ab", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
