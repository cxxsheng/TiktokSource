package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("studio_save_local_opt_share_panel_style")
/* renamed from: X.0TA3, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TA3 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "studio_save_local_opt_share_panel_style", 31744, 0) != 0) {
            return true;
        }
        return false;
    }
}
