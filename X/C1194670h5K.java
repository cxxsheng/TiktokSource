package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_vision_image_text_search_enable")
/* renamed from: X.0h5K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194670h5K {
    public static final int LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_vision_image_text_search_enable", 31744, 0);
        LIZ = intValue;
        if (intValue == 3) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (intValue == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (intValue == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL = z3;
        if (intValue == 0) {
            z4 = false;
        }
        LJ = z4;
    }
}
