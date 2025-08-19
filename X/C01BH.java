package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("client_portrait_center_switch")
/* renamed from: X.01BH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BH {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "client_portrait_center_switch", 31744, true);
    }
}
