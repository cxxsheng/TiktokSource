package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("vertical_view_pager_can_scroll_monitor")
/* renamed from: X.00c1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C156200c1 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "vertical_view_pager_can_scroll_monitor", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
