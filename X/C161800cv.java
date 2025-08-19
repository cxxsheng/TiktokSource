package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_commodity_trigger_loadmore")
/* renamed from: X.00cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C161800cv {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_commodity_trigger_loadmore", 31744, 0) < 1) {
            z = false;
        }
        LIZ = z;
    }
}
