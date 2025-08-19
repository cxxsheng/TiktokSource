package X;

import com.ss.android.ugc.aweme.abtest.FeedDescStableEntryExp;
import com.ss.android.ugc.aweme.abtest.FeedDescStableEntryTextExp;
import com.ss.android.ugc.aweme.abtest.FeedDescStableEntryTimeConfig;
import com.ss.android.ugc.aweme.abtest.FeedDescStableForbidEntrySettings;
import com.ss.android.ugc.aweme.abtest.InvalidVideoExperiment;
import com.ss.android.ugc.aweme.abtest.LongVideoDiggExperiment;
import com.ss.android.ugc.aweme.abtest.PageComplexTransitionAnimExp;
import com.ss.android.ugc.aweme.abtest.RVBarSingleListCoverRatioOpt;
import com.ss.android.ugc.aweme.abtest.RVChannelSingleListCoverRatioOpt;
import com.ss.android.ugc.aweme.abtest.RVOptForMediumChanTab;
import com.ss.android.ugc.aweme.abtest.RelatedVideoPlayerUseFixedHeight;
import com.ss.android.ugc.aweme.abtest.RelatedVideoVideoSameScreenFilter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21571819Np {
    public static final C21571819Np LIZ = new C21571819Np();

    public final boolean LIZ() {
        Lazy lazy = RVBarSingleListCoverRatioOpt.LIZ;
        return ((Boolean) RVBarSingleListCoverRatioOpt.LIZ.getValue()).booleanValue();
    }

    public final boolean LIZIZ() {
        Lazy lazy = RVChannelSingleListCoverRatioOpt.LIZ;
        return ((Boolean) RVChannelSingleListCoverRatioOpt.LIZ.getValue()).booleanValue();
    }

    public final boolean LIZJ() {
        Lazy lazy = InvalidVideoExperiment.LIZ;
        return ((Boolean) InvalidVideoExperiment.LIZ.getValue()).booleanValue();
    }

    public final boolean LIZLLL() {
        return ((Boolean) RVOptForMediumChanTab.LIZ.getValue()).booleanValue();
    }

    public final boolean LJFF() {
        Lazy lazy = PageComplexTransitionAnimExp.LIZ;
        return ((Boolean) PageComplexTransitionAnimExp.LIZ.getValue()).booleanValue();
    }

    public final String LJI() {
        Lazy lazy = FeedDescStableEntryTextExp.LIZ;
        String str = (String) FeedDescStableEntryTextExp.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-value>(...)");
        return str;
    }

    public final boolean LJII() {
        return ((Boolean) LongVideoDiggExperiment.LIZ.getValue()).booleanValue();
    }

    public final boolean LJIIIIZZ() {
        Lazy lazy = RelatedVideoPlayerUseFixedHeight.LIZ;
        return ((Boolean) RelatedVideoPlayerUseFixedHeight.LIZ.getValue()).booleanValue();
    }

    public final boolean LJIIL() {
        if (FeedDescStableEntryExp.LIZ() != 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIZ() {
        Lazy lazy = RelatedVideoVideoSameScreenFilter.LIZ;
        if (((Number) RelatedVideoVideoSameScreenFilter.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String[] strArr = FeedDescStableForbidEntrySettings.LIZ;
        return !ArraysKt___ArraysKt.contains((String[]) FeedDescStableForbidEntrySettings.LIZIZ.getValue(), eventType);
    }

    public final boolean LJIIJ(Aweme aweme) {
        int iLIZ;
        int duration;
        if (FeedDescStableEntryExp.LIZIZ(aweme) || (iLIZ = FeedDescStableEntryExp.LIZ()) == 0) {
            return false;
        }
        if (iLIZ != 1 && iLIZ != 2 && iLIZ != 3) {
            if (iLIZ != 4 && iLIZ != 5) {
                return false;
            }
            Video video = aweme.getVideo();
            if (video != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            if (duration <= ((FeedDescStableEntryTimeConfig.Config) FeedDescStableEntryTimeConfig.LIZIZ.getValue()).getVideoDuration() * 1000) {
                return false;
            }
        }
        return true;
    }

    public final boolean LJIILIIL(Aweme aweme) {
        int iLIZ;
        int duration;
        if (FeedDescStableEntryExp.LIZIZ(aweme) || (iLIZ = FeedDescStableEntryExp.LIZ()) == 0 || iLIZ == 1) {
            return false;
        }
        if (iLIZ != 2) {
            if (iLIZ == 3 || iLIZ != 4) {
                return false;
            }
            Video video = aweme.getVideo();
            if (video != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            if (duration <= ((FeedDescStableEntryTimeConfig.Config) FeedDescStableEntryTimeConfig.LIZIZ.getValue()).getVideoDuration() * 1000) {
                return false;
            }
        }
        return true;
    }

    public final boolean LJIIJJI(Aweme aweme) {
        int iLIZ;
        int duration;
        Lazy lazy = FeedDescStableEntryExp.LIZ;
        if (aweme == null || FeedDescStableEntryExp.LIZIZ(aweme) || (iLIZ = FeedDescStableEntryExp.LIZ()) == 0 || iLIZ == 1) {
            return false;
        }
        if (iLIZ != 2 && iLIZ != 3) {
            if (iLIZ != 4 && iLIZ != 5) {
                return false;
            }
            Video video = aweme.getVideo();
            if (video != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            if (duration <= ((FeedDescStableEntryTimeConfig.Config) FeedDescStableEntryTimeConfig.LIZIZ.getValue()).getVideoDuration() * 1000) {
                return false;
            }
        }
        return true;
    }
}
