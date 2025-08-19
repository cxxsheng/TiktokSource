package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_scroll_delay_recycle_in_low_memory")
/* renamed from: X.00n1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C224400n1 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_scroll_delay_recycle_in_low_memory", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
