package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_diamond_priority_display")
/* renamed from: X.012N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C012N {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "nearby_diamond_priority_display", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
