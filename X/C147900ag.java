package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_sug_mob_opt")
/* renamed from: X.00ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C147900ag {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_sug_mob_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
