package X;

import android.text.TextUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContentBuilder;
import com.ss.android.ugc.aweme.im.sdk.notification.performance.InAppPushMetricsCollect;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246271CpC {
    public static void LIZIZ(String str, StringBuilder sb) {
        if (sb.length() > 0 && !TextUtils.isEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 12289);
            sb2.append(str);
            sb.append(StringBuilderCache.release(sb2));
            return;
        }
        sb.append(str);
    }

    public static NotificationContent LIZ(boolean z, ArrayList assembleMessageList, Map recentLinkMessageCountMap, boolean z2) {
        String string;
        boolean z3;
        int i;
        NotificationContent notificationContent;
        boolean z4;
        Conversation conversationLJII;
        String name;
        int iIntValue;
        Intrinsics.checkNotNullParameter(assembleMessageList, "assembleMessageList");
        Intrinsics.checkNotNullParameter(recentLinkMessageCountMap, "recentLinkMessageCountMap");
        StringBuilder sb = new StringBuilder();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        if (!assembleMessageList.isEmpty()) {
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            int size = assembleMessageList.size();
            String conversationId = "";
            int i2 = 0;
            int i3 = 0;
            int conversationType = 0;
            int msgType = 0;
            BaseContent baseContentLJLIL = null;
            Map<String, String> ext = null;
            UrlModel urlModelLIZIZ = null;
            for (int i4 = 0; i4 < size; i4++) {
                Object obj = assembleMessageList.get(i4);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                C2246341CpJ c2246341CpJ = (C2246341CpJ) obj;
                if (recentLinkMessageCountMap.containsKey(c2246341CpJ.a.getConversationId())) {
                    if (!linkedHashSet3.contains(c2246341CpJ.a.getConversationId())) {
                        Integer num = (Integer) recentLinkMessageCountMap.get(c2246341CpJ.a.getConversationId());
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        i2 += iIntValue;
                        String conversationId2 = c2246341CpJ.a.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                        linkedHashSet3.add(conversationId2);
                    }
                } else {
                    i2++;
                }
                int conversationType2 = ((C2246341CpJ) assembleMessageList.get(i4)).a.getConversationType();
                int i5 = IMEnum.ConversationType.SINGLE_CHAT;
                if (conversationType2 == i5) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(((C2246341CpJ) assembleMessageList.get(i4)).a.getSender());
                    c0ff8.LIZ.LIZIZ = ((C2246341CpJ) assembleMessageList.get(i4)).a.getSecSender();
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "ImInnerPushManager-buildImAssembleNotificationContent";
                    IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                    if (iMUserLJJ != null) {
                        String strLIZ = C1729700v0H.LIZ(iMUserLJJ);
                        if (!linkedHashSet.contains(iMUserLJJ) && i3 < 2) {
                            if (strLIZ == null) {
                                strLIZ = "";
                            }
                            LIZIZ(strLIZ, sb);
                            i3++;
                        }
                        linkedHashSet.add(iMUserLJJ);
                    }
                } else if (((C2246341CpJ) assembleMessageList.get(i4)).a.getConversationType() == IMEnum.ConversationType.GROUP_CHAT && (conversationLJII = C1723450uqC.LIZ().LJII(((C2246341CpJ) assembleMessageList.get(i4)).a.getConversationId())) != null) {
                    ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                    if (coreInfo == null || (name = coreInfo.getName()) == null) {
                        name = "";
                    }
                    if (!linkedHashSet2.contains(conversationLJII) && i3 < 2) {
                        LIZIZ(name, sb);
                        i3++;
                    }
                    linkedHashSet2.add(conversationLJII);
                }
                if (i4 == 0) {
                    msgType = ((C2246341CpJ) assembleMessageList.get(i4)).a.getMsgType();
                    baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(((C2246341CpJ) assembleMessageList.get(i4)).a, true);
                    ext = ((C2246341CpJ) assembleMessageList.get(i4)).a.getExt();
                    conversationType = ((C2246341CpJ) assembleMessageList.get(i4)).a.getConversationType();
                    conversationId = ((C2246341CpJ) assembleMessageList.get(i4)).a.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    if (((C2246341CpJ) assembleMessageList.get(i4)).a.getConversationType() == i5) {
                        if (!linkedHashSet.isEmpty()) {
                            urlModelLIZIZ = ((IMUser) CollectionsKt___CollectionsKt.first(linkedHashSet)).getAvatarThumb();
                        }
                    } else if (((C2246341CpJ) assembleMessageList.get(i4)).a.getConversationType() == IMEnum.ConversationType.GROUP_CHAT && (!linkedHashSet2.isEmpty())) {
                        C1835430xko c1835430xko = C1838770xqC.LIZ;
                        Conversation conversation = (Conversation) CollectionsKt___CollectionsKt.first(linkedHashSet2);
                        c1835430xko.getClass();
                        urlModelLIZIZ = C1835430xko.LIZIZ(conversation);
                    }
                }
            }
            if (1 == assembleMessageList.size()) {
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "NotificationContentIMAssembleBuilder_buildImAssembleNotificationContent if true", null);
                Object value = NotificationContentBuilder.LIZ.getValue();
                Message message = ((C2246341CpJ) assembleMessageList.get(0)).a;
                if (linkedHashSet2.size() + linkedHashSet.size() <= 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z4);
                int i6 = ((C2246341CpJ) assembleMessageList.get(0)).b;
                value.getClass();
                notificationContent = C1745550vPq.LIZIZ(message, true, z, boolValueOf, i6);
                if (notificationContent != null) {
                    notificationContent.setMsgNumber(Integer.valueOf(assembleMessageList.size()));
                } else {
                    return null;
                }
            } else {
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "NotificationContentIMAssembleBuilder_buildImAssembleNotificationContent if false", null);
                if (linkedHashSet2.size() + linkedHashSet.size() > 2) {
                    sb.append("等");
                    string = sb.toString();
                } else {
                    string = sb.toString();
                }
                Intrinsics.checkNotNull(string);
                String strLIZIZ = C0FEA.LIZIZ(R.string.__res_0x7f1146be, Integer.valueOf(i2));
                if (linkedHashSet2.size() + linkedHashSet.size() <= 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    i = 1;
                } else {
                    i = 5;
                }
                notificationContent = new NotificationContent(i, Integer.valueOf(conversationType), conversationId, null, Integer.valueOf(msgType), baseContentLJLIL, ext, urlModelLIZIZ, null, null, C781070Udi.LIZ(string), null, strLIZIZ, null, null, null, null, true, null, Integer.valueOf(assembleMessageList.size()), null, "", null, "", "", 0, null, null, null, Boolean.FALSE, Boolean.valueOf(z3), false, null, false, 0, Boolean.TRUE, null, null, -1L, null);
            }
            if (z2) {
                C1355370lGW.LIZJ(InAppPushMetricsCollect.LIZ, "duration_im_delay");
            }
            notificationContent.setNeedReportMetrics(z2);
            return notificationContent;
        }
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "NotificationContentIMAssembleBuilder_buildImAssembleNotificationContent mIMAssembleMessageList is Empty", null);
        return null;
    }
}
