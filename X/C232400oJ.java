package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ug_flow_auth_enable")
/* renamed from: X.00oJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C232400oJ {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "ug_flow_auth_enable", 31744, true);
    }
}
