package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_new_basic_module_v2")
/* renamed from: X.00fH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C176400fH {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_new_basic_module_v2", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
