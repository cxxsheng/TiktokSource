package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.VoipStatus;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgTypeSupportSetting;
import com.ss.android.ugc.aweme.im.abtest.SettingTwoGoodMorningBugfix;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMLightOptSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CloneXEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724820usP {
    public static String LIZIZ(Message msg) {
        boolean z;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getMsgType() == 5 && C576640Mcl.LIZ(msg).getType() == 511) {
            z = true;
        } else {
            z = false;
        }
        if (!z || msg.isRecalled() || msg.isSelf()) {
            return null;
        }
        CloneXEmojiContent cloneXEmojiContent = (CloneXEmojiContent) CommonExtKt.LJJJZ(msg, CloneXEmojiContent.class, true);
        if (cloneXEmojiContent == null) {
            return "";
        }
        return cloneXEmojiContent.getCloneXEmojiId();
    }

    public static String LIZJ(Message msg) {
        TextContent textContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!CollectionsKt__CollectionsJVMKt.listOf(7).contains(Integer.valueOf(msg.getMsgType())) || msg.isRecalled()) {
            return null;
        }
        Object contentObj = msg.getContentObj();
        if (!(contentObj instanceof TextContent) || (textContent = (TextContent) contentObj) == null || !CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{700, 0}).contains(Integer.valueOf(textContent.getType())) || (!MsgExtKt.LIZIZ(msg) && msg.getReferenceInfo() != null && ((Set) ImRefMsgTypeSupportSetting.LIZ.getValue()).contains(msg.getReferenceInfo().ref_message_type))) {
            return null;
        }
        return textContent.getText();
    }

    public static Pair LIZ(Message msg, SessionInfo sessionInfo) {
        ChatCallContent chatCallContent;
        Integer numValueOf;
        Integer numValueOf2;
        Conversation conversationLJII;
        ChatCallContent chatCallContent2;
        Integer numValueOf3;
        Integer numValueOf4;
        BaseContent baseContent;
        Integer numValueOf5;
        Conversation conversationLJII2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) ABIMLightOptSetting.LIZ.getValue()).booleanValue() && (!((Boolean) SettingTwoGoodMorningBugfix.LIZ.getValue()).booleanValue() || ((conversationLJII2 = C1723450uqC.LIZ().LJII(msg.getConversationId())) != null && conversationLJII2.isSingleChat()))) {
            Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
            Conversation conversationLJII3 = C1723450uqC.LIZ().LJII(msg.getConversationId());
            if (ImSceneSayHelloHelper.LJFF(conversationLJII3) && !ImSceneSayHelloHelper.LJII(conversationLJII3, 2)) {
                return new Pair("rec_hello_notice", Boolean.TRUE);
            }
        }
        if (msg.isRecalled()) {
            return null;
        }
        if (!msg.isSelf()) {
            if (C1708870uSg.LIZJ(msg, sessionInfo)) {
                return new Pair("interactive_quick_reply", Boolean.TRUE);
            }
            if (CollectionsKt__CollectionsJVMKt.listOf(27).contains(Integer.valueOf(msg.getMsgType()))) {
                return new Pair("image", Boolean.FALSE);
            }
            LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
            Boolean bool = Boolean.TRUE;
            lightInteractionService.getClass();
            if (IMExtensionsKt.isNonNullOrEmpty(LightInteractionService.LJIIJJI(bool, null, msg))) {
                return new Pair("light_interaction", bool);
            }
            if (CollectionsKt__CollectionsJVMKt.listOf(118).contains(Integer.valueOf(msg.getMsgType())) && C1729600v07.LJIJI(msg)) {
                return new Pair("receive_answer_for_answer", bool);
            }
            if (CollectionsKt__CollectionsJVMKt.listOf(5).contains(Integer.valueOf(msg.getMsgType()))) {
                Object contentObj = msg.getContentObj();
                if ((contentObj instanceof EmojiContent) && (baseContent = (BaseContent) contentObj) != null && (numValueOf5 = Integer.valueOf(baseContent.getType())) != null) {
                    if (numValueOf5.intValue() == 504) {
                        return new Pair("say_hello_emoji", Boolean.FALSE);
                    }
                    if (numValueOf5.intValue() == 507) {
                        if (!LightInteractionService.LJIILJJIL(msg)) {
                            return new Pair("interactive_resources", Boolean.FALSE);
                        }
                    } else if (numValueOf5.intValue() == 511) {
                        return new Pair("zaizai_emoji", Boolean.FALSE);
                    }
                }
            }
            if (CollectionsKt__CollectionsJVMKt.listOf(73).contains(Integer.valueOf(msg.getMsgType()))) {
                Object contentObj2 = msg.getContentObj();
                if (contentObj2 instanceof ChatCallContent) {
                    chatCallContent2 = (ChatCallContent) contentObj2;
                } else {
                    chatCallContent2 = null;
                }
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1});
                if (chatCallContent2 != null) {
                    numValueOf3 = Integer.valueOf(chatCallContent2.getCameraOff());
                } else {
                    numValueOf3 = null;
                }
                if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf3)) {
                    List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(VoipStatus.OCCUPIED.getValue()), Integer.valueOf(VoipStatus.REFUSED.getValue()), Integer.valueOf(VoipStatus.CANCELLED.getValue()), Integer.valueOf(VoipStatus.UNAVAILABLE.getValue())});
                    if (chatCallContent2 != null) {
                        numValueOf4 = Integer.valueOf(chatCallContent2.getStatus());
                    } else {
                        numValueOf4 = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(listListOf2, numValueOf4)) {
                        return new Pair("receive_audio_not_get_through", Boolean.FALSE);
                    }
                }
            }
        } else {
            if (!((Boolean) SettingTwoGoodMorningBugfix.LIZ.getValue()).booleanValue() || ((conversationLJII = C1723450uqC.LIZ().LJII(msg.getConversationId())) != null && conversationLJII.isSingleChat())) {
                Map<String, Boolean> map2 = ImSceneSayHelloHelper.LIZ;
                if (ImSceneSayHelloHelper.LJIIIZ(msg)) {
                    return new Pair("rec_hello_notice", Boolean.TRUE);
                }
            }
            if (CollectionsKt__CollectionsJVMKt.listOf(73).contains(Integer.valueOf(msg.getMsgType()))) {
                Object contentObj3 = msg.getContentObj();
                if (contentObj3 instanceof ChatCallContent) {
                    chatCallContent = (ChatCallContent) contentObj3;
                } else {
                    chatCallContent = null;
                }
                List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1});
                if (chatCallContent != null) {
                    numValueOf = Integer.valueOf(chatCallContent.getCameraOff());
                } else {
                    numValueOf = null;
                }
                if (CollectionsKt___CollectionsKt.contains(listListOf3, numValueOf)) {
                    List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(VoipStatus.OCCUPIED.getValue()), Integer.valueOf(VoipStatus.REFUSED.getValue()), Integer.valueOf(VoipStatus.CANCELLED.getValue()), Integer.valueOf(VoipStatus.UNAVAILABLE.getValue())});
                    if (chatCallContent != null) {
                        numValueOf2 = Integer.valueOf(chatCallContent.getStatus());
                    } else {
                        numValueOf2 = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(listListOf4, numValueOf2)) {
                        return new Pair("call_audio_not_get_through", Boolean.FALSE);
                    }
                }
            }
        }
        return null;
    }
}
