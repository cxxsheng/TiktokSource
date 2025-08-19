package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_search_enable_search_bar_slide")
/* renamed from: X.0gYR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174280gYR {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "ec_search_enable_search_bar_slide", 31744, false)) {
            return true;
        }
        return false;
    }
}
