package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_collect_large_mode_compat")
/* renamed from: X.015N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015N {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "nearby_collect_large_mode_compat", 31744, false);
    }
}
