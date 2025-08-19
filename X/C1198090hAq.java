package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("photo_search_prefetch_opt")
/* renamed from: X.0hAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198090hAq {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "photo_search_prefetch_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
