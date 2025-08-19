package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_ai_tab_new_framework")
/* renamed from: X.01Vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C385601Vb {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_ai_tab_new_framework", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
