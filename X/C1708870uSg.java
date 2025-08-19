package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.StickerQuickReply;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji.StickType;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0uSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708870uSg {
    public static final C1708870uSg LIZ = new C1708870uSg();
    public static volatile C1705440uN9 LIZIZ;

    public static boolean LIZIZ(Context context) {
        InputPanelParams inputPanelParams;
        if (context == null || !C175000f3.LIZ) {
            return false;
        }
        InjectionAware injectionAwareClosestInjectionAware = RipsDslKt.closestInjectionAware(context, RipsScene.ChatRoom);
        SessionInfo sessionInfo = null;
        if ((injectionAwareClosestInjectionAware != null && (inputPanelParams = (InputPanelParams) injectionAwareClosestInjectionAware.get(InputPanelParams.class, null)) != null) || (inputPanelParams = (InputPanelParams) InjectionViewModelKt.LIZIZ(context, "input_param")) != null) {
            sessionInfo = inputPanelParams.LIZ;
        }
        return LJ(sessionInfo);
    }

    public static boolean LJ(SessionInfo sessionInfo) {
        if (sessionInfo == null) {
            return false;
        }
        if ((sessionInfo.isAuthorSupporterChat() && !C1709030uSw.LIZLLL()) || sessionInfo.isConsultChat()) {
            return false;
        }
        if (sessionInfo.isGroupChat()) {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (!GroupConfigsManager.LJLLI(C1723450uqC.LIZ().LJII(sessionInfo.getConversationId()))) {
                return false;
            }
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        if ((conversationLJII != null && ConversationExtKt.LLILZ(conversationLJII)) || sessionInfo.isThreadChat() || sessionInfo.isShareMerge()) {
            return false;
        }
        return true;
    }

    public static C1705440uN9 LIZ(Message message) {
        EmojiContent emojiContent;
        List<StickerQuickReply> list;
        StickType stickType;
        AbstractC1707310uQA c1707320uQB;
        String variantDisplayName;
        String showName;
        Intrinsics.checkNotNullParameter(message, "message");
        Object contentObj = message.getContentObj();
        if (!(contentObj instanceof EmojiContent) || (emojiContent = (EmojiContent) contentObj) == null || (list = emojiContent.stickerQuickReply) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (StickerQuickReply stickerQuickReply : list) {
            Intrinsics.checkNotNull(stickerQuickReply);
            Integer stickerType = stickerQuickReply.getStickerType();
            if (stickerType != null && stickerType.intValue() == 12) {
                stickType = StickType.INTERACTIVE;
            } else {
                Integer stickerType2 = stickerQuickReply.getStickerType();
                if (stickerType2 == null || stickerType2.intValue() != 17 || (stickType = StickType.SMALL) == null) {
                }
            }
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("[" + stickerQuickReply.getDisplayName() + ']');
            if (stickType == StickType.SMALL) {
                BaseEmoji baseEmoji = (BaseEmoji) CollectionsKt___CollectionsKt.firstOrNull((List) EmojiServiceImpl.LJJJJI().getSmallService().LIZIZ(null, listListOf, 1));
                if (baseEmoji != null) {
                    String text = baseEmoji.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (Intrinsics.areEqual(new Regex("[\\[\\]]").replace(text, ""), stickerQuickReply.getDisplayName())) {
                        String showName2 = stickerQuickReply.getShowName();
                        if (showName2 == null) {
                            showName2 = baseEmoji.LJ;
                        }
                        Intrinsics.checkNotNull(showName2);
                        c1707320uQB = new C1707320uQB(i + 1, baseEmoji, showName2);
                        i++;
                        arrayList.add(c1707320uQB);
                    }
                }
            } else {
                if (Intrinsics.areEqual(stickerQuickReply.getDisplayName(), stickerQuickReply.getVariantDisplayName())) {
                    variantDisplayName = null;
                } else {
                    variantDisplayName = stickerQuickReply.getVariantDisplayName();
                }
                EmojiServiceProxy.get().LJJIL();
                Emoji emojiLJIIL = C1737240vCR.LIZ.LJIIL(stickerQuickReply.getDisplayName(), variantDisplayName);
                if (emojiLJIIL != null && ((showName = stickerQuickReply.getShowName()) != null || (showName = emojiLJIIL.getDisplayName()) != null)) {
                    int i2 = i + 1;
                    String strLIZIZ = C1734850v8a.LIZIZ(emojiLJIIL);
                    IMModuleTag iMModuleTag = IMModuleTag.EMOJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getUrlFromEmoji local path is ");
                    sb.append(strLIZIZ);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    UrlModel urlModel = new UrlModel();
                    UrlModel staticUrl = emojiLJIIL.getStaticUrl();
                    if (staticUrl != null) {
                        urlModel.setUri(staticUrl.getUri());
                        ArrayList arrayList2 = new ArrayList();
                        List<String> urlList = staticUrl.getUrlList();
                        if (urlList == null) {
                            urlList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        arrayList2.addAll(urlList);
                        urlModel.setUrlList(arrayList2);
                        urlModel.setUrlKey(staticUrl.getUrlKey());
                        urlModel.setSize(staticUrl.getSize());
                        urlModel.setHeight(staticUrl.getHeight());
                        urlModel.setWidth(staticUrl.getWidth());
                    }
                    c1707320uQB = new C1707330uQC(emojiLJIIL, i2, showName, C0MGX.LJ(urlModel, strLIZIZ));
                    i++;
                    arrayList.add(c1707320uQB);
                }
            }
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.EMOJI;
        StringBuilder sb2 = new StringBuilder("EmojiReplyEmojiViewModel getEmojiConfig origin ");
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(((StickerQuickReply) it.next()).getDisplayName());
        }
        sb2.append(arrayList3);
        sb2.append(" , now ");
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((AbstractC1707310uQA) it2.next()).LIZ);
        }
        sb2.append(arrayList4);
        IMLog2.LJIIJ(iMModuleTag2, sb2.toString(), null);
        C1705440uN9 c1705440uN9 = new C1705440uN9(arrayList, message);
        LIZIZ = c1705440uN9;
        return c1705440uN9;
    }

    public static boolean LIZJ(Message message, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!C1705320uMx.LIZ || sessionInfo == null || !LIZLLL(message, sessionInfo) || !LJ(sessionInfo)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Message message, SessionInfo sessionInfo) {
        IMUser fromUser;
        EmojiContent emojiContent;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        Object contentObj = message.getContentObj();
        List<StickerQuickReply> list = null;
        if ((contentObj instanceof EmojiContent) && (emojiContent = (EmojiContent) contentObj) != null) {
            list = emojiContent.stickerQuickReply;
        }
        if (list == null || Intrinsics.areEqual(message.getLocalExt().get("a:is_reply_emoji"), ProfileManager.VERSION)) {
            return false;
        }
        if (((sessionInfo instanceof SingleSessionInfo) && ((fromUser = ((SingleSessionInfo) sessionInfo).getFromUser()) == null || fromUser.getFollowStatus() != 2)) || message.getMsgType() != 5 || message.isSelf() || message.isDeleted() || C1712620uYj.LIZ(message)) {
            return false;
        }
        return true;
    }
}
