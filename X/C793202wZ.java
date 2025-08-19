package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("offline_active_cache_enable")
/* renamed from: X.02wZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C793202wZ {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "offline_active_cache_enable", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
