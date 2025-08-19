package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("teenager_protection_add_time_management")
/* renamed from: X.012W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C012W {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "teenager_protection_add_time_management", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
