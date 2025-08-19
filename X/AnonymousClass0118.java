package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("system_font_scale_classify")
/* renamed from: X.0118, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0118 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "system_font_scale_classify", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
