package X;

import com.bytedance.android.live.broadcast.api.GameTabItem;
import com.bytedance.android.live.broadcast.api.LiveGameTab;
import com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data.model.ScreenShotCheatDetectRequest;
import com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data.model.ScreenShotCheatDetectRequest__ProtoDecoder;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorPromotionGamesData;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorPromotionGamesInfo;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.GamePropInfo;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.PropListInfo;
import com.bytedance.android.live.broadcast.data.AnchorStatusData;
import com.bytedance.android.live.broadcast.data.RealtimeSuggest;
import com.bytedance.android.live.broadcast.datalayer.AnchorBizPanelData;
import com.bytedance.android.live.broadcast.datalayer.RoomStats;
import com.bytedance.android.live.broadcast.datalayer.RoomStatsPanel;
import com.bytedance.android.live.broadcast.datalayer.SubmitSuggestResponseData;
import com.bytedance.android.live.broadcast.datalayer.Suggest;
import com.bytedance.android.live.broadcast.model.ChallengeRankResp;
import com.bytedance.android.live.broadcast.model.GetInteractGiftPoolResponse;
import com.bytedance.android.live.broadcast.model.ShowFastMatchEntryResult;
import com.bytedance.android.live.broadcast.model.StartPreCheckResponse;
import com.bytedance.android.live.broadcast.model.WaitingReviewInfo;
import com.bytedance.android.live.broadcast.model.WaitingReviewInfo__ProtoDecoder;
import com.bytedance.android.live.broadcast.model.WaitingReviewRule__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09sE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2549909sE extends AbstractC21246917ya {
    public static final C09U1 LJ = new AbstractC21247017yb(0) { // from class: X.09U1
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C2549909sE.LJFF;
        }
    };
    public static final C2549909sE LJFF = new C2549909sE();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{ScreenShotCheatDetectRequest.class, C2551909sY.class, WaitingReviewInfo.class, AnchorBizPanelData.class, RoomStatsPanel.class, RoomStats.class, Suggest.class, SubmitSuggestResponseData.class, C2453909ck.class, C2549609sB.class, AnchorPromotionGamesData.class, C2502909ke.class, C2503109kg.class, AnchorPromotionGamesInfo.class, GamePropInfo.class, PropListInfo.class, C2459809dh.class, C2514009mR.class, C2506709lG.class, LiveGameTab.class, GameTabItem.class, C2450909cG.class, GetInteractGiftPoolResponse.class, C2551509sU.class, C2447509bi.class, C2507709lQ.class, StartPreCheckResponse.class, ChallengeRankResp.class, C2551409sT.class, com.bytedance.android.live.broadcast.api.AnchorPromotionGamesData.class, com.bytedance.android.live.broadcast.api.AnchorPromotionGamesInfo.class, C2444609bF.class, ShowFastMatchEntryResult.class, AnchorStatusData.class, RealtimeSuggest.class, C2430309Xm.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.room.ScreenShotCheatDetectRequest", "webcast.api.review.AuditResponse.RuleInfo", "webcast.api.review.AuditResponse.ResponseData", "webcast.api.anchor.GetRoomPanelResponse.Data", "webcast.api.anchor.GetRoomPanelResponse.RoomStatsPanel", "webcast.api.anchor.GetRoomPanelResponse.RoomStats", "webcast.api.anchor.GetRoomPanelResponse.Suggest", "webcast.api.anchor.SubmitSuggestResponse.Data", "webcast.streamstatus.monitor.MonitorEventReportResponse", "webcast.gamecp.api.GameCPInfo", "webcast.gamecp.api.GetAnchorPromotionGamesResponse.Data", "webcast.gamecp.api.StartGamePropIntroduceResponse.Data", "webcast.gamecp.api.StopGamePropIntroduceResponse.Data", "webcast.gamecp.api.PromotedGame", "webcast.gamecp.api.GamePropInfo", "webcast.gamecp.api.GamePropInfoList", "webcast.gamecp.api.SubPropItem", "webcast.gamecp.api.TeamPlayEntrance", "webcast.gamecp.api.UserReserveItem", "webcast.api.gamelive.GameTabData", "webcast.api.gamelive.GameTabItem", "webcast.open.api.GetRoomLikeCountResponse.Data", "webcast.open.api.GetInteractGiftPoolResponse.Data", "webcast.open.api.InteractGiftData", "webcast.open.api.LiveDataCommonResponse.Data", "webcast.api.interact.ReportDataResponse.Data", "webcast.api.interact.StartPreCheckResponse.Data", "webcast.api.interact.ChallengeRankResp", "webcast.api.interact.InteractChallenge", "webcast.api.linkmic_audience.ShowFastMatchEntryResponse.ResponseData", "webcast.api.room.RealtimeStatusCenterResp.Data", "webcast.api.room.RealtimeSuggest", "webcast.api.room.RealtimeStatusCenterResp.Tab"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        ScreenShotCheatDetectRequest__ProtoDecoder.Companion.getClass();
        WaitingReviewRule__ProtoDecoder.Companion.getClass();
        WaitingReviewInfo__ProtoDecoder.Companion.getClass();
        AnchorBizPanelData.Companion.getClass();
        RoomStatsPanel.Companion.getClass();
        RoomStats.Companion.getClass();
        Suggest.Companion.getClass();
        SubmitSuggestResponseData.Companion.getClass();
        ShowFastMatchEntryResult.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(ScreenShotCheatDetectRequest.class, ScreenShotCheatDetectRequest__ProtoDecoder.META), TuplesKt.to(C2551909sY.class, WaitingReviewRule__ProtoDecoder.META), TuplesKt.to(WaitingReviewInfo.class, WaitingReviewInfo__ProtoDecoder.META), TuplesKt.to(AnchorBizPanelData.class, AnchorBizPanelData.META), TuplesKt.to(RoomStatsPanel.class, RoomStatsPanel.META), TuplesKt.to(RoomStats.class, RoomStats.META), TuplesKt.to(Suggest.class, Suggest.META), TuplesKt.to(SubmitSuggestResponseData.class, SubmitSuggestResponseData.META), TuplesKt.to(C2453909ck.class, C2453909ck.e), TuplesKt.to(C2549609sB.class, C2549609sB.x), TuplesKt.to(AnchorPromotionGamesData.class, AnchorPromotionGamesData.f), TuplesKt.to(C2502909ke.class, C2502909ke.b), TuplesKt.to(C2503109kg.class, C2503109kg.b), TuplesKt.to(AnchorPromotionGamesInfo.class, AnchorPromotionGamesInfo.j), TuplesKt.to(GamePropInfo.class, GamePropInfo.l), TuplesKt.to(PropListInfo.class, PropListInfo.d), TuplesKt.to(C2459809dh.class, C2459809dh.e), TuplesKt.to(C2514009mR.class, C2514009mR.e), TuplesKt.to(C2506709lG.class, C2506709lG.f), TuplesKt.to(LiveGameTab.class, LiveGameTab.c), TuplesKt.to(GameTabItem.class, GameTabItem.e), TuplesKt.to(C2450909cG.class, C2450909cG.c), TuplesKt.to(GetInteractGiftPoolResponse.class, GetInteractGiftPoolResponse.c), TuplesKt.to(C2551509sU.class, C2551509sU.f), TuplesKt.to(C2447509bi.class, C2447509bi.c), TuplesKt.to(C2507709lQ.class, C2507709lQ.c), TuplesKt.to(StartPreCheckResponse.class, StartPreCheckResponse.e), TuplesKt.to(ChallengeRankResp.class, ChallengeRankResp.e), TuplesKt.to(C2551409sT.class, C2551409sT.l), TuplesKt.to(com.bytedance.android.live.broadcast.api.AnchorPromotionGamesData.class, com.bytedance.android.live.broadcast.api.AnchorPromotionGamesData.c), TuplesKt.to(com.bytedance.android.live.broadcast.api.AnchorPromotionGamesInfo.class, com.bytedance.android.live.broadcast.api.AnchorPromotionGamesInfo.d), TuplesKt.to(C2444609bF.class, C2444609bF.c), TuplesKt.to(ShowFastMatchEntryResult.class, ShowFastMatchEntryResult.META), TuplesKt.to(AnchorStatusData.class, AnchorStatusData.d), TuplesKt.to(RealtimeSuggest.class, RealtimeSuggest.i), TuplesKt.to(C2430309Xm.class, C2430309Xm.i));
    }
}
