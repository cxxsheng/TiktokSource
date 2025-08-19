package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.core.proto.ModifyPropertyContent;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMAILikeMsgBlackListSetting;
import com.ss.android.ugc.aweme.im.abtest.ImAiSugLoadingSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIBusinessExt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SugExtra;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.AIRobotReplyScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0uSr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708980uSr {
    public static final Long LIZJ(Message message) {
        Map<String, String> ext;
        String str;
        if (message != null && (ext = message.getExt()) != null && (str = ext.get("a:bot_resp_msg_id")) != null) {
            return Long.valueOf(C0G0H.LIZIZ(str));
        }
        return null;
    }

    public static final Integer LJFF(Message message) {
        String str;
        if (message == null || (str = message.getLocalExt().get("stream_disturbed_plog_index")) == null) {
            return null;
        }
        return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
    }

    public static final Integer LJI(Message message) {
        String str;
        if (message == null || (str = message.getLocalExt().get("is_stream_disturbed")) == null) {
            return null;
        }
        return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
    }

    public static final void LJIILJJIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> localExt = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put("is_stream_finish", ProfileManager.VERSION);
        C1736770vBg.LJJII(message);
    }

    public static final String LIZIZ(Message message) {
        String str;
        if (message == null) {
            return null;
        }
        Map<String, String> ext = message.getExt();
        if (ext != null) {
            str = ext.get("a:bot_resp_msg_id");
        } else {
            str = null;
        }
        if (C1748690vUu.LIZ(str)) {
            return str;
        }
        Map<String, String> ext2 = message.getExt();
        if (ext2 == null) {
            return null;
        }
        return ext2.get("a:avatar_req_id");
    }

    public static final void LJIJI(Message message) {
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getLocalExt().get("ai_stream_request_time");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        Map<String, String> localExt = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put("ai_stream_request_time", String.valueOf(iIntValue + 1));
        C1736770vBg.LJJII(message);
    }

    public static final String LJ(Message message) {
        Map<String, List<LocalPropertyItem>> propertyItemListMap;
        List<LocalPropertyItem> list;
        Object next;
        String str;
        if (message != null && LJIIIZ(message) && (propertyItemListMap = message.getPropertyItemListMap()) != null && (list = propertyItemListMap.get("ai_msg_evaluate")) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((LocalPropertyItem) next).idempotent_id, "ai_bot_msg_evaluate")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LocalPropertyItem localPropertyItem = (LocalPropertyItem) next;
            if (localPropertyItem != null && (str = localPropertyItem.value) != null) {
                return str;
            }
        }
        return "";
    }

    public static final Integer LJII(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 155) {
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (!(contentObj instanceof AIPlogMsgContent)) {
                contentObj = null;
            }
            AIPlogMsgContent aIPlogMsgContent = (AIPlogMsgContent) contentObj;
            if (aIPlogMsgContent == null) {
                return null;
            }
            if (aIPlogMsgContent.getType() == 15500) {
                return 2;
            }
            return Integer.valueOf(aIPlogMsgContent.getStreamStatus());
        }
        Object contentObj2 = message.getContentObj();
        if (contentObj2 == null) {
            contentObj2 = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj2 instanceof TextContent)) {
            contentObj2 = null;
        }
        TextContent textContent = (TextContent) contentObj2;
        if (textContent == null) {
            return null;
        }
        return textContent.getStreamStatus();
    }

    public static final String LJIIIIZZ(Message message) {
        if (message == null) {
            return null;
        }
        if (message.getMsgType() == 155) {
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (!(contentObj instanceof AIPlogMsgContent)) {
                contentObj = null;
            }
            AIPlogMsgContent aIPlogMsgContent = (AIPlogMsgContent) contentObj;
            if (aIPlogMsgContent == null) {
                return null;
            }
            return aIPlogMsgContent.getStreamId();
        }
        Object contentObj2 = message.getContentObj();
        if (contentObj2 == null) {
            contentObj2 = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj2 instanceof TextContent)) {
            contentObj2 = null;
        }
        TextContent textContent = (TextContent) contentObj2;
        if (textContent == null) {
            return null;
        }
        return textContent.getStreamId();
    }

    public static final boolean LJIIJ(Message message) {
        Integer streamStatus;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Object obj = null;
        if (message.getMsgType() == 155) {
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (contentObj instanceof AIPlogMsgContent) {
                obj = contentObj;
            }
            AIPlogMsgContent aIPlogMsgContent = (AIPlogMsgContent) obj;
            if (aIPlogMsgContent != null && aIPlogMsgContent.getType() != 15500 && aIPlogMsgContent.getStreamStatus() == 1 && message.getLocalExt().get("is_stream_finish") == null) {
                return false;
            }
            return true;
        }
        Object contentObj2 = message.getContentObj();
        if (contentObj2 == null) {
            contentObj2 = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (contentObj2 instanceof TextContent) {
            obj = contentObj2;
        }
        TextContent textContent = (TextContent) obj;
        if (textContent != null && (streamStatus = textContent.getStreamStatus()) != null && streamStatus.intValue() == 1 && message.getLocalExt().get("is_stream_finish") == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIZ(Message message) {
        BaseContent baseContent;
        if (message == null || !C1709040uSx.LIZLLL(message)) {
            return false;
        }
        int[] iArr = IMAILikeMsgBlackListSetting.LIZ;
        if (IMAILikeMsgBlackListSetting.LIZ(Integer.valueOf(message.getMsgType()))) {
            return false;
        }
        List<LocalPropertyItem> list = null;
        if (C1709040uSx.LIZIZ(message) == AIRobotReplyScene.FORMAT_SINGLE) {
            Map<String, List<LocalPropertyItem>> propertyItemListMap = message.getPropertyItemListMap();
            if (propertyItemListMap != null) {
                list = propertyItemListMap.get("ai_msg_evaluate");
            }
            return C1748690vUu.LIZIZ(list);
        }
        if (message.getMsgType() == 155) {
            if (message.isSelf()) {
                return false;
            }
            Map<String, List<LocalPropertyItem>> propertyItemListMap2 = message.getPropertyItemListMap();
            if (propertyItemListMap2 != null) {
                list = propertyItemListMap2.get("ai_msg_evaluate");
            }
            if (!C1748690vUu.LIZIZ(list)) {
                return false;
            }
            return true;
        }
        if (message.isSelf() || message.getMsgType() != 7) {
            return false;
        }
        Object contentObj = message.getContentObj();
        if (!(contentObj instanceof TextContent) || (baseContent = (BaseContent) contentObj) == null || (baseContent.getType() != 712 && baseContent.getType() != 714 && baseContent.getType() != 715)) {
            return false;
        }
        Map<String, List<LocalPropertyItem>> propertyItemListMap3 = message.getPropertyItemListMap();
        if (propertyItemListMap3 != null) {
            list = propertyItemListMap3.get("ai_msg_evaluate");
        }
        return C1748690vUu.LIZIZ(list);
    }

    public static final List<C1707490uQS> LIZLLL(Message message) {
        BaseContent baseContentLIZ;
        List<String> suggestions;
        String str;
        String str2;
        String bizId;
        String sugType;
        String itemId;
        String taskId;
        int size;
        int size2;
        int size3;
        List<SugExtra> sugExtras;
        SugExtra sugExtra;
        List<SugExtra> sugExtras2;
        SugExtra sugExtra2;
        List<SugExtra> sugExtras3;
        SugExtra sugExtra3;
        List<SugExtra> sugExtras4;
        SugExtra sugExtra4;
        List<SugExtra> sugExtras5;
        AIBusinessExt aiBusinessExt;
        List<String> emojiTexts;
        List<String> emojiTexts2;
        AIBusinessExt aiBusinessExt2;
        List<String> suggestionIds;
        List<String> suggestionIds2;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Object contentObj = message.getContentObj();
        if (contentObj instanceof BaseContent) {
            baseContentLIZ = (BaseContent) contentObj;
        } else {
            baseContentLIZ = null;
        }
        if (baseContentLIZ == null && (baseContentLIZ = C576640Mcl.LIZ(message)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        AIBusinessExt aiBusinessExt3 = baseContentLIZ.getAiBusinessExt();
        if (aiBusinessExt3 != null && (suggestions = aiBusinessExt3.getSuggestions()) != null) {
            int i = 0;
            for (Object obj : suggestions) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str3 = (String) obj;
                try {
                    AIBusinessExt aiBusinessExt4 = baseContentLIZ.getAiBusinessExt();
                    if (aiBusinessExt4 != null && (suggestionIds2 = aiBusinessExt4.getSuggestionIds()) != null) {
                        size = suggestionIds2.size();
                    } else {
                        size = 0;
                    }
                    if (i >= size || (aiBusinessExt2 = baseContentLIZ.getAiBusinessExt()) == null || (suggestionIds = aiBusinessExt2.getSuggestionIds()) == null || (str = suggestionIds.get(i)) == null) {
                        str = "";
                    }
                    try {
                        AIBusinessExt aiBusinessExt5 = baseContentLIZ.getAiBusinessExt();
                        if (aiBusinessExt5 != null && (emojiTexts2 = aiBusinessExt5.getEmojiTexts()) != null) {
                            size2 = emojiTexts2.size();
                        } else {
                            size2 = 0;
                        }
                        if (i >= size2 || (aiBusinessExt = baseContentLIZ.getAiBusinessExt()) == null || (emojiTexts = aiBusinessExt.getEmojiTexts()) == null || (str2 = emojiTexts.get(i)) == null) {
                            str2 = "";
                        }
                        try {
                            AIBusinessExt aiBusinessExt6 = baseContentLIZ.getAiBusinessExt();
                            if (aiBusinessExt6 != null && (sugExtras5 = aiBusinessExt6.getSugExtras()) != null) {
                                size3 = sugExtras5.size();
                            } else {
                                size3 = 0;
                            }
                            if (i >= size3) {
                                bizId = "";
                                sugType = "";
                                itemId = "";
                                taskId = "";
                            } else {
                                AIBusinessExt aiBusinessExt7 = baseContentLIZ.getAiBusinessExt();
                                if (aiBusinessExt7 == null || (sugExtras4 = aiBusinessExt7.getSugExtras()) == null || (sugExtra4 = sugExtras4.get(i)) == null || (sugType = sugExtra4.getSugType()) == null) {
                                    sugType = "";
                                }
                                try {
                                    AIBusinessExt aiBusinessExt8 = baseContentLIZ.getAiBusinessExt();
                                    if (aiBusinessExt8 == null || (sugExtras3 = aiBusinessExt8.getSugExtras()) == null || (sugExtra3 = sugExtras3.get(i)) == null || (itemId = sugExtra3.getItemId()) == null) {
                                        itemId = "";
                                    }
                                    try {
                                        AIBusinessExt aiBusinessExt9 = baseContentLIZ.getAiBusinessExt();
                                        if (aiBusinessExt9 == null || (sugExtras2 = aiBusinessExt9.getSugExtras()) == null || (sugExtra2 = sugExtras2.get(i)) == null || (taskId = sugExtra2.getTaskId()) == null) {
                                            taskId = "";
                                        }
                                        try {
                                            AIBusinessExt aiBusinessExt10 = baseContentLIZ.getAiBusinessExt();
                                            if (aiBusinessExt10 == null || (sugExtras = aiBusinessExt10.getSugExtras()) == null || (sugExtra = sugExtras.get(i)) == null || (bizId = sugExtra.getBizId()) == null) {
                                                bizId = "";
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            bizId = "";
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.cha89", "ggui1wor1", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            arrayList.add(new C1707490uQS(str3, str, str2, sugType, itemId, taskId, bizId));
                                            i = i2;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        taskId = "";
                                        bizId = "";
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.cha89", "ggui1wor1", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        arrayList.add(new C1707490uQS(str3, str, str2, sugType, itemId, taskId, bizId));
                                        i = i2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    itemId = "";
                                    taskId = "";
                                }
                            }
                            try {
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th4) {
                                th = th4;
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.cha89", "ggui1wor1", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                arrayList.add(new C1707490uQS(str3, str, str2, sugType, itemId, taskId, bizId));
                                i = i2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bizId = "";
                            sugType = "";
                            itemId = "";
                            taskId = "";
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.cha89", "ggui1wor1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            arrayList.add(new C1707490uQS(str3, str, str2, sugType, itemId, taskId, bizId));
                            i = i2;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str2 = "";
                        bizId = "";
                        sugType = "";
                        itemId = "";
                        taskId = "";
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.cha89", "ggui1wor1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        arrayList.add(new C1707490uQS(str3, str, str2, sugType, itemId, taskId, bizId));
                        i = i2;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    str = "";
                    str2 = "";
                }
                arrayList.add(new C1707490uQS(str3, str, str2, sugType, itemId, taskId, bizId));
                i = i2;
            }
        }
        return arrayList;
    }

    public static final void LJIILIIL(int i, Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> localExt = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put("is_stream_disturbed", String.valueOf(i));
        C1736770vBg.LJJII(message);
    }

    public static final void LJIILL(Message message, String str) {
        if (str != null && str.length() != 0) {
            Map<String, String> localExt = message.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("ai_stream_show_text", str);
            C1736770vBg.LJJII(message);
        }
    }

    public static final void LJIILLIIL(Message message, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> localExt = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        localExt.put("type_writer_finish", str);
    }

    public static final boolean LJIIZILJ(Message message, ListLogicApi listLogicApi) {
        List<Message> adapterList;
        Message message2;
        BaseContent baseContentLIZ;
        AIBusinessExt aiBusinessExt;
        Boolean followUpLoading;
        List<Message> adapterList2;
        Message message3;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!ImAiSugLoadingSetting.LIZ()) {
            return false;
        }
        String uuid = null;
        if (C1731290v2q.LIZJ(message) != 714 && C1731290v2q.LIZJ(message) != 15501) {
            if (IMAbAIChatFoundationSetting.LIZIZ() && !message.isSelf() && C1709040uSx.LIZLLL(message)) {
                if (listLogicApi != null && (adapterList2 = listLogicApi.getAdapterList()) != null && (message3 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) adapterList2)) != null) {
                    uuid = message3.getUuid();
                }
                if (Intrinsics.areEqual(uuid, message.getUuid())) {
                    Object contentObj = message.getContentObj();
                    if ((((contentObj instanceof BaseContent) && (baseContentLIZ = (BaseContent) contentObj) != null) || (baseContentLIZ = C576640Mcl.LIZ(message)) != null) && (aiBusinessExt = baseContentLIZ.getAiBusinessExt()) != null && (followUpLoading = aiBusinessExt.getFollowUpLoading()) != null && followUpLoading.booleanValue() && !C1709040uSx.LJIIJ(message) && !C1748690vUu.LIZIZ(LIZLLL(message))) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (IMAbAIChatFoundationSetting.LIZIZ() && !message.isSelf() && C1709040uSx.LIZLLL(message)) {
            if (listLogicApi != null && (adapterList = listLogicApi.getAdapterList()) != null && (message2 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) adapterList)) != null) {
                uuid = message2.getUuid();
            }
            if (Intrinsics.areEqual(uuid, message.getUuid()) && Intrinsics.areEqual(message.getLocalExt().get("follow_sug_loading"), ProfileManager.VERSION) && !C1709040uSx.LJIIJ(message) && Intrinsics.areEqual(message.getLocalExt().get("type_writer_finish"), ProfileManager.VERSION) && !C1748690vUu.LIZIZ(LIZLLL(message))) {
                return true;
            }
        }
        return false;
    }

    public static void LJIJ(Message message, String status) {
        List<LocalPropertyItem> list;
        Object next;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Intrinsics.checkNotNullParameter(status, "status");
        Map<String, List<LocalPropertyItem>> propertyItemListMap = message.getPropertyItemListMap();
        if (propertyItemListMap != null && (list = propertyItemListMap.get("ai_msg_evaluate")) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((LocalPropertyItem) next).idempotent_id, "ai_bot_msg_evaluate")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LocalPropertyItem localPropertyItem = (LocalPropertyItem) next;
            if (localPropertyItem != null) {
                localPropertyItem.value = status;
            }
        }
        MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
        UpdateMessageParam.LJIIIIZZ.getClass();
        UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
        builder.LJ = true;
        messageOperatorImplLIZ.LJIILIIL(message, null, builder.LIZ());
        OPERATION_TYPE operation_type = OPERATION_TYPE.SET_PROPERTY;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (conversationLJII != null) {
            ModifyMsgPropertyMsg.Builder builder2 = new ModifyMsgPropertyMsg.Builder();
            builder2.LIZ(conversationLJII);
            builder2.LIZIZ(message);
            builder2.LIZ.addPropertyContent(new ModifyPropertyContent(operation_type, "ai_msg_evaluate", status, "ai_bot_msg_evaluate"));
            ModifyMsgPropertyMsg modifyMsgPropertyMsg = builder2.LIZ;
            MessageOperatorImpl messageOperatorImplLIZ2 = C1745320vPT.LIZ();
            Intrinsics.checkNotNull(modifyMsgPropertyMsg);
            IRequestListener<ModifyMsgPropertyMsg> iRequestListener = new IRequestListener<ModifyMsgPropertyMsg>() { // from class: X.0uSs
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMLog iMLog = IMLog.LIZ;
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(ModifyMsgPropertyMsg modifyMsgPropertyMsg2) {
                    IMLog iMLog = IMLog.LIZ;
                }
            };
            messageOperatorImplLIZ2.getClass();
            Intrinsics.checkNotNullParameter(modifyMsgPropertyMsg, "modifyMsgPropertyMsg");
            C20433614qh.LJIIZILJ().modifyMsgProperty(modifyMsgPropertyMsg, iRequestListener);
        }
    }

    public static final void LIZ(Message message, String emojiKey, AbstractC1707130uPs hadesRoom) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Intrinsics.checkNotNullParameter(emojiKey, "emojiKey");
        Intrinsics.checkNotNullParameter(hadesRoom, "hadesRoom");
        if (C1709040uSx.LJIILL(message)) {
            hadesRoom.LIZIZ();
            if (Intrinsics.areEqual("[弱]", emojiKey) && !hadesRoom.LIZLLL(emojiKey)) {
                C1709650uTw c1709650uTw = C1706420uOj.q;
                String conversationId = message.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                c1709650uTw.getClass();
                C1709650uTw.LIZIZ(message, conversationId, true);
            }
        }
    }

    public static final void LJIIJJI(Message message, String emojiKey, AbstractC1707130uPs hadesRoom) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Intrinsics.checkNotNullParameter(emojiKey, "emojiKey");
        Intrinsics.checkNotNullParameter(hadesRoom, "hadesRoom");
        if (C1709040uSx.LJIILL(message)) {
            hadesRoom.LIZJ();
            if (Intrinsics.areEqual("[爱心]", emojiKey) && !hadesRoom.LIZLLL(emojiKey)) {
                C1709650uTw c1709650uTw = C1706420uOj.q;
                String conversationId = message.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                c1709650uTw.getClass();
                C1709650uTw.LIZIZ(message, conversationId, false);
            }
        }
    }

    public static final void LJIIL(int i, int i2, Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> localExt = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put("stream_disturbed_plog_index", String.valueOf(i));
        Map<String, String> localExt2 = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
        localExt2.put("stream_disturbed_text_index", String.valueOf(i2));
        C1736770vBg.LJJII(message);
    }
}
