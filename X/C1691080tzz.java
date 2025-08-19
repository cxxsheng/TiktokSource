package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.ItemPreAccessChargeInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691080tzz extends AbstractC1691150u06 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691080tzz(IFeedBottomBtnAbility feedBottomActionAbility) {
        super(feedBottomActionAbility);
        Intrinsics.checkNotNullParameter(feedBottomActionAbility, "feedBottomActionAbility");
    }

    public final void LJ(String str) {
        String eventType;
        FeedParam feedParamLJJ;
        String eventType2;
        FeedParam feedParamLJJ2;
        String seriesId;
        String aid;
        long seriesCurrentEpisode;
        String seriesId2;
        FragmentActivity fragmentActivityActivity;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedParam feedParamP;
        VideoItemParams videoItemParams = this.c;
        String str2 = "";
        if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (feedParamP = interfaceC1659530tB6.getFeedParamP()) == null || (eventType = feedParamP.getEventType()) == null) {
            eventType = "";
        }
        FragmentActivity fragmentActivityActivity2 = null;
        String aid2 = null;
        if (!Intrinsics.areEqual(eventType, "playlet")) {
            PlayletVideoParam playletVideoParam = new PlayletVideoParam();
            Aweme aweme = this.b;
            if (aweme != null) {
                seriesId = aweme.getSeriesId();
            } else {
                seriesId = null;
            }
            playletVideoParam.setPlayletId(seriesId);
            playletVideoParam.setShowDialogPlayletList(false);
            playletVideoParam.setEnterMethod(UGCMonitor.TYPE_VIDEO);
            Aweme aweme2 = this.b;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            playletVideoParam.setAid(aid);
            playletVideoParam.setPopupSchema(str);
            playletVideoParam.setEventType(eventType);
            Aweme aweme3 = this.b;
            long seriesCurrentEpisode2 = 0;
            if (aweme3 != null) {
                seriesCurrentEpisode = aweme3.getSeriesCurrentEpisode();
            } else {
                seriesCurrentEpisode = 0;
            }
            playletVideoParam.setEnterEpisode(seriesCurrentEpisode);
            SeriesStructV2 seriesStructV2 = new SeriesStructV2();
            Aweme aweme4 = this.b;
            if (aweme4 != null) {
                seriesId2 = aweme4.getSeriesId();
            } else {
                seriesId2 = null;
            }
            seriesStructV2.seriesId = seriesId2;
            SeriesStatsStruct seriesStatsStruct = new SeriesStatsStruct();
            Aweme aweme5 = this.b;
            if (aweme5 != null) {
                seriesCurrentEpisode2 = aweme5.getSeriesCurrentEpisode();
            }
            seriesStatsStruct.currentEpisode = seriesCurrentEpisode2;
            seriesStructV2.stats = seriesStatsStruct;
            playletVideoParam.setSeriesInfo(seriesStructV2);
            IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
            QContext qContext = this.d;
            if (qContext != null) {
                fragmentActivityActivity = qContext.activity();
            } else {
                fragmentActivityActivity = null;
            }
            Aweme aweme6 = this.b;
            if (aweme6 != null) {
                aid2 = aweme6.getAid();
            }
            iPlayletActivityStartServiceActivity.startVideoPlayActivity(fragmentActivityActivity, playletVideoParam, aid2);
            return;
        }
        if (str != null) {
            Aweme aweme7 = this.b;
            VideoItemParams videoItemParams2 = this.c;
            if (videoItemParams2 != null) {
                feedParamLJJ = videoItemParams2.LJJ();
            } else {
                feedParamLJJ = null;
            }
            Map<String, String> mapLIZIZ = C1691380u0T.LJI(aweme7, feedParamLJJ, false, "SeriesPlayAheadBottomActionAbility", null, 16).LIZIZ();
            mapLIZIZ.put("ce_paid_entrance", CePaidEntrance.TRY_BUTTON.getValue());
            mapLIZIZ.put("has_ad_lock", "0");
            mapLIZIZ.remove("product_id");
            QContext qContext2 = this.d;
            if (qContext2 != null) {
                fragmentActivityActivity2 = qContext2.activity();
            }
            HashMap map = new HashMap(mapLIZIZ);
            Pair[] pairArr = new Pair[2];
            VideoItemParams videoItemParams3 = this.c;
            if (videoItemParams3 == null || (feedParamLJJ2 = videoItemParams3.LJJ()) == null || (eventType2 = feedParamLJJ2.getEventType()) == null) {
                eventType2 = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", eventType2);
            String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.b));
            if (strLIZIZ != null) {
                str2 = strLIZIZ;
            }
            pairArr[1] = TuplesKt.to("logid", str2);
            C1694440u5P.LIZJ(fragmentActivityActivity2, str, map, MapsKt__MapsKt.hashMapOf(pairArr), this.b, null, null);
        }
    }

    public final void LIZJ(CeWatchStatus watchStatus, boolean z) {
        FeedParam feedParamLJJ;
        CeButtonStatus ceButtonStatus;
        boolean z2;
        ItemPreAccessChargeInfo itemPreAccessChargeInfo;
        List<String> list;
        FeedParam feedParamLJJ2;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list2;
        Intrinsics.checkNotNullParameter(watchStatus, "watchStatus");
        Aweme aweme = this.b;
        VideoItemParams videoItemParams = this.c;
        String eventType = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        if (z) {
            ceButtonStatus = CeButtonStatus.EMPHASIZE;
        } else {
            ceButtonStatus = CeButtonStatus.TRANSPARENT;
        }
        Aweme aweme2 = this.b;
        if (aweme2 != null && (entertainmentUIConfig = aweme2.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig.flowBottomButtons) != null && list2.size() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        C03O8 c03o8LJIIIIZZ = C1691380u0T.LJIIIIZZ(aweme, feedParamLJJ, false, new C1691350u0Q(ceButtonStatus, watchStatus, CePaidEntrance.TRY_BUTTON, z2), "SeriesPlayAheadBottomActionAbility", null, 32);
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_playahead_button_click", c03o8LJIIIIZZ.LIZIZ(), this.b, null);
        this.a.LIZJ(false, BtnUnitType.SINGLE, c03o8LJIIIIZZ.LIZIZ());
        Aweme aweme3 = this.b;
        if (aweme3 != null && (itemPreAccessChargeInfo = aweme3.preAccessChargeInfo) != null && (list = itemPreAccessChargeInfo.clickReportLink) != null) {
            C1692950u30.LIZJ("click", list);
        }
    }

    public final void LIZLLL(CeWatchStatus watchStatus, boolean z) {
        FeedParam feedParamLJJ;
        CeButtonStatus ceButtonStatus;
        boolean z2;
        FeedParam feedParamLJJ2;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        Intrinsics.checkNotNullParameter(watchStatus, "watchStatus");
        Aweme aweme = this.b;
        VideoItemParams videoItemParams = this.c;
        String eventType = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        if (z) {
            ceButtonStatus = CeButtonStatus.EMPHASIZE;
        } else {
            ceButtonStatus = CeButtonStatus.TRANSPARENT;
        }
        Aweme aweme2 = this.b;
        if (aweme2 != null && (entertainmentUIConfig = aweme2.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && list.size() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        C03O8 c03o8LJIIIIZZ = C1691380u0T.LJIIIIZZ(aweme, feedParamLJJ, false, new C1691350u0Q(ceButtonStatus, watchStatus, CePaidEntrance.TRY_BUTTON, z2), "SeriesPlayAheadBottomActionAbility", null, 32);
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_playahead_button_show", c03o8LJIIIIZZ.LIZIZ(), this.b, null);
    }
}
