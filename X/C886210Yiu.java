package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.rank.api.search.ab.AdSearchPitayaReRankClientAB;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AlignMultiColumnSubTypeExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.settings.SearchFixColumnTypeSettings;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Yiu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886210Yiu {
    @JvmStatic
    public static boolean LIZ(Context context) {
        if (LIZIZ(context) != null && MixMultiColumnExperiment.LIZIZ && !AdSearchPitayaReRankClientAB.LIZ().LIZJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static MultiColumnViewModel LIZIZ(Context context) {
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        return (MultiColumnViewModel) ViewModelProviders.of((FragmentActivity) context).get(MultiColumnViewModel.class);
    }

    public static Integer LIZLLL(Context context) {
        Integer numValueOf;
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        MultiColumnViewModel multiColumnViewModelLIZIZ = LIZIZ(context);
        if (multiColumnViewModelLIZIZ != null && (nextLiveDataFl1 = multiColumnViewModelLIZIZ.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null) {
            numValueOf = Integer.valueOf(value.LIZ);
        } else {
            numValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getNextGeneralSearchMultiColumnCount] result:");
        sb.append(numValueOf);
        C1181120gjT.LIZ("MultiColumnViewModel", StringBuilderCache.release(sb));
        return numValueOf;
    }

    @JvmStatic
    public static String LIZJ(SearchMixFeed searchMixFeed, MultiColumnViewModel multiColumnViewModel) {
        if (AlignMultiColumnSubTypeExperiment.LIZ()) {
            if (searchMixFeed != null && C0YQR.LIZJ(searchMixFeed, multiColumnViewModel)) {
                return "dual";
            }
            return "single";
        }
        if (SearchFixColumnTypeSettings.LIZ() && !MixMultiColumnExperiment.LIZIZ) {
            return "";
        }
        if (multiColumnViewModel == null || multiColumnViewModel.al1() != 1) {
            return "dual";
        }
        return "single";
    }
}
