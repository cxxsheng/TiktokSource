package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("image_cache_opt")
/* renamed from: X.0z3B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885260z3B {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "image_cache_opt", 31744, 0);
        if ((intValue & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if ((intValue & 2) != 2) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
