package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.IDUrlModel;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.ABMediaMessageFailureOpt;
import com.ss.android.ugc.aweme.im.abtest.ImTextMergeEmojiExperiment;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.ActionContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.NewYearCelebrateContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.StrangerLabelInfoContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.coupon.model.ShareEnterPriseCouponContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model.FeedVoipShareContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.model.ImOneCardViewContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.setmanager.SetManagerContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.SubscribeContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemCompatContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.update.VideoUpdateTipsContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge.UrgeLeaveContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.model.VideoRedEnvelopeContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.model.VideoRedEnvelopeNewYearContent;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioNewContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeUtils;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMCloseFriendSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMEnableChatNoticeCFEntrance;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMLightInteractionNoticeSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatWallpaperCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollectCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommandShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonRedEnvelopeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CreatorBatchManagementInviteFansContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EPlatformCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FeedLiveShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FriendVideoDmCommentContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HotspotCommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMCloudGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteV2Content;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveChannelShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveMatrixInvitationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ModularNoticeReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketExchangeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketGroupV2Content;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareChallengeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCollectsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCompilationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareEmojiResourceContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowV3Content;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiRankContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareRankingListContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareStickerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTemplateContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTrendsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebFromThirdContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StickerEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.security.privicy.ImAbSendMessageCheckExperiment;
import com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationSetting;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.model.SendEmojiRequest;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.CloseFriendRelationUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS91S0400000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0vBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736770vBg {
    public static C1736860vBp LIZLLL() {
        return new C1736860vBp(new Integer[]{7, 8, 77, 20, 26, 58, 61, 66, 70, 94, 88, 67, 5, 110, 142, 146, 152, 166});
    }

    public static void LIZIZ(Message message) {
        LIZJ(message, false, null);
    }

    public static void LJJII(Message message) {
        if (message != null) {
            C1745320vPT.LIZ().LJIIL(message, false);
        }
    }

    public static void LJIL(Message message) {
        LJJI(message, C1717280ugF.LIZJ(C1723450uqC.LIZ().LJI(Long.valueOf(message.getConversationShortId()))), null);
    }

    public static long LJII(Message message) {
        if (message == null) {
            return 0L;
        }
        if (message.getMsgType() == 5 && message.getLocalExt() != null && message.getLocalExt().containsKey("awe:create_time")) {
            String str = message.getLocalExt().get("awe:create_time");
            if (str != null) {
                return Long.valueOf(str).longValue();
            }
            return message.getCreatedAt();
        }
        return message.getCreatedAt();
    }

    public static boolean LJIIJ(Message message) {
        int msgType = message.getMsgType();
        if (msgType != 27 && msgType != 2 && msgType != 30 && msgType != 8 && msgType != 168 && msgType != 77 && msgType != 12 && msgType != 91 && msgType != 92 && msgType != 111 && msgType != 116) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJJI(Message message) {
        Map<String, String> ext = message.getExt();
        if (ext != null && ext.containsKey("source_aid")) {
            return TextUtils.equals(ext.get("source_aid"), String.valueOf(1349));
        }
        return false;
    }

    public static Boolean LJIILIIL(Message message) {
        if (message.isRecalled() && message.getExt() != null && message.getExt().containsKey("s:recall_uid")) {
            if (String.valueOf(message.getSender()).equals(message.getExt().get("s:recall_uid"))) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public static Pair<Boolean, Integer> LJIIL(Message message) {
        int iIntValue;
        if ((message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT || message.getConversationType() == IMEnum.ConversationType.THREAD_CHAT) && message.isRecalled() && message.getExt() != null && message.getExt().containsKey("s:recall_role")) {
            String str = message.getExt().get("s:recall_role");
            if (!TextUtils.isEmpty(str) && ((iIntValue = Integer.valueOf(str).intValue()) == GroupRole.OWNER.getValue() || iIntValue == GroupRole.MANAGER.getValue())) {
                return new Pair<>(Boolean.TRUE, Integer.valueOf(iIntValue));
            }
        }
        return new Pair<>(Boolean.FALSE, -1);
    }

    public static Boolean LJIILLIIL(Message message) {
        Object contentObj = message.getContentObj();
        boolean z = true;
        if (message.getMsgType() == 1 && contentObj != null && (contentObj instanceof BaseContent)) {
            int type = ((BaseContent) message.getContentObj()).getType();
            if (type != 248) {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notShow：needFilter=");
            sb.append(z);
            sb.append(",aweType=");
            sb.append(type);
            IMLog.i("FilterMsg", StringBuilderCache.release(sb));
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }

    public static int LJIIIIZZ(C1733220v5x c1733220v5x) {
        String strLJIIJJI;
        if (!(c1733220v5x instanceof BaseContent)) {
            return -1;
        }
        if (c1733220v5x instanceof ShareWebFromThirdContent) {
            return 60;
        }
        if (c1733220v5x instanceof TextContent) {
            if (((TextContent) c1733220v5x).getIsOnceView()) {
                return 104;
            }
            return 7;
        }
        if (c1733220v5x instanceof RefContent) {
            return 83;
        }
        if (c1733220v5x instanceof SystemContent) {
            return 1;
        }
        if (c1733220v5x instanceof SystemCompatContent) {
            return 1006;
        }
        if (c1733220v5x instanceof SharePictureContent) {
            return 12;
        }
        if (c1733220v5x instanceof SharePhotosContent) {
            return 77;
        }
        if (c1733220v5x instanceof ShareMusicContent) {
            return 22;
        }
        if (c1733220v5x instanceof ShareTrendsContent) {
            return 182;
        }
        if (c1733220v5x instanceof ShareAwemeContent) {
            if (((ShareAwemeContent) c1733220v5x).getAwemeType() == 163) {
                return 168;
            }
            return 8;
        }
        if (c1733220v5x instanceof CommandShareContent) {
            return 13;
        }
        if (c1733220v5x instanceof StoryPictureContent) {
            StoryPictureContent storyPictureContent = (StoryPictureContent) c1733220v5x;
            if (storyPictureContent.isOnceView()) {
                return 91;
            }
            if (storyPictureContent.isChangeView) {
                return 111;
            }
            return 27;
        }
        if (c1733220v5x instanceof OnlyPictureContent) {
            return 2;
        }
        if (c1733220v5x instanceof EmojiContent) {
            if (c1733220v5x instanceof StickerEmojiContent) {
                return 51;
            }
            return 5;
        }
        if (c1733220v5x instanceof VideoUpdateTipsContent) {
            return 14;
        }
        if (c1733220v5x instanceof CommentContent) {
            return 16;
        }
        if (c1733220v5x instanceof CommentPageReplyContent) {
            return 167;
        }
        if (c1733220v5x instanceof EncryptAudioContent) {
            return 501;
        }
        if (c1733220v5x instanceof EncryptAudioNewContent) {
            return 109;
        }
        if (c1733220v5x instanceof AudioContent) {
            return 17;
        }
        if (c1733220v5x instanceof SharePoiContent) {
            return 20;
        }
        if (c1733220v5x instanceof ShareCouponContent) {
            return 28;
        }
        if (c1733220v5x instanceof SharePoiRankContent) {
            return 63;
        }
        if (c1733220v5x instanceof ShareRankingListContent) {
            if (((BaseContent) c1733220v5x).getType() == 2301) {
                return 23;
            }
            return 18;
        }
        if (c1733220v5x instanceof ShareChallengeContent) {
            return 19;
        }
        if (c1733220v5x instanceof ShareMiniAppContent) {
            return 24;
        }
        if (c1733220v5x instanceof ShareVsLiveContent) {
            return 76;
        }
        if (c1733220v5x instanceof ShareLiveContent) {
            return 21;
        }
        if (c1733220v5x instanceof ShareUserContent) {
            return 25;
        }
        if (c1733220v5x instanceof ShareWebContent) {
            return 26;
        }
        if (c1733220v5x instanceof StoryVideoContent) {
            StoryVideoContent storyVideoContent = (StoryVideoContent) c1733220v5x;
            if (storyVideoContent.isOnceView()) {
                return 92;
            }
            if (storyVideoContent.isChangeView) {
                return 116;
            }
            return 30;
        }
        if (c1733220v5x instanceof StoryReplyContent) {
            return 32;
        }
        if (c1733220v5x instanceof CommonRedEnvelopeContent) {
            return 35;
        }
        if (c1733220v5x instanceof VideoRedEnvelopeContent) {
            return 36;
        }
        if (c1733220v5x instanceof VideoRedEnvelopeNewYearContent) {
            return 38;
        }
        if (c1733220v5x instanceof SelfStoryReplyContent) {
            return 53;
        }
        if (c1733220v5x instanceof ShareGoodContent) {
            return 61;
        }
        if (c1733220v5x instanceof ShareGoodWindowContent) {
            return 62;
        }
        if (c1733220v5x instanceof ShareGoodWindowV3Content) {
            return 64;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getEnterpriseMsgCard().LIZJ(c1733220v5x)) {
            return 65;
        }
        if (platformAbility.getEnterpriseMsgCard().LIZIZ(c1733220v5x)) {
            return 66;
        }
        if (c1733220v5x instanceof EPlatformCardContent) {
            return 70;
        }
        if (c1733220v5x instanceof ImOneCardViewContent) {
            return 88;
        }
        if (c1733220v5x instanceof ImBulletViewContent) {
            return 110;
        }
        if (c1733220v5x instanceof GroupInviteContent) {
            return 58;
        }
        if (c1733220v5x instanceof GroupNoticeContent) {
            return 1001;
        }
        if (c1733220v5x instanceof ShareCompilationContent) {
            return 71;
        }
        if (c1733220v5x instanceof SharePlayletContent) {
            return 86;
        }
        if (c1733220v5x instanceof ShareStickerContent) {
            return 72;
        }
        if (c1733220v5x instanceof ShareTemplateContent) {
            return 183;
        }
        if (c1733220v5x instanceof ChatCallContent) {
            CrashlyticsWrapper.log("Cannot send chat call message!!!");
            return 73;
        }
        if (c1733220v5x instanceof ActionContent) {
            return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        if (c1733220v5x instanceof FlamePetSynopsisContent) {
            return 146;
        }
        if (c1733220v5x instanceof RedPacketContent) {
            return 74;
        }
        if (!(c1733220v5x instanceof RedPacketGroupV2Content) && !(c1733220v5x instanceof RedPacketExchangeContent)) {
            if (c1733220v5x instanceof FriendVideoDmCommentContent) {
                return 75;
            }
            if (c1733220v5x instanceof FeedLiveShareContent) {
                return 1013;
            }
            if (c1733220v5x instanceof DirectInviteContent) {
                return 78;
            }
            if (c1733220v5x instanceof ShareLocationContent) {
                return 502;
            }
            if (c1733220v5x instanceof IMGameInviteContent) {
                return 79;
            }
            if (c1733220v5x instanceof ShareEnterPriseCouponContent) {
                return 94;
            }
            if (c1733220v5x instanceof ShareFansCouponContent) {
                return 80;
            }
            if (c1733220v5x instanceof SubscribeContent) {
                return 81;
            }
            if (c1733220v5x instanceof UrgeLeaveContent) {
                return 85;
            }
            if (c1733220v5x instanceof IMGameInviteV2Content) {
                return 82;
            }
            if (c1733220v5x instanceof FeedVoipShareContent) {
                return 90;
            }
            if (c1733220v5x instanceof FansGroupMileStoneContent) {
                return 9992;
            }
            if (c1733220v5x instanceof CreatorBatchManagementInviteFansContent) {
                return 99;
            }
            if (c1733220v5x instanceof NewYearCelebrateContent) {
                return 9988;
            }
            if (c1733220v5x instanceof StrangerLabelInfoContent) {
                return 9986;
            }
            if (c1733220v5x instanceof DspMusicContent) {
                return 87;
            }
            if (c1733220v5x instanceof IMCloudGameInviteContent) {
                return 96;
            }
            if (c1733220v5x instanceof IMGameShareInviteContent) {
                return 97;
            }
            if (c1733220v5x instanceof CommentShareContent) {
                return 105;
            }
            if (c1733220v5x instanceof HotspotCommentShareContent) {
                return 120;
            }
            if (c1733220v5x instanceof ChatWallpaperCardContent) {
                return 115;
            }
            if (c1733220v5x instanceof ExchangeAnswerContent) {
                return 118;
            }
            if (platformAbility.getEnterpriseMsgCard().LIZLLL(c1733220v5x)) {
                return 67;
            }
            if (c1733220v5x instanceof ShareCollectsContent) {
                return 102;
            }
            if (c1733220v5x instanceof ShareCloseFriendContent) {
                return 108;
            }
            if (c1733220v5x instanceof LiveChannelShareContent) {
                return 106;
            }
            if (c1733220v5x instanceof LightInteractiveReplyContent) {
                return 114;
            }
            if (c1733220v5x instanceof ShareEmojiResourceContent) {
                return 112;
            }
            if (c1733220v5x instanceof SetManagerContent) {
                return BuildConfig.VERSION_CODE;
            }
            if (c1733220v5x instanceof ShareLongVideoContent) {
                return 117;
            }
            if (c1733220v5x instanceof ShareMergeContent) {
                return 136;
            }
            if (c1733220v5x instanceof LiveMatrixInvitationContent) {
                return 119;
            }
            if (c1733220v5x instanceof ModularNoticeReplyContent) {
                return 134;
            }
            if (c1733220v5x instanceof GroupChainsContent) {
                return 152;
            }
            if (c1733220v5x instanceof CollectCardContent) {
                return 142;
            }
            if (c1733220v5x instanceof FileContent) {
                return 150;
            }
            if (c1733220v5x instanceof NewShootTogetherContent) {
                return 153;
            }
            if (c1733220v5x instanceof FacialGuessContent) {
                return 166;
            }
            if (c1733220v5x instanceof AIPlogMsgContent) {
                return 155;
            }
            if (c1733220v5x instanceof ChapterShareContent) {
                return 154;
            }
            HashMap map = new HashMap();
            if (c1733220v5x != null) {
                try {
                    strLJIIJJI = GsonUtil.LJIIJJI(c1733220v5x);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.MessageUtil", "getMsgType", "java/lang/Exception", ProfileManager.VERSION);
                    map.put("error", e.getMessage());
                }
            } else {
                strLJIIJJI = "";
            }
            map.put("error", strLJIIJJI);
            C568800MCl.LJIIIZ("error_msg_content", null, "im_event", map);
            return -1;
        }
        return 140;
    }

    public static void LJIJI(Message message) {
        MsgRefInfoWrapper msgRefInfoWrapper;
        EmojiContent emojiContent;
        String str;
        UrlModel url;
        String uri;
        String localPathFromExt;
        ShareLocationContent shareLocationContent;
        StoryVideoContent storyVideoContent;
        MsgRefInfoWrapper msgRefInfoWrapper2;
        String str2;
        if (message == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        message.addLocalExt("key_resend", ProfileManager.VERSION);
        final String str3 = null;
        if (message.getMsgType() != 2 && !C1729600v07.LJJJIL(message)) {
            if (C1729600v07.LJJJJ(message)) {
                VideoMsgSender.LJFF.getClass();
                if (C1729600v07.LJJJJ(message) && (storyVideoContent = (StoryVideoContent) GsonUtil.LJ(StoryVideoContent.class, message.getContent())) != null) {
                    C1744450vO4.LJFF.getClass();
                    if (message.getReferenceInfo() != null) {
                        ReferenceInfo referenceInfo = message.getReferenceInfo();
                        Intrinsics.checkNotNullExpressionValue(referenceInfo, "getReferenceInfo(...)");
                        msgRefInfoWrapper2 = new MsgRefInfoWrapper(referenceInfo);
                    } else {
                        msgRefInfoWrapper2 = null;
                    }
                    if (storyVideoContent.logParams == null) {
                        HashMap<String, String> map = new HashMap<>();
                        map.put("upload_method", "resend");
                        storyVideoContent.logParams = map;
                    }
                    Map<String, String> localExt = message.getLocalExt();
                    if (localExt != null) {
                        str2 = localExt.get("l:media_file_origin_uri");
                    } else {
                        str2 = null;
                    }
                    storyVideoContent.setOriginFileLocalUri(str2);
                    C1736880vBr c1736880vBr = new C1736880vBr(message);
                    ABMediaMessageFailureOpt aBMediaMessageFailureOpt = ABMediaMessageFailureOpt.LIZ;
                    Message message2 = c1736880vBr.LIZ;
                    aBMediaMessageFailureOpt.getClass();
                    if (!ABMediaMessageFailureOpt.LIZIZ(storyVideoContent, message2)) {
                        IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "resendVideoMediaMsg not valid", null);
                        return;
                    }
                    String conversationId = message.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    C1744450vO4.LJIIJJI(conversationId, null, storyVideoContent, jCurrentTimeMillis, null, msgRefInfoWrapper2, null, null, null, null, c1736880vBr);
                    return;
                }
                return;
            }
            if (C1729600v07.LJJIJIIJI(message)) {
                C1744440vO3 c1744440vO3LIZIZ = C1744440vO3.LJFF.LIZIZ();
                c1744440vO3LIZIZ.getClass();
                StringBuilder sb = new StringBuilder();
                message.setMsgStatus(0);
                LJJIFFI(message, UpdateMessageParam.LIZ());
                BaseContent baseContentLIZIZ = C576640Mcl.LIZIZ(message, true, sb);
                if (!(baseContentLIZIZ instanceof AudioContent)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AudioMsgSender logger: ");
                    sb2.append(sb.toString());
                    String strRelease = StringBuilderCache.release(sb2);
                    IMLog.LIZJ(strRelease);
                    Ensure.ensureNotReachHere(strRelease);
                }
                c1744440vO3LIZIZ.LIZLLL(message, baseContentLIZIZ, jCurrentTimeMillis, null);
                return;
            }
            if (message.getMsgType() == 502) {
                C1736800vBj c1736800vBj = C1736800vBj.LJFF;
                if (message.getMsgType() != 502 || (localPathFromExt = ShareLocationContent.Companion.getLocalPathFromExt(message)) == null || (shareLocationContent = (ShareLocationContent) GsonUtil.LJ(ShareLocationContent.class, message.getContent())) == null) {
                    return;
                }
                message.setMsgStatus(0);
                UpdateMessageParam.LJIIIIZZ.getClass();
                CommonExtKt.addMessage(message, UpdateMessageParam.LJIIIZ);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("re start upload image: ");
                sb3.append(localPathFromExt);
                IMLog.i("im_share_location", StringBuilderCache.release(sb3));
                C1736800vBj.LJFF.LJ(localPathFromExt, message, shareLocationContent);
                return;
            }
            if (C1729600v07.LJJI(message)) {
                C1736850vBo c1736850vBo = C1736850vBo.LJFF;
                if (!C1729600v07.LJJI(message) || (emojiContent = (EmojiContent) GsonUtil.LJII(EmojiContent.class, message.getContent())) == null) {
                    return;
                }
                if (emojiContent.getUrl() != null && (url = emojiContent.getUrl()) != null && (uri = url.getUri()) != null && !StringsKt__StringsJVMKt.startsWith$default(uri, "file://", false, 2, null)) {
                    message.setMsgStatus(0);
                    LJIL(message);
                    return;
                }
                message.setMsgStatus(0);
                LIZ(message, null, null, null);
                C1736850vBo c1736850vBo2 = C1736850vBo.LJFF;
                c1736850vBo2.getClass();
                Map<String, String> localExt2 = message.getLocalExt();
                if (localExt2 == null || (str = localExt2.get("ext_generate_emoji_local_path")) == null) {
                    return;
                }
                Map<String, String> ext = message.getExt();
                if (ext != null) {
                    str3 = ext.get("ext_generate_emoji_unique_word");
                }
                TransmitHandler mMainHandler = c1736850vBo2.LIZ;
                Intrinsics.checkNotNullExpressionValue(mMainHandler, "mMainHandler");
                C1737340vCb c1737340vCb = new C1737340vCb(mMainHandler, emojiContent, message, str);
                c1737340vCb.h = str;
                c1737340vCb.LJIL(new InterfaceC558330LoK() { // from class: X.0vA3
                    @Override // X.InterfaceC558370LoO
                    public final void LIZIZ(double d) {
                    }

                    @Override // X.InterfaceC558370LoO
                    public final void LIZJ(C558620Lon c558620Lon) {
                    }

                    @Override // X.InterfaceC558330LoK
                    public final void LJIILL(UrlModel urlModel, String str4, boolean z) {
                        C0IQS c0iqs;
                        Map<String, UrlModel> map2 = C1735720v9z.LIZ;
                        String str5 = str3;
                        if (ImTextMergeEmojiExperiment.LIZ() && str5 != null) {
                            Map<String, C0IQS> map3 = C1735720v9z.LIZIZ;
                            if (map3.containsKey(str5) && (c0iqs = (C0IQS) ((LinkedHashMap) map3).get(str5)) != null) {
                                int i = c0iqs.LIZIZ - 1;
                                c0iqs.LIZIZ = i;
                                if (i <= 0) {
                                    map3.remove(str5);
                                    C553310LgE.LJ(map3);
                                    C1735850vAC<String, String> c1735850vAC = C1735720v9z.LIZLLL;
                                    c1735850vAC.put(str5, c0iqs.LIZ);
                                    C1754050vdY.LJ().LJLIIL(c1735850vAC.snapshot());
                                } else {
                                    map3.put(str5, c0iqs);
                                    C553310LgE.LJ(map3);
                                }
                            }
                        }
                        C1735720v9z.LIZ(urlModel, str3);
                    }
                });
                c1737340vCb.e = System.currentTimeMillis();
                c1736850vBo2.LIZ(c1737340vCb);
                return;
            }
            if (message.getMsgType() == 5 && (message.getContentObj() instanceof EmojiContent) && ((EmojiContent) message.getContentObj()).getSpecialResourceType() == 5) {
                EmojiContent emojiContent2 = (EmojiContent) message.getContentObj();
                IDUrlModel iDUrlModelRandomResultOf = EmojiContent.randomResultOf(emojiContent2.getPotentialStaticUrlList());
                if (iDUrlModelRandomResultOf == null) {
                    IMLog.LIZJ("互动表情转发失败：随机结果候选项缺失");
                    return;
                }
                emojiContent2.setUrl(iDUrlModelRandomResultOf.getUrlModel());
                emojiContent2.setImageId(iDUrlModelRandomResultOf.getId());
                emojiContent2.setImageType(iDUrlModelRandomResultOf.getImageType());
                message.getLocalExt().remove("animating_status");
                message.updateContent(emojiContent2);
                LJIL(message);
                return;
            }
            if (message.getMsgType() == 150) {
                FileMessageSender.LIZ.getClass();
                FileMessageSender.LIZLLL(message);
                return;
            } else if (message.getMsgType() == 136) {
                ShareMergeUtils.LIZ.getClass();
                ShareMergeUtils.LIZLLL(message);
                return;
            } else {
                LJIL(message);
                return;
            }
        }
        C1744370vNw c1744370vNwLJII = C1744370vNw.LJII();
        c1744370vNwLJII.getClass();
        if (message.getMsgType() == 2) {
            OnlyPictureContent onlyPictureContent = (OnlyPictureContent) GsonUtil.LJII(OnlyPictureContent.class, message.getContent());
            if (onlyPictureContent == null) {
                IMLog.LIZJ("onlyPictureContent null");
                return;
            }
            if (onlyPictureContent.getUrl() != null) {
                message.setMsgStatus(0);
                LJIL(message);
                return;
            }
            if (!onlyPictureContent.isSendRaw() && !TextUtils.isEmpty(onlyPictureContent.getCompressPath()) && !C1900090zR6.LIZIZ(onlyPictureContent.getCompressPath())) {
                String picturePath = onlyPictureContent.getPicturePath();
                String compressPath = onlyPictureContent.getCompressPath();
                final String[] strArr = {""};
                if (3 == C1745420vPd.LJ(picturePath, compressPath, new ISimpleCallback() { // from class: X.0vBq
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback
                    public final void callback(Object obj) {
                        strArr[0] = obj;
                    }
                }) && !TextUtils.isEmpty(strArr[0])) {
                    compressPath = strArr[0];
                }
                onlyPictureContent.setCompressPath(compressPath);
            }
            message.setMsgStatus(0);
            LIZ(message, null, null, UpdateMessageParam.LIZ());
            c1744370vNwLJII.LIZLLL(message, onlyPictureContent, jCurrentTimeMillis, new ImageUploadLogParams("resend", "resend", null, null, null, null));
            return;
        }
        if (!C1729600v07.LJJJIL(message)) {
            return;
        }
        StoryPictureContent storyPictureContent = (StoryPictureContent) GsonUtil.LJII(StoryPictureContent.class, message.getContent());
        if (storyPictureContent == null) {
            IMLog.LIZJ("storyPictureContent null");
            return;
        }
        C1744450vO4.LJFF.getClass();
        if (message.getReferenceInfo() != null) {
            ReferenceInfo referenceInfo2 = message.getReferenceInfo();
            Intrinsics.checkNotNullExpressionValue(referenceInfo2, "getReferenceInfo(...)");
            msgRefInfoWrapper = new MsgRefInfoWrapper(referenceInfo2);
        } else {
            msgRefInfoWrapper = null;
        }
        if (storyPictureContent.logParams == null) {
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("upload_method", "resend");
            storyPictureContent.logParams = map2;
        }
        C1736880vBr c1736880vBr2 = new C1736880vBr(message);
        ABMediaMessageFailureOpt aBMediaMessageFailureOpt2 = ABMediaMessageFailureOpt.LIZ;
        Message message3 = c1736880vBr2.LIZ;
        aBMediaMessageFailureOpt2.getClass();
        if (!ABMediaMessageFailureOpt.LIZ(message3, storyPictureContent)) {
            IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "resendPhotoMediaMsg not valid", null);
            return;
        }
        String conversationId2 = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        C1744450vO4.LJIIJ(conversationId2, storyPictureContent, null, storyPictureContent.isSendRaw(), jCurrentTimeMillis, msgRefInfoWrapper, null, null, null, null, c1736880vBr2);
    }

    public static void LJJIFFI(Message message, UpdateMessageParam updateMessageParam) {
        if (message != null) {
            C1745320vPT.LIZ().LJIILIIL(message, null, updateMessageParam);
        }
    }

    public static String LJI(Message message, BaseContent baseContent) {
        if (C1717240ugB.LJI(message)) {
            return "link";
        }
        return LJFF(message.getMsgType(), baseContent, message.getExt(), message.getLocalExt());
    }

    public static void LJIILL(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C1745320vPT.LIZ().LJIIIIZZ(str, str2, new IRequestListener<Message>() { // from class: X.0MEy
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    Message message2 = message;
                    if (message2 != null && !TextUtils.equals("true", message2.getLocalExtValue("l:mango_has_join_flag"))) {
                        message2.addLocalExt("l:mango_has_join_flag", "true");
                        C1745320vPT.LIZ().LJIIL(message2, true);
                    }
                }
            });
        }
    }

    public static void LJJ(Message message, IRequestListener<Message> iRequestListener) {
        LJJI(message, C1717280ugF.LIZJ(C1723450uqC.LIZ().LJI(Long.valueOf(message.getConversationShortId()))), iRequestListener);
    }

    public static boolean LJIIIZ(Message message, BaseContent baseContent) {
        if (baseContent == null || message == null || message.getExt() == null || !TextUtils.equals(message.getExt().get("awe:from:commerce"), ProfileManager.VERSION)) {
            return false;
        }
        int msgType = message.getMsgType();
        if (msgType != 70 && (msgType != 26 || !baseContent.isCard)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJIIZILJ(Message message, SessionInfo sessionInfo) {
        boolean zLJIJ;
        SayHelloContent sayHelloContent;
        sessionInfo.getConversationId();
        if (LJIILLIIL(message).booleanValue()) {
            return true;
        }
        int msgType = message.getMsgType();
        if (msgType != 1) {
            SayHelloContent sayHelloContent2 = null;
            zLJIJ = false;
            if (msgType != 15) {
                if (msgType != 9988) {
                    if (msgType != 1001) {
                        if (msgType == 1002 && message.getMsgType() == 1002) {
                            try {
                                if (((SayHelloContent) C576640Mcl.LIZ(message)).getType() == 100200) {
                                    zLJIJ = true;
                                    LIZJ(message, true, null);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.MessageUtil", "isGroupGreetMsgFromServer", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    } else {
                        zLJIJ = LJIJ(message, sessionInfo);
                    }
                }
            } else {
                C0MP3 c0mp3 = new C0MP3(message);
                T t2 = c0mp3.LIZIZ;
                if ((t2 instanceof SayHelloContent) && t2 != 0) {
                    if (t2 instanceof SayHelloContent) {
                        sayHelloContent = (SayHelloContent) t2;
                    } else {
                        sayHelloContent = null;
                    }
                    if (sayHelloContent.getPos() != null) {
                        T t3 = c0mp3.LIZIZ;
                        if (t3 instanceof SayHelloContent) {
                            sayHelloContent2 = (SayHelloContent) t3;
                        }
                        if (sayHelloContent2.getPos().intValue() == 1 && !C3258018b.LIZ) {
                            zLJIJ = true;
                        }
                    }
                }
            }
        } else {
            zLJIJ = LJIJ(message, sessionInfo);
        }
        if (ConversationExtKt.LLJJJ(sessionInfo) && !C396010FXw.LIZ(message)) {
            return true;
        }
        return zLJIJ;
    }

    public static boolean LJIJ(Message message, SessionInfo sessionInfo) {
        boolean z;
        if (message == null || message.getMsgType() != 1) {
            return false;
        }
        try {
            SystemContent systemContent = (SystemContent) C576640Mcl.LIZ(message);
            if (systemContent.getType() == 134) {
                z = true;
            } else {
                z = false;
            }
            if (systemContent.getType() == 157) {
                z = true;
            }
            if (((Boolean) ABIMCloseFriendSetting.LIZ.getValue()).booleanValue() && systemContent.getType() == 152 && (!((Boolean) IMEnableChatNoticeCFEntrance.LIZ.getValue()).booleanValue() || !CloseFriendRelationUtils.LIZIZ())) {
                z = true;
            }
            if (!((Boolean) IMLightInteractionNoticeSetting.LIZ.getValue()).booleanValue() && systemContent.getType() == 159) {
                z = true;
            }
            List<Long> roleIds = null;
            if (systemContent.getType() == 133 && ImPushGuideUnificationSetting.LIZ().LJ() == 1) {
                ImPushGuideUnificationExp.ImPushGuideUnificationExpConfig imPushGuideUnificationExpConfig = ImPushGuideUnificationExp.LIZ;
                if (!Intrinsics.areEqual(message.getExt().get("a:push_guide_rtv_notice_show"), "2")) {
                    IMLog2.LJIIJ(IMModuleTag.AUTH_GUIDE, "filter chat call " + message.getMsgId(), null);
                    z = true;
                }
            }
            if (systemContent.getType() == 117) {
                IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
                if (singleChatFromUser != null) {
                    roleIds = singleChatFromUser.getRoleIds();
                }
                if (!C1748700vUv.LJIJ(roleIds)) {
                    if (C0FQE.LIZIZ() != null) {
                        if (C1748700vUv.LJIJ(C0FQE.LIZIZ().getRoleIds())) {
                        }
                    }
                }
                return true;
            }
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.MessageUtil", "needFilterNotice", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.0uUU, X.0vWX] */
    public static void LJIJJ(SendEmojiRequest sendEmojiRequest, final Function1<C1835810xlQ, Unit> function1) {
        Intrinsics.checkNotNullParameter(sendEmojiRequest, "sendEmojiRequest");
        Emoji emoji = sendEmojiRequest.LJ;
        SendEmojiRequest.SceneType sceneType = sendEmojiRequest.LIZ;
        String str = sendEmojiRequest.LIZJ;
        String str2 = sendEmojiRequest.LIZLLL;
        int i = sendEmojiRequest.LIZIZ;
        if (emoji == null) {
            C1835810xlQ c1835810xlQ = new C1835810xlQ();
            c1835810xlQ.LIZJ = "emoji can't be null!!";
            function1.invoke(c1835810xlQ);
            return;
        }
        EmojiContent emojiContentObtain = EmojiContent.obtain(emoji);
        int i2 = emojiContentObtain.stickerType;
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        emojiContentObtain.emojiType = EmojiBusinessMobHelper.LJJIII(Integer.valueOf(i2));
        Intrinsics.checkNotNull(emojiContentObtain);
        C1744080vNT.LJIIIIZZ(emojiContentObtain);
        if (sceneType == SendEmojiRequest.SceneType.HUOSHAN_SAYHELLO) {
            emojiContentObtain.setType(512);
        }
        ?? r8 = new InterfaceC1709990uUU() { // from class: X.0vWX
            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message message) {
                Function1<C1835810xlQ, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(null);
                }
            }

            @Override // X.InterfaceC1709990uUU
            public final void LJ(Conversation conversation, List<Message> list, Map<Message, IMError> map) {
                if (conversation == null && function1 != null) {
                    C1835810xlQ c1835810xlQ2 = new C1835810xlQ();
                    c1835810xlQ2.LIZJ = "conversation is null";
                    function1.invoke(c1835810xlQ2);
                }
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                if (iMError != null) {
                    C1835810xlQ c1835810xlQ2 = new C1835810xlQ();
                    c1835810xlQ2.LIZLLL = iMError.getCheck();
                    c1835810xlQ2.LJ = iMError.getCheckMsg();
                    c1835810xlQ2.LIZ = iMError.getCode();
                    c1835810xlQ2.LIZIZ = iMError.getStatus();
                    c1835810xlQ2.LIZJ = iMError.getStatusMsg();
                    Function1<C1835810xlQ, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(c1835810xlQ2);
                    }
                }
            }
        };
        C1724660us9 c1724660us9 = new C1724660us9();
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        if (i != 1) {
            if (i != 2) {
                C1835810xlQ c1835810xlQ2 = new C1835810xlQ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("targetType is wrong :");
                sb.append(i);
                c1835810xlQ2.LIZJ = StringBuilderCache.release(sb);
                function1.invoke(c1835810xlQ2);
                return;
            }
            c1743650vMmLIZIZ.LIZ.LIZIZ = str2;
            c1743650vMmLIZIZ.LJIIJ(emojiContentObtain);
            c1743650vMmLIZIZ.LJI(c1724660us9);
            c1743650vMmLIZIZ.LJFF(r8);
            return;
        }
        if (str != null && str.length() != 0) {
            c1743650vMmLIZIZ.LIZJ(str);
            c1743650vMmLIZIZ.LJIIJ(emojiContentObtain);
            c1743650vMmLIZIZ.LJI(c1724660us9);
            c1743650vMmLIZIZ.LJFF(r8);
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = null;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "jsb-single-content";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS91S0400000_13(c1743650vMmLIZIZ, emojiContentObtain, c1724660us9, (C1749700vWX) r8, 7));
    }

    public static void LIZJ(Message message, boolean z, IRequestListener<Message> iRequestListener) {
        if (message != null) {
            C1745320vPT.LIZ().getClass();
            C20433614qh.LJIIZILJ().v2(message, z, iRequestListener);
        }
    }

    public static void LJJI(Message msg, Map<String, String> map, IRequestListener<Message> iRequestListener) {
        List<InterfaceC1744250vNk> list = C1744180vNd.LIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (ImAbSendMessageCheckExperiment.LIZ()) {
            C1744090vNU c1744090vNU = C1744090vNU.LIZ;
            C1744100vNV c1744100vNVLIZLLL = c1744090vNU.LIZLLL(msg);
            C1724660us9 c1724660us9LIZ = C1743660vMn.LIZ(msg);
            if (c1724660us9LIZ == null || C1744180vNd.LIZIZ.get(c1724660us9LIZ) == null) {
                String conversationId = msg.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                C1744180vNd.LIZ(new C1744130vNY(conversationId, Integer.valueOf(msg.getMsgType()), c1724660us9LIZ, msg.getExt()), c1744100vNVLIZLLL);
                String conversationId2 = msg.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                c1744090vNU.LIZIZ(msg, conversationId2);
            }
        }
        C1745320vPT.LIZ().getClass();
        MessageOperatorImpl.LJIIJJI(msg, map, iRequestListener, 0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(int r6, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r7, java.util.Map<java.lang.String, java.lang.String> r8) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1736770vBg.LJ(int, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, java.util.Map):java.lang.String");
    }

    public static void LIZ(Message message, Runnable runnable, IRequestListener<Message> iRequestListener, UpdateMessageParam updateMessageParam) {
        if (message != null && !CommonExtKt.LJJIZ(message)) {
            C1745320vPT.LIZ().LIZJ(message, runnable, iRequestListener, updateMessageParam);
        }
    }

    public static void LJIILJJIL(Message message, boolean z, ActionType actionType, IRequestListener<Long> requestListener) {
        if (message == null) {
            IMModuleTag iMModuleTag = IMModuleTag.TopMsg;
            StringBuilderCache.get().append("markMessage(),messageId=");
            throw new NullPointerException("getMsgId");
        }
        C1745320vPT.LIZ().getClass();
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(requestListener, "requestListener");
        C20433614qh.LJIIZILJ().LLLLZLLLI(message, z, actionType, requestListener);
    }

    public static String LJFF(int i, BaseContent baseContent, Map<String, String> map, Map<String, String> map2) {
        if (i != 7) {
            if (i != 119) {
                if (i != 142) {
                    if (i != 168) {
                        return LJ(i, baseContent, map);
                    }
                    return "long_graphic";
                }
                if (baseContent != null) {
                    if (14201 == baseContent.getType()) {
                        return "beg_luckycard";
                    }
                    if (14200 == baseContent.getType()) {
                        return "mango_donate_luckycard";
                    }
                }
                return LJ(i, baseContent, map);
            }
            if (baseContent instanceof LiveMatrixInvitationContent) {
                return "related_room";
            }
            return LJ(i, baseContent, map);
        }
        LightInteractionService.LIZIZ.getClass();
        if (LightInteractionService.LJIILL(map)) {
            return "lite_interaction";
        }
        if (baseContent != null && baseContent.getType() == 773) {
            return "top_card";
        }
        if (map != null && map.containsKey("a:say_hello")) {
            return "hello_emoji";
        }
        if (map2 != null && map2.containsKey("ai_guidance_send_msg")) {
            return "recommend_topic";
        }
        if (baseContent instanceof TextContent) {
            Context context = C1740710vI2.LIZJ();
            Intrinsics.checkNotNullParameter(context, "context");
            if (C1717510ugc.LIZ(i, context, (TextContent) baseContent)) {
                return "system_emoji";
            }
            return "text";
        }
        if ((baseContent instanceof RefContent) && EmojiViewHelper.LIZJ(C1740710vI2.LIZJ(), ((RefContent) baseContent).getText()) == 1) {
            return "system_emoji";
        }
        return "text";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.0uUU, X.0vWY] */
    public static void LJIJJLI(int i, String str, String str2, String str3, int i2, String str4, Map<String, String> map, Map<String, String> map2, final Function1<C1835810xlQ, Unit> function1) {
        C1736860vBp c1736860vBpLIZLLL = LIZLLL();
        if (c1736860vBpLIZLLL.LIZ() != null && c1736860vBpLIZLLL.LIZ().length != 0) {
            for (Integer num : c1736860vBpLIZLLL.LIZ()) {
                if (i2 == num.intValue()) {
                    InterfaceC557060LmH.LIZ.getClass();
                    C0MPA.LIZ();
                    final Message messageBuild = C20437114rG.LIZIZ.LIZ().build();
                    messageBuild.setMsgType(i2);
                    messageBuild.setContent(str4);
                    if (map != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            messageBuild.addExt(entry.getKey(), entry.getValue());
                        }
                    }
                    final BaseContent baseContentLJ = C574440MYd.LJ(messageBuild);
                    if (baseContentLJ == null) {
                        IMLog.i("content is null");
                        IMLog2.LJIIJ(IMModuleTag.SendMsg, "#MessageUtil.sendMessage():msgType=" + i2 + ",content=null", null);
                        baseContentLJ = new TextContent();
                    }
                    IMLog2.LJIIJ(IMModuleTag.SendMsg, "#MessageUtil.sendMessage():msgType=" + i2 + ",content=" + baseContentLJ + "，class=" + baseContentLJ.getClass().getName(), null);
                    final ?? r5 = new InterfaceC1709990uUU() { // from class: X.0vWY
                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                        }

                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZ(Conversation conversation, Message message) {
                            Function1 function12 = function1;
                            if (function12 != null) {
                                function12.invoke(null);
                            }
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LJ(Conversation conversation, List<Message> list, Map<Message, IMError> map3) {
                            if (conversation == null && function1 != null) {
                                C1835810xlQ c1835810xlQ = new C1835810xlQ();
                                c1835810xlQ.LIZJ = "conversation is null";
                                function1.invoke(c1835810xlQ);
                            }
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                            if (function1 != null) {
                                C1835810xlQ c1835810xlQ = new C1835810xlQ();
                                c1835810xlQ.LIZLLL = iMError.getCheck();
                                c1835810xlQ.LJ = iMError.getCheckMsg();
                                c1835810xlQ.LIZ = iMError.getCode();
                                c1835810xlQ.LIZIZ = iMError.getStatus();
                                c1835810xlQ.LIZJ = iMError.getStatusMsg();
                                function1.invoke(c1835810xlQ);
                            }
                        }
                    };
                    C1724660us9 c1724660us9 = new C1724660us9();
                    if (map2 != null && !map2.isEmpty()) {
                        c1724660us9.LJIIJJI.putAll(map2);
                        if (map2.containsKey("enter_from")) {
                            c1724660us9.LIZ = (String) ((LinkedHashMap) map2).get("enter_from");
                        }
                    }
                    final Map mapLIZJ = C1717280ugF.LIZJ(C1723450uqC.LIZ().LJII(str3));
                    if (i == 1) {
                        if (str != null && !str.isEmpty()) {
                            C1744080vNT.LIZ(baseContentLJ, C1754620veT.LIZJ(str), LinkScene.OUT_SHARE);
                            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(mapLIZJ);
                            c1743650vMmLIZIZ.LIZJ(str);
                            c1743650vMmLIZIZ.LJIIJ(baseContentLJ);
                            c1743650vMmLIZIZ.LIZ.LJFF = messageBuild.getExt();
                            c1743650vMmLIZIZ.LJI(c1724660us9);
                            c1743650vMmLIZIZ.LJFF(r5);
                            return;
                        }
                        C0FF8 c0ff8 = new C0FF8();
                        c0ff8.LIZ.LIZIZ = str2;
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LJ = "jsb-single-content";
                        IMUserRepository.LJIILJJIL(userRequestParam, new Function1<IMUser, Unit>() { // from class: X.0uSq
                            @Override // kotlin.jvm.functions.Function1
                            public final Unit invoke(IMUser iMUser) {
                                C1743650vMm c1743650vMmLIZIZ2 = C1743660vMn.LIZIZ(mapLIZJ);
                                c1743650vMmLIZIZ2.LIZJ(iMUser.getUid());
                                c1743650vMmLIZIZ2.LJIIJ(baseContentLJ);
                                c1743650vMmLIZIZ2.LIZ.LJFF = messageBuild.getExt();
                                c1743650vMmLIZIZ2.LJFF(r5);
                                return null;
                            }
                        });
                        return;
                    }
                    if (i == 2) {
                        C1744080vNT.LIZ(baseContentLJ, str3, LinkScene.OUT_SHARE);
                        C1743650vMm c1743650vMmLIZIZ2 = C1743660vMn.LIZIZ(mapLIZJ);
                        c1743650vMmLIZIZ2.LIZ.LIZIZ = str3;
                        c1743650vMmLIZIZ2.LJIIJ(baseContentLJ);
                        c1743650vMmLIZIZ2.LIZ.LJFF = messageBuild.getExt();
                        c1743650vMmLIZIZ2.LJI(c1724660us9);
                        c1743650vMmLIZIZ2.LJFF(r5);
                        return;
                    }
                    C1835810xlQ c1835810xlQ = new C1835810xlQ();
                    c1835810xlQ.LIZJ = "targetType is wrong :" + i;
                    function1.invoke(c1835810xlQ);
                    return;
                }
            }
            C1835810xlQ c1835810xlQ2 = new C1835810xlQ();
            c1835810xlQ2.LIZJ = "not in whitelist";
            function1.invoke(c1835810xlQ2);
            return;
        }
        function1.invoke(new C1835810xlQ());
    }
}
