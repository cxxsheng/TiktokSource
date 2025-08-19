package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("poi_search_filter_optimization_enabled")
/* renamed from: X.00fJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C176600fJ {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "poi_search_filter_optimization_enabled", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
