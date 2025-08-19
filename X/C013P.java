package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("poi_search_bar_scroll_refresh_opt")
/* renamed from: X.013P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013P {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "poi_search_bar_scroll_refresh_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
