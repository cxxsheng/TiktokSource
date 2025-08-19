package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;

@ABKey("search_round_corner_stroke")
/* renamed from: X.01hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C447701hw {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "search_round_corner_stroke", 31744, 1);

    public static boolean LIZ() {
        if (SearchAbPreloadExp.LIZIZ) {
            if (LIZ != 1) {
                return false;
            }
            return true;
        }
        if (ABManager.getInstance().getIntValue(true, "search_round_corner_stroke", 31744, 1) != 1) {
            return false;
        }
        return true;
    }
}
