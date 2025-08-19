package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_root_top_area_hotspot_optimization_enabled")
/* renamed from: X.00kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C211800kz {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_root_top_area_hotspot_optimization_enabled", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
