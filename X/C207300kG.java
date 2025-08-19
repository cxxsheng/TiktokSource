package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("profile_tab_refresh_fix")
/* renamed from: X.00kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C207300kG {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "profile_tab_refresh_fix", 31744, false);
    }
}
