package X;

import com.bytedance.ies.abmock.ABManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.016i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3213016i {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "full_screen_body_ahead_load_lynx_count", 31744, 0) > 0 || ABManager.getInstance().getIntValue(true, "half_screen_body_ahead_load_lynx_count", 31744, 0) > 0 || ABManager.getInstance().getIntValue(true, "footer_enable_ahead_load", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
