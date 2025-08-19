package X;

import Y.ACallableS421S0100000_34;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.im.abtest.IMOnGetMsgAsyncExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.redirecttraffic.RedirectTrafficTipsLogic;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.business.readedpage.DmReportMessageResponse;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABContentParseOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImContentParseExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.utils.report.ReportMsgUtil;
import com.ss.android.ugc.aweme.im.utils.report.SendMsgReportUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726780uvZ implements InterfaceC534120KqN, InterfaceC1753990vdS {
    public static final C1726780uvZ a = new C1726780uvZ();
    public static final Map<String, Long> b = new ConcurrentHashMap();

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LIZ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
        C529980Kjh.LIZIZ(this, str, str2, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onAddMessage(int i, Message message) {
        C529980Kjh.LIZJ(this, i, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onClearMessage(String str, boolean z) {
        C529980Kjh.LIZLLL(this, str, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onDelMessage(Message message) {
        C529980Kjh.LJ(this, message);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
        C529980Kjh.LJI(this, message, map, map2);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadNewer(List list, boolean z) {
        C529980Kjh.LJII(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoadOlder(List list) {
        C529980Kjh.LJIIIIZZ(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadOlder(List list, boolean z) {
        C529980Kjh.LJIIIZ(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoading() {
        C529980Kjh.LJIIJ(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
        C529980Kjh.LJIIL(this, list, i, str);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRecallMessage(Message message) {
        C529980Kjh.LJIILIIL(this, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRegisterStickObserver(List list) {
        C529980Kjh.LJIILJJIL(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onUpdateMessage(List list, int i) {
        C529980Kjh.LJIJ(this, list, i);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
        C529980Kjh.LJIJI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LJIJJ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
        C529980Kjh.LJIJJLI(this, str, z);
    }

    @Override // X.InterfaceC1753990vdS
    public final void LIZ(MessageBody messageBody) {
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        LIZJ(messageBody);
    }

    @Override // X.InterfaceC1753990vdS
    public final void LIZIZ(MessageBody messageBody) {
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        LIZJ(messageBody);
    }

    public static void LIZJ(MessageBody messageBody) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(messageBody.conversation_id);
        if (conversationLJII == null) {
            return;
        }
        Message.Builder builder = new Message.Builder(null);
        Integer message_type = messageBody.message_type;
        Intrinsics.checkNotNullExpressionValue(message_type, "message_type");
        builder.msgType(message_type.intValue());
        builder.content(messageBody.content);
        builder.conversation(conversationLJII);
        Message messageBuild = builder.build();
        messageBuild.putExt(messageBody.ext);
        Long sender = messageBody.sender;
        Intrinsics.checkNotNullExpressionValue(sender, "sender");
        messageBuild.setSender(sender.longValue());
        messageBuild.setSecSender(messageBody.sec_sender);
        Long server_message_id = messageBody.server_message_id;
        Intrinsics.checkNotNullExpressionValue(server_message_id, "server_message_id");
        messageBuild.setMsgId(server_message_id.longValue());
        Long create_time = messageBody.create_time;
        Intrinsics.checkNotNullExpressionValue(create_time, "create_time");
        messageBuild.setCreatedAt(create_time.longValue());
        C20553215Nv.LIZIZ.LJJIL("handleHiddenMsg", CollectionsKt__CollectionsJVMKt.listOf(messageBuild));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyPropertyMessage) {
        Intrinsics.checkNotNullParameter(modifyPropertyMessage, "modifyPropertyMessage");
        C529980Kjh.LJIIZILJ(this, i, modifyPropertyMessage);
        Set<Long> set = C1707000uPf.LIZ;
        DmReportMessageResponse.LIZ(i, modifyPropertyMessage);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) throws Throwable {
        Intrinsics.checkNotNullParameter(message, "message");
        C529980Kjh.LJIILLIIL(this, message, z);
        if (!TextUtils.isEmpty(message.getUuid())) {
            Long l = (Long) ((ConcurrentHashMap) b).remove(message.getUuid());
            if (l != null && l.longValue() > 0 && SystemClock.uptimeMillis() - l.longValue() <= 5000) {
                C1715950ue6.LIZ(message);
            }
        }
        ReportMsgUtil.LIZJ(message);
        IMModuleTag iMModuleTag = IMModuleTag.SYNCHRONIZER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSendMessageAsyncResp: ");
        sb.append(new Pair(Long.valueOf(message.getMsgId()), Long.valueOf(message.getCreatedAt())));
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        SendMsgReportUtil.LIZIZ(message);
        C20553215Nv.LIZIZ.LJJIL("onSendMessageAsyncResp", CollectionsKt__CollectionsJVMKt.listOf(message));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
        Intrinsics.checkNotNullParameter(list, "list");
        C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
        if (((Boolean) IMOnGetMsgAsyncExp.LIZIZ.getValue()).booleanValue()) {
            ImTask.callInBackground("ChatRoomMsgObserver-onGetMessage", new ACallableS421S0100000_34(list, (List<AudioEmoji>) 37));
            return;
        }
        if (C1748690vUu.LIZIZ(list)) {
            C1726890uvk.LJ(list.get(0));
        }
        if (!ABContentParseOptExperiment.LIZ() && !ImContentParseExp.LIZ()) {
            C1726800uvb.LIZIZ(list);
        }
        RedirectTrafficTipsLogic.Companion.getClass();
        C1726810uvc.LIZ(list);
        ReportMsgUtil.LIZIZ(list);
        IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
        IMWidgetManager.LJI(list);
        C20553215Nv.LIZIZ.LJJIII().LJIIL(list);
        IMModuleTag iMModuleTag = IMModuleTag.SYNCHRONIZER;
        StringBuilder sb = new StringBuilder("onGetMessage: ");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Message message : list) {
            arrayList.add(new Pair(Long.valueOf(message.getMsgId()), Long.valueOf(message.getCreatedAt())));
        }
        sb.append(arrayList);
        IMLog2.LIZ(iMModuleTag, sb.toString(), null);
        C20553215Nv.LIZIZ.LJJIL("onGetMessage", list);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014b  */
    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSendMessage(int r18, com.bytedance.im.core.model.Message r19, com.bytedance.im.core.model.SendMsgMetrics r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1726780uvZ.onSendMessage(int, com.bytedance.im.core.model.Message, com.bytedance.im.core.model.SendMsgMetrics):void");
    }

    @Override // X.InterfaceC534120KqN
    public final void onPreSendMessage(String str, List<C1733220v5x> list, boolean z, C1724660us9 c1724660us9) {
        C1724620us5 c1724620us5;
        Map<String, String> map;
        Long lValueOf;
        Long lValueOf2;
        Message lastMessage;
        Message lastMessage2;
        Message lastMessage3;
        C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        Long lValueOf3 = null;
        if ((c1724660us9 instanceof C1724620us5) && (c1724620us5 = (C1724620us5) c1724660us9) != null && (map = c1724620us5.LJJII) != null) {
            if (conversationLJII != null && (lastMessage3 = conversationLJII.getLastMessage()) != null) {
                lValueOf = Long.valueOf(lastMessage3.getMsgId());
            } else {
                lValueOf = null;
            }
            map.put("last_message_id", C1749990vX0.LJ(lValueOf));
            if (conversationLJII != null && (lastMessage2 = conversationLJII.getLastMessage()) != null) {
                lValueOf2 = Long.valueOf(lastMessage2.getCreatedAt());
            } else {
                lValueOf2 = null;
            }
            map.put("last_message_send_time", C1749990vX0.LJ(lValueOf2));
            if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
                lValueOf3 = Long.valueOf(lastMessage.getSender());
            }
            map.put("last_message_send_user", C1749990vX0.LJ(lValueOf3));
        }
    }
}
