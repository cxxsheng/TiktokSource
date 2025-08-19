package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("use_location_system_page_float_guide")
/* renamed from: X.00ca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C159700ca {
    public static final boolean LIZ;

    static {
        new C159700ca();
        LIZ = ABManager.getInstance().getBooleanValue(true, "use_location_system_page_float_guide", 31744, false);
    }
}
