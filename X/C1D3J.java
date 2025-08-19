package X;

import com.bytedance.ies.beat.api.BeatId;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FansRecommendVisibilityGuideSettings;
import com.ss.android.ugc.aweme.feed.recommend.freq.AbsFansRecommendVisibilityGuideBeat;

@BeatId("fans_recommend_visibility_modified_icon_beat")
/* renamed from: X.1D3J, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D3J extends AbsFansRecommendVisibilityGuideBeat {
    public static final C1D3J LJII = new C1D3J();

    @Override // com.ss.android.ugc.aweme.feed.recommend.freq.AbsFansRecommendVisibilityGuideBeat
    public final int LJ() {
        return C2236131CXg.LIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.freq.AbsFansRecommendVisibilityGuideBeat
    public final int LJFF() {
        C18FI c18fiLIZ = FansRecommendVisibilityGuideSettings.LIZ().LIZ();
        if (c18fiLIZ != null) {
            return c18fiLIZ.LIZIZ();
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.freq.AbsFansRecommendVisibilityGuideBeat
    public final long LJI() {
        int iLIZJ;
        C18FI c18fiLIZ = FansRecommendVisibilityGuideSettings.LIZ().LIZ();
        if (c18fiLIZ != null) {
            iLIZJ = c18fiLIZ.LIZJ();
        } else {
            iLIZJ = 24;
        }
        return iLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.freq.AbsFansRecommendVisibilityGuideBeat
    public final int LJII() {
        C18FI c18fiLIZ = FansRecommendVisibilityGuideSettings.LIZ().LIZ();
        if (c18fiLIZ != null) {
            return c18fiLIZ.LIZLLL();
        }
        return 3;
    }
}
