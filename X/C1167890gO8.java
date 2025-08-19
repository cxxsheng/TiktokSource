package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_intermediate_gs_performance_opt")
/* renamed from: X.0gO8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167890gO8 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_intermediate_gs_performance_opt", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
