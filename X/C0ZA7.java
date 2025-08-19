package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_item_animation")
/* renamed from: X.0ZA7, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZA7 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (ABManager.getInstance().getIntValue(true, "search_item_animation", 31744, 0) == 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (ABManager.getInstance().getIntValue(true, "search_item_animation", 31744, 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if (ABManager.getInstance().getIntValue(true, "search_item_animation", 31744, 0) != 2) {
            z3 = false;
        }
        LIZJ = z3;
    }
}
