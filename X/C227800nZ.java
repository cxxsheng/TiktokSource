package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_text_long_press_search")
/* renamed from: X.00nZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C227800nZ {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_text_long_press_search", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
