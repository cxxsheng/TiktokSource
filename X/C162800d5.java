package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_record_effect_super_resolution")
/* renamed from: X.00d5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C162800d5 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_record_effect_super_resolution", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
