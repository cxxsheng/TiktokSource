package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_commodity_sticky_optimize")
/* renamed from: X.015G, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015G {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "search_commodity_sticky_optimize", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
