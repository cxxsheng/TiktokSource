package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema.ConversationDisplayInfoForFE;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema.ExchangeAnswerRoute;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.AnswerTrans;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.AnswerTransList;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v30, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731390v30 {
    public static String LIZ(IMUser iMUser) {
        String str;
        boolean z;
        UrlModel avatarLarger;
        List<String> urlList;
        String str2;
        List<String> urlList2;
        List<String> urlList3;
        UrlModel avatarSmall = iMUser.getAvatarSmall();
        if (avatarSmall != null && (urlList3 = avatarSmall.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3);
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            UrlModel displayAvatar = iMUser.getDisplayAvatar();
            if (displayAvatar == null || (urlList2 = displayAvatar.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) == null) {
                str = "";
            }
        } else {
            if (str != null) {
            }
            avatarLarger = iMUser.getAvatarLarger();
            if (avatarLarger != null || (urlList = avatarLarger.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                return "";
            }
            return str2;
        }
        if (str.length() != 0) {
            return str;
        }
        avatarLarger = iMUser.getAvatarLarger();
        if (avatarLarger != null) {
        }
        return "";
    }

    public static String LIZIZ(User user) {
        String str;
        UrlModel urlModel;
        List<String> urlList;
        List<String> urlList2;
        String str2;
        UrlModel avatarThumb;
        List<String> urlList3;
        UrlModel avatarMedium;
        List<String> urlList4;
        List<String> urlList5;
        if (user == null) {
            return "";
        }
        UrlModel urlModel2 = user.avatar300x300;
        if (urlModel2 != null && (urlList5 = urlModel2.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList5);
        } else {
            str = null;
        }
        if ((str == null || str.length() == 0) && ((urlModel = user.avatar168x168) == null || (urlList = urlModel.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null)) {
            str = "";
        }
        if (str.length() == 0 && ((avatarMedium = user.getAvatarMedium()) == null || (urlList4 = avatarMedium.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList4)) == null)) {
            str = "";
        }
        if (str.length() == 0 && ((avatarThumb = user.getAvatarThumb()) == null || (urlList3 = avatarThumb.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3)) == null)) {
            str = "";
        }
        if (str.length() == 0) {
            UrlModel avatarLarger = user.getAvatarLarger();
            if (avatarLarger == null || (urlList2 = avatarLarger.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) == null) {
                return "";
            }
            return str2;
        }
        return str;
    }

    @JvmStatic
    public static void LIZLLL(final Context context, Long l, Message message) {
        if (context != null && l != null && message != null) {
            C1745320vPT.LIZ().LJFF(l.longValue(), C1723450uqC.LIZ().LJII(message.getConversationId()), new IRequestListener<Message>() { // from class: X.0LrG
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exchangeAnswer findMsgError = ");
                    sb.append(iMError);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message2) {
                    ExchangeAnswerContent exchangeAnswerContent;
                    Message message3 = message2;
                    if (message3 != null && (message3.isDeleted() || message3.isRecalled())) {
                        C1745020vOz.LJIIIIZZ(context, "该消息已撤回", 0, 12);
                        return;
                    }
                    BaseContent baseContentLIZ = C576640Mcl.LIZ(message3);
                    if (!(baseContentLIZ instanceof ExchangeAnswerContent) || (exchangeAnswerContent = (ExchangeAnswerContent) baseContentLIZ) == null) {
                        return;
                    }
                    C1732430v4g.LJI(message3, exchangeAnswerContent, "answer_detail", "chat_notice");
                }
            });
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exchangeAnswer openExchangeAnswerDetailPageForNotice quoteMessageId = ");
            sb.append(l);
            sb.append(" currentNoticeMessage = ");
            sb.append(message);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(android.content.Context r15, com.bytedance.im.core.model.Conversation r16, java.util.Map r17) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1731390v30.LJI(android.content.Context, com.bytedance.im.core.model.Conversation, java.util.Map):void");
    }

    @JvmStatic
    public static void LIZJ(Message msg, ExchangeAnswerContent content, String entrance, String enterFrom, String str) {
        List mutableList;
        int i;
        String strLJIIJJI;
        String strLJIIJJI2;
        String str2;
        List<String> urlList;
        String str3;
        AnswerTransList answerTransList;
        List<AnswerTrans> listLIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(msg.getConversationId());
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openExchangeAnswerDetailPage, conversation  is null ,convId =");
            sb.append(msg.getConversationId());
            IMLog.e("ExchangeAnswerRoute", StringBuilderCache.release(sb));
            return;
        }
        if (!conversationLJII.isSingleChat() && (!conversationLJII.isGroupChat() || (!ConversationExtKt.LLJILLL(conversationLJII) && !ConversationExtKt.LLILZ(conversationLJII)))) {
            IMLog.e("ExchangeAnswerRoute", "openExchangeAnswerStart , return  聊天类型不支持");
            return;
        }
        IMConversation iMConversationLLLF = ConversationExtKt.LLLF(conversationLJII);
        String answerRequestId = null;
        IBusinessData iBusinessDataLJIIJ = StrategyConfigManager.LJIIJ(StrategyConfigManager.a, "answer_trans", null, 14);
        if ((iBusinessDataLJIIJ instanceof AnswerTransList) && (answerTransList = (AnswerTransList) iBusinessDataLJIIJ) != null && (listLIZ = answerTransList.LIZ()) != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
        } else {
            mutableList = null;
        }
        if (content.isRequest()) {
            if (C1729600v07.LJIJJ(msg, content)) {
                if (!msg.isSelf()) {
                    i = 3;
                }
            } else if (!msg.isSelf()) {
                answerRequestId = ExchangeAnswerContent.Companion.generateAnswerReqId(msg);
                i = 1;
            }
            i = 2;
        } else {
            if (content.isAnswer()) {
                if (C1729600v07.LJIJJ(msg, content)) {
                    if (msg.isSelf()) {
                        i = 2;
                    }
                } else {
                    answerRequestId = content.getAnswerRequestId();
                    i = 1;
                }
            }
            i = 3;
        }
        Context contextLIZJ = C1740710vI2.LIZJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", Integer.valueOf(i));
        String str4 = "";
        if (mutableList != null) {
            try {
                strLJIIJJI = GsonUtil.LJIIJJI(mutableList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.exc3", "opexc3ansdetpag", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LIZLLL(e, true);
                strLJIIJJI = "";
            }
            linkedHashMap.put("answer_trans_list", strLJIIJJI);
        }
        String conversationId = conversationLJII.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        linkedHashMap.put("conversation_id", conversationId);
        linkedHashMap.put("conversation_short_id", String.valueOf(conversationLJII.getConversationShortId()));
        if (conversationLJII.isGroupChat()) {
            try {
                String conversationName = iMConversationLLLF.getConversationName();
                Intrinsics.checkNotNullExpressionValue(conversationName, "getConversationName(...)");
                UrlModel displayAvatar = iMConversationLLLF.getDisplayAvatar();
                if (displayAvatar == null || (urlList = displayAvatar.getUrlList()) == null || (str2 = urlList.get(0)) == null) {
                    str2 = "";
                }
                strLJIIJJI2 = GsonUtil.LJIIJJI(new ConversationDisplayInfoForFE(str2, conversationName));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.exc3", "opexc3ansdetpag", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LIZLLL(e2, true);
                strLJIIJJI2 = "";
            }
            linkedHashMap.put("conversation_info", strLJIIJJI2);
        }
        linkedHashMap.put("message_id", String.valueOf(msg.getMsgId()));
        if (conversationLJII.isGroupChat()) {
            str3 = "group";
        } else {
            str3 = "private";
        }
        linkedHashMap.put("chat_type", str3);
        linkedHashMap.put("sender_uid", String.valueOf(msg.getSender()));
        String secSender = msg.getSecSender();
        Intrinsics.checkNotNullExpressionValue(secSender, "getSecSender(...)");
        linkedHashMap.put("sender_sec_uid", secSender);
        linkedHashMap.put("self_is_like", Integer.valueOf(C1712620uYj.LIZIZ(C568800MCl.LIZLLL(), msg) ? 1 : 0));
        linkedHashMap.put("is_invite", Integer.valueOf(Intrinsics.areEqual(entrance, "chat_quick_forward") ? 1 : 0));
        linkedHashMap.put("unlock", Integer.valueOf(C1729600v07.LJIJJLI(msg) ? 1 : 0));
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(msg.getSender());
        c0ff8.LIZ.LIZIZ = msg.getSecSender();
        c0ff8.LIZ.LJ = "ExchangeAnswerRoute-sender";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
        if (iMUserLJIILJJIL != null) {
            ExchangeAnswerRoute.Companion.getClass();
            linkedHashMap.put("sender_avatar", LIZ(iMUserLJIILJJIL));
            linkedHashMap.put("sender_nickname", C1729700v0H.LJIILL(iMUserLJIILJJIL, true, "member.name", msg.getConversationId()));
        }
        String question = content.getQuestion();
        if (question == null) {
            question = "";
        }
        linkedHashMap.put("question", question);
        String answer = content.getAnswer();
        if (answer == null) {
            answer = "";
        }
        linkedHashMap.put("answer", answer);
        String answerUUid = content.getAnswerUUid();
        if (answerUUid == null) {
            answerUUid = "";
        }
        linkedHashMap.put("answer_uuid", answerUUid);
        String bgColor = content.getBgColor();
        if (bgColor != null && bgColor.length() != 0) {
            String bgColor2 = content.getBgColor();
            if (bgColor2 == null) {
                bgColor2 = "";
            }
            linkedHashMap.put("background_color", bgColor2);
        }
        String bgId = content.getBgId();
        if (bgId != null && bgId.length() != 0) {
            String bgId2 = content.getBgId();
            if (bgId2 == null) {
                bgId2 = "";
            }
            linkedHashMap.put("background_id", bgId2);
            if (mutableList != null) {
                Iterator it = mutableList.iterator();
                while (it.hasNext()) {
                    String strLIZ = ((AnswerTrans) it.next()).LIZ(content.getBgId());
                    if (strLIZ != null && strLIZ.length() != 0) {
                        linkedHashMap.put("background_image", strLIZ);
                    }
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (i == 1) {
            if (answerRequestId == null) {
                answerRequestId = "";
            }
            linkedHashMap.put("answer_req_id", answerRequestId);
            linkedHashMap2.put("reply_msg_create_time", Long.valueOf(msg.getCreatedAt()));
        }
        if (!linkedHashMap2.isEmpty()) {
            linkedHashMap.put("ext", linkedHashMap2);
        }
        linkedHashMap.put("enter_from", enterFrom);
        linkedHashMap.put("entrance", entrance);
        if (str != null) {
            str4 = str;
        }
        linkedHashMap.put("enter_method", str4);
        LJI(contextLIZJ, conversationLJII, linkedHashMap);
    }

    @JvmStatic
    public final void LJ(Context context, String str, String entrance, String enterFrom, String insertQuesBank, SessionInfo sessionInfo) {
        List<Message> listEmptyList;
        AbstractC1714740uc9 abstractC1714740uc9;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(insertQuesBank, "insertQuesBank");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            IMLog.e("ExchangeAnswerRoute", "openExchangeAnswerEntrance but conversation is null");
            return;
        }
        LinkedHashMap linkedHashMap = null;
        if (context == null || (abstractC1714740uc9 = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(context, "message_model")) == null || (listEmptyList = abstractC1714740uc9.LIZLLL()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!conversationLJII.isGroupChat()) {
            for (Message message : listEmptyList) {
                if (!message.isSelf() && !message.isRecalled() && C1729600v07.LJIJI(message)) {
                    Object contentObj = message.getContentObj();
                    Intrinsics.checkNotNull(contentObj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent");
                    LIZJ(message, (ExchangeAnswerContent) contentObj, entrance, enterFrom, "direct_shoot");
                    return;
                }
            }
        }
        if (sessionInfo != null) {
            linkedHashMap = new LinkedHashMap();
            C1724530urw.LIZ(sessionInfo, linkedHashMap);
        }
        LJFF(str, enterFrom, entrance, "direct_shoot", insertQuesBank, linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.util.Map r24) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1731390v30.LJFF(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map):void");
    }
}
