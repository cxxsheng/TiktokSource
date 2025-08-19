package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("offline_active_cache_video_copy_opt")
/* renamed from: X.00eA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C169500eA {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "offline_active_cache_video_copy_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
