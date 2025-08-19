package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("favorite_tab_optimization_type")
/* renamed from: X.10O2, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10O2 {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "favorite_tab_optimization_type", 31744, 0);
        LIZ = intValue;
        if (intValue == 0 || !C19274310Ly.LIZ()) {
            z = false;
        }
        LIZIZ = z;
    }
}
