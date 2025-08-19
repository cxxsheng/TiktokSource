package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_net_retry_plan")
/* renamed from: X.0brT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993880brT {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "nearby_net_retry_plan", 31744, 0);
        if (intValue != 2 && intValue != 3) {
            z = false;
        } else {
            z = true;
        }
        LIZ = z;
        if (intValue != 1 && intValue != 3) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
