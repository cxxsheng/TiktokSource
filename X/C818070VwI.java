package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ComponentInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.experiment.FeedLeftBottomViewStyleExp;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.eldermode.FeedElderModeHelper;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.share_fission.spi.ShareFissionFeedDefaultServiceImpl;
import com.ss.ugc.aweme.EcomNonCartComponentStruct;
import com.ss.ugc.aweme.RelatedMusicAnchorStruct;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.0VwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818070VwI {
    public static final /* synthetic */ int LIZ = 0;

    @Deprecated(message = "replace", replaceWith = @ReplaceWith(expression = "FeedMarqueeUtil.isMarqueeRealHide(params)", imports = {}))
    public static boolean LIZ(VideoItemParams videoItemParams) {
        if (LIZIZ(videoItemParams) == 8) {
            return true;
        }
        return false;
    }

    @Deprecated(message = "replace", replaceWith = @ReplaceWith(expression = "FeedMarqueeUtil.realVisibility(model)", imports = {}))
    public static int LIZIZ(VideoItemParams videoItemParams) {
        Aweme aweme;
        UrlModel playUrl;
        List<String> urlList;
        ComponentInfo componentInfo;
        ComponentInfo componentInfo2;
        Integer numValueOf = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (FeedElderModeHelper.LIZIZ) {
            return 8;
        }
        if (aweme != null && (componentInfo2 = aweme.componentInfo) != null && componentInfo2.hideMarquee) {
            return 8;
        }
        if ((aweme != null && (componentInfo = aweme.componentInfoV2) != null && componentInfo.hideMarquee) || PhotosService.LIZIZ.LJJIL(aweme) || C21629519e6.LJJIJL(aweme)) {
            return 8;
        }
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        if (interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJ(aweme)) {
            return 8;
        }
        if (FeedLeftBottomViewStyleExp.LIZ()) {
            if (C815120VrX.LIZ && aweme != null) {
                Music music = aweme.getMusic();
                if (music != null) {
                    if (music.getMusicStatus() != 0 && music.getPlayUrl() != null && (playUrl = music.getPlayUrl()) != null && playUrl.getUrlList() != null) {
                        UrlModel playUrl2 = music.getPlayUrl();
                        if (playUrl2 != null && (urlList = playUrl2.getUrlList()) != null) {
                            numValueOf = Integer.valueOf(urlList.size());
                        }
                        if (C0G0D.LJI(numValueOf) > 0) {
                        }
                    }
                }
                if (aweme != null) {
                    aweme.getMusic();
                    RelatedMusicAnchorStruct relatedMusicAnchorStruct = aweme.relatedMusicAnchor;
                    if (relatedMusicAnchorStruct != null) {
                        String str = relatedMusicAnchorStruct.type;
                        if (str != null && str.hashCode() == -1456307005) {
                            str.equals("luna_anchor_v2");
                        }
                    }
                }
            }
            return 8;
        }
        return 0;
    }

    public static int LIZJ(QModel qModel) {
        Aweme aweme;
        String eventType;
        String str;
        EcomNonCartComponentStruct ecomNonCartComponentStruct;
        String eventType2;
        VideoItemParams videoItemParams;
        VideoItemParams videoItemParams2;
        VideoItemParams videoItemParams3;
        VideoItemParams videoItemParams4;
        VideoItemParams videoItemParams5 = null;
        if (C8244033v.LIZ() && !C19452010wl.LIZIZ.LIZLLL().LJ() && (qModel instanceof VideoItemParams) && (videoItemParams4 = (VideoItemParams) qModel) != null && C8339037m.LIZ(videoItemParams4)) {
            return 8;
        }
        boolean z = qModel instanceof VideoItemParams;
        if (z && (videoItemParams3 = (VideoItemParams) qModel) != null) {
            aweme = videoItemParams3.getAweme();
        } else {
            aweme = null;
        }
        IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
        if (iGrowthShoppingServiceLJIL != null) {
            iGrowthShoppingServiceLJIL.LIZ();
        }
        IPlayletHelperService playletHelper = PlayletServiceProvider.INSTANCE.getPlayletHelper();
        if (z && (videoItemParams2 = (VideoItemParams) qModel) != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        if (playletHelper.LJIJJLI(eventType)) {
            return 8;
        }
        IShareFissionFeedService iShareFissionFeedServiceLIZ = ShareFissionFeedDefaultServiceImpl.LIZ();
        if (iShareFissionFeedServiceLIZ != null) {
            if (!z || (videoItemParams = (VideoItemParams) qModel) == null || (eventType2 = videoItemParams.getEventType()) == null) {
                eventType2 = "";
            }
            if (iShareFissionFeedServiceLIZ.isInShareFissionFeedPage(null, eventType2)) {
                return 8;
            }
        }
        if (AppContextManager.INSTANCE.isLegou()) {
            if (aweme != null && (ecomNonCartComponentStruct = aweme.ecomNonCartComponentStruct) != null) {
                str = ecomNonCartComponentStruct.rawData;
            } else {
                str = null;
            }
            if (AwemeRawAdExtensions.LJIIZILJ(str)) {
                LegouBizServiceDefault.LJJIJLIJ().LJJIIZ();
            }
        }
        if (z) {
            videoItemParams5 = (VideoItemParams) qModel;
        }
        return LIZIZ(videoItemParams5);
    }
}
