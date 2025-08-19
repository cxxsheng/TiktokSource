package X;

import Y.AObjectS339S0200000_34;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleMobTrack;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleWhiteListSetting;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.abtest.IMOpenLinkMonitor;
import com.ss.android.ugc.aweme.im.abtest.ImAddCardShowAndClickMobSettings;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgCardClickMissingFix;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ExposeMobServiceLogic;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMMangoNewYearGreetingExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupQuestionInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IThirdShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.SendMessageParams;
import com.ss.android.ugc.aweme.im.utils.SendMessageSource;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0usD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724700usD {
    public static void LJIJJ(Message message) {
        SendMessageSource source = SendMessageSource.REAL_MESSAGE;
        Intrinsics.checkNotNullParameter(source, "source");
        if (message == null) {
            IMLog.e("message", "send_message error!");
        } else {
            new SendMessageParams(message, "click", source).LIZIZ(null);
        }
    }

    public static String LJI(BaseContent baseContent) {
        String str = "";
        if (baseContent == null) {
            return "";
        }
        int type = baseContent.getType();
        if (type != 8301 && type != 8302) {
            if (type == 11407 || type == 11408) {
                str = "close_friends_moment_like";
            }
        } else {
            str = "close_friends_moment_reply";
        }
        if (baseContent instanceof ShareCloseFriendContent) {
            if (baseContent.getType() == 10800 || baseContent.getType() == 10801) {
                return "close_friends_moment_share";
            }
            return str;
        }
        return str;
    }

    public static String LJII(Message message) {
        if (message.getMsgType() == 7) {
            if (message.getLocalExt().get("url_type") != null) {
                return message.getLocalExt().get("url_type");
            }
            return "text";
        }
        return null;
    }

    public static void LJIILJJIL(Message message) {
        try {
            if (!ImAddCardShowAndClickMobSettings.LIZ() || message == null || message.getMsgType() == 110 || message.isRecalled()) {
                return;
            }
            C1866710yZG.LJFF("im_card_click_native", LJ(message, "click", null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.cha20", "logMsgCardClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(IMAdLog iMAdLog) throws JSONException {
        if (iMAdLog != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("is_ad_event", ProfileManager.VERSION);
                jSONObject.put("value", iMAdLog.getCreativeId());
                jSONObject.put("log_extra", iMAdLog.getLogExtra());
                jSONObject.put("value", iMAdLog.getCreativeId());
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                C0MXS commerceCommon = platformAbility.getCommerceCommon();
                Context contextLIZJ = C1740710vI2.LIZJ();
                platformAbility.getAdQuickCommon().LIZIZ();
                commerceCommon.onAdEvent(contextLIZJ, "message_ad", "umeng", "message_action", "0", 0L, jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.cha20", "clsenme", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static String LJFF(Message message) {
        boolean zLLJJIJIL;
        boolean z;
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        boolean z2 = false;
        if (conversationLJII != null) {
            zLLJJIJIL = ConversationExtKt.LLJJIJIL(conversationLJII);
        } else {
            zLLJJIJIL = false;
        }
        if (message.getConversationType() == IMEnum.ConversationType.THREAD_CHAT) {
            z = true;
        } else {
            z = false;
        }
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str = "group";
        } else {
            str = "private";
        }
        if (message.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT) {
            z2 = true;
        }
        if (zLLJJIJIL) {
            str = "ai_role";
        }
        if (z) {
            str = "thread";
        }
        if (ImAddCardShowAndClickMobSettings.LIZ() && z2) {
            return "consult";
        }
        return str;
    }

    public static void LJIIJ(Message message) {
        String str;
        String str2;
        String strLJFF = C1736770vBg.LJFF(message.getMsgType(), C576640Mcl.LIZ(message), message.getExt(), message.getLocalExt());
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, strLJFF);
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str = "group";
        } else {
            str = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        if (message.getContentObj() != null && (message.getContentObj() instanceof IThirdShareContent)) {
            c1849320y7D.LJJIFFI("client_key", ((IThirdShareContent) message.getContentObj()).getSDKClientKey());
        }
        if (message.isSelf()) {
            str2 = "send";
        } else {
            str2 = "receive";
        }
        c1849320y7D.LJJIFFI("user_type", str2);
        C1866710yZG.LJFF("dysdk_im_message_click", c1849320y7D.builder());
    }

    public static void LJIIL(Message message) {
        String str;
        String str2;
        if (ImAddCardShowAndClickMobSettings.LIZ()) {
            LJIILJJIL(message);
            return;
        }
        String strLJFF = C1736770vBg.LJFF(message.getMsgType(), C576640Mcl.LIZ(message), message.getExt(), message.getLocalExt());
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, strLJFF);
        c1849320y7D.LJJIFFI("chat_type", LJFF(message));
        c1849320y7D.LJJIFFI("conversation_id", message.getConversationId());
        if (ImUrlParseToVideoSetting.LIZ()) {
            String strLJII = LJII(message);
            c1849320y7D.LJIJJLI(message.getMsgId(), "message_id");
            c1849320y7D.LJJIFFI("local_message_id", message.getUuid());
            if (!TextUtils.isEmpty(strLJII)) {
                c1849320y7D.LJJIFFI("url_type", strLJII);
            }
        }
        if (message.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            c1849320y7D.LJIJJLI(AbstractC1714740uc9.LJI(message), "receiver_uid");
        }
        int msgType = message.getMsgType();
        String str3 = "0";
        if (msgType == 111 || msgType == 116) {
            if (C1728280uxz.LJI(message)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            c1849320y7D.LJJIFFI("is_blurred", str);
            c1849320y7D.LJIJJLI(message.getSender(), "to_user_id");
        }
        if (msgType == 115) {
            c1849320y7D.LJJIFFI("enter_from", "chat");
        } else if (msgType == 30) {
            if (!CommonExtKt.LJJIIZI(message)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c1849320y7D.LJJIFFI("is_live_photo", str2);
        }
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (baseContentLIZ != null) {
            c1849320y7D.LJIL(baseContentLIZ.getType(), "awetype");
        }
        if (message.getMsgType() == 143 && (baseContentLIZ instanceof GroupQuestionInviteContent)) {
            c1849320y7D.LJJIFFI("game_status", "2");
            c1849320y7D.LJJIFFI("params_for_activity", "ug_activity");
        }
        if (msgType == 118) {
            c1849320y7D.LJIL(message.isSelf() ? 1 : 0, "is_own");
            c1849320y7D.LJIL(!C1729600v07.LJIJJLI(message) ? 1 : 0, "is_blurred");
        } else if (msgType == 141) {
            if (baseContentLIZ instanceof ShootTogetherContent) {
                String strLIZJ = C559020LpR.LIZJ(message, (ShootTogetherContent) baseContentLIZ);
                if (!TextUtils.isEmpty(strLIZJ)) {
                    c1849320y7D.LJJIFFI("game_status", strLIZJ);
                }
            }
        } else if (msgType == 153) {
            if (baseContentLIZ instanceof NewShootTogetherContent) {
                String strLIZJ2 = C559020LpR.LIZJ(message, (ShootTogetherContent) baseContentLIZ);
                if (!TextUtils.isEmpty(strLIZJ2)) {
                    c1849320y7D.LJJIFFI("game_status", strLIZJ2);
                }
            }
        } else if (msgType == 142) {
            c1849320y7D.LJIL(message.isSelf() ? 1 : 0, "is_own");
            if (baseContentLIZ != null && 14201 == baseContentLIZ.getType()) {
                c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "beg_luckycard");
            } else {
                c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "mango_donate_luckycard");
            }
        }
        if (C1729600v07.LJJJJJL(message)) {
            c1849320y7D.LJJIFFI("params_for_special", "tppp");
            LIZIZ(message, baseContentLIZ, c1849320y7D);
        }
        if (msgType == 150 && (baseContentLIZ instanceof FileContent)) {
            FileContent fileContent = (FileContent) baseContentLIZ;
            c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, fileContent.getMobMessageType());
            c1849320y7D.LJIJJLI(fileContent.getFileSize(), "file_size");
            c1849320y7D.LJJIFFI("file_md5", fileContent.getOriginMD5());
        }
        c1849320y7D.LJJIFFI("custom_params", message.getExtValue("a:message_show_and_click_log_custom_params"));
        if (IMMangoNewYearGreetingExp.LIZ() && C1731260v2n.LIZ(message)) {
            c1849320y7D.LJJIFFI("params_for_activity", "2025mango");
        }
        if (message.isSelf()) {
            str3 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_own", str3);
        LIZJ(message, c1849320y7D);
        C1866710yZG.LJFF("im_message_click", c1849320y7D.builder());
    }

    public static void LJIILIIL(Message message) {
        String str;
        String strLJII;
        String str2;
        String str3;
        if (ImAddCardShowAndClickMobSettings.LIZ() || message.isRecalled()) {
            return;
        }
        String strLJFF = C1736770vBg.LJFF(message.getMsgType(), C576640Mcl.LIZ(message), message.getExt(), message.getLocalExt());
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, strLJFF);
        c1849320y7D.LJJIFFI("chat_type", LJFF(message));
        c1849320y7D.LJJIFFI("conversation_id", message.getConversationId());
        if (ImUrlParseToVideoSetting.LIZ()) {
            String strLJII2 = LJII(message);
            c1849320y7D.LJIJJLI(message.getMsgId(), "message_id");
            c1849320y7D.LJJIFFI("local_message_id", message.getUuid());
            if (!TextUtils.isEmpty(strLJII2)) {
                c1849320y7D.LJJIFFI("url_type", strLJII2);
            }
        }
        if (message.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            c1849320y7D.LJIJJLI(AbstractC1714740uc9.LJI(message), "receiver_uid");
        }
        int msgType = message.getMsgType();
        String str4 = "0";
        if (msgType == 111 || msgType == 116) {
            if (C1728280uxz.LJI(message)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            c1849320y7D.LJJIFFI("is_blurred", str);
            c1849320y7D.LJIJJLI(message.getSender(), "to_user_id");
        }
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (baseContentLIZ != null) {
            c1849320y7D.LJIL(baseContentLIZ.getType(), "awetype");
        }
        if (msgType == 30) {
            if (!CommonExtKt.LJJIIZI(message)) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            c1849320y7D.LJJIFFI("is_live_photo", str3);
        }
        if (msgType == 141) {
            if (baseContentLIZ instanceof ShootTogetherContent) {
                String strLIZJ = C559020LpR.LIZJ(message, (ShootTogetherContent) baseContentLIZ);
                if (!TextUtils.isEmpty(strLIZJ)) {
                    c1849320y7D.LJJIFFI("game_status", strLIZJ);
                }
            }
        } else if (msgType == 153 && (baseContentLIZ instanceof NewShootTogetherContent)) {
            String strLIZJ2 = C559020LpR.LIZJ(message, (ShootTogetherContent) baseContentLIZ);
            if (!TextUtils.isEmpty(strLIZJ2)) {
                c1849320y7D.LJJIFFI("game_status", strLIZJ2);
            }
        }
        if (msgType == 118) {
            c1849320y7D.LJIL(message.isSelf() ? 1 : 0, "is_own");
            c1849320y7D.LJIL(!C1729600v07.LJIJJLI(message) ? 1 : 0, "is_blurred");
        }
        if (message.getMsgType() == 143 && (baseContentLIZ instanceof GroupQuestionInviteContent)) {
            c1849320y7D.LJJIFFI("game_status", "2");
            c1849320y7D.LJJIFFI("params_for_activity", "ug_activity");
        }
        new AObjectS339S0200000_34(message, c1849320y7D, 0);
        if (message.getContentObj() != null && (message.getContentObj() instanceof IThirdShareContent) && !TextUtils.isEmpty(((IThirdShareContent) message.getContentObj()).getSDKClientKey())) {
            c1849320y7D.LJJIFFI("client_key", ((IThirdShareContent) message.getContentObj()).getSDKClientKey());
            if (message.isSelf()) {
                str2 = "send";
            } else {
                str2 = "receive";
            }
            c1849320y7D.LJJIFFI("user_type", str2);
            C1866710yZG.LJFF("dysdk_im_message_show", c1849320y7D.builder());
            return;
        }
        if (C1729600v07.LJJJJJL(message)) {
            c1849320y7D.LJJIFFI("params_for_special", "tppp");
            LIZIZ(message, baseContentLIZ, c1849320y7D);
        }
        if (msgType == 142) {
            if (baseContentLIZ != null) {
                if (14201 == baseContentLIZ.getType()) {
                    c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "sf_beg_luckycard");
                } else if (14200 == baseContentLIZ.getType()) {
                    c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "sf_donate_luckycard");
                } else if (14202 == baseContentLIZ.getType()) {
                    c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "sf_donate_luckycard_set");
                }
            }
        } else {
            if (msgType == 17 || msgType == 109 || msgType == 501) {
                c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "audio");
                String str5 = "read";
                if (!message.isSelf()) {
                    if (!Objects.equals(message.getLocalExt().get("isPlayed"), ProfileManager.VERSION)) {
                        str5 = "unread";
                    }
                    c1849320y7D.LJJIFFI("audio_status", str5);
                } else {
                    c1849320y7D.LJJIFFI("audio_status", "read");
                }
            }
            if (msgType == 150 && (baseContentLIZ instanceof FileContent)) {
                FileContent fileContent = (FileContent) baseContentLIZ;
                c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, fileContent.getMobMessageType());
                c1849320y7D.LJIJJLI(fileContent.getFileSize(), "file_size");
                c1849320y7D.LJJIFFI("file_md5", fileContent.getOriginMD5());
            }
        }
        LIZJ(message, c1849320y7D);
        if (message.isSelf()) {
            str4 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_own", str4);
        c1849320y7D.LJJIFFI("custom_params", message.getExtValue("a:message_show_and_click_log_custom_params"));
        if (IMMsgBubbleMobTrack.LIZ() && IMMsgSupportBubbleExp.LIZIZ() && (strLJII = ChatBubbleHelper.LJII(message)) != null) {
            ArrayList<String> arrayList = IMMsgBubbleWhiteListSetting.LIZ;
            if (IMMsgBubbleWhiteListSetting.LIZ(message.getMsgType())) {
                c1849320y7D.LJJIFFI("bubble_id", strLJII);
                c1849320y7D.LJIL(message.getMsgType(), "real_message_type");
            }
        }
        C1866710yZG.LJFF("im_message_show", c1849320y7D.builder());
        LJIJ(message, baseContentLIZ);
    }

    public static void LJIIJJI(Message message, BaseContent baseContent) {
        HashMap map = new HashMap();
        LIZ(map, message, baseContent);
        String strLJI = LJI(baseContent);
        if (!strLJI.isEmpty()) {
            map.put("moment_enter_from", strLJI);
        }
        C1866710yZG.LJFF("delete_message", map);
    }

    public static void LIZJ(Message message, InterfaceC559030LpS interfaceC559030LpS) {
        String str;
        if (IMOpenLinkMonitor.LIZ()) {
            long jLJ = C1754620veT.LJ(message.getConversationId());
            if (jLJ > 0) {
                interfaceC559030LpS.LJIJJLI(jLJ, "to_user_id");
            }
            if (ExposeMobServiceLogic.e) {
                str = "chat_half";
            } else {
                str = "chat";
            }
            interfaceC559030LpS.LJJIFFI("enter_from", str);
        }
    }

    public static void LJIILL(Message message, Message message2) {
        try {
            if (!ImAddCardShowAndClickMobSettings.LIZ() || !((Boolean) ImRefMsgCardClickMissingFix.LIZ.getValue()).booleanValue() || message == null || message.getMsgType() == 110 || message.isRecalled()) {
                return;
            }
            C1866710yZG.LJFF("im_card_click_native", LJ(message, "click", message2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.cha20", "logMsgCardClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIJ(Message message, BaseContent baseContent) {
        if (!C366501Ns.LIZ().isEmpty() && (baseContent instanceof SystemContent) && message.getMsgType() == 1) {
            if (C366501Ns.LIZ().contains(Integer.valueOf(baseContent.getType()))) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJIJJLI(C1754620veT.LJ(message.getConversationId()), "to_user_id");
                c1849320y7D.LJJIFFI("notice_type", "friend");
                C1866710yZG.LJFF("achieve_relation_notice_show", c1849320y7D.builder());
            }
            String str = message.getExt().get("a:follow_hello_msg");
            if (str != null && str.equals(ProfileManager.VERSION)) {
                C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D2.LJIJJLI(C1754620veT.LJ(message.getConversationId()), "to_user_id");
                c1849320y7D2.LJJIFFI("notice_type", "mutual");
                C1866710yZG.LJFF("achieve_relation_notice_show", c1849320y7D2.builder());
            }
        }
    }

    public static void LIZ(Map<String, String> map, Message message, BaseContent baseContent) {
        String str;
        HashMap map2 = (HashMap) map;
        map2.put("conversation_id", message.getConversationId());
        map2.put("chat_type", LJFF(message));
        if (message.getSender() == C568800MCl.LIZLLL()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("if_self", str);
        map2.put(PushMessageHelper.MESSAGE_TYPE, C1736770vBg.LJFF(message.getMsgType(), baseContent, message.getExt(), message.getLocalExt()));
        if (baseContent instanceof StoryPictureContent) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(((StoryPictureContent) baseContent).getFromGallery());
            map2.put("is_album", StringBuilderCache.release(sb));
            return;
        }
        if (!(baseContent instanceof StoryVideoContent)) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(((StoryVideoContent) baseContent).getFromGallery());
        map2.put("is_album", StringBuilderCache.release(sb2));
    }

    public static void LIZIZ(Message message, BaseContent baseContent, InterfaceC559030LpS interfaceC559030LpS) {
        if (message.getMsgType() == 151 && (baseContent instanceof GroupSplitBillContent)) {
            interfaceC559030LpS.LJJIFFI("params_for_special", "tppp");
            interfaceC559030LpS.LJJIFFI("merchant_id", "1200001284");
            interfaceC559030LpS.LJIL(C1740710vI2.LIZ(), "aid");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Android");
            sb.append(Build.VERSION.RELEASE);
            interfaceC559030LpS.LJJIFFI("os_name", StringBuilderCache.release(sb));
            interfaceC559030LpS.LJJIFFI("app_platform", "native");
            interfaceC559030LpS.LJIJJLI(C1740710vI2.LJII(), Constants.EXTRA_KEY_APP_VERSION);
            GroupSplitBillContent groupSplitBillContent = (GroupSplitBillContent) baseContent;
            interfaceC559030LpS.LJJIFFI("order_no", groupSplitBillContent.getOrderNo());
            interfaceC559030LpS.LJIL(groupSplitBillContent.getUserState(), "is_owner");
            interfaceC559030LpS.LJJIFFI("status", groupSplitBillContent.getBillStatus(message));
        }
    }

    public static void LJIJI(Message message, BaseContent baseContent, String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", str);
        if (message != null) {
            c1849320y7D.LJIJJLI(C1754620veT.LJ(message.getConversationId()), "to_user_id");
        }
        c1849320y7D.LJJIFFI("type", "notice");
        String queryParameter = "0";
        c1849320y7D.LJJIFFI("is_greet_emoji", "0");
        try {
            queryParameter = Uri.parse(((SystemContent) baseContent).getSchema()).getQueryParameter("change_theme");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.com8.cha20", "mobMateThemeNoticeShow", "java/lang/Throwable", ProfileManager.VERSION);
        }
        c1849320y7D.LJJIFFI("is_change", queryParameter);
        C1866710yZG.LJFF("friend_im_notice", c1849320y7D.builder());
    }

    public static Map<String, String> LJ(Message message, String str, Message message2) {
        String enterMethodForMob;
        String previousPage;
        String enterFromForMob;
        String str2;
        long jLJI;
        int i;
        int type;
        Long l;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        boolean zLIZIZ = MsgExtKt.LIZIZ(message);
        String conversationId = message.getConversationId();
        if (zLIZIZ) {
            conversationId = MsgExtKt.getMergeShareCardConId(message);
        }
        SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(conversationId);
        if (sessionInfoLJJIJ == null) {
            enterMethodForMob = "";
            previousPage = "";
            enterFromForMob = "";
        } else {
            enterMethodForMob = sessionInfoLJJIJ.getEnterMethodForMob();
            enterFromForMob = sessionInfoLJJIJ.getEnterFromForMob();
            previousPage = sessionInfoLJJIJ.getPreviousPage();
        }
        final int msgType = message.getMsgType();
        final BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        final String strLJFF = C1736770vBg.LJFF(msgType, baseContentLIZ, message.getExt(), message.getLocalExt());
        if (message.getMsgType() != 110) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        final long sender = message.getSender();
        if (message.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            if (IMOpenLinkMonitor.LIZ()) {
                jLJI = C1754620veT.LJ(message.getConversationId());
            } else {
                jLJI = AbstractC1714740uc9.LJI(message);
            }
        } else {
            jLJI = -1;
        }
        if (jLJI > 0) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(jLJI, "to_user_id");
        }
        if (message.isSelf()) {
            i = 3;
        } else {
            i = 4;
        }
        final C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(i, "card_position");
        final String strLJFF2 = LJFF(message);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message.getMsgId());
        sb.append("");
        final String strRelease = StringBuilderCache.release(sb);
        if (IMOpenLinkMonitor.LIZ()) {
            String localExtValue = message.getLocalExtValue("url_type");
            if (!TextUtils.isEmpty(localExtValue)) {
                c1849320y7D.LJJIFFI("url_type", localExtValue);
            }
        }
        if ("show".equals(str)) {
            MsgRefInfoWrapper.Companion.getClass();
            if (C1717080ufv.LIZIZ(message, baseContentLIZ)) {
                c1849320y7D.LJJIFFI("if_contain_quote", ProfileManager.VERSION);
            } else {
                c1849320y7D.LJJIFFI("if_contain_quote", "0");
            }
            final ReferenceInfo referenceInfo = message.getReferenceInfo();
            if (referenceInfo != null && (l = referenceInfo.referenced_message_id) != null) {
                c1849320y7D.LJI(l, "quote_message_id");
                ArrayList arrayList = new ArrayList();
                arrayList.add(referenceInfo.referenced_message_id);
                MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                final String str3 = str2;
                final String str4 = conversationId;
                final String str5 = enterMethodForMob;
                final String str6 = previousPage;
                final String str7 = enterFromForMob;
                final int i2 = zLIZIZ ? 1 : 0;
                messageOperatorImplLIZ.LJ(arrayList, "genMsgCardShowAndClickParams", new IRequestListener<List<Message>>() { // from class: X.0usE
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<Message> list) {
                        int type2;
                        List<Message> list2 = list;
                        if (list2 != null && list2.size() == 1) {
                            c1849320y7D.LJJIFFI("quote_message_type", C1736770vBg.LJFF(referenceInfo.ref_message_type.intValue(), C576640Mcl.LIZ(list2.get(0)), null, null));
                            C1849320y7D c1849320y7DLJIL = c1849320y7D.LJIL(i2, "is_share_merge");
                            c1849320y7DLJIL.LJJIFFI("enter_chat_method", str5);
                            c1849320y7DLJIL.LJJIFFI("previous_page", str6);
                            c1849320y7DLJIL.LJJIFFI("enter_chat_from", str7);
                            c1849320y7DLJIL.LJJIFFI("card_key", strLJFF);
                            c1849320y7DLJIL.LJJIFFI("scene_type", "chat");
                            c1849320y7DLJIL.LJJIFFI("is_FE", str3);
                            c1849320y7DLJIL.LJJIFFI("chat_type", strLJFF2);
                            c1849320y7DLJIL.LJJIFFI("server_message_id", strRelease);
                            c1849320y7DLJIL.LJJIFFI("from_user_id", String.valueOf(sender));
                            c1849320y7DLJIL.LJIL(msgType, "raw_msg_type");
                            BaseContent baseContent = baseContentLIZ;
                            if (baseContent != null) {
                                type2 = baseContent.getType();
                            } else {
                                type2 = -1;
                            }
                            c1849320y7DLJIL.LJIL(type2, "raw_awe_type");
                            c1849320y7DLJIL.LJJIFFI("conversation_id", str4);
                            C1866710yZG.LJFF("im_card_show_native", c1849320y7DLJIL.builder());
                        }
                    }
                });
                return null;
            }
        }
        if (message2 != null) {
            c1849320y7D.LJJIFFI("quote_message_type", C1736770vBg.LJFF(message2.getMsgType(), C576640Mcl.LIZ(message2), null, null));
        }
        c1849320y7D.LJIL(zLIZIZ ? 1 : 0, "is_share_merge");
        c1849320y7D.LJJIFFI("enter_chat_method", enterMethodForMob);
        c1849320y7D.LJJIFFI("previous_page", previousPage);
        c1849320y7D.LJJIFFI("enter_chat_from", enterFromForMob);
        c1849320y7D.LJJIFFI("card_key", strLJFF);
        c1849320y7D.LJJIFFI("scene_type", "chat");
        c1849320y7D.LJJIFFI("is_FE", str2);
        c1849320y7D.LJJIFFI("chat_type", strLJFF2);
        c1849320y7D.LJJIFFI("server_message_id", strRelease);
        c1849320y7D.LJJIFFI("from_user_id", String.valueOf(sender));
        c1849320y7D.LJIL(msgType, "raw_msg_type");
        if (baseContentLIZ != null) {
            type = baseContentLIZ.getType();
        } else {
            type = -1;
        }
        c1849320y7D.LJIL(type, "raw_awe_type");
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        return c1849320y7D.builder();
    }

    public static void LJIIIIZZ(String str, String str2, String str3, String str4) {
        String str5;
        HashMap map = new HashMap();
        map.put(PushMessageHelper.MESSAGE_TYPE, str);
        map.put("awe_type", str2);
        map.put("duration_bind", str3);
        map.put("duration_create", str4);
        map.put("channel", "");
        map.put("bundle", "");
        map.put("from_type", "");
        if (C1729010uzA.LIZLLL) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        map.put("has_scrolled", str5);
        map.put("cache_from", "");
        map.put("card_type", "");
        C1866710yZG.LJFF("im_msg_card_bind", map);
    }

    public static void LJIIIZ(String str, String str2, boolean z, ShareWebContent shareWebContent) {
        String str3;
        String queryParameter;
        String msgTrack = shareWebContent.getMsgTrack();
        HashMap map = new HashMap();
        map.put(PushMessageHelper.MESSAGE_TYPE, msgTrack);
        map.put("aweme_type", String.valueOf(shareWebContent.getAweType()));
        map.put("conversation_id", str);
        map.put("enter_from", "message");
        map.put("chat_type", str2);
        if (z) {
            str3 = "sender";
        } else {
            str3 = "receiver";
        }
        map.put("self_role", str3);
        if (TextUtils.equals(msgTrack, "share_coupon")) {
            try {
                queryParameter = Uri.parse(shareWebContent.getUrl()).getQueryParameter("item_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.cha20", "lclacwesh", "java/lang/Exception", ProfileManager.VERSION);
                queryParameter = "";
            }
            map.put("activity_id", queryParameter);
        }
        if (shareWebContent.getImExtra() != null && shareWebContent.getImExtra().imCardTrackDataStr != null) {
            try {
                map.putAll((Map) GsonUtil.LJFF(shareWebContent.getImExtra().imCardTrackDataStr, new TypeToken<Map<String, String>>() { // from class: X.08BY
                }.getType()));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.com8.cha20", "lclacwesh", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C1866710yZG.LJFF("click_link_message", map);
    }

    public static void LJIIZILJ(String str, String str2, boolean z, ShareWebContent shareWebContent) {
        String str3;
        String queryParameter;
        String msgTrack = shareWebContent.getMsgTrack();
        HashMap map = new HashMap();
        map.put(PushMessageHelper.MESSAGE_TYPE, msgTrack);
        map.put("aweme_type", String.valueOf(shareWebContent.getAweType()));
        map.put("conversation_id", str);
        map.put("enter_from", "message");
        map.put("chat_type", str2);
        if (z) {
            str3 = "sender";
        } else {
            str3 = "receiver";
        }
        map.put("self_role", str3);
        if (TextUtils.equals(msgTrack, "share_coupon")) {
            try {
                queryParameter = Uri.parse(shareWebContent.getUrl()).getQueryParameter("item_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.cha20", "lsacwesh", "java/lang/Exception", ProfileManager.VERSION);
                queryParameter = "";
            }
            map.put("activity_id", queryParameter);
        }
        if (shareWebContent.getImExtra() != null && shareWebContent.getImExtra().imCardTrackDataStr != null) {
            try {
                map.putAll((Map) GsonUtil.LJFF(shareWebContent.getImExtra().imCardTrackDataStr, new TypeToken<Map<String, String>>() { // from class: X.08BZ
                }.getType()));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.com8.cha20", "lsacwesh", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C1866710yZG.LJFF("show_link_message", map);
    }

    public static void LJIILLIIL(String str, boolean z, String str2, Message message, String str3) {
        Object obj;
        long sender = message.getSender();
        String strLJFF = C1736770vBg.LJFF(message.getMsgType(), C576640Mcl.LIZ(message), message.getExt(), message.getLocalExt());
        boolean zIsSelf = message.isSelf();
        HashMap map = new HashMap();
        map.put("conversation_id", str2);
        if (z) {
            map.put("chat_type", "group");
        } else {
            map.put("chat_type", "private");
        }
        if (str.equals("quote_message")) {
            map.put("enter_method", str3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sender);
        sb.append("");
        map.put("quote_user_id", StringBuilderCache.release(sb));
        if (!zIsSelf) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_self", obj);
        map.put(PushMessageHelper.MESSAGE_TYPE, strLJFF);
        if ("quote_message".equals(str)) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if (baseContentLIZ instanceof EmojiContent) {
                map.put("emoji_id", String.valueOf(((EmojiContent) baseContentLIZ).getImageId()));
                map.put("is_contain_emoji", ProfileManager.VERSION);
            } else {
                map.put("is_contain_emoji", "0");
            }
        }
        C1866710yZG.LJFF(str, map);
    }
}
