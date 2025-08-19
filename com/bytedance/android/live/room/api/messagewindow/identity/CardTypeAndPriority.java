package com.bytedance.android.live.room.api.messagewindow.identity;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CardTypeAndPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardTypeAndPriority[] $VALUES;
    public static final CardTypeAndPriority AnchorPkFeedback;
    public static final CardTypeAndPriority AssembledIntroduceCard;
    public static final CardTypeAndPriority AudienceLink;
    public static final CardTypeAndPriority Banner;
    public static final CardTypeAndPriority BottomBannerReadPackage;
    public static final CardTypeAndPriority DrawAndGuess;
    public static final CardTypeAndPriority KtvOrder;
    public static final CardTypeAndPriority LightFeedback;
    public static final CardTypeAndPriority LiveAppWidgetGuide;
    public static final CardTypeAndPriority LiveMiniApp;
    public static final CardTypeAndPriority MicRoomFollowCard;
    public static final CardTypeAndPriority PaidLiveInteract;
    public static final CardTypeAndPriority PaidLiveShareTicket;
    public static final CardTypeAndPriority PaidLiveTicketSale;
    public static final CardTypeAndPriority PaidLiveTrialPayGuide;
    public static final CardTypeAndPriority PaidProfile;
    public static final CardTypeAndPriority Test;
    public static final CardTypeAndPriority Unknown;
    public static final CardTypeAndPriority VSEpisodeInteract;
    public static final CardTypeAndPriority VideoTalk;
    public static final CardTypeAndPriority WatchVideo;
    public static final CardTypeAndPriority WelfareProject;
    public final String desc;
    public final int priority;
    public final String type;

    public static EnumEntries<CardTypeAndPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getType() {
        return this.type;
    }

    public static CardTypeAndPriority[] values() {
        return (CardTypeAndPriority[]) $VALUES.clone();
    }

    static {
        CardTypeAndPriority cardTypeAndPriority = new CardTypeAndPriority("Test", 0, "Test", 9999, "测试卡片");
        Test = cardTypeAndPriority;
        CardTypeAndPriority cardTypeAndPriority2 = new CardTypeAndPriority("Unknown", 1, "Unknown", 0, "未知卡片");
        Unknown = cardTypeAndPriority2;
        CardTypeAndPriority cardTypeAndPriority3 = new CardTypeAndPriority("LightFeedback", 2, "FeedbackBanner", 1000, "满意度反馈");
        LightFeedback = cardTypeAndPriority3;
        CardTypeAndPriority cardTypeAndPriority4 = new CardTypeAndPriority("AnchorPkFeedback", 3, "FeedbackBanner", 1000, "主播pk反馈");
        AnchorPkFeedback = cardTypeAndPriority4;
        CardTypeAndPriority cardTypeAndPriority5 = new CardTypeAndPriority("LiveAppWidgetGuide", 4, "LiveAppWidgetGuide", 1000, "直播桌面组件引导");
        LiveAppWidgetGuide = cardTypeAndPriority5;
        CardTypeAndPriority cardTypeAndPriority6 = new CardTypeAndPriority("Banner", 5, "Banner", 1100, "右下角banner");
        Banner = cardTypeAndPriority6;
        CardTypeAndPriority cardTypeAndPriority7 = new CardTypeAndPriority("DrawAndGuess", 6, "GamePlayerWindow", 1200, "你画我猜");
        DrawAndGuess = cardTypeAndPriority7;
        CardTypeAndPriority cardTypeAndPriority8 = new CardTypeAndPriority("WatchVideo", 7, "AnchorVideoPlay", 1200, "主播看视频");
        WatchVideo = cardTypeAndPriority8;
        CardTypeAndPriority cardTypeAndPriority9 = new CardTypeAndPriority("AudienceLink", 8, "StrongReminder", 1200, "观众连线（两个人，右下角有小窗");
        AudienceLink = cardTypeAndPriority9;
        CardTypeAndPriority cardTypeAndPriority10 = new CardTypeAndPriority("VideoTalk", 9, "BigPartyLinkMic", 1200, "聊天室，在右边的那种");
        VideoTalk = cardTypeAndPriority10;
        CardTypeAndPriority cardTypeAndPriority11 = new CardTypeAndPriority("VSEpisodeInteract", 10, "VSEpisodeInteract", 1300, "节目互动组件");
        VSEpisodeInteract = cardTypeAndPriority11;
        CardTypeAndPriority cardTypeAndPriority12 = new CardTypeAndPriority("MicRoomFollowCard", 11, "MicRoomFollowCard", 1300, "麦序房关注卡片");
        MicRoomFollowCard = cardTypeAndPriority12;
        CardTypeAndPriority cardTypeAndPriority13 = new CardTypeAndPriority("KtvOrder", 12, "KTVOrderSongEntrance", 1400, "ktv点歌单");
        KtvOrder = cardTypeAndPriority13;
        CardTypeAndPriority cardTypeAndPriority14 = new CardTypeAndPriority("PaidProfile", 13, "PaidProfile", 1500, "付费连线讲解卡");
        PaidProfile = cardTypeAndPriority14;
        CardTypeAndPriority cardTypeAndPriority15 = new CardTypeAndPriority("LiveMiniApp", 14, "LiveMiniApp", 1600, "直播小程序卡");
        LiveMiniApp = cardTypeAndPriority15;
        CardTypeAndPriority cardTypeAndPriority16 = new CardTypeAndPriority("AssembledIntroduceCard", 15, "AssembledIntroduceCard", 1600, "聚合讲解卡，电商、游戏、团购、小程序、小风车、本地生活……，通过RightCardPlaceHolder实现的都是这个卡");
        AssembledIntroduceCard = cardTypeAndPriority16;
        CardTypeAndPriority cardTypeAndPriority17 = new CardTypeAndPriority("WelfareProject", 16, "WelfareProject", 1600, "公益组件卡");
        WelfareProject = cardTypeAndPriority17;
        CardTypeAndPriority cardTypeAndPriority18 = new CardTypeAndPriority("PaidLiveInteract", 17, "PaywallVoteView", 1700, "付费互动组件");
        PaidLiveInteract = cardTypeAndPriority18;
        CardTypeAndPriority cardTypeAndPriority19 = new CardTypeAndPriority("PaidLiveTicketSale", 18, "PaywallTicketCard", 1800, "付费直播售票讲解卡");
        PaidLiveTicketSale = cardTypeAndPriority19;
        CardTypeAndPriority cardTypeAndPriority20 = new CardTypeAndPriority("PaidLiveShareTicket", 19, "PaidLiveShareTicket", 1900, "付费金主感知赠票卡（助力票）");
        PaidLiveShareTicket = cardTypeAndPriority20;
        CardTypeAndPriority cardTypeAndPriority21 = new CardTypeAndPriority("PaidLiveTrialPayGuide", 20, "PaidLiveTrialPayGuide", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, "付费试看引导");
        PaidLiveTrialPayGuide = cardTypeAndPriority21;
        CardTypeAndPriority cardTypeAndPriority22 = new CardTypeAndPriority("BottomBannerReadPackage", 21, "bottomBannerReadPackage", 3000, "右下角banner红包优先级");
        BottomBannerReadPackage = cardTypeAndPriority22;
        CardTypeAndPriority[] cardTypeAndPriorityArr = {cardTypeAndPriority, cardTypeAndPriority2, cardTypeAndPriority3, cardTypeAndPriority4, cardTypeAndPriority5, cardTypeAndPriority6, cardTypeAndPriority7, cardTypeAndPriority8, cardTypeAndPriority9, cardTypeAndPriority10, cardTypeAndPriority11, cardTypeAndPriority12, cardTypeAndPriority13, cardTypeAndPriority14, cardTypeAndPriority15, cardTypeAndPriority16, cardTypeAndPriority17, cardTypeAndPriority18, cardTypeAndPriority19, cardTypeAndPriority20, cardTypeAndPriority21, cardTypeAndPriority22};
        $VALUES = cardTypeAndPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardTypeAndPriorityArr);
    }

    public static CardTypeAndPriority valueOf(String str) {
        return (CardTypeAndPriority) Enum.valueOf(CardTypeAndPriority.class, str);
    }

    public CardTypeAndPriority(String str, int i, String str2, int i2, String str3) {
        this.type = str2;
        this.priority = i2;
        this.desc = str3;
    }
}
