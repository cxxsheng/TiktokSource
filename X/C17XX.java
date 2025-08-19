package X;

import com.bytedance.android.goldboxentrance.api.EntranceResult;
import com.bytedance.android.goldboxentrance.api.TreasureTouchItem;
import com.bytedance.android.live.profit.fansclub.backend.IActivityCard;
import com.bytedance.android.live.profit.fansclub.backend.IFansclubBadge;
import com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage;
import com.bytedance.android.live.profit.fansclub.backend.IFansclubParticipateIncentive;
import com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult;
import com.bytedance.android.live.profit.fansclub.backend.IGroupLiveInfo;
import com.bytedance.android.live.profit.fansclub.backend.IGuardInfo;
import com.bytedance.android.live.profit.fansclub.backend.IMainParticipateIncentive;
import com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage;
import com.bytedance.android.live.profit.fansclub.transfer.FansClubInfo__ProtoDecoder;
import com.bytedance.android.live.profit.fansclub.transfer.FansClubMeResult__ProtoDecoder;
import com.bytedance.android.live.profit.fansclub.transfer.IParticipateIncentive;
import com.bytedance.android.live.profit.fansclub.transfer.UserFansClubInfo__ProtoDecoder;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatCloseData;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartButton;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartInfo;
import com.bytedance.android.live.profit.lottery.ICheckUserRightResult;
import com.bytedance.android.live.profit.lottery.IGetLotteryInfoResult;
import com.bytedance.android.live.profit.redpacket.api.LuckyBoxRushListResult_Result__ProtoDecoder;
import com.bytedance.android.live.profit.redpacket.api.LuckyBoxRushListResult__ProtoDecoder;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.live.profit.redpacket.model.IMetaDescription;
import com.bytedance.android.live.profit.scoreboard.dto.CounterConfig;
import com.bytedance.android.live.profit.scoreboard.dto.CounterContributor;
import com.bytedance.android.live.profit.scoreboard.dto.CounterGiftChoice;
import com.bytedance.android.live.profit.scoreboard.dto.CounterInfo;
import com.bytedance.android.live.profit.scoreboard.dto.CounterPlayer;
import com.bytedance.android.live.profit.scoreboard.dto.CounterRule;
import com.bytedance.android.live.profit.scoreboard.dto.GameRoundStartResponse;
import com.bytedance.android.live.profit.scoreboard.dto.GetCounterConfigResponse;
import com.bytedance.android.live.profit.scoreboard.dto.GetCounterInfoResponse;
import com.bytedance.android.live.profit.scoreboard.dto.LinkmicInfo;
import com.bytedance.android.live.profit.scoreboard.dto.LinkmicUser;
import com.bytedance.android.live.profit.vote.model.IVoteModel;
import com.bytedance.android.live.profit.vote.transfer.IVoteListModel;
import com.bytedance.android.live.profit.vote.transfer.VoteModel__ProtoDecoder;
import com.bytedance.android.livesdk.rank.setting.participate.model.ParticipateSettingModel;
import com.bytedance.android.livesdk.rank.setting.participate.model.ParticipateStatusModel;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.17XX, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17XX extends AbstractC21246917ya {
    public static final C2418209Sv LJ;
    public static final C17XX LJFF = new C17XX();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C21087017Xd.class, C17XP.class, C17XK.class, C21087917Xm.class, C21095017a5.class, C0AQG.class, IFansclubInfoHomePage.class, IActivityCard.class, IUserFansclubInfoHomePage.class, IFansclubBadge.class, IFansclubParticipateIncentive.class, IGuardInfo.class, IGroupLiveInfo.class, IGetFansclubHomepageResult.class, IParticipateIncentive.class, IVoiceChatBootConfig.class, IVoiceChatStartButton.class, IVoiceChatCloseData.class, IVoiceChatStartInfo.class, ICheckUserRightResult.class, IGetLotteryInfoResult.class, ILuckyBoxResponseData.class, ILuckyBoxResponseData.IDressInfo.class, ILuckyBoxResponseData.IJumpSchema.class, IMetaDescription.class, CounterConfig.class, CounterContributor.class, CounterGiftChoice.class, CounterInfo.class, CounterPlayer.class, CounterRule.class, GameRoundStartResponse.class, GetCounterConfigResponse.class, GetCounterInfoResponse.class, LinkmicInfo.class, LinkmicUser.class, IVoteModel.class, IVoteListModel.class, IMainParticipateIncentive.class, EntranceResult.class, C2467809ez.class, TreasureTouchItem.class, C09W3.class, ParticipateSettingModel.class, ParticipateStatusModel.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.data.ClubInfo", "webcast.api.fansclub.FansclubMeResult.Data", "webcast.data.UserFansclubInfo", "webcast.api.luckybox.RushedListResponse.ResponseData", "webcast.api.luckybox.RushedListResponse.RushedData", "webcast.api.gift.GetGiftVotesResponse.Vote", "webcast.api.fansclub.GetFansclubHomepageResult.Data.FansclubInfoHomePage", "webcast.api.fansclub.GetFansclubHomepageResult.Data.ActivityCard", "webcast.api.fansclub.GetFansclubHomepageResult.Data.UserFansclubInfoHomePage", "webcast.data.FansclubBadge", "webcast.data.FansclubParticipateIncentive", "webcast.data.GuardInfo", "webcast.api.fansclub.GetFansclubHomepageResult.Data.GroupLiveInfo", "webcast.api.fansclub.GetFansclubHomepageResult.Data", "webcast.ugm.api.webcast_profit_ai_biz.VoiceChatBootConfigResp.ResponseData", "webcast.ugm.api.webcast_profit_ai_biz.VoiceChatStartButton", "webcast.ugm.api.webcast_profit_ai_biz.CloseVoiceChatResp.ResponseData", "webcast.ugm.api.webcast_profit_ai_biz.StartVoiceChatResp.ResponseData", "webcast.api.lottery.CheckUserRightResult.Data", "webcast.api.lottery.GetLotteryInfoResult.Data", "webcast.api.luckybox.BoxListResponse.ResponseData", "webcast.api.luckybox.BoxListResponse.ResponseData.DressInfo", "webcast.api.luckybox.BoxListResponse.ResponseData.JumpSchema", "webcast.api.luckybox.BoxListResponse.MetaDescription", "webcast.open.api.CounterConfig", "webcast.open.api.CounterContributor", "webcast.open.api.CounterGiftChoice", "webcast.open.api.CounterInfo", "webcast.open.api.CounterPlayer", "webcast.open.api.CounterRule", "webcast.open.api.GameRoundStartResponse.Data", "webcast.open.api.GetCounterConfigResponse.Data", "webcast.open.api.GetCounterInfoResponse.Data", "webcast.open.api.LinkmicInfo", "webcast.open.api.LinkmicUser", "webcast.api.gift.GetGiftVotesResponse.Data", "webcast.api.growth.taskcenter.EntranceResponse.ResponseData", "webcast.api.growth.taskcenter.TreasureAlienRule", "webcast.api.growth.taskcenter.EntranceResponse.TreasureTouchItem", "webcast.data.TreasureDetail", "webcast.api.ranklist.GetRankListsStatusResponse.ResponseData", "webcast.api.ranklist.GetRankListsStatusResponse.RankListStatus"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Sv] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Sv
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C17XX.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        FansClubInfo__ProtoDecoder.Companion.getClass();
        FansClubMeResult__ProtoDecoder.Companion.getClass();
        UserFansClubInfo__ProtoDecoder.Companion.getClass();
        LuckyBoxRushListResult__ProtoDecoder.Companion.getClass();
        LuckyBoxRushListResult_Result__ProtoDecoder.Companion.getClass();
        VoteModel__ProtoDecoder.Companion.getClass();
        IFansclubInfoHomePage.Companion.getClass();
        IActivityCard.Companion.getClass();
        IUserFansclubInfoHomePage.Companion.getClass();
        IFansclubBadge.Companion.getClass();
        IFansclubParticipateIncentive.Companion.getClass();
        IGuardInfo.Companion.getClass();
        IGroupLiveInfo.Companion.getClass();
        IGetFansclubHomepageResult.Companion.getClass();
        IParticipateIncentive.Companion.getClass();
        IVoiceChatBootConfig.Companion.getClass();
        IVoiceChatStartButton.Companion.getClass();
        IVoiceChatCloseData.Companion.getClass();
        IVoiceChatStartInfo.Companion.getClass();
        ICheckUserRightResult.Companion.getClass();
        IGetLotteryInfoResult.Companion.getClass();
        ILuckyBoxResponseData.Companion.getClass();
        ILuckyBoxResponseData.IDressInfo.Companion.getClass();
        ILuckyBoxResponseData.IJumpSchema.Companion.getClass();
        IMetaDescription.Companion.getClass();
        CounterConfig.Companion.getClass();
        CounterContributor.Companion.getClass();
        CounterGiftChoice.Companion.getClass();
        CounterInfo.Companion.getClass();
        CounterPlayer.Companion.getClass();
        CounterRule.Companion.getClass();
        GameRoundStartResponse.Companion.getClass();
        GetCounterConfigResponse.Companion.getClass();
        GetCounterInfoResponse.Companion.getClass();
        LinkmicInfo.Companion.getClass();
        LinkmicUser.Companion.getClass();
        IVoteModel.Companion.getClass();
        IVoteListModel.Companion.getClass();
        IMainParticipateIncentive.Companion.getClass();
        EntranceResult.Companion.getClass();
        ParticipateSettingModel.Companion.getClass();
        ParticipateStatusModel.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C21087017Xd.class, FansClubInfo__ProtoDecoder.META), TuplesKt.to(C17XP.class, FansClubMeResult__ProtoDecoder.META), TuplesKt.to(C17XK.class, UserFansClubInfo__ProtoDecoder.META), TuplesKt.to(C21087917Xm.class, LuckyBoxRushListResult__ProtoDecoder.META), TuplesKt.to(C21095017a5.class, LuckyBoxRushListResult_Result__ProtoDecoder.META), TuplesKt.to(C0AQG.class, VoteModel__ProtoDecoder.META), TuplesKt.to(IFansclubInfoHomePage.class, IFansclubInfoHomePage.Companion.LJIIJJI), TuplesKt.to(IActivityCard.class, C21086717Xa.LJII), TuplesKt.to(IUserFansclubInfoHomePage.class, IUserFansclubInfoHomePage.Companion.LJIIIZ), TuplesKt.to(IFansclubBadge.class, IFansclubBadge.Companion.LIZJ), TuplesKt.to(IFansclubParticipateIncentive.class, C17XS.LIZLLL), TuplesKt.to(IGuardInfo.class, C17XU.LJFF), TuplesKt.to(IGroupLiveInfo.class, C17XR.LIZLLL), TuplesKt.to(IGetFansclubHomepageResult.class, IGetFansclubHomepageResult.Companion.LJIIIIZZ), TuplesKt.to(IParticipateIncentive.class, C17XQ.LIZLLL), TuplesKt.to(IVoiceChatBootConfig.class, IVoiceChatBootConfig.Companion.LJII), TuplesKt.to(IVoiceChatStartButton.class, C21087717Xk.LJ), TuplesKt.to(IVoiceChatCloseData.class, IVoiceChatCloseData.Companion.LIZJ), TuplesKt.to(IVoiceChatStartInfo.class, C17YH.LJIIIIZZ), TuplesKt.to(ICheckUserRightResult.class, ICheckUserRightResult.Companion.LJIIIZ), TuplesKt.to(IGetLotteryInfoResult.class, IGetLotteryInfoResult.Companion.LIZJ), TuplesKt.to(ILuckyBoxResponseData.class, ILuckyBoxResponseData.Companion.LJJIIJ), TuplesKt.to(ILuckyBoxResponseData.IDressInfo.class, ILuckyBoxResponseData.IDressInfo.Companion.LJ), TuplesKt.to(ILuckyBoxResponseData.IJumpSchema.class, C17XZ.LIZLLL), TuplesKt.to(IMetaDescription.class, IMetaDescription.Companion.LJFF), TuplesKt.to(CounterConfig.class, CounterConfig.Companion.LJ), TuplesKt.to(CounterContributor.class, C21087117Xe.LJ), TuplesKt.to(CounterGiftChoice.class, C21087317Xg.LJFF), TuplesKt.to(CounterInfo.class, CounterInfo.Companion.LJIIIZ), TuplesKt.to(CounterPlayer.class, C21087217Xf.LJFF), TuplesKt.to(CounterRule.class, CounterRule.Companion.LJFF), TuplesKt.to(GameRoundStartResponse.class, C17XY.LIZJ), TuplesKt.to(GetCounterConfigResponse.class, GetCounterConfigResponse.Companion.LIZJ), TuplesKt.to(GetCounterInfoResponse.class, GetCounterInfoResponse.Companion.LIZJ), TuplesKt.to(LinkmicInfo.class, LinkmicInfo.Companion.LIZJ), TuplesKt.to(LinkmicUser.class, C21086917Xc.LIZJ), TuplesKt.to(IVoteModel.class, IVoteModel.Companion.LJIIIIZZ), TuplesKt.to(IVoteListModel.class, IVoteListModel.Companion.LIZLLL), TuplesKt.to(IMainParticipateIncentive.class, C17XT.LIZJ), TuplesKt.to(EntranceResult.class, EntranceResult.META), TuplesKt.to(C2467809ez.class, C2467809ez.d), TuplesKt.to(TreasureTouchItem.class, TreasureTouchItem.e), TuplesKt.to(C09W3.class, C09W3.h), TuplesKt.to(ParticipateSettingModel.class, ParticipateSettingModel.META), TuplesKt.to(ParticipateStatusModel.class, ParticipateStatusModel.META));
    }
}
