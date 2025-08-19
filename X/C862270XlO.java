package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_header_component_video")
/* renamed from: X.0XlO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862270XlO {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (ABManager.getInstance().getIntValue(true, "search_header_component_video", 31744, 0) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (z && C862290XlQ.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if (!z || !C861410Xk0.LIZ) {
            z3 = false;
        }
        LIZJ = z3;
    }
}
