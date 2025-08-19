package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;

/* renamed from: X.0tBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659950tBm {
    public static final Fragment LIZ(CommonHorizonParams commonHorizonParams) {
        if (commonHorizonParams == null) {
            return null;
        }
        if (ViewLeakFixV3.LIZ() && commonHorizonParams.LIZIZ().LJJJ == HorizonEnterFrom.FEED) {
            return commonHorizonParams.getFeedItemFragment();
        }
        return commonHorizonParams.getFragment();
    }

    public static final LifecycleOwner LIZIZ(CommonHorizonParams commonHorizonParams) {
        if (commonHorizonParams == null) {
            return null;
        }
        if (ViewLeakFixV3.LIZ() && commonHorizonParams.LIZIZ().LJJJ == HorizonEnterFrom.FEED) {
            return commonHorizonParams.LIZ;
        }
        return commonHorizonParams.getFragment();
    }
}
