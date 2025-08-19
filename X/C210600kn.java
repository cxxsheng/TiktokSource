package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_trigger_refresh_monitor_opt")
/* renamed from: X.00kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C210600kn {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_trigger_refresh_monitor_opt", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
