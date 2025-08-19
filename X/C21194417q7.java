package X;

import com.bytedance.android.live.core.model.profit.DSLimitCalmPeriod__ProtoDecoder;
import com.bytedance.android.live.profit.dress.DressModelWrapper;
import com.bytedance.android.live.profit.dress.IDressModel;
import com.bytedance.android.live.profit.dress.IDressModelWrapper;
import com.bytedance.android.live.profit.dress.config.IAvatarBorderConfig;
import com.bytedance.android.live.profit.dress.config.IBadgeConfig;
import com.bytedance.android.live.profit.dress.config.IButtonConfig;
import com.bytedance.android.live.profit.dress.config.IChorusEvaluateEffectConfig;
import com.bytedance.android.live.profit.dress.config.IChorusMidiConfig;
import com.bytedance.android.live.profit.dress.config.IChorusStageEffectConfig;
import com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig;
import com.bytedance.android.live.profit.dress.config.IEnterEffectConfig;
import com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig;
import com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig;
import com.bytedance.android.live.profit.dress.config.ILinkmicPlayModeStarWishConfig;
import com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusConfig;
import com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage;
import com.bytedance.android.live.profit.dress.config.IMainLinkmicDecorationConfig;
import com.bytedance.android.live.profit.dress.config.IOpenAssetConfig;
import com.bytedance.android.live.profit.dress.config.IPlayerDecoration;
import com.bytedance.android.live.profit.dress.config.IProfileSkinConfig;
import com.bytedance.android.live.profit.dress.config.IPropConfig;
import com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin;
import com.bytedance.android.live.profit.dress.config.IRolePropConfig;
import com.bytedance.android.live.profit.dress.config.ISurpriseGift;
import com.bytedance.android.live.profit.lottery.ICandidateUser;
import com.bytedance.android.live.profit.lottery.ILotteryCondition;
import com.bytedance.android.live.profit.lottery.ILotteryGiftGuide;
import com.bytedance.android.live.profit.lottery.ILotteryInfo;
import com.bytedance.android.live.profit.lottery.ILotteryLuckyUser;
import com.bytedance.android.live.profit.lottery.ILotteryPrize;
import com.bytedance.android.live.profit.lottery.ILotteryUserCondition;
import com.bytedance.android.live.profit.lottery.IMainLotteryCondition;
import com.bytedance.android.live.profit.privilege.IProfitCheckConfig;
import com.bytedance.android.live.profit.privilege.ProfitCheckConfig;
import com.bytedance.android.live.profit.scoreboard.dto.GameToolCounterPlayer;
import com.bytedance.android.live.profit.scoreboard.dto.GameToolRoundPlayer;
import com.bytedance.android.live.profit.vip.Emoji;
import com.bytedance.android.live.profit.vip.IEmoji;
import com.bytedance.android.live.profit.vip.IEmojiLabel;
import com.bytedance.android.live.profit.vip.IInfoResponse;
import com.bytedance.android.live.profit.vip.IMainEmoji;
import com.bytedance.android.live.profit.vip.IMainInfoResponse;
import com.bytedance.android.live.profit.vote.IGiftVoteResult;
import com.bytedance.android.livesdk.chatroom.model.IConsumedGift;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxBonus;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult;
import com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult;
import com.bytedance.android.livesdk.chatroom.model.LuckyBoxTextMessageParams;
import com.bytedance.android.livesdk.chatroom.model.LuckyBoxTextMessageParams__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.OfficialBoxMeta__ProtoDecoder;
import com.bytedance.android.livesdk.gift.model.AssetEffectMixInfo;
import com.bytedance.android.livesdk.gift.model.DSAlertInfo;
import com.bytedance.android.livesdk.gift.model.EffectMixImageInfo;
import com.bytedance.android.livesdk.gift.model.EffectMixTextInfo;
import com.bytedance.android.livesdk.gift.model.ExtraEffectInfo;
import com.bytedance.android.livesdk.gift.model.GiftResultData;
import com.bytedance.android.livesdk.gift.model.GiftResultData__ProtoDecoder;
import com.bytedance.android.livesdk.gift.model.IGiftResultData;
import com.bytedance.android.livesdk.gift.model.IPropConsumeResult;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.model.PropConsumeResult;
import com.bytedance.android.livesdk.gift.model.PropConsumeResult__ProtoDecoder;
import com.bytedance.android.livesdk.gift.model.PropListResult__ProtoDecoder;
import com.bytedance.android.livesdk.gift.model.SendGiftResult;
import com.bytedance.android.livesdk.gift.model.SendGiftResult__ProtoDecoder;
import com.bytedance.android.livesdk.gift.model.SendTogetherInfo;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.gift.model.SeriesTrayInfo;
import com.bytedance.android.livesdk.message.model.IAssetIdList;
import com.bytedance.android.livesdk.message.model.IComboTrayInfo;
import com.bytedance.android.livesdk.message.model.IGameEntranceInfo;
import com.bytedance.android.livesdk.message.model.ILiveplaysHonorInfo;
import com.bytedance.android.livesdk.message.model.ILuckyBoxMessage;
import com.bytedance.android.livesdk.message.model.IPetEffectInfo;
import com.bytedance.android.livesdk.message.model.IPetMeta;
import com.bytedance.android.livesdk.message.model.IRevToolbarControllerMessage;
import com.bytedance.android.livesdk.message.model.ITopEffectExtra;
import com.bytedance.android.livesdk.message.model.MagicBoxDescriptionKt;
import com.bytedance.android.livesdk.message.model.extension.IMainGiftUpdateMessage;
import com.bytedance.android.livesdkapi.depend.model.IDiamondRenderDataInfo;
import com.bytedance.android.livesdkapi.depend.model.IOneKeyPay;
import com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo;
import com.bytedance.android.livesdkapi.depend.model.IPreRenderDataInfo;
import com.bytedance.android.livesdkapi.depend.model.IQueryPrePayCashierData;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.17q7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21194417q7 extends AbstractC21246917ya {
    public static final C09UM LJ = new AbstractC21247017yb(0) { // from class: X.09UM
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C21194417q7.LJFF;
        }
    };
    public static final C21194417q7 LJFF = new C21194417q7();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{ILuckyBoxMessage.ITextMessageParams.class, LuckyBoxTextMessageParams.class, C21233217wN.class, ISendGiftResult.class, SendGiftResult.class, C1649740svJ.class, IGiftResultData.class, GiftResultData.class, IPropConsumeResult.class, PropConsumeResult.class, C21233617wR.class, IDressModel.class, IAvatarBorderConfig.class, IBadgeConfig.class, IChorusEvaluateEffectConfig.class, IChorusMidiConfig.class, IChorusStageEffectConfig.class, IDressProfilePreviewConfig.class, IButtonConfig.class, IEnterEffectConfig.class, IGuestBattleThemeElementConfig.class, IGuestBattleThemeElementConfig.IGuestBattleFirstConfig.class, IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig.class, IGuestBattleThemeElementConfig.IGuestBattleGradeConfig.class, IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig.class, ILinkmicDecorationConfig.class, ILinkmicPlayModeStarWishConfig.class, ILinkmicRealTimeChorusConfig.class, ILinkmicRealTimeChorusStage.class, IOpenAssetConfig.class, IPlayerDecoration.class, IProfileSkinConfig.class, IPropConfig.class, IRedEnvelopeSkin.class, IRolePropConfig.class, ISurpriseGift.class, ILuckyBoxBonus.class, IConsumedGift.class, ILuckyBoxReceiveResult.class, ILuckyBoxReceiveResult.LuckyBoxResult.class, ILuckyBoxReceiveResult.GiftGuide.class, ILuckyBoxReceiveResult.LuckyBoxExpandAward.class, ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher.class, ILuckyBoxReceiveResult.LuckyBoxVoucherGroup.class, ILuckyBoxRushResult.class, ILuckyBoxRushResult.GiftGuide.class, IMainLuckyBoxRushResult.ExpandAward.class, IMainLuckyBoxRushResult.CaijingVoucher.class, IMainLuckyBoxRushResult.VoucherGroup.class, AssetEffectMixInfo.class, EffectMixImageInfo.class, EffectMixTextInfo.class, ExtraEffectInfo.class, SendTogetherInfo.class, SeriesPlayGiftData.class, SeriesTrayInfo.class, MagicBoxDescriptionKt.class, IOneKeyPay.class, IPrePayCashierInfo.class, IQueryPrePayCashierData.class, IDiamondRenderDataInfo.class, IPreRenderDataInfo.class, ICandidateUser.class, ILotteryCondition.class, ILotteryGiftGuide.class, ILotteryInfo.class, ILotteryLuckyUser.class, ILotteryPrize.class, ILotteryUserCondition.class, GameToolCounterPlayer.class, GameToolRoundPlayer.class, IEmojiLabel.class, IInfoResponse.class, IGiftVoteResult.class, DSAlertInfo.class, IAssetIdList.class, IComboTrayInfo.class, IGameEntranceInfo.class, ILiveplaysHonorInfo.class, IPetEffectInfo.class, IPetMeta.class, ITopEffectExtra.class, IMainLinkmicDecorationConfig.class, IMainLuckyBoxRushResult.class, IMainLotteryCondition.class, IMainEmoji.class, IMainInfoResponse.class, IRevToolbarControllerMessage.class, IMainGiftUpdateMessage.class, InterfaceC20886016hT.class, IProfitCheckConfig.class, ProfitCheckConfig.class, C2524309o6.class, IEmoji.class, Emoji.class, C2520509nU.class, C0AY7.class, C2474309g2.class, C2553709sq.class, C2511309m0.class, C2527309oa.class, C09Z8.class, IDressModelWrapper.class, DressModelWrapper.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.im.LuckyBoxMessage.BottomCommentMsg", "webcast.im.LuckyBoxMessage.BoxMeta", "webcast.api.gift.GiftSendResponse.Data", "webcast.api.prop.PropMineResult.Data", "webcast.api.gift.GiftData", "webcast.api.prop.PropConsumeResult.Data", "webcast.data.DSLimitCalmPeriod", "webcast.api.dress.Dress", "webcast.api.dress.AvatarBorderConfig", "webcast.api.dress.BadgeConfig", "webcast.api.dress.ChorusEvaluateEffectConfig", "webcast.api.dress.ChorusMidiConfig", "webcast.api.dress.ChorusStageEffectConfig", "webcast.data.ProfileCardPreviewDock", "webcast.data.ProfileCardPreviewButton", "webcast.api.dress.EnterEffectConfig", "webcast.api.dress.GuestBattleThemeElementConfig", "webcast.api.dress.GuestBattleFirstConfig", "webcast.api.dress.GuestBattleStragglerConfig", "webcast.api.dress.GuestBattleGradeConfig", "webcast.api.dress.GuestBattlePlayerConfig", "webcast.api.dress.LinkmicDecorationConfig", "webcast.api.dress.LinkmicPlayModeStarWishConfig", "webcast.api.dress.LinkmicRealTimeChorusConfig", "webcast.api.dress.LinkmicRealTimeChorusStage", "webcast.api.dress.OpenAssetConfig", "webcast.api.dress.PlayerDecoration", "webcast.api.dress.ProfileSkinConfig", "webcast.api.dress.PropConfig", "webcast.api.dress.RedEnvelopeSkin", "webcast.api.dress.RolePropConfig", "webcast.api.dress.RedEnvelopeSkin.SurpriseGift", "webcast.data.LuckyBoxBonus", "webcast.data.LuckyBoxBonus.ConsumedGift", "webcast.api.luckybox.ReceiveLuckyBoxResponse.ResponseData", "webcast.api.luckybox.LuckyBoxResult", "webcast.api.luckybox.LuckyBoxGiftGuide", "webcast.api.luckybox.LuckyBoxExpandAward", "webcast.api.luckybox.LuckyBoxCaijingVoucher", "webcast.api.luckybox.LuckyBoxVoucherGroup", "webcast.api.luckybox.RushLuckyBoxResponse.ResponseData", "webcast.api.luckybox.RushLuckyBoxResponse.GiftGuide", "webcast.api.luckybox.RushLuckyBoxResponse.ExpandAward", "webcast.api.luckybox.RushLuckyBoxResponse.CaijingVoucher", "webcast.api.luckybox.RushLuckyBoxResponse.VoucherGroup", "webcast.data.AssetEffectMixInfo", "webcast.data.EffectMixImageInfo", "webcast.data.EffectMixTextInfo", "webcast.data.ExtraEffect", "webcast.data.SendTogether", "webcast.data.SeriesPlayGift", "webcast.data.SeriesTrayInfo", "webcast.im.LuckyBoxMessage.ImgText", "webcast.api.diamond.OneKeyPay", "webcast.api.diamond.PrePayCashierInfo", "webcast.api.wallet.QueryPrePayCashierInfoResult.ResultData", "webcast.api.diamond.RenderDataInfo", "webcast.api.wallet.QueryPrePayCashierInfoResult.RenderDataInfo", "webcast.data.CandidateUser", "webcast.data.LotteryCondition", "webcast.data.LotteryGiftGuide", "webcast.data.LotteryInfo", "webcast.data.LotteryLuckyUser", "webcast.data.LotteryPrize", "webcast.data.LotteryUserCondition", "webcast.im.GameToolCounterPlayer", "webcast.im.GameToolRoundPlayer", "webcast.api.subscribe.Label", "webcast.api.subscribe.SubscribeInfoResponse.Data", "webcast.data.GiftVoteResult", "webcast.data.DSAlertInfo", "webcast.data.AssetIdList", "webcast.im.ComboTrayInfo", "webcast.im.GameEntranceInfo", "webcast.im.HonorInfo", "webcast.data.PetEffectInfo", "webcast.data.PetMeta", "webcast.im.TopEffectMessage.Extra", "webcast.api.subscribe.Emoji", "webcast.im.ToolBarControlMessage", "webcast.im.GiftUpdateMessage", "__serializable_object__.com.bytedance.android.livesdk.configmodel.LiveSceneGiftSyncConfig", "webcast.data.ProfitCheckConfig", "webcast.data.ProfitCheckConfig.ProfitReportConfig", "webcast.api.subscribe.EmojiAddResponse", "webcast.api.subscribe.EmojiTabInfo", "webcast.api.subscribe.SubscribeInfoResponse.AnchorData", "webcast.api.subscribe.SubscribeInfoResponse.UserData", "webcast.api.gift.PinMostlyUsedPageTopResponse.Data", "webcast.im.RoomHotInfo", "webcast.im.TaskRewardToast"});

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
        LuckyBoxTextMessageParams__ProtoDecoder.Companion.getClass();
        InterfaceC21248117ym<LuckyBoxTextMessageParams> interfaceC21248117ym = LuckyBoxTextMessageParams__ProtoDecoder.META;
        OfficialBoxMeta__ProtoDecoder.Companion.getClass();
        SendGiftResult__ProtoDecoder.Companion.getClass();
        InterfaceC21248117ym<SendGiftResult> interfaceC21248117ym2 = SendGiftResult__ProtoDecoder.META;
        PropListResult__ProtoDecoder.Companion.getClass();
        GiftResultData__ProtoDecoder.Companion.getClass();
        InterfaceC21248117ym<GiftResultData> interfaceC21248117ym3 = GiftResultData__ProtoDecoder.META;
        PropConsumeResult__ProtoDecoder.Companion.getClass();
        InterfaceC21248117ym<PropConsumeResult> interfaceC21248117ym4 = PropConsumeResult__ProtoDecoder.META;
        DSLimitCalmPeriod__ProtoDecoder.Companion.getClass();
        IDressModel.Companion.getClass();
        IAvatarBorderConfig.Companion.getClass();
        IBadgeConfig.Companion.getClass();
        IChorusEvaluateEffectConfig.Companion.getClass();
        IChorusMidiConfig.Companion.getClass();
        IChorusStageEffectConfig.Companion.getClass();
        IDressProfilePreviewConfig.Companion.getClass();
        IButtonConfig.Companion.getClass();
        IEnterEffectConfig.Companion.getClass();
        IGuestBattleThemeElementConfig.Companion.getClass();
        IGuestBattleThemeElementConfig.IGuestBattleFirstConfig.Companion.getClass();
        IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig.Companion.getClass();
        IGuestBattleThemeElementConfig.IGuestBattleGradeConfig.Companion.getClass();
        IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig.Companion.getClass();
        ILinkmicDecorationConfig.Companion.getClass();
        ILinkmicPlayModeStarWishConfig.Companion.getClass();
        ILinkmicRealTimeChorusConfig.Companion.getClass();
        ILinkmicRealTimeChorusStage.Companion.getClass();
        IOpenAssetConfig.Companion.getClass();
        IPlayerDecoration.Companion.getClass();
        IProfileSkinConfig.Companion.getClass();
        IPropConfig.Companion.getClass();
        IRedEnvelopeSkin.Companion.getClass();
        IRolePropConfig.Companion.getClass();
        ISurpriseGift.Companion.getClass();
        ILuckyBoxBonus.Companion.getClass();
        IConsumedGift.Companion.getClass();
        ILuckyBoxReceiveResult.Companion.getClass();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        ILuckyBoxReceiveResult.GiftGuide.Companion.getClass();
        ILuckyBoxReceiveResult.LuckyBoxExpandAward.Companion.getClass();
        ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher.Companion.getClass();
        ILuckyBoxReceiveResult.LuckyBoxVoucherGroup.Companion.getClass();
        ILuckyBoxRushResult.Companion.getClass();
        ILuckyBoxRushResult.GiftGuide.Companion.getClass();
        IMainLuckyBoxRushResult.ExpandAward.Companion.getClass();
        IMainLuckyBoxRushResult.CaijingVoucher.Companion.getClass();
        IMainLuckyBoxRushResult.VoucherGroup.Companion.getClass();
        AssetEffectMixInfo.Companion.getClass();
        EffectMixImageInfo.Companion.getClass();
        EffectMixTextInfo.Companion.getClass();
        ExtraEffectInfo.Companion.getClass();
        SendTogetherInfo.Companion.getClass();
        SeriesPlayGiftData.Companion.getClass();
        SeriesTrayInfo.Companion.getClass();
        MagicBoxDescriptionKt.Companion.getClass();
        IOneKeyPay.Companion.getClass();
        IPrePayCashierInfo.Companion.getClass();
        IQueryPrePayCashierData.Companion.getClass();
        IDiamondRenderDataInfo.Companion.getClass();
        IPreRenderDataInfo.Companion.getClass();
        ICandidateUser.Companion.getClass();
        ILotteryCondition.Companion.getClass();
        ILotteryGiftGuide.Companion.getClass();
        ILotteryInfo.Companion.getClass();
        ILotteryLuckyUser.Companion.getClass();
        ILotteryPrize.Companion.getClass();
        ILotteryUserCondition.Companion.getClass();
        GameToolCounterPlayer.Companion.getClass();
        GameToolRoundPlayer.Companion.getClass();
        IEmojiLabel.Companion.getClass();
        IInfoResponse.Companion.getClass();
        IGiftVoteResult.Companion.getClass();
        DSAlertInfo.Companion.getClass();
        IAssetIdList.Companion.getClass();
        IComboTrayInfo.Companion.getClass();
        IGameEntranceInfo.Companion.getClass();
        ILiveplaysHonorInfo.Companion.getClass();
        IPetEffectInfo.Companion.getClass();
        IPetMeta.Companion.getClass();
        ITopEffectExtra.Companion.getClass();
        IMainLinkmicDecorationConfig.Companion.getClass();
        IMainLuckyBoxRushResult.Companion.getClass();
        IMainLotteryCondition.Companion.getClass();
        IMainEmoji.Companion.getClass();
        IMainInfoResponse.Companion.getClass();
        IRevToolbarControllerMessage.Companion.getClass();
        IMainGiftUpdateMessage.Companion.getClass();
        InterfaceC20886016hT.LLJJ.getClass();
        ProfitCheckConfig.Companion.getClass();
        InterfaceC21248117ym<ProfitCheckConfig> interfaceC21248117ym5 = ProfitCheckConfig.META;
        Emoji.Companion.getClass();
        InterfaceC21248117ym<Emoji> interfaceC21248117ym6 = Emoji.META;
        DressModelWrapper.Companion.getClass();
        InterfaceC21248117ym<DressModelWrapper> interfaceC21248117ym7 = DressModelWrapper.META;
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(ILuckyBoxMessage.ITextMessageParams.class, interfaceC21248117ym), TuplesKt.to(LuckyBoxTextMessageParams.class, interfaceC21248117ym), TuplesKt.to(C21233217wN.class, OfficialBoxMeta__ProtoDecoder.META), TuplesKt.to(ISendGiftResult.class, interfaceC21248117ym2), TuplesKt.to(SendGiftResult.class, interfaceC21248117ym2), TuplesKt.to(C1649740svJ.class, PropListResult__ProtoDecoder.META), TuplesKt.to(IGiftResultData.class, interfaceC21248117ym3), TuplesKt.to(GiftResultData.class, interfaceC21248117ym3), TuplesKt.to(IPropConsumeResult.class, interfaceC21248117ym4), TuplesKt.to(PropConsumeResult.class, interfaceC21248117ym4), TuplesKt.to(C21233617wR.class, DSLimitCalmPeriod__ProtoDecoder.META), TuplesKt.to(IDressModel.class, C21197317qa.LJIILL), TuplesKt.to(IAvatarBorderConfig.class, C21197417qb.LIZLLL), TuplesKt.to(IBadgeConfig.class, C21194617q9.LIZIZ), TuplesKt.to(IChorusEvaluateEffectConfig.class, C21195117qE.LJ), TuplesKt.to(IChorusMidiConfig.class, C21198917qq.LJIIIZ), TuplesKt.to(IChorusStageEffectConfig.class, C0AAU.LIZLLL), TuplesKt.to(IDressProfilePreviewConfig.class, C1635980sZ7.LJI), TuplesKt.to(IButtonConfig.class, C1635990sZ8.LJI), TuplesKt.to(IEnterEffectConfig.class, C21233317wO.LJIL), TuplesKt.to(IGuestBattleThemeElementConfig.class, C21197717qe.LJIIL), TuplesKt.to(IGuestBattleThemeElementConfig.IGuestBattleFirstConfig.class, C21197817qf.LIZLLL), TuplesKt.to(IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig.class, C21197617qd.LIZJ), TuplesKt.to(IGuestBattleThemeElementConfig.IGuestBattleGradeConfig.class, C21198017qh.LJII), TuplesKt.to(IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig.class, C21197917qg.LIZJ), TuplesKt.to(ILinkmicDecorationConfig.class, C21198117qi.LJIIL), TuplesKt.to(ILinkmicPlayModeStarWishConfig.class, C21198217qj.LJIIIZ), TuplesKt.to(ILinkmicRealTimeChorusConfig.class, C21195217qF.LJ), TuplesKt.to(ILinkmicRealTimeChorusStage.class, C21195317qG.LJIILIIL), TuplesKt.to(IOpenAssetConfig.class, C21200517r6.LJIIJ), TuplesKt.to(IPlayerDecoration.class, C21194817qB.LJFF), TuplesKt.to(IProfileSkinConfig.class, C21198717qo.LJIIJJI), TuplesKt.to(IPropConfig.class, C21197217qZ.LJFF), TuplesKt.to(IRedEnvelopeSkin.class, C21244717yE.LJJ), TuplesKt.to(IRolePropConfig.class, C21197117qY.LJIIJJI), TuplesKt.to(ISurpriseGift.class, C21194917qC.LJI), TuplesKt.to(ILuckyBoxBonus.class, C17V1.LJ), TuplesKt.to(IConsumedGift.class, C17V2.LJ), TuplesKt.to(ILuckyBoxReceiveResult.class, C17U9.LIZJ), TuplesKt.to(ILuckyBoxReceiveResult.LuckyBoxResult.class, C17V0.LJIILL), TuplesKt.to(ILuckyBoxReceiveResult.GiftGuide.class, C17V3.LJII), TuplesKt.to(ILuckyBoxReceiveResult.LuckyBoxExpandAward.class, C17UA.LIZLLL), TuplesKt.to(ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher.class, C17UB.LJ), TuplesKt.to(ILuckyBoxReceiveResult.LuckyBoxVoucherGroup.class, C17UC.LJI), TuplesKt.to(ILuckyBoxRushResult.class, C17V5.LJIIJJI), TuplesKt.to(ILuckyBoxRushResult.GiftGuide.class, C17V6.LJII), TuplesKt.to(IMainLuckyBoxRushResult.ExpandAward.class, C21078817Tz.LIZJ), TuplesKt.to(IMainLuckyBoxRushResult.CaijingVoucher.class, C17U0.LJ), TuplesKt.to(IMainLuckyBoxRushResult.VoucherGroup.class, C17U1.LJI), TuplesKt.to(AssetEffectMixInfo.class, C1638990sdy.LIZLLL), TuplesKt.to(EffectMixImageInfo.class, C1639000sdz.LIZLLL), TuplesKt.to(EffectMixTextInfo.class, C1639010se0.LJFF), TuplesKt.to(ExtraEffectInfo.class, C1640790sgs.LIZLLL), TuplesKt.to(SendTogetherInfo.class, C1641220shZ.LJ), TuplesKt.to(SeriesPlayGiftData.class, C1641210shY.LJII), TuplesKt.to(SeriesTrayInfo.class, C1638010scO.LJ), TuplesKt.to(MagicBoxDescriptionKt.class, C1636010sZA.LIZLLL), TuplesKt.to(IOneKeyPay.class, C21190117pQ.LIZLLL), TuplesKt.to(IPrePayCashierInfo.class, C21187617p1.LJFF), TuplesKt.to(IQueryPrePayCashierData.class, C21184417oV.LIZJ), TuplesKt.to(IDiamondRenderDataInfo.class, C21188017p5.LIZLLL), TuplesKt.to(IPreRenderDataInfo.class, C21188117p6.LIZLLL), TuplesKt.to(ICandidateUser.class, C21081317Uy.LJI), TuplesKt.to(ILotteryCondition.class, C21199117qs.LJIIJJI), TuplesKt.to(ILotteryGiftGuide.class, C21081217Ux.LJ), TuplesKt.to(ILotteryInfo.class, C21238717xG.LJJIJIIJI), TuplesKt.to(ILotteryLuckyUser.class, C17WI.LJIILLIIL), TuplesKt.to(ILotteryPrize.class, C21195017qD.LJI), TuplesKt.to(ILotteryUserCondition.class, C17V7.LJIIL), TuplesKt.to(GameToolCounterPlayer.class, C2522209nl.LIZLLL), TuplesKt.to(GameToolRoundPlayer.class, C2522809nr.LIZJ), TuplesKt.to(IEmojiLabel.class, C0AYB.LIZJ), TuplesKt.to(IInfoResponse.class, C0AY6.LJ), TuplesKt.to(IGiftVoteResult.class, C0APO.LJIIIZ), TuplesKt.to(DSAlertInfo.class, C17V4.LJIIJJI), TuplesKt.to(IAssetIdList.class, C262280A9n.LIZJ), TuplesKt.to(IComboTrayInfo.class, C2444509bE.LJ), TuplesKt.to(IGameEntranceInfo.class, C2500509kG.LJI), TuplesKt.to(ILiveplaysHonorInfo.class, C262380A9x.LJI), TuplesKt.to(IPetEffectInfo.class, C2518409n9.LJ), TuplesKt.to(IPetMeta.class, C21078617Tx.LIZJ), TuplesKt.to(ITopEffectExtra.class, C2445009bJ.LIZJ), TuplesKt.to(IMainLinkmicDecorationConfig.class, C21194517q8.LIZJ), TuplesKt.to(IMainLuckyBoxRushResult.class, C21076817Tf.LIZLLL), TuplesKt.to(IMainLotteryCondition.class, C21194717qA.LIZLLL), TuplesKt.to(IMainEmoji.class, C0AY9.LJFF), TuplesKt.to(IMainInfoResponse.class, C0AY5.LJII), TuplesKt.to(IRevToolbarControllerMessage.class, C2568209vB.LIZJ), TuplesKt.to(IMainGiftUpdateMessage.class, C2476409gN.LIZLLL), TuplesKt.to(InterfaceC20886016hT.class, C17TI.LJ), TuplesKt.to(IProfitCheckConfig.class, interfaceC21248117ym5), TuplesKt.to(ProfitCheckConfig.class, interfaceC21248117ym5), TuplesKt.to(C2524309o6.class, C2524309o6.e), TuplesKt.to(IEmoji.class, interfaceC21248117ym6), TuplesKt.to(Emoji.class, interfaceC21248117ym6), TuplesKt.to(C2520509nU.class, C2520509nU.b), TuplesKt.to(C0AY7.class, C0AY7.i), TuplesKt.to(C2474309g2.class, C2474309g2.c), TuplesKt.to(C2553709sq.class, C2553709sq.d), TuplesKt.to(C2511309m0.class, C2511309m0.c), TuplesKt.to(C2527309oa.class, C2527309oa.e), TuplesKt.to(C09Z8.class, C09Z8.l), TuplesKt.to(IDressModelWrapper.class, interfaceC21248117ym7), TuplesKt.to(DressModelWrapper.class, interfaceC21248117ym7));
    }
}
