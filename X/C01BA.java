package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("jank_opt_show_notice")
/* renamed from: X.01BA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BA {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "jank_opt_show_notice", 31744, false);
    }
}
