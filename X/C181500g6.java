package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("poi_fps_opt_hardware_opt")
/* renamed from: X.00g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C181500g6 {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "poi_fps_opt_hardware_opt", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
