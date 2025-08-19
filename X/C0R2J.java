package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("rapid_tool_theme_version")
/* renamed from: X.0R2J, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R2J {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "rapid_tool_theme_version", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
