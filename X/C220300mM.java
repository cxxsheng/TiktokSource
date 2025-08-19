package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("poi_ugc_rate_list_vh_optimize")
/* renamed from: X.00mM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C220300mM {
    public static final int LIZ;

    static {
        ABManager aBManager = ABManager.getInstance();
        int intValue = 0;
        if (aBManager != null) {
            intValue = aBManager.getIntValue(true, "poi_ugc_rate_list_vh_optimize", 31744, 0);
        }
        LIZ = intValue;
    }
}
