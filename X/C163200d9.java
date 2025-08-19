package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_add_prop_apply_memory_info")
/* renamed from: X.00d9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C163200d9 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_add_prop_apply_memory_info", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
