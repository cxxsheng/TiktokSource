package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("related_search_bar_fix_exp")
/* renamed from: X.0uH2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701650uH2 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "related_search_bar_fix_exp", 31744, 3);
        if (intValue == 3) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (intValue == 1) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
