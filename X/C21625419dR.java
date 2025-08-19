package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.experiment.DySelectAnchorAndLabelFrequencyControlExp;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorLogOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19dR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21625419dR {
    public static final int LIZ(QModel qModel, QUIModuleBusinessScene businessScene) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        FeedComponentHideCtrl feedComponentHideCtrl;
        Aweme aweme2;
        Aweme aweme3;
        FeedComponentHideCtrl feedComponentHideCtrl2;
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        String aid = null;
        if (!FeedAnchorLogOpt.LIZ() && (qModel instanceof VideoItemParams)) {
            if (businessScene == QUIModuleBusinessScene.FEED) {
                VideoItemParams videoItemParams2 = (VideoItemParams) qModel;
                if (Intrinsics.areEqual("homepage_hot", videoItemParams2.getEventType()) && (aweme3 = videoItemParams2.getAweme()) != null && (feedComponentHideCtrl2 = aweme3.feedComponentHideCtrl) != null && feedComponentHideCtrl2.hideAnchor) {
                    PoiMobServiceImpl.LJJIJIL().LJJIJIIJI(videoItemParams2.getEventType(), 1010, videoItemParams2.getAweme(), "FeedAnchorModule.entryVisibility");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    Aweme aweme4 = videoItemParams2.getAweme();
                    if (aweme4 != null) {
                        aid = aweme4.getAid();
                    }
                    sb.append(aid);
                    sb.append("]:anchor is hide by feed hide control");
                    C18C4.LIZ(StringBuilderCache.release(sb));
                    CommonAnchorStruct commonAnchorStruct = videoItemParams2.getAweme().commonAnchor;
                    if (commonAnchorStruct != null && commonAnchorStruct.basicInfo != null) {
                        C1080250e6m.LJ(videoItemParams2, "homepage_hot_hideAnchor_is_true_v1", true, businessScene);
                    }
                    return 8;
                }
            }
            if (businessScene == QUIModuleBusinessScene.FEED) {
                VideoItemParams videoItemParams3 = (VideoItemParams) qModel;
                if (C1697760uAl.LIZIZ.LJIILJJIL(videoItemParams3.getAweme()) || C1694520u5X.LIZIZ.LJIIJJI(videoItemParams3.getAweme()) || C1691500u0f.LIZIZ.LJIILIIL(videoItemParams3.getAweme()) || C1692490u2G.LIZIZ.LJIIIZ(videoItemParams3.getAweme()) || ((aweme2 = videoItemParams3.getAweme()) != null && C1693080u3D.LJIIJ(aweme2))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    Aweme aweme5 = videoItemParams3.getAweme();
                    if (aweme5 != null) {
                        aid = aweme5.getAid();
                    }
                    sb2.append(aid);
                    sb2.append("]:anchor is hide by pay video");
                    C18C4.LIZ(StringBuilderCache.release(sb2));
                    CommonAnchorStruct commonAnchorStruct2 = videoItemParams3.getAweme().commonAnchor;
                    if (commonAnchorStruct2 != null && commonAnchorStruct2.basicInfo != null) {
                        C1080250e6m.LJ(videoItemParams3, "feed_is_pay_video_v1", true, businessScene);
                    }
                    return 8;
                }
            }
            VideoItemParams videoItemParams4 = (VideoItemParams) qModel;
            if (videoItemParams4.LJJJJIZL()) {
                PoiMobServiceImpl.LJJIJIL().LJJIJIIJI(videoItemParams4.getEventType(), 1040, videoItemParams4.getAweme(), "FeedAnchorModule.entryVisibility");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('[');
                Aweme aweme6 = videoItemParams4.getAweme();
                if (aweme6 != null) {
                    aid = aweme6.getAid();
                }
                sb3.append(aid);
                sb3.append("]:anchor is hide by barrage mode");
                C18C4.LIZ(StringBuilderCache.release(sb3));
                CommonAnchorStruct commonAnchorStruct3 = videoItemParams4.getAweme().commonAnchor;
                if (commonAnchorStruct3 != null && commonAnchorStruct3.basicInfo != null) {
                    C1080250e6m.LJ(videoItemParams4, "is_barrage_mode_v1", true, businessScene);
                }
                return 8;
            }
            VideoItemParams videoItemParams5 = (VideoItemParams) qModel;
            if (Intrinsics.areEqual(videoItemParams5.getEventType(), "trending_page")) {
                IHotSpotFeedService.Companion.getClass();
                if (C1331610keC.LIZIZ.isTrendingPageHideAnchor(videoItemParams5.getAweme())) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('[');
                    Aweme aweme7 = videoItemParams5.getAweme();
                    if (aweme7 != null) {
                        aid = aweme7.getAid();
                    }
                    sb4.append(aid);
                    sb4.append("]:anchor is hide by trending_page mode");
                    C18C4.LIZ(StringBuilderCache.release(sb4));
                    CommonAnchorStruct commonAnchorStruct4 = videoItemParams5.getAweme().commonAnchor;
                    if (commonAnchorStruct4 != null && commonAnchorStruct4.basicInfo != null) {
                        C1080250e6m.LJ(videoItemParams5, "trending_page_mode_v1", true, businessScene);
                    }
                    return 8;
                }
            }
        }
        QUIModuleBusinessScene qUIModuleBusinessScene = QUIModuleBusinessScene.FEED;
        if (businessScene == qUIModuleBusinessScene && (qModel instanceof VideoItemParams) && (aweme = (videoItemParams = (VideoItemParams) qModel).getAweme()) != null && (feedComponentHideCtrl = aweme.feedComponentHideCtrl) != null && feedComponentHideCtrl.useCommonAnchor) {
            videoItemParams.getAweme();
            C1080250e6m.LJ(videoItemParams, "use_common_anchor_is_true", true, businessScene);
            return 8;
        }
        if (businessScene == qUIModuleBusinessScene && C21625319dQ.LIZJ(qModel, businessScene, false)) {
            C21641219fz.LJ("[anchor v1 gone]FeedAnchorFrameworkVisibilityManager == true");
            return 8;
        }
        if (qModel instanceof VideoItemParams) {
            C20027913Hu c20027913Hu = DySelectAnchorAndLabelFrequencyControlExp.LIZ;
            VideoItemParams videoItemParams6 = (VideoItemParams) qModel;
            if (DySelectAnchorAndLabelFrequencyControlExp.LIZLLL(null, DySelectAnchorAndLabelFrequencyControlExp.LIZ(videoItemParams6.getAweme()), 1)) {
                Keva keva = C20027813Ht.LIZ;
                String eventType = videoItemParams6.getEventType();
                Aweme aweme8 = videoItemParams6.getAweme();
                if (aweme8 != null) {
                    aid = aweme8.getAid();
                }
                if (C20027813Ht.LIZJ(eventType, aid)) {
                    return 8;
                }
            }
        }
        return 0;
    }
}
