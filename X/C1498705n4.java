package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("offline_active_cache_watch_later_enable")
/* renamed from: X.05n4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1498705n4 {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C793202wZ.LIZ && ABManager.getInstance().getIntValue(true, "offline_active_cache_watch_later_enable", 31744, 0) == 1) {
            z = true;
        }
        LIZ = z;
    }
}
