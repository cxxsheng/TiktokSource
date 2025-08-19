package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("offline_mode_cache_clean_opt")
/* renamed from: X.0137, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0137 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "offline_mode_cache_clean_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
