package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_feed_degradation")
/* renamed from: X.0blU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990170blU {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "nearby_feed_degradation", 31744, 0);
        LIZ = intValue;
        if (intValue < 1) {
            z = false;
        }
        LIZIZ = z;
    }
}
