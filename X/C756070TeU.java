package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("studio_save_local_opt_V2_ui")
/* renamed from: X.0TeU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756070TeU {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "studio_save_local_opt_V2_ui", 31744, false) && C0TA3.LIZ()) {
            return true;
        }
        return false;
    }
}
