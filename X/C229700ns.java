package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_search_jato_opt")
/* renamed from: X.00ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C229700ns {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_jato_opt", 31744, 0) < 1) {
            z = false;
        }
        LIZ = z;
    }
}
