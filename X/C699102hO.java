package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;

@ABKey("looper_opt_ab")
/* renamed from: X.02hO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C699102hO {
    public static int LIZ;

    public static void LIZ() {
        Keva.getRepo("looper_opt_repo").storeInt("looper_opt_key", ABManager.getInstance().getIntValue(true, "looper_opt_ab", 31744, 0));
    }
}
