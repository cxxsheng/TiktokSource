package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_normal_back_to_sug")
/* renamed from: X.0gFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162840gFz {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (ABManager.getInstance().getIntValue(true, "search_normal_back_to_sug", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (ABManager.getInstance().getIntValue(true, "search_normal_back_to_sug", 31744, 0) == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if (!z && !z2) {
            z3 = false;
        }
        LIZJ = z3;
    }
}
