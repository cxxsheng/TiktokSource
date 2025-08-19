package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_widget_broadcast_fix")
/* renamed from: X.00fC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C175900fC {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_widget_broadcast_fix", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
