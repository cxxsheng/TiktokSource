package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_ai_input_modifiedUI_enabled")
/* renamed from: X.08RM, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08RM {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "search_ai_input_modifiedUI_enabled", 31744, 0);

    public static boolean LIZ() {
        if (LIZ == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (LIZ == 3) {
            return true;
        }
        return false;
    }
}
