package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_preview_enter_smooth_animation_v2")
/* renamed from: X.0ZzP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921920ZzP {
    public static int LIZ() {
        return ABManager.getInstance().getIntValue(true, "live_preview_enter_smooth_animation_v2", 31744, 0);
    }

    public static long LIZIZ(boolean z) {
        if (LIZ() == 1) {
            if (z) {
                return 300L;
            }
            return 200L;
        }
        if (LIZ() == 2) {
            if (z) {
                return 300L;
            }
            return 200L;
        }
        LIZ();
        return 0L;
    }
}
