package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("effect_info_memory_cache_config")
/* renamed from: X.0RPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699470RPa {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "effect_info_memory_cache_config", 31744, 0);
        if ((intValue & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if ((intValue & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if ((intValue & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZJ = z3;
        if ((intValue & 8) == 0) {
            z4 = false;
        }
        LIZLLL = z4;
    }
}
