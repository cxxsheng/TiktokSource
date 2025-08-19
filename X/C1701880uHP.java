package X;

import android.app.Activity;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.api.IRelatedVideoActivityCallBack;
import com.ss.android.ugc.aweme.experiment.RelatedVideoEnterAnimDuration;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.model.router.LongVideoRelatedParams;
import com.ss.android.ugc.aweme.model.router.RelatedAnimationType;
import com.ss.android.ugc.aweme.model.router.RelatedVideoEnterPlayerParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoPlaySharedInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701880uHP {
    public static final void LIZ(FragmentActivity context, VideoItemParams videoItemParams, boolean z, boolean z2, IRelatedVideoActivityCallBack iRelatedVideoActivityCallBack) {
        String secUid;
        String str;
        RelatedAnimationType relatedAnimationType;
        IPlayerManager iPlayerManagerLJIIJ;
        IFeedViewHolder currentViewHolderP;
        IFeedPlayerView feedPlayerView;
        FeedPlayerContext feedPlayerContext;
        WindowManager windowManager;
        Display defaultDisplay;
        int rotation;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        String aid = aweme.getAid();
        if (aid == null) {
            return;
        }
        String str2 = "homepage_hot";
        if (!Intrinsics.areEqual("homepage_hot", videoItemParams.getEventType())) {
            str2 = "personal_homepage_like";
        }
        User author = aweme.getAuthor();
        String str3 = "";
        if (author == null || (secUid = author.getSecUid()) == null) {
            secUid = "";
        }
        Intrinsics.checkNotNull(aweme);
        if (StringUtilsKt.isNonNullOrEmpty(aweme.libfinsertTaskId)) {
            str = "feed_card_force";
        } else if (StringUtilsKt.isNonNullOrEmpty(aweme.boostHistoryId)) {
            str = "feed_card_boost";
        } else {
            str = "feed_card_nature";
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("entrance", str);
        String aid2 = aweme.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        pairArr[1] = TuplesKt.to("parent_group_id", aid2);
        String authorUid = aweme.getAuthorUid();
        if (authorUid != null) {
            str3 = authorUid;
        }
        pairArr[2] = TuplesKt.to("parent_author_id", str3);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        RelatedVideoEnterPlayerParams relatedVideoEnterPlayerParams = new RelatedVideoEnterPlayerParams();
        if (!z2 && !C1692800u2l.LIZJ(aweme) && ((!C1DW4.LIZIZ.LIZIZ() || !(context instanceof Activity) || (windowManager = context.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null || ((rotation = defaultDisplay.getRotation()) != 1 && rotation != 3)) && !C09DP.LIZ(aweme))) {
            RelatedVideoPlaySharedInfo relatedVideoPlaySharedInfo = new RelatedVideoPlaySharedInfo();
            relatedVideoPlaySharedInfo.setAid(aid);
            relatedVideoPlaySharedInfo.setHighlightItemId(C1695730u7U.LJJIIJ(aweme));
            relatedVideoEnterPlayerParams.setPlayInfo(relatedVideoPlaySharedInfo);
            RelatedVideoEnterPlayerParams.Companion companion = RelatedVideoEnterPlayerParams.Companion;
            InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
            View videoView = null;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ();
            } else {
                iPlayerManagerLJIIJ = null;
            }
            companion.setSharedPlayer(iPlayerManagerLJIIJ);
            InterfaceC1659530tB6 interfaceC1659530tB62 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB62 != null && (currentViewHolderP = interfaceC1659530tB62.getCurrentViewHolderP()) != null && (feedPlayerView = currentViewHolderP.getFeedPlayerView()) != null) {
                videoView = feedPlayerView.getVideoView();
            }
            relatedVideoEnterPlayerParams.setOuterSurfaceConfig(RelatedVideoEnterPlayerParams.Companion.LIZ(videoView, ((Number) RelatedVideoEnterAnimDuration.LIZ.getValue()).longValue(), 150L, 0));
        }
        String str4 = "0";
        String str5 = ProfileManager.VERSION;
        if (!z && !z2) {
            str5 = "0";
        } else if (z2) {
            str4 = ProfileManager.VERSION;
        }
        LongVideoRelatedParams longVideoRelatedParams = new LongVideoRelatedParams(str5, str4, null, null, null, Boolean.FALSE, null, null);
        RelatedAnimationType.Companion.getClass();
        IRelatedVideoService.Companion.get().LJJIJIL();
        if (C21571819Np.LIZ.LJFF()) {
            relatedAnimationType = RelatedAnimationType.PAGE_COMPLEX;
        } else {
            relatedAnimationType = RelatedAnimationType.SCALE_IN_FADE_OUT;
        }
        C1700180uEf.LIZIZ(new RelatedVideoEnterParams(aid, null, "long_video", str2, secUid, "", aid, "related", relatedVideoEnterPlayerParams, "0", "format_feed_holder", 65, mapMapOf, -1, null, null, longVideoRelatedParams, new RelatedVideoExtraParams(relatedAnimationType, 0, null, ""), null, null), context, iRelatedVideoActivityCallBack);
    }
}
