package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_query_prefix")
/* renamed from: X.00nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C228000nb {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_query_prefix", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
