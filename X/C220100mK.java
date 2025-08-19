package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_visual_quick_sync")
/* renamed from: X.00mK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C220100mK {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_visual_quick_sync", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
