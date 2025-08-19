package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_ai_search_mask")
/* renamed from: X.0gWO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173010gWO {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_search_mask", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
