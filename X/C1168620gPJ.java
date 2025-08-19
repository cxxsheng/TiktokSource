package X;

import android.content.Context;
import com.ss.android.ugc.aweme.search.abtest.experiment.CrossDeviceSearchHistoryExperiment;
import com.ss.android.ugc.aweme.search.helper.GuessSearchSwitchHelper;

/* renamed from: X.0gPJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168620gPJ {
    public static final boolean LIZ(Context context) {
        if (CrossDeviceSearchHistoryExperiment.LIZ()) {
            return false;
        }
        if (!C1168140gOX.LJIIJ(context) && !C1168140gOX.LJI(context)) {
            return false;
        }
        return GuessSearchSwitchHelper.LIZ();
    }
}
