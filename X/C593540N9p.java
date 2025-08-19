package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("mall_status_view_lazy_load")
/* renamed from: X.0N9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593540N9p {
    public static final C593540N9p LIZ = new C593540N9p();

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "mall_status_view_lazy_load", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
