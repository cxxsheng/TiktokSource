package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_get_region_cache_type")
/* renamed from: X.01A5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01A5 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "enable_get_region_cache_type", 31744, 0);
        if (intValue == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (intValue != 2) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
