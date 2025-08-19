package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("offline_active_cache_perf_opt2")
/* renamed from: X.05nD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1499605nD {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C793202wZ.LIZ && ABManager.getInstance().getIntValue(true, "offline_active_cache_perf_opt2", 31744, 0) == 1) {
            z = true;
        }
        LIZ = z;
    }
}
