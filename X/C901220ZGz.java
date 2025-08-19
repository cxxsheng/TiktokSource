package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ai_search_share")
/* renamed from: X.0ZGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901220ZGz {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ai_search_share", 31744, 1) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
