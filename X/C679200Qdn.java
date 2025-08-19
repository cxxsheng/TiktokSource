package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("record_memory_trim_config")
/* renamed from: X.0Qdn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679200Qdn {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "record_memory_trim_config", 31744, 0);
        if ((intValue & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if ((intValue & 2) == 0) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
