package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("history_layout_filter_switch")
/* renamed from: X.00n8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C225100n8 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "history_layout_filter_switch", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
