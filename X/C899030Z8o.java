package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_ui_quality_ambient_optimize")
/* renamed from: X.0Z8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899030Z8o {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "search_ui_quality_ambient_optimize", 31744, 0);

    public static boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
