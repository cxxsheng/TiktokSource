package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nearby_req_opt_config")
/* renamed from: X.0b31, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962600b31 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2;
        Integer numLIZ;
        Integer numLIZJ;
        Integer numLIZIZ;
        C959930ayi c959930ayi = (C959930ayi) ABManager.getInstance().getValueSafely(true, "nearby_req_opt_config", 31744, C959930ayi.class, new C959930ayi(0, 0, 0));
        boolean z3 = true;
        if (c959930ayi != null && (numLIZIZ = c959930ayi.LIZIZ()) != null && numLIZIZ.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (c959930ayi != null && (numLIZJ = c959930ayi.LIZJ()) != null && numLIZJ.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if (c959930ayi == null || (numLIZ = c959930ayi.LIZ()) == null || numLIZ.intValue() != 1) {
            z3 = false;
        }
        LIZJ = z3;
    }

    public static boolean LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (C415810GCa.LIZ[pageType.ordinal()] == 1) {
            return LIZJ;
        }
        return false;
    }
}
