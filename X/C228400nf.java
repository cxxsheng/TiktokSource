package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_gold_offline")
/* renamed from: X.00nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C228400nf {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_gold_offline", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
