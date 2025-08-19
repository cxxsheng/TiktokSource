package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flow_init_when_plugin_ready")
/* renamed from: X.00de, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C166300de {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "flow_init_when_plugin_ready", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
