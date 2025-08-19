package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_setting_degradation")
/* renamed from: X.0114, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0114 {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "nearby_setting_degradation", 31744, 0);
        LIZ = intValue;
        if (intValue < 1) {
            z = false;
        }
        LIZIZ = z;
    }
}
