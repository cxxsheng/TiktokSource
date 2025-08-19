package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_intermediate_life_gs_performance_opt")
/* renamed from: X.018j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3266018j {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_intermediate_life_gs_performance_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
