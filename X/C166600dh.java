package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flow_wait_plugin_installed_downgrade")
/* renamed from: X.00dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C166600dh {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "flow_wait_plugin_installed_downgrade", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
