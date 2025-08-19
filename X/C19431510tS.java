package X;

import com.bytedance.ies.beat.api.BeatId;
import com.ss.android.ugc.aweme.mate.beat.AbsProfileMateEntranceGuideBeat;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.social.relation.experiment.ProfileMateEntranceGuideConfigSettings;

@BeatId("profile_mate_entrance_guide_beat_friend")
/* renamed from: X.10tS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19431510tS extends AbsProfileMateEntranceGuideBeat {
    public static final C19431510tS LJFF = new C19431510tS();

    @Override // com.ss.android.ugc.aweme.mate.beat.AbsProfileMateEntranceGuideBeat
    public final int LJ() {
        C19431410tR c19431410tRLIZ = ProfileMateEntranceGuideConfigSettings.LIZ().LIZ();
        if (c19431410tRLIZ != null) {
            return c19431410tRLIZ.LIZLLL();
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.mate.beat.AbsProfileMateEntranceGuideBeat
    public final long LJFF() {
        int iLIZJ;
        C19431410tR c19431410tRLIZ = ProfileMateEntranceGuideConfigSettings.LIZ().LIZ();
        if (c19431410tRLIZ != null) {
            iLIZJ = c19431410tRLIZ.LIZJ();
        } else {
            iLIZJ = UserPublishActiveness.INVALID_VALUE;
        }
        return iLIZJ;
    }
}
