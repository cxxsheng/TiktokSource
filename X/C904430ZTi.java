package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_inner_push_preview_opt")
/* renamed from: X.0ZTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904430ZTi {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "live_inner_push_preview_opt", 31744, 0) == 1 || LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "live_inner_push_preview_opt", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
