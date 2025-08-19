package X;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.proto.ConversationType;
import com.bytedance.im.core.proto.ModifyPropertyContent;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPunishFoldSetting;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingsMateApplyConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MateApplyInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0v07, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729600v07 {
    public static final boolean LJJIIZ(Message message) {
        if (message == null || message.getMsgId() != 0) {
            return false;
        }
        return true;
    }

    public static final int LIZ(Message message) {
        String str;
        Integer intOrNull;
        if (message == null || (str = message.getLocalExt().get("coupon_status")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
            return 5;
        }
        return intOrNull.intValue();
    }

    public static final String LJIIIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> localExt = message.getLocalExt();
        LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
        return localExt.get("local_collects_status");
    }

    public static final String LJIIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!IMMsgPunishFoldSetting.LIZ()) {
            return null;
        }
        return message.getExt().get("a:s_msg_punish_reason");
    }

    public static final String LJIILIIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return message.getLocalExt().get("dsp_converted_id");
    }

    public static final String LJIILJJIL(Message message) {
        String str;
        if (message == null || (str = message.getLocalExt().get("share_merge_sub_title")) == null) {
            return "";
        }
        return str;
    }

    public static final String LJIILLIIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return message.getExt().get("a:smart_assistant_type");
    }

    public static final boolean LJIJJLI(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 118) {
            return false;
        }
        return LJIJJ(message, null);
    }

    public static final boolean LJIL(Message message) {
        ExternalRefInfo externalRefInfo;
        Intrinsics.checkNotNullParameter(message, "<this>");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (baseContentLIZ != null && (externalRefInfo = baseContentLIZ.getExternalRefInfo()) != null) {
            return externalRefInfo.isAwemeType();
        }
        return false;
    }

    public static final boolean LJJI(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 5 && message.getExt().get("ext_generate_emoji_unique_word") != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIFFI(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual("2", message.getExt().get("a:spam_msg"));
    }

    public static final boolean LJJII(Message message) {
        return Intrinsics.areEqual("true", message.getLocalExt().get("insert_notice_updated"));
    }

    public static final boolean LJJIIJZLJL(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual(message.getLocalExt().get("s:message_index_is_local"), ProfileManager.VERSION);
    }

    public static final boolean LJJIJIIJI(Message message) {
        if (message == null) {
            return false;
        }
        if (message.getMsgType() != 17 && message.getMsgType() != 501 && message.getMsgType() != 109) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJLIJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 71) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 86) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 25) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!message.isBeenMentionedAnyway() && !message.isGroupOwnerMessage().booleanValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJI(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual(ProfileManager.VERSION, message.getExt().get("a:spam_msg"));
    }

    public static final boolean LJJJJI(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual(ProfileManager.VERSION, message.getExt().get("a:sender_source"));
    }

    public static final boolean LJJJJIZL(Message message) {
        if (message == null) {
            return false;
        }
        if (message.getMsgType() != 1 && message.getMsgType() != 1006 && message.getMsgType() != 1001) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJJ(Message message) {
        Map<String, String> localExt;
        if (!C2249771Cuq.LJFF(message) || message == null || (localExt = message.getLocalExt()) == null || localExt.get("msg_text_web_video_link_aweme_id") == null) {
            return false;
        }
        return true;
    }

    public static final String LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 7 && message.getMsgType() != 104) {
            return null;
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof TextContent)) {
            contentObj = null;
        }
        TextContent textContent = (TextContent) contentObj;
        if (textContent == null) {
            return null;
        }
        return textContent.getText();
    }

    public static final String LJIIJJI(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getExt().get("a:s_async_hide_msg");
        if ((str == null || str.length() == 0) && message.getMsgType() == 136 && C1731290v2q.LJIIL(message)) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114262);
        }
        return str;
    }

    public static final C581460MkX LJIILL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        try {
            return (C581460MkX) GsonUtil.LJ(C581460MkX.class, message.getExt().get("leads_scs_assistant_need_modify"));
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.msgext.cha13", "gsmaass5tip", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return null;
        }
    }

    public static final C581480MkZ LJIIZILJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        try {
            return (C581480MkZ) GsonUtil.LJ(C581480MkZ.class, message.getExt().get("a:leads_scs_assistant_usage"));
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.msgext.cha13", "gsmaass5usa", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return null;
        }
    }

    public static final boolean LJIJ(Message message) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 166) {
            return false;
        }
        Object contentObj = message.getContentObj();
        if (!(contentObj instanceof FacialGuessContent) || (baseContent = (BaseContent) contentObj) == null || baseContent.getType() != 16601) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJI(Message message) {
        BaseContent baseContentLIZ;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 118 || (baseContentLIZ = C576640Mcl.LIZ(message)) == null || baseContentLIZ.getType() != 11800 || !(baseContentLIZ instanceof ExchangeAnswerContent) || LJIJJ(message, null)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJ(Message message) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (!ConversationExtKt.LLJJJJJIL(conversationLJII)) {
            return false;
        }
        if (message.getSender() != Long.parseLong(ConversationExtKt.LJJJJZ(conversationLJII))) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIIJ(Message message) {
        List<LocalPropertyItem> list;
        if (message == null || message.isSelf() || message.getMsgType() != 70) {
            return false;
        }
        Map<String, List<LocalPropertyItem>> propertyItemListMap = message.getPropertyItemListMap();
        if (propertyItemListMap != null) {
            list = propertyItemListMap.get("ai_msg_evaluate");
        } else {
            list = null;
        }
        return C1748690vUu.LIZIZ(list);
    }

    public static final boolean LJJIJIIJIL(Message message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!IMMsgPunishFoldSetting.LIZ() || (str = message.getExt().get("a:s_msg_punish")) == null) {
            return false;
        }
        if (!Intrinsics.areEqual(str, "fold") && !Intrinsics.areEqual(str, "fold_new")) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 8 && message.getMsgType() != 77 && message.getMsgType() != 168) {
            if (message.getMsgType() == 12 && C1707020uPh.LIZ()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean LJJJIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{27, 91, 111}).contains(Integer.valueOf(message.getMsgType()));
    }

    public static final boolean LJJJJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{30, 92, 116}).contains(Integer.valueOf(message.getMsgType()));
    }

    public static final boolean LJJJJJL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{135, 149, 151}).contains(Integer.valueOf(message.getMsgType()));
    }

    public static final boolean LJJJJL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (Intrinsics.areEqual("2", message.getExt().get("a:s_async_hide_status")) && !Intrinsics.areEqual(message.getLocalExtValue("is_recovered_from_hiding"), ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    public static final String LJIIIIZZ(Message message) {
        ExternalRefInfo externalRefInfo;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!C576740Mcv.LIZJ(message) && !C576740Mcv.LJ(message) && !C576740Mcv.LIZLLL(message)) {
            if (LJIL(message)) {
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                if (baseContentLIZ != null && (externalRefInfo = baseContentLIZ.getExternalRefInfo()) != null) {
                    return externalRefInfo.getAwemeId();
                }
                return null;
            }
            if (LJJJJJ(message)) {
                Map<String, String> localExt = message.getLocalExt();
                if (localExt != null) {
                    return localExt.get("msg_text_web_video_link_aweme_id");
                }
                return null;
            }
            return LJIIJ(message);
        }
        C576700Mcr.LIZ.getClass();
        RefMsgHint refMsgHintLJI = C576700Mcr.LJI(message);
        if (refMsgHintLJI != null) {
            return refMsgHintLJI.getRefItemId();
        }
        return null;
    }

    public static final boolean LJJIJIL(Message message) {
        List<LocalPropertyItem> list;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, List<LocalPropertyItem>> propertyItemListMap = message.getPropertyItemListMap();
        if (propertyItemListMap != null && propertyItemListMap.containsKey("a:oe_action") && (list = propertyItemListMap.get("a:oe_action")) != null) {
            for (LocalPropertyItem localPropertyItem : list) {
                if (Intrinsics.areEqual(localPropertyItem.key, "a:oe_action") && Intrinsics.areEqual(localPropertyItem.value, "2")) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZIZ(Message message) {
        boolean z;
        BaseContent baseContentLIZ;
        int type;
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid: ");
            sb.append(message.getConversationId());
            sb.append(", conversation is null");
            IMLog.i(StringBuilderCache.release(sb));
            return false;
        }
        if (conversationLJII.isThreadChat()) {
            return false;
        }
        if (message.getIndex() > conversationLJII.getMinIndex()) {
            z = true;
        } else {
            z = false;
        }
        Object contentObj = message.getContentObj();
        if ((!(contentObj instanceof BaseContent) || (baseContentLIZ = (BaseContent) contentObj) == null) && (baseContentLIZ = C576640Mcl.LIZ(message)) == null) {
            type = -1;
        } else {
            type = baseContentLIZ.getType();
        }
        C0UVU c0uvu = C0UVU.LIZ;
        int msgType = message.getMsgType();
        c0uvu.getClass();
        boolean zLIZ = C0UVU.LIZ(msgType, type);
        C1745320vPT.LIZ().getClass();
        boolean zLLLLZI = C20433614qh.LJIIZILJ().LLLLZI(message);
        if (message.getMsgType() != 8 && message.getMsgType() != 168 && message.getMsgType() != 77 && message.getMsgType() != 12) {
            zAreEqual = true;
        } else {
            C1732790v5G.LIZ.getClass();
            zAreEqual = Intrinsics.areEqual(C1732790v5G.LIZLLL(message), "0");
        }
        if (message.isRecalled() || message.isDeleted() || !z || zLLLLZI || !zLIZ || !zAreEqual) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIII(Message message) {
        Map<String, List<LocalPropertyItem>> propertyItemListMap;
        if (message != null && (propertyItemListMap = message.getPropertyItemListMap()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, List<LocalPropertyItem>> entry : propertyItemListMap.entrySet()) {
                if (C1712640uYl.LIZIZ(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                List<LocalPropertyItem> list = (List) ((Map.Entry) it.next()).getValue();
                if (list != null) {
                    for (LocalPropertyItem localPropertyItem : list) {
                        String str = localPropertyItem.idempotent_id;
                        C0FF8 c0ff8 = new C0FF8();
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LIZ = str;
                        userRequestParam.LIZIZ = localPropertyItem.sec_uid;
                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                        UserRequestParam userRequestParam2 = c0ff8.LIZ;
                        userRequestParam2.LJ = "MessageExt-iLLNE";
                        if (IMUserRepository.LJJIFFI(userRequestParam2) != null) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJJIJ(com.bytedance.im.core.model.Message r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = LJJIJL(r4)
            r3 = 1
            if (r0 != 0) goto L80
            int r1 = r4.getMsgType()
            r0 = 83
            if (r1 == r0) goto L80
            boolean r0 = X.C576740Mcv.LIZJ(r4)
            if (r0 != 0) goto L80
            int r1 = r4.getMsgType()
            r0 = 108(0x6c, float:1.51E-43)
            if (r1 == r0) goto L80
            int r1 = r4.getMsgType()
            r0 = 105(0x69, float:1.47E-43)
            if (r1 == r0) goto L80
            int r1 = r4.getMsgType()
            r0 = 16
            if (r1 == r0) goto L80
            int r1 = r4.getMsgType()
            r0 = 154(0x9a, float:2.16E-43)
            if (r1 == r0) goto L80
            int r0 = r4.getMsgType()
            r2 = 114(0x72, float:1.6E-43)
            if (r0 == r2) goto L80
            int r1 = r4.getMsgType()
            r0 = 117(0x75, float:1.64E-43)
            if (r1 == r0) goto L80
            boolean r0 = X.C576740Mcv.LJ(r4)
            if (r0 != 0) goto L80
            int r1 = r4.getMsgType()
            r0 = 110(0x6e, float:1.54E-43)
            if (r1 != r0) goto L70
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = X.C576640Mcl.LIZ(r4)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent) r1
            if (r1 == 0) goto L70
            java.lang.String r0 = r1.getItemId()
            if (r0 == 0) goto L70
            int r0 = r0.length()
            if (r0 != 0) goto L80
        L70:
            boolean r0 = X.C576740Mcv.LIZLLL(r4)
            if (r0 != 0) goto L80
            boolean r0 = X.C0IRJ.LIZIZ
            if (r0 == 0) goto L81
            int r0 = r4.getMsgType()
            if (r0 != r2) goto L81
        L80:
            return r3
        L81:
            boolean r0 = LJIL(r4)
            if (r0 != 0) goto L80
            boolean r0 = LJJJJJ(r4)
            if (r0 != 0) goto L80
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1729600v07.LJJIJ(com.bytedance.im.core.model.Message):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final String LJIIJ(Message message) {
        ShareAwemeContent shareAwemeContent;
        ShareAwemeContent shareAwemeContent2;
        CommentContent commentContent;
        StoryReplyContent storyReplyContent;
        StoryContent storyContent;
        SelfStoryReplyContent selfStoryReplyContent;
        StoryContent storyContent2;
        ShareAwemeContent shareAwemeContent3;
        RefContent refContent;
        CommentShareContent commentShareContent;
        ShareCloseFriendContent shareCloseFriendContent;
        ImBulletViewContent imBulletViewContent;
        LightInteractiveReplyContent lightInteractiveReplyContent;
        ShareLongVideoContent shareLongVideoContent;
        ChapterShareContent chapterShareContent;
        Intrinsics.checkNotNullParameter(message, "<this>");
        switch (message.getMsgType()) {
            case 8:
            case 168:
                Object contentObj = message.getContentObj();
                if ((contentObj instanceof ShareAwemeContent) && (shareAwemeContent = (ShareAwemeContent) contentObj) != null) {
                    return shareAwemeContent.getItemId();
                }
                return null;
            case 12:
                Object contentObj2 = message.getContentObj();
                if ((contentObj2 instanceof SharePictureContent) && (shareAwemeContent2 = (ShareAwemeContent) contentObj2) != null) {
                    return shareAwemeContent2.getItemId();
                }
                return null;
            case 16:
                Object contentObj3 = message.getContentObj();
                if ((contentObj3 instanceof CommentContent) && (commentContent = (CommentContent) contentObj3) != null) {
                    return commentContent.getAwemeId();
                }
                return null;
            case 32:
                Object contentObj4 = message.getContentObj();
                if ((contentObj4 instanceof StoryReplyContent) && (storyReplyContent = (StoryReplyContent) contentObj4) != null && (storyContent = storyReplyContent.getStoryContent()) != null) {
                    return storyContent.getStoryId();
                }
                return null;
            case 53:
                Object contentObj5 = message.getContentObj();
                if ((contentObj5 instanceof SelfStoryReplyContent) && (selfStoryReplyContent = (SelfStoryReplyContent) contentObj5) != null && (storyContent2 = selfStoryReplyContent.getStoryContent()) != null) {
                    return storyContent2.getStoryId();
                }
                return null;
            case 77:
                Object contentObj6 = message.getContentObj();
                if ((contentObj6 instanceof SharePhotosContent) && (shareAwemeContent3 = (ShareAwemeContent) contentObj6) != null) {
                    return shareAwemeContent3.getItemId();
                }
                return null;
            case 83:
                Object contentObj7 = message.getContentObj();
                if ((contentObj7 instanceof RefContent) && (refContent = (RefContent) contentObj7) != null) {
                    return refContent.getItemId();
                }
                return null;
            case 105:
                Object contentObj8 = message.getContentObj();
                if ((contentObj8 instanceof CommentShareContent) && (commentShareContent = (CommentShareContent) contentObj8) != null) {
                    return commentShareContent.getAwemeId();
                }
                return null;
            case 108:
                Object contentObj9 = message.getContentObj();
                if ((contentObj9 instanceof ShareCloseFriendContent) && (shareCloseFriendContent = (ShareCloseFriendContent) contentObj9) != null) {
                    return shareCloseFriendContent.getItemId();
                }
                return null;
            case 110:
                Object contentObj10 = message.getContentObj();
                if ((contentObj10 instanceof ImBulletViewContent) && (imBulletViewContent = (ImBulletViewContent) contentObj10) != null) {
                    return imBulletViewContent.getItemId();
                }
                return null;
            case 114:
                Object contentObj11 = message.getContentObj();
                if ((contentObj11 instanceof LightInteractiveReplyContent) && (lightInteractiveReplyContent = (LightInteractiveReplyContent) contentObj11) != null) {
                    return lightInteractiveReplyContent.getItemId();
                }
                return null;
            case 117:
                Object contentObj12 = message.getContentObj();
                if ((contentObj12 instanceof ShareLongVideoContent) && (shareLongVideoContent = (ShareLongVideoContent) contentObj12) != null) {
                    return shareLongVideoContent.getAwemeId();
                }
                return null;
            case 154:
                Object contentObj13 = message.getContentObj();
                if ((contentObj13 instanceof ChapterShareContent) && (chapterShareContent = (ChapterShareContent) contentObj13) != null) {
                    return chapterShareContent.getAwemeId();
                }
                return null;
            default:
                return null;
        }
    }

    public static final boolean LJJIIZI(Message message, BaseContent baseContent) {
        String strLocalVideo;
        Intrinsics.checkNotNullParameter(message, "<this>");
        boolean z = false;
        if (!CommonExtKt.LJJJJIZL(message) && message.getMsgStatus() != 3) {
            if ((baseContent instanceof StoryVideoContent) && ((strLocalVideo = StoryVideoContent.Companion.localVideo(message)) == null || strLocalVideo.length() == 0)) {
                z = true;
            }
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ch.kb isCompiling ");
            sb.append(z);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return z;
        }
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "ch.kb isCompiling false", null);
        return false;
    }

    public static final void LJJJJLI(Message message, String status) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Intrinsics.checkNotNullParameter(status, "status");
        OPERATION_TYPE operation_type = OPERATION_TYPE.SET_PROPERTY;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (conversationLJII != null) {
            ModifyMsgPropertyMsg.Builder builder = new ModifyMsgPropertyMsg.Builder();
            builder.LIZ(conversationLJII);
            builder.LIZIZ(message);
            builder.LIZ.addPropertyContent(new ModifyPropertyContent(operation_type, "ai_msg_evaluate", status, "ai_bot_msg_evaluate"));
            ModifyMsgPropertyMsg modifyMsgPropertyMsg = builder.LIZ;
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            Intrinsics.checkNotNull(modifyMsgPropertyMsg);
            IRequestListener<ModifyMsgPropertyMsg> iRequestListener = new IRequestListener<ModifyMsgPropertyMsg>() { // from class: X.0v08
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMLog iMLog = IMLog.LIZ;
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(ModifyMsgPropertyMsg modifyMsgPropertyMsg2) {
                    IMLog iMLog = IMLog.LIZ;
                }
            };
            messageOperatorImplLIZ.getClass();
            Intrinsics.checkNotNullParameter(modifyMsgPropertyMsg, "modifyMsgPropertyMsg");
            C20433614qh.LJIIZILJ().modifyMsgProperty(modifyMsgPropertyMsg, iRequestListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent] */
    public static final boolean LJIJJ(Message message, ExchangeAnswerContent exchangeAnswerContent) {
        String str;
        String answerRequestId;
        List listSplit$default;
        Object objValueOf;
        List arrayList;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 118) {
            return false;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        ExchangeAnswerContent exchangeAnswerContentLIZ = exchangeAnswerContent;
        if (exchangeAnswerContent == null) {
            exchangeAnswerContentLIZ = C576640Mcl.LIZ(message);
        }
        if (!(exchangeAnswerContentLIZ instanceof ExchangeAnswerContent)) {
            return false;
        }
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            if (exchangeAnswerContentLIZ.getType() != 11801 && (exchangeAnswerContentLIZ.getType() != 11800 || message.getMsgType() != 118 || !C1748690vUu.LIZ(message.getExt().get("s:answer_show")))) {
                return false;
            }
            return true;
        }
        if (conversationLJII != null && (settingInfo = conversationLJII.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null) {
            str = ext.get("a:answer_questions");
        } else {
            str = null;
        }
        ExchangeAnswerContent exchangeAnswerContent2 = exchangeAnswerContentLIZ;
        if (exchangeAnswerContent2.isRequest()) {
            objValueOf = String.valueOf(message.getMsgId());
        } else if (!exchangeAnswerContent2.isAnswer() || (answerRequestId = exchangeAnswerContent2.getAnswerRequestId()) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) answerRequestId, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null)) == null || listSplit$default.size() < 2 || (objValueOf = listSplit$default.get(1)) == null) {
            return false;
        }
        if (str != null && str.length() != 0) {
            arrayList = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            arrayList = new ArrayList();
        }
        return arrayList.contains(objValueOf);
    }

    public static final String LJFF(boolean z, String str, String str2, String str3, boolean z2, boolean z3) {
        String strLIZ;
        if (!z) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114865);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            return strLJFF;
        }
        String strLJIIIZ = C1729700v0H.LJIIIZ(str, str2, str3, z3);
        if (strLJIIIZ != null) {
            strLIZ = IMUserExtKt.LIZ(strLJIIIZ, z2);
        } else {
            strLIZ = null;
        }
        TextPaint textPaint = new TextPaint();
        AhaUtil.Companion.getClass();
        textPaint.setTextSize(C1865690yXc.LIZ(11.0f));
        if (strLIZ != null && strLIZ.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(' ');
            sb.append(C817760Vvn.LJFF(R.string.__res_0x7f114865));
            String string = C21594819Wl.LIZ(new SpannableStringBuilder(StringBuilderCache.release(sb)), textPaint, C1865690yXc.LIZ(150.0f), 4).toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f114865);
        Intrinsics.checkNotNull(strLJFF2);
        return strLJFF2;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJI(java.lang.String r11, int r12, boolean r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.Integer r17, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1729600v07.LJI(java.lang.String, int, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, boolean, boolean):java.lang.String");
    }

    public static final String LIZLLL(String str, int i, int i2, boolean z, String senderUid, String str2, String str3, Boolean bool, ExternalRefInfo externalRefInfo, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        int i3;
        MateApplyInfo mateApplyInfo;
        String shareMergeMention;
        MateApplyInfo mateApplyInfo2;
        String receiverMention;
        MateApplyInfo mateApplyInfo3;
        String senderMention;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Intrinsics.checkNotNullParameter(senderUid, "senderUid");
        if (ConversationType.GROUP_CHAT.getValue() == i) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (i2 != 66) {
            if (i2 == 67) {
                if (bool != null && !bool.booleanValue()) {
                    if (z) {
                        if (externalRefInfo != null && (mateApplyInfo3 = externalRefInfo.getMateApplyInfo()) != null && (senderMention = mateApplyInfo3.getSenderMention()) != null) {
                            return senderMention;
                        }
                        return SettingsMateApplyConfig.LIZ().LJI();
                    }
                    if (externalRefInfo != null && (mateApplyInfo2 = externalRefInfo.getMateApplyInfo()) != null && (receiverMention = mateApplyInfo2.getReceiverMention()) != null) {
                        return receiverMention;
                    }
                    return SettingsMateApplyConfig.LIZ().LJ();
                }
                if (externalRefInfo != null && (mateApplyInfo = externalRefInfo.getMateApplyInfo()) != null && (shareMergeMention = mateApplyInfo.getShareMergeMention()) != null) {
                    return shareMergeMention;
                }
                return SettingsMateApplyConfig.LIZ().LJII();
            }
            switch (i2) {
                case 1:
                    if (z) {
                        return C817760Vvn.LJFF(R.string.__res_0x7f114862);
                    }
                    return LJFF(z5, str, senderUid, str3, z3, z4);
                case 2:
                    return C817760Vvn.LJFF(R.string.__res_0x7f114863);
                case 3:
                    if (z) {
                        i10 = R.string.__res_0x7f11484e;
                    } else {
                        i10 = R.string.__res_0x7f114852;
                    }
                    return C817760Vvn.LJFF(i10);
                case 4:
                    if (z) {
                        i9 = R.string.__res_0x7f11484f;
                    } else {
                        i9 = R.string.__res_0x7f114853;
                    }
                    return C817760Vvn.LJFF(i9);
                case 5:
                    if (!z && z5) {
                        String strLJIIIZ = C1729700v0H.LJIIIZ(str, senderUid, str3, false);
                        TextPaint textPaint = new TextPaint();
                        AhaUtil.Companion.getClass();
                        textPaint.setTextSize(C1865690yXc.LIZ(11.0f));
                        if (strLJIIIZ != null && strLJIIIZ.length() != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strLJIIIZ);
                            sb.append(' ');
                            sb.append(C817760Vvn.LJFF(R.string.__res_0x7f114866));
                            String string = C21594819Wl.LIZ(new SpannableStringBuilder(StringBuilderCache.release(sb)), textPaint, C1865690yXc.LIZ(160.0f), 5).toString();
                            Intrinsics.checkNotNull(string);
                            return string;
                        }
                        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114866);
                        Intrinsics.checkNotNull(strLJFF);
                        return strLJFF;
                    }
                    return C817760Vvn.LJFF(R.string.__res_0x7f114866);
                case 6:
                    return LJI(str, i, z, senderUid, str2, null, null, null, z3, z4);
                case 7:
                case 14:
                    if (z) {
                        i8 = R.string.__res_0x7f114857;
                    } else {
                        i8 = R.string.__res_0x7f11485b;
                    }
                    return C817760Vvn.LJFF(i8);
                case 8:
                    if (z) {
                        i7 = R.string.__res_0x7f114858;
                    } else {
                        i7 = R.string.__res_0x7f11485c;
                    }
                    return C817760Vvn.LJFF(i7);
                case 9:
                    if (z) {
                        i6 = R.string.__res_0x7f114856;
                    } else {
                        i6 = R.string.__res_0x7f11485a;
                    }
                    return C817760Vvn.LJFF(i6);
                case 10:
                    if (z) {
                        if (z2) {
                            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f114854);
                            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
                            PlatformAbility.LIZIZ.getMoment().LJJLIIJ();
                            String str4 = String.format(strLJFF2, Arrays.copyOf(new Object[]{"喊话"}, 1));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            return str4;
                        }
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        return platformAbility.getBrand().getString(R.string.__res_0x7f114847, platformAbility.getBrand().getDefaultMapForMoment());
                    }
                    if (z2) {
                        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f114855);
                        Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
                        PlatformAbility.LIZIZ.getMoment().LJJLIIJ();
                        String str5 = String.format(strLJFF3, Arrays.copyOf(new Object[]{"喊话"}, 1));
                        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                        return str5;
                    }
                    PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                    return platformAbility2.getBrand().getString(R.string.__res_0x7f114848, platformAbility2.getBrand().getDefaultMapForMoment());
                case 11:
                    if (z) {
                        i5 = R.string.__res_0x7f11484c;
                    } else {
                        i5 = R.string.__res_0x7f11484d;
                    }
                    return C817760Vvn.LJFF(i5);
                case 12:
                    if (z) {
                        i4 = R.string.__res_0x7f11484a;
                    } else {
                        i4 = R.string.__res_0x7f11484b;
                    }
                    return C817760Vvn.LJFF(i4);
                case 13:
                case 16:
                    if (z) {
                        return C817760Vvn.LJFF(R.string.__res_0x7f114862);
                    }
                    return C817760Vvn.LJFF(R.string.__res_0x7f114865);
                case 15:
                    return LJI(str, i, z, senderUid, str2, str3, null, null, z3, z4);
                default:
                    if (!z5) {
                        return C817760Vvn.LJFF(R.string.__res_0x7f11485e);
                    }
                    return LJI(str, i, z, senderUid, str2, str3, null, null, z3, z4);
            }
        }
        if (PlatformAbility.LIZIZ.getFamiliarFeed().LJI()) {
            if (z) {
                i3 = R.string.__res_0x7f114859;
            } else {
                i3 = R.string.__res_0x7f11485d;
            }
            return C817760Vvn.LJFF(i3);
        }
        if (z) {
            return C817760Vvn.LJFF(R.string.__res_0x7f114862);
        }
        return LJFF(z5, str, senderUid, str3, z3, z4);
    }
}
