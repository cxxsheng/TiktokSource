package X;

import com.bytedance.ies.beat.api.BeatId;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FansRecommendVisibilityGuideSettings;
import com.ss.android.ugc.aweme.feed.recommend.freq.AbsFansRecommendVisibilityGuideBeat;

@BeatId("fans_recommend_visibility_snack_bar_beat")
/* renamed from: X.1D3K, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D3K extends AbsFansRecommendVisibilityGuideBeat {
    public static final C1D3K LJII = new C1D3K();

    @Override // com.ss.android.ugc.aweme.feed.recommend.freq.AbsFansRecommendVisibilityGuideBeat
    public final int LJ() {
        C18FJ c18fjLIZIZ = FansRecommendVisibilityGuideSettings.LIZ().LIZIZ();
        if (c18fjLIZIZ != null) {
            return c18fjLIZIZ.LIZ();
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.freq.AbsFansRecommendVisibilityGuideBeat
    public final int LJFF() {
        C18FJ c18fjLIZIZ = FansRecommendVisibilityGuideSettings.LIZ().LIZIZ();
        if (c18fjLIZIZ != null) {
            return c18fjLIZIZ.LIZIZ();
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.freq.AbsFansRecommendVisibilityGuideBeat
    public final long LJI() {
        int iLIZJ;
        C18FJ c18fjLIZIZ = FansRecommendVisibilityGuideSettings.LIZ().LIZIZ();
        if (c18fjLIZIZ != null) {
            iLIZJ = c18fjLIZIZ.LIZJ();
        } else {
            iLIZJ = 24;
        }
        return iLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.freq.AbsFansRecommendVisibilityGuideBeat
    public final int LJII() {
        C18FJ c18fjLIZIZ = FansRecommendVisibilityGuideSettings.LIZ().LIZIZ();
        if (c18fjLIZIZ != null) {
            return c18fjLIZIZ.LIZLLL();
        }
        return 3;
    }
}
