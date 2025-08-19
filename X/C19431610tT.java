package X;

import com.bytedance.ies.beat.api.BeatId;
import com.ss.android.ugc.aweme.mate.beat.AbsProfileMateEntranceGuideBeat;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.social.relation.experiment.ProfileMateEntranceGuideConfigSettings;

@BeatId("profile_mate_entrance_guide_beat_mutual")
/* renamed from: X.10tT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19431610tT extends AbsProfileMateEntranceGuideBeat {
    public static final C19431610tT LJFF = new C19431610tT();

    @Override // com.ss.android.ugc.aweme.mate.beat.AbsProfileMateEntranceGuideBeat
    public final int LJ() {
        C19431410tR c19431410tRLIZIZ = ProfileMateEntranceGuideConfigSettings.LIZ().LIZIZ();
        if (c19431410tRLIZIZ != null) {
            return c19431410tRLIZIZ.LIZLLL();
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.mate.beat.AbsProfileMateEntranceGuideBeat
    public final long LJFF() {
        int iLIZJ;
        C19431410tR c19431410tRLIZIZ = ProfileMateEntranceGuideConfigSettings.LIZ().LIZIZ();
        if (c19431410tRLIZIZ != null) {
            iLIZJ = c19431410tRLIZIZ.LIZJ();
        } else {
            iLIZJ = UserPublishActiveness.INVALID_VALUE;
        }
        return iLIZJ;
    }
}
