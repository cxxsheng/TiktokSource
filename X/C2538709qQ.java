package X;

import com.bytedance.android.gamecp.business.EvaluationVideo;
import com.bytedance.android.gamecp.business.EvaluationVideoList;
import com.bytedance.android.gamecp.business.GameAnnouncement;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.bytedance.android.gamecp.business.api.edit.CommentEntranceInfoResponse;
import com.bytedance.android.gamecp.business.api.response.AndroidDownloadInfo;
import com.bytedance.android.gamecp.business.api.response.GamePlatformInfo;
import com.bytedance.android.gamecp.business.api.response.GetDownloadResponse;
import com.bytedance.android.gamecp.business.api.response.TeamPlayConfig;
import com.bytedance.android.gamecp.business.api.response.TeamPlayConfigResponse;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.CommentDetailApi;
import com.bytedance.android.gamecp.business.comment.data.CommentDetailData;
import com.bytedance.android.gamecp.business.comment.data.CommentEntranceInfo;
import com.bytedance.android.gamecp.business.comment.data.CommentGradeInfo;
import com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.comment.data.MakeCommentResponse;
import com.bytedance.android.gamecp.business.comment.data.ReplyInfo;
import com.bytedance.android.gamecp.business.comment.data.ReplyListResponseData;
import com.bytedance.android.gamecp.business.datachannelmonitorlink.api.response.GameDataChannelMonitorInfo;
import com.bytedance.android.gamecp.business.datachannelmonitorlink.api.response.GetGameDataChannelMonitorInfoResponse;
import com.bytedance.android.gamecp.business.download.ai.RelativeGame;
import com.bytedance.android.gamecp.business.download.ai.SimplePromoteData;
import com.bytedance.android.gamecp.business.download.custommade.BeforeInstallGuide;
import com.bytedance.android.gamecp.business.download.custommade.BeforeInstallGuideDesc;
import com.bytedance.android.gamecp.business.download.custommade.bean.InInstallGuide;
import com.bytedance.android.gamecp.business.floatwindow.installguide.GetFloatWindowInstallGuideResponse;
import com.bytedance.android.gamecp.business.gamedetail.base.model.AcquireBetaTestQualificationResponse;
import com.bytedance.android.gamecp.business.gamedetail.base.model.EntryLimit;
import com.bytedance.android.gamecp.business.gamedetail.base.model.FansGroup;
import com.bytedance.android.gamecp.business.monitorlink.api.response.GamesMonitorInfo;
import com.bytedance.android.gamecp.business.monitorlink.api.response.GetPromoteGamesMonitorInfoResponse;
import com.bytedance.android.gamecp.business.props.info.BuyGoodsInfo;
import com.bytedance.android.gamecp.business.props.info.GameCPBindRoleListResponse;
import com.bytedance.android.gamecp.business.props.info.GamePropInfo;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.bytedance.android.gamecp.business.props.info.PropListInfo;
import com.bytedance.android.gamecp.business.props.info.QueryGameAccountInfo;
import com.bytedance.android.gamecp.business.props.info.RecommendPropListInfo;
import com.bytedance.android.gamecp.business.welfare.coupon.api.CouponInfo;
import com.bytedance.android.gamecp.business.welfare.coupon.api.UserCouponListResponse;
import com.bytedance.android.gamecp.business.welfare.packs.PacksInfo;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09qQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2538709qQ extends AbstractC21246917ya {
    public static final C09U0 LJ;
    public static final C2538709qQ LJFF = new C2538709qQ();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C2473709fw.class, EvaluationVideo.class, EvaluationVideoList.class, GameAnnouncement.class, C2457109dG.class, GameCpInfo.class, C2450009c7.class, C2468509f6.class, CommentEntranceInfoResponse.class, C2530209p3.class, AndroidDownloadInfo.class, C2495809jV.class, C2499309k4.class, C2532109pM.class, GamePlatformInfo.class, GetDownloadResponse.class, C2493009j3.class, C2444209bB.class, C09Z5.class, C2546609rh.class, C2542009qx.class, TeamPlayConfigResponse.class, TeamPlayConfig.class, C2523009nt.class, C2542709r4.class, C2532409pP.class, CommentDetail.class, CommentDetailApi.class, CommentDetailData.class, CommentEntranceInfo.class, C2458509dU.class, C2542209qz.class, CommentGradeInfo.class, C2543109r8.class, C2546809rj.class, CommentReplyDetail.class, C2540009qd.class, C2539909qc.class, C2512709mE.class, EvaluationInfo.class, C2542509r2.class, MakeCommentResponse.class, C2531909pK.class, ReplyInfo.class, ReplyListResponseData.class, C2470109fM.class, C2541509qs.class, C2544309rK.class, GameDataChannelMonitorInfo.class, GetGameDataChannelMonitorInfoResponse.class, C2469309fE.class, C2555009t3.class, RelativeGame.class, SimplePromoteData.class, BeforeInstallGuide.class, BeforeInstallGuideDesc.class, InInstallGuide.class, GetFloatWindowInstallGuideResponse.class, C2510909lw.class, C2467309eu.class, AcquireBetaTestQualificationResponse.class, FansGroup.class, EntryLimit.class, C2540409qh.class, C2494009jD.class, C2506609lF.class, C2544109rI.class, C2542909r6.class, C2511709m4.class, C2545009rR.class, C09YC.class, C2544509rM.class, GamesMonitorInfo.class, GetPromoteGamesMonitorInfoResponse.class, C2507309lM.class, C2501509kQ.class, BuyGoodsInfo.class, C2543609rD.class, C0A9T.class, GameCPBindRoleListResponse.class, GamePropInfo.class, C2513309mK.class, PropDetailInfo.class, PropListInfo.class, QueryGameAccountInfo.class, C2525909oM.class, RecommendPropListInfo.class, C2460009dj.class, C2543909rG.class, CouponInfo.class, C2541009qn.class, UserCouponListResponse.class, C2477409gX.class, PacksInfo.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.gamecp.api.AuthorBriefInfo", "webcast.gamecp.api.EvaluationVideo", "webcast.gamecp.api.EvaluationVideoList", "webcast.gamecp.api.GameAnnouncement", "webcast.gamecp.api.GameAward", "webcast.gamecp.api.GameCPInfo", "webcast.gamecp.api.ImageProperty", "webcast.gamecp.api.TagProperty", "webcast.game_evaluation.api.GetCommentEntranceResponse.Data", "webcast.gamecp.api.GetRoomPromoteDataForLiveScreenResponse.Data", "webcast.gamecp.api.AndroidDownloadInfo", "webcast.gamecp.api.AndroidPackageInfo", "webcast.gamecp.api.VisibleCheckResponse.Data", "webcast.gamecp.api.CheckSharkResultResponse.Data", "webcast.gamecp.api.GamePlatformInfo", "webcast.gamecp.api.GetDownloadResponse.Data", "webcast.gameplay.minigame.GetLaunchInfoResponse.Data", "webcast.gamecp.api.GameCPEcomSchemaResponse.Data", "webcast.gamecp.api.ReceivePlatformGiftResponse.Data", "webcast.gamecp.api.IncrementPackageInfo", "webcast.game_evaluation.api.MakeScoreCommentResponse.Data", "webcast.gameplay.api.TeamPlayConfigResponse.Data", "webcast.gameplay.api.TeamPlayConfig", "webcast.gameplay.api.TeamPlayGame", "webcast.gameplay.api.TeamPlayConfig.TeamPlayCreateRoomSchema", "webcast.data.CharNumCheckPrompt", "webcast.data.EvaluationDetail", "webcast.gamecp.api.EvaluationDetail", "webcast.game_evaluation.api.GetEvaluationListResponse.Data", "webcast.data.CommentEntranceInfo", "webcast.game_evaluation.api.CommentNpsEntrance", "webcast.data.CommentGameInfo", "webcast.data.GradeInfo", "webcast.data.CommentHighlightIndex", "webcast.data.CommentPrimaryTag", "webcast.data.CommentDetail", "webcast.data.EvaluationSummary", "webcast.gamecp.api.EvaluationSummary", "webcast.data.GameCPUserExtra", "webcast.data.EvaluationInfo", "webcast.data.FirstMakeCommentGuide", "webcast.game_evaluation.api.MakeCommentResponse.Data", "webcast.game_evaluation.api.MakeReplyResponse.Data", "webcast.data.CommentInfo", "webcast.game_evaluation.api.GetCommentListResponse.Data", "webcast.data.ScoreGuide", "webcast.data.StarGroup", "webcast.gamecp.api.DataChannelTrackInfo", "webcast.gamecp.api.GameDataChannelMonitorInfo", "webcast.gamecp.api.GetGameDataChannelMonitorInfoResponse.Data", "webcast.game.stats.GameStatsGetUserGameTagResponse.Data", "webcast.gamecp.api.SimpleGameInfo", "webcast.gamecp.api.RelativeGame", "webcast.gamecp.api.GetSimpleAnchorPromotionGamesResponse.Data", "webcast.gamecp.api.GetFloatWindowInstallGuideResponse.BeforeInstallGuide", "webcast.gamecp.api.GetFloatWindowInstallGuideResponse.BeforeInstallGuideDesc", "webcast.gamecp.api.GetFloatWindowInstallGuideResponse.InInstallGuide", "webcast.gamecp.api.GetFloatWindowInstallGuideResponse.Data", "webcast.gamecp.api.GetFloatWindowInstallGuideResponse.InstallStepDesc", "webcast.gamecp.api.GetFloatWindowInstallGuideResponse.InstallAuthGuide", "webcast.gamecp.api.AcquireBetaTestQualificationResponse.Data", "webcast.gamecp.api.FansGroup", "webcast.gamecp.api.EntryLimit", "webcast.gamecp.api.OfficialAccount", "webcast.gamecp.api.PromotionData", "webcast.gamecp.api.UserReserveItem", "webcast.gamecp.api.UserGameStats", "webcast.gamecp.api.GameCPVideoInfo", "webcast.gamecp.api.EntryLimitDetail", "webcast.gamecp.api.GetImageXTokenResponse.Data", "webcast.gameplay.api.InteractionPlayConfigResponse.Data", "webcast.gamecp.api.TrackInfo", "webcast.gamecp.api.GamesMonitorInfo", "webcast.gamecp.api.GetPromoteGamesMonitorInfoResponse.Data", "webcast.gamecp.api.GetUserGameDataAuthResponse.Data", "webcast.gamecp.api.GameCPBindAccountResponse.Data", "webcast.gamecp.api.GameCPBuyGoodsResponse.Data", "webcast.gamecp.api.GameCPBuyGoodsResponse.CheckResultInfo", "webcast.gamecp.api.GameCPUserInfo", "webcast.gamecp.api.GetGameCPBindRoleListResponse.Data", "webcast.gamecp.api.GamePropInfo", "webcast.gamecp.api.GameCPUserInfoStats", "webcast.gamecp.api.AnchorRecommendPropDetailResponse.Data", "webcast.gamecp.api.GamePropInfoList", "webcast.gamecp.api.GetGameCPUserInfoByGUIDResponse.Data", "webcast.api.wallet.GetContentOrderPayResultResult.ResultData", "webcast.gamecp.api.AnchorRecommendPropListResponse.Data", "webcast.gamecp.api.SubPropItem", "webcast.gamecp.api.UserClaimCoupon", "webcast.gamecp.api.UserCoupon", "webcast.gamecp.api.CouponTemplate", "webcast.gamecp.api.UserCouponListResponse.Data", "webcast.gamecp.api.GamePlayInfo", "webcast.gamecp.api.GameGiftInfo"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09U0] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09U0
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2538709qQ.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        BeforeInstallGuide.Companion.getClass();
        BeforeInstallGuideDesc.Companion.getClass();
        InInstallGuide.Companion.getClass();
        AcquireBetaTestQualificationResponse.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C2473709fw.class, C2473709fw.d), TuplesKt.to(EvaluationVideo.class, EvaluationVideo.g), TuplesKt.to(EvaluationVideoList.class, EvaluationVideoList.e), TuplesKt.to(GameAnnouncement.class, GameAnnouncement.f), TuplesKt.to(C2457109dG.class, C2457109dG.d), TuplesKt.to(GameCpInfo.class, GameCpInfo.f5367J), TuplesKt.to(C2450009c7.class, C2450009c7.c), TuplesKt.to(C2468509f6.class, C2468509f6.e), TuplesKt.to(CommentEntranceInfoResponse.class, CommentEntranceInfoResponse.c), TuplesKt.to(C2530209p3.class, C2530209p3.g), TuplesKt.to(AndroidDownloadInfo.class, AndroidDownloadInfo.A), TuplesKt.to(C2495809jV.class, C2495809jV.f), TuplesKt.to(C2499309k4.class, C2499309k4.d), TuplesKt.to(C2532109pM.class, C2532109pM.d), TuplesKt.to(GamePlatformInfo.class, GamePlatformInfo.r), TuplesKt.to(GetDownloadResponse.class, GetDownloadResponse.c), TuplesKt.to(C2493009j3.class, C2493009j3.e), TuplesKt.to(C2444209bB.class, C2444209bB.c), TuplesKt.to(C09Z5.class, C09Z5.d), TuplesKt.to(C2546609rh.class, C2546609rh.e), TuplesKt.to(C2542009qx.class, C2542009qx.e), TuplesKt.to(TeamPlayConfigResponse.class, TeamPlayConfigResponse.f), TuplesKt.to(TeamPlayConfig.class, TeamPlayConfig.c), TuplesKt.to(C2523009nt.class, C2523009nt.f), TuplesKt.to(C2542709r4.class, C2542709r4.e), TuplesKt.to(C2532409pP.class, C2532409pP.d), TuplesKt.to(CommentDetail.class, CommentDetail.n), TuplesKt.to(CommentDetailApi.class, CommentDetailApi.o), TuplesKt.to(CommentDetailData.class, CommentDetailData.j), TuplesKt.to(CommentEntranceInfo.class, CommentEntranceInfo.l), TuplesKt.to(C2458509dU.class, C2458509dU.d), TuplesKt.to(C2542209qz.class, C2542209qz.d), TuplesKt.to(CommentGradeInfo.class, CommentGradeInfo.e), TuplesKt.to(C2543109r8.class, C2543109r8.d), TuplesKt.to(C2546809rj.class, C2546809rj.f), TuplesKt.to(CommentReplyDetail.class, CommentReplyDetail.n), TuplesKt.to(C2540009qd.class, C2540009qd.i), TuplesKt.to(C2539909qc.class, C2539909qc.j), TuplesKt.to(C2512709mE.class, C2512709mE.d), TuplesKt.to(EvaluationInfo.class, EvaluationInfo.q), TuplesKt.to(C2542509r2.class, C2542509r2.d), TuplesKt.to(MakeCommentResponse.class, MakeCommentResponse.f), TuplesKt.to(C2531909pK.class, C2531909pK.e), TuplesKt.to(ReplyInfo.class, ReplyInfo.r), TuplesKt.to(ReplyListResponseData.class, ReplyListResponseData.e), TuplesKt.to(C2470109fM.class, C2470109fM.d), TuplesKt.to(C2541509qs.class, C2541509qs.d), TuplesKt.to(C2544309rK.class, C2544309rK.g), TuplesKt.to(GameDataChannelMonitorInfo.class, GameDataChannelMonitorInfo.g), TuplesKt.to(GetGameDataChannelMonitorInfoResponse.class, GetGameDataChannelMonitorInfoResponse.c), TuplesKt.to(C2469309fE.class, C2469309fE.d), TuplesKt.to(C2555009t3.class, C2555009t3.f1333m), TuplesKt.to(RelativeGame.class, RelativeGame.d), TuplesKt.to(SimplePromoteData.class, SimplePromoteData.c), TuplesKt.to(BeforeInstallGuide.class, BeforeInstallGuide.META), TuplesKt.to(BeforeInstallGuideDesc.class, BeforeInstallGuideDesc.META), TuplesKt.to(InInstallGuide.class, InInstallGuide.META), TuplesKt.to(GetFloatWindowInstallGuideResponse.class, GetFloatWindowInstallGuideResponse.h), TuplesKt.to(C2510909lw.class, C2510909lw.e), TuplesKt.to(C2467309eu.class, C2467309eu.h), TuplesKt.to(AcquireBetaTestQualificationResponse.class, AcquireBetaTestQualificationResponse.META), TuplesKt.to(FansGroup.class, FansGroup.j), TuplesKt.to(EntryLimit.class, EntryLimit.d), TuplesKt.to(C2540409qh.class, C2540409qh.i), TuplesKt.to(C2494009jD.class, C2494009jD.g), TuplesKt.to(C2506609lF.class, C2506609lF.f), TuplesKt.to(C2544109rI.class, C2544109rI.e), TuplesKt.to(C2542909r6.class, C2542909r6.e), TuplesKt.to(C2511709m4.class, C2511709m4.d), TuplesKt.to(C2545009rR.class, C2545009rR.h), TuplesKt.to(C09YC.class, C09YC.c), TuplesKt.to(C2544509rM.class, C2544509rM.g), TuplesKt.to(GamesMonitorInfo.class, GamesMonitorInfo.k), TuplesKt.to(GetPromoteGamesMonitorInfoResponse.class, GetPromoteGamesMonitorInfoResponse.c), TuplesKt.to(C2507309lM.class, C2507309lM.c), TuplesKt.to(C2501509kQ.class, C2501509kQ.b), TuplesKt.to(BuyGoodsInfo.class, BuyGoodsInfo.j), TuplesKt.to(C2543609rD.class, C2543609rD.f), TuplesKt.to(C0A9T.class, C0A9T.k), TuplesKt.to(GameCPBindRoleListResponse.class, GameCPBindRoleListResponse.c), TuplesKt.to(GamePropInfo.class, GamePropInfo.p), TuplesKt.to(C2513309mK.class, C2513309mK.c), TuplesKt.to(PropDetailInfo.class, PropDetailInfo.j), TuplesKt.to(PropListInfo.class, PropListInfo.d), TuplesKt.to(QueryGameAccountInfo.class, QueryGameAccountInfo.c), TuplesKt.to(C2525909oM.class, C2525909oM.c), TuplesKt.to(RecommendPropListInfo.class, RecommendPropListInfo.c), TuplesKt.to(C2460009dj.class, C2460009dj.e), TuplesKt.to(C2543909rG.class, C2543909rG.j), TuplesKt.to(CouponInfo.class, CouponInfo.i), TuplesKt.to(C2541009qn.class, C2541009qn.n), TuplesKt.to(UserCouponListResponse.class, UserCouponListResponse.d), TuplesKt.to(C2477409gX.class, C2477409gX.e), TuplesKt.to(PacksInfo.class, PacksInfo.n));
    }
}
