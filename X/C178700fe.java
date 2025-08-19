package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_ai_bottom_tab_click_preload")
/* renamed from: X.00fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C178700fe {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_ai_bottom_tab_click_preload", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
