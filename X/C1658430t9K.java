package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import com.ss.android.ugc.playerkit.model.Config;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t9K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658430t9K {
    public static int LIZ;

    public static boolean LIZIZ(Aweme aweme) {
        if (!AwemeRawAdExtensions.LJIIJ(aweme) && !MemoriesAweme.Companion.isSubStory(aweme) && (C2319041FjH.LIZIZ.LJIILL(null, aweme) || C21629519e6.LJJJIL(aweme) || C21629519e6.LJJIFFI(aweme))) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Context context, Aweme aweme) {
        if (aweme == null || context == null || !C791502wI.LIZ()) {
            return false;
        }
        if (((Config.getInstance().isUseSurfaceView() || Config.getInstance().isUseSurfaceControl()) && Build.VERSION.SDK_INT < 24) || aweme.isLive() || aweme.getAwemeType() == 108 || aweme.getAwemeType() == -1 || aweme.isMeteor() || aweme.isProductCard() || aweme.getAwemeType() == 7000) {
            return false;
        }
        InterfaceC1668290tPE interfaceC1668290tPELJII = FeedLiveShareServiceImpl.LJIIL().LJII();
        if (((context instanceof Activity) && interfaceC1668290tPELJII.LLLIILIL((Activity) context) && (!interfaceC1668290tPELJII.LLLILZJ() || interfaceC1668290tPELJII.LLLIZZ(context))) || ComplianceServiceProvider.businessService().isGuestMode()) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(VideoItemParams videoItemParams, boolean z) {
        Aweme aweme;
        StoryGroupStruct storyGroup;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedViewPagerContext feedViewPagerContext;
        if (videoItemParams == null) {
            return false;
        }
        if ((z && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null && feedViewPagerContext.LJIIJ()) || (videoItemParams.fragment instanceof InterfaceC202564147r)) {
            return false;
        }
        if (videoItemParams.LJJJLL()) {
            if (MemoriesAweme.Companion.isSubStory(videoItemParams.getAweme())) {
                return false;
            }
            if ((videoItemParams.LJJJJI().getStoryGroup() instanceof MixGroupStruct) && !FamiliarFeedService.INSTANCE.isFeedMixAggregatedEnabled(videoItemParams.getEventType(), videoItemParams.LJJJJI()) && !PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIIZILJ(videoItemParams.LJJJJI())) {
                return false;
            }
            return true;
        }
        Aweme aweme2 = videoItemParams.getAweme();
        if (((aweme2 != null && aweme2.getAwemeType() == 133) || ((aweme = videoItemParams.getAweme()) != null && aweme.getAwemeType() == 136)) && !videoItemParams.LJIIJJI()) {
            return false;
        }
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 != null && aweme3.isAd() && Intrinsics.areEqual(C1659840tBb.LIZ(videoItemParams.getAweme(), videoItemParams.getEventType()), "mandatory_ad")) {
            return false;
        }
        Aweme aweme4 = videoItemParams.getAweme();
        if (aweme4 != null && AwemeAdRankUtilsKt.LIZIZ(aweme4) && Intrinsics.areEqual(CommonAdUtilsKt.LJIILJJIL(videoItemParams.getAweme()), Boolean.FALSE)) {
            return false;
        }
        Aweme aweme5 = videoItemParams.getAweme();
        if (aweme5 == null || aweme5.getAwemeType() != 68) {
            return true;
        }
        Aweme awemeLJJJJI = videoItemParams.LJJJJI();
        if (awemeLJJJJI != null) {
            storyGroup = awemeLJJJJI.getStoryGroup();
        } else {
            storyGroup = null;
        }
        if (storyGroup instanceof MixGroupStruct) {
            return FamiliarFeedService.INSTANCE.isFeedMixAggregatedEnabled(videoItemParams.getEventType(), videoItemParams.getAweme());
        }
        return LIZIZ(videoItemParams.getAweme());
    }
}
