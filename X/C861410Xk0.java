package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;

@ABKey("search_mix_xigua_quick_strategy")
/* renamed from: X.0Xk0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861410Xk0 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_mix_xigua_quick_strategy", 31744, 1) == 0) {
            z = false;
        }
        LIZ = z;
    }

    public static boolean LIZ(Aweme aweme) {
        if (!LIZ || aweme == null || !aweme.isAwemeFromXiGua()) {
            return false;
        }
        return true;
    }
}
