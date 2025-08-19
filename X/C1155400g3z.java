package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_no_network_detect")
/* renamed from: X.0g3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155400g3z {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_no_network_detect", 31744, false)) {
            return true;
        }
        return false;
    }
}
