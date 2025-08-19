package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_tab_show_skylight_v2")
/* renamed from: X.1CXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236211CXo {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        int intValue = ABManager.getInstance().getIntValue(true, "live_tab_show_skylight_v2", 31744, 0);
        if (intValue == 1 || intValue == 2) {
            return true;
        }
        return false;
    }
}
