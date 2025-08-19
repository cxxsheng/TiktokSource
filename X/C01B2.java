package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_challenge_detail_optimize")
/* renamed from: X.01B2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01B2 {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "live_challenge_detail_optimize", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
