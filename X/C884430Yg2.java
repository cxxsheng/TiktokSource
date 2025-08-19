package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_poi_auth_bar_type")
/* renamed from: X.0Yg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884430Yg2 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_poi_auth_bar_type", 31744, 2);
        if (intValue == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (intValue != 2) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
