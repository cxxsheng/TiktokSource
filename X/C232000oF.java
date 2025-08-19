package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("bottom_tab_dot_helper_opt_enable")
/* renamed from: X.00oF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C232000oF {
    @JvmStatic
    public static final boolean LIZ() {
        if (C2319031FjG.LJ()) {
            return true;
        }
        return ABManager.getInstance().getBooleanValue(true, "bottom_tab_dot_helper_opt_enable", 31744, false);
    }
}
