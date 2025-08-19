package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_search_guide_slot_enabled")
/* renamed from: X.00mO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C220500mO {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_guide_slot_enabled", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
