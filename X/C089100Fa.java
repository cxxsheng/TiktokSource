package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_stagger_cover_load_control")
/* renamed from: X.00Fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C089100Fa {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "search_stagger_cover_load_control", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
