package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("alien_card_monitor_async_opt")
/* renamed from: X.00mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C220700mQ {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "alien_card_monitor_async_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
