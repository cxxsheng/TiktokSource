package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("studio_optim_sidebar_enable_opt_reorder")
/* renamed from: X.014x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3176014x {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "studio_optim_sidebar_enable_opt_reorder", 31744, false);
    }
}
