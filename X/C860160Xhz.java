package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_pad_multi_mode_fix")
/* renamed from: X.0Xhz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860160Xhz {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_pad_multi_mode_fix", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
