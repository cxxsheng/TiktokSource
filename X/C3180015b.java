package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("cold_start_vv_level_source_ab")
/* renamed from: X.015b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3180015b {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static boolean LIZ() {
        if (!LIZ) {
            LIZIZ = ABManager.getInstance().getBooleanValue(true, "cold_start_vv_level_source_ab", 31744, false);
            LIZ = true;
        }
        return LIZIZ;
    }
}
