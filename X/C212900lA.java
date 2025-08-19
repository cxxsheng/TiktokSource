package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_life_service_poi_mall_diamond_refresh_opt")
/* renamed from: X.00lA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C212900lA {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "nearby_life_service_poi_mall_diamond_refresh_opt", 31744, 0) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
