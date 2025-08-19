package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("offline_active_cache_favorite_enable")
/* renamed from: X.02xZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C799402xZ {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C793202wZ.LIZ && ABManager.getInstance().getIntValue(true, "offline_active_cache_favorite_enable", 31744, 0) == 1) {
            z = true;
        }
        LIZ = z;
    }
}
