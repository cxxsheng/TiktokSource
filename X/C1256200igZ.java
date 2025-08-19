package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("fresco_fade_duration_disable_ab")
/* renamed from: X.0igZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256200igZ {
    public static Boolean LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        Boolean bool = LIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "fresco_fade_duration_disable_ab", 31744, 0);
        if (intValue != 1) {
            if (intValue != 2) {
                z = false;
            }
        } else {
            z = C1256180igX.LIZ;
        }
        LIZ = Boolean.valueOf(z);
        return z;
    }
}
