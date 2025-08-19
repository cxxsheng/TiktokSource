package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;

@ABKey("search_pad_multi_opt_v3")
/* renamed from: X.01on, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C490201on {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_pad_multi_opt_v3", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }

    public static boolean LIZ() {
        if (LIZ && C1211300hW9.LIZLLL() && SearchAutoMultiColumnExperiment.LIZ()) {
            return true;
        }
        return false;
    }
}
