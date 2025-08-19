package X;

import com.bytedance.android.live.profit.scoreboard.dto.GameToolCounterMessageImpl;
import com.bytedance.android.live.profit.scoreboard.dto.GameToolRoundMessageImpl;
import com.bytedance.android.livesdk.message.model.AnchorLinkmicBackstageInviteMessage;
import com.bytedance.android.livesdk.message.model.AssetEffectUtilMessage;
import com.bytedance.android.livesdk.message.model.AssetMessage;
import com.bytedance.android.livesdk.message.model.AtmosphereEffectMessage;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.BattleDrawPropCardMessage;
import com.bytedance.android.livesdk.message.model.BindingGiftMessage;
import com.bytedance.android.livesdk.message.model.CarnivalTouchMessage;
import com.bytedance.android.livesdk.message.model.DiamondScoreMessage;
import com.bytedance.android.livesdk.message.model.DressDownloadMessage;
import com.bytedance.android.livesdk.message.model.EcomFansClubMessage;
import com.bytedance.android.livesdk.message.model.FansclubMessage;
import com.bytedance.android.livesdk.message.model.FreeCellGiftMessage;
import com.bytedance.android.livesdk.message.model.GiftConsumeRemindMessage;
import com.bytedance.android.livesdk.message.model.GiftMessage;
import com.bytedance.android.livesdk.message.model.GiftPlayEventMessage;
import com.bytedance.android.livesdk.message.model.GiftSortMessage;
import com.bytedance.android.livesdk.message.model.GiftUpdateMessage;
import com.bytedance.android.livesdk.message.model.GiftVoteMessage;
import com.bytedance.android.livesdk.message.model.GroupContainerUpdateMessage;
import com.bytedance.android.livesdk.message.model.GroupLiveGiftRecipientRecommendMessage;
import com.bytedance.android.livesdk.message.model.GroupShowUserUpdateMessage;
import com.bytedance.android.livesdk.message.model.GroupUpdateMessage;
import com.bytedance.android.livesdk.message.model.GuideMessage;
import com.bytedance.android.livesdk.message.model.LightGiftMessage;
import com.bytedance.android.livesdk.message.model.LiveplaysHonorMessage;
import com.bytedance.android.livesdk.message.model.LotteryCandidateEventMessage;
import com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage;
import com.bytedance.android.livesdk.message.model.LotteryEventMessage;
import com.bytedance.android.livesdk.message.model.LotteryStatusUgSyncMessage;
import com.bytedance.android.livesdk.message.model.LuckyBoxEndMessage;
import com.bytedance.android.livesdk.message.model.LuckyBoxMessage;
import com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage;
import com.bytedance.android.livesdk.message.model.LuckyBoxTempStatusMessage;
import com.bytedance.android.livesdk.message.model.PrizeNoticeMessage;
import com.bytedance.android.livesdk.message.model.ProfitReportMessage;
import com.bytedance.android.livesdk.message.model.RankListAwardMessage;
import com.bytedance.android.livesdk.message.model.SubScribeInfoMessage;
import com.bytedance.android.livesdk.message.model.TaskRewardToastMessage;
import com.bytedance.android.livesdk.message.model.TopEffectMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.09Xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2429209Xb {
    public static final Map<String, Class<? extends BaseLiveMessage>> LIZ;

    public static Map LIZ() {
        return LIZ;
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MessageType.GIFT.getWsMethod(), GiftMessage.class);
        linkedHashMap.put(MessageType.GUIDE_MESSAGE.getWsMethod(), GuideMessage.class);
        linkedHashMap.put(MessageType.DOODLE_GIFT.getWsMethod(), C0ADT.class);
        linkedHashMap.put(MessageType.ASSET_MESSAGE.getWsMethod(), AssetMessage.class);
        linkedHashMap.put(MessageType.ASSET_EFFECT_UTIL_MESSAGE.getWsMethod(), AssetEffectUtilMessage.class);
        linkedHashMap.put(MessageType.GIFT_UPDATE.getWsMethod(), GiftUpdateMessage.class);
        linkedHashMap.put(MessageType.GIFT_SORT.getWsMethod(), GiftSortMessage.class);
        linkedHashMap.put(MessageType.FREE_CELL_GIFT_MESSAGE.getWsMethod(), FreeCellGiftMessage.class);
        linkedHashMap.put(MessageType.BINDING_GIFT_MESSAGE.getWsMethod(), BindingGiftMessage.class);
        linkedHashMap.put(MessageType.GIFT_VOTE_MESSAGE.getWsMethod(), GiftVoteMessage.class);
        linkedHashMap.put(MessageType.LUCKY_BOX_END.getWsMethod(), LuckyBoxEndMessage.class);
        linkedHashMap.put(MessageType.LUCKY_BOX.getWsMethod(), LuckyBoxMessage.class);
        linkedHashMap.put(MessageType.LUCKY_BOX_TEMP_STATUS.getWsMethod(), LuckyBoxTempStatusMessage.class);
        linkedHashMap.put(MessageType.LUCKY_BOX_REWARD_MESSAGE.getWsMethod(), LuckyBoxRewardMessage.class);
        linkedHashMap.put(MessageType.LOTTERY_V2_EVENT.getWsMethod(), LotteryEventMessage.class);
        linkedHashMap.put(MessageType.LOTTERY_CANDIDATE_EVENT.getWsMethod(), LotteryCandidateEventMessage.class);
        linkedHashMap.put(MessageType.LOTTERY_DRAW_RESULT_EVENT.getWsMethod(), LotteryDrawResultEventMessage.class);
        linkedHashMap.put(MessageType.LOTTERY_LOTTERY_STATUS_REFRESH_EVENT.getWsMethod(), LotteryStatusUgSyncMessage.class);
        linkedHashMap.put(MessageType.FANS_CLUB.getWsMethod(), FansclubMessage.class);
        linkedHashMap.put(MessageType.ECOM_FANS_CLUB.getWsMethod(), EcomFansClubMessage.class);
        linkedHashMap.put(MessageType.GIFT_CONSUMER_REMAIN_MESSAGE.getWsMethod(), GiftConsumeRemindMessage.class);
        linkedHashMap.put(MessageType.GAME_UPDATE_PRESENT_MESSAGE.getWsMethod(), C2479209gp.class);
        linkedHashMap.put(MessageType.GROUP_SHOW_USER_UPDATE.getWsMethod(), GroupShowUserUpdateMessage.class);
        linkedHashMap.put(MessageType.TASK_REWARD_TOAST_MESSAGE.getWsMethod(), TaskRewardToastMessage.class);
        linkedHashMap.put(MessageType.DRESS_DOWNLOAD_MESSAGE.getWsMethod(), DressDownloadMessage.class);
        linkedHashMap.put(MessageType.SUBSCRIBE_INFO.getWsMethod(), SubScribeInfoMessage.class);
        linkedHashMap.put(MessageType.PRIZE_NOTICE_MESSAGE.getWsMethod(), PrizeNoticeMessage.class);
        linkedHashMap.put(MessageType.LIGHT_GIFT_MESSAGE.getWsMethod(), LightGiftMessage.class);
        linkedHashMap.put(MessageType.GAME_TOOL_ROUND_MESSAGE.getWsMethod(), GameToolRoundMessageImpl.class);
        linkedHashMap.put(MessageType.GAME_TOOL_COUNTER_MESSAGE.getWsMethod(), GameToolCounterMessageImpl.class);
        linkedHashMap.put(MessageType.PROFIT_REPORT_MESSAGE.getWsMethod(), ProfitReportMessage.class);
        linkedHashMap.put(MessageType.BATTLE_DRAW_PROP_CARD_MESSAGE.getWsMethod(), BattleDrawPropCardMessage.class);
        linkedHashMap.put(MessageType.CARNIVAL_TOUCH_MESSAGE.getWsMethod(), CarnivalTouchMessage.class);
        linkedHashMap.put(MessageType.GROUP_MEMBER_UPDATE_MESSAGE.getWsMethod(), GroupUpdateMessage.class);
        linkedHashMap.put(MessageType.GROUP_COMPONENT_CONTAINER_MESSAGE.getWsMethod(), GroupContainerUpdateMessage.class);
        linkedHashMap.put(MessageType.LIVE_DIAMOND_SCORE_MESSAGE.getWsMethod(), DiamondScoreMessage.class);
        linkedHashMap.put(MessageType.GROUP_LIVE_GIFT_RECIPIENT_RECOMMEND_MESSAGE.getWsMethod(), GroupLiveGiftRecipientRecommendMessage.class);
        linkedHashMap.put(MessageType.DAILY_RANK_AWARD.getWsMethod(), RankListAwardMessage.class);
        linkedHashMap.put(MessageType.TOP_EFFECT_MESSAGE.getWsMethod(), TopEffectMessage.class);
        linkedHashMap.put(MessageType.ATMOSPHERE_EFFECT_MESSAGE.getWsMethod(), AtmosphereEffectMessage.class);
        linkedHashMap.put(MessageType.OPEN_PLATFORM_LIVE_PLAY_HONOR_MESSAGE.getWsMethod(), LiveplaysHonorMessage.class);
        linkedHashMap.put(MessageType.GIFT_PLAY_EVENT_MESSAGE.getWsMethod(), GiftPlayEventMessage.class);
        linkedHashMap.put(MessageType.ANCHOR_LINK_MIC_BACKSTAGE_INVITE_MESSAGE.getWsMethod(), AnchorLinkmicBackstageInviteMessage.class);
        LIZ = linkedHashMap;
    }
}
