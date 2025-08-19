package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("following_list_cache_preload_opt")
/* renamed from: X.00cA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C157100cA {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "following_list_cache_preload_opt", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
