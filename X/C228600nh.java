package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_poi_fix_hint_wrong_multiplexed")
/* renamed from: X.00nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C228600nh {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_poi_fix_hint_wrong_multiplexed", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
