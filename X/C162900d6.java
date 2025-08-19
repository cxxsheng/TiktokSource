package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_update_bd_file_on_apply_filter")
/* renamed from: X.00d6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C162900d6 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_update_bd_file_on_apply_filter", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
