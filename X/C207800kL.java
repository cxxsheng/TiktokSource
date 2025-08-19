package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("rapid_tool_theme_tab")
/* renamed from: X.00kL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C207800kL {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "rapid_tool_theme_tab", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
