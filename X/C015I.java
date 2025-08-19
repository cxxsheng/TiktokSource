package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("simple_filter_card")
/* renamed from: X.015I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015I {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "simple_filter_card", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
