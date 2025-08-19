package X;

import com.bytedance.ies.im.core.api.exp.ImSdkThreadChatConfigExperiment;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CopyOnWriteMessageSortedList;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ThreadBubbleMessageDirection;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14q3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20429614q3 implements IMessageObserver, IConversationObserver, InterfaceC20422314os {
    public final Message a;
    public final InterfaceC1715150uco b;
    public final InterfaceC1715900ue1 c;
    public ThreadBubbleMessageDirection d;
    public final int e;
    public final int f;
    public final String g;
    public CopyOnWriteMessageSortedList h;
    public volatile boolean i;
    public volatile long j;

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ int getSortSeq() {
        return IConversationObserver.CC.$default$getSortSeq(this);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onAddMembers(List list) {
        IConversationObserver.CC.$default$onAddMembers(this, list);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        IConversationObserver.CC.$default$onDeleteConversation(this, conversation, deleteConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
        IConversationObserver.CC.$default$onDissolveConversation(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(Message message, Map<String, ? extends List<? extends LocalPropertyItem>> map, Map<String, ? extends List<? extends LocalPropertyItem>> map2) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
        IConversationObserver.CC.$default$onLeaveConversation(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLoadMember2(String str, List list) {
        IConversationObserver.CC.$default$onLoadMember2(this, str, list);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onPreloadMember(Map map) {
        throw null;
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onQueryMessage(List<Message> list, int i, String str) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRegisterStickObserver(List<Message> list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onRemoveMembers(List list) {
        IConversationObserver.CC.$default$onRemoveMembers(this, list);
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return false;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateMembers(List list) {
        IConversationObserver.CC.$default$onUpdateMembers(this, list);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    public final boolean LIZJ() {
        ThreadBubbleMessageDirection threadBubbleMessageDirection = this.d;
        if (threadBubbleMessageDirection != null && threadBubbleMessageDirection != ThreadBubbleMessageDirection.NEW) {
            return false;
        }
        return true;
    }

    public final void LIZ() {
        CopyOnWriteMessageSortedList copyOnWriteMessageSortedList;
        if (this.h.size() > this.f) {
            if (LIZJ()) {
                List<Message> listSubList = this.h.subList(0, this.f);
                Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                copyOnWriteMessageSortedList = new CopyOnWriteMessageSortedList(listSubList);
            } else {
                CopyOnWriteMessageSortedList copyOnWriteMessageSortedList2 = this.h;
                List<Message> listSubList2 = copyOnWriteMessageSortedList2.subList(copyOnWriteMessageSortedList2.size() - this.f, this.h.size());
                Intrinsics.checkNotNullExpressionValue(listSubList2, "subList(...)");
                copyOnWriteMessageSortedList = new CopyOnWriteMessageSortedList(listSubList2);
            }
            this.h = copyOnWriteMessageSortedList;
        }
    }

    public final boolean LIZLLL(Message message) {
        InterfaceC1715900ue1 interfaceC1715900ue1 = this.c;
        if (interfaceC1715900ue1 != null) {
            return interfaceC1715900ue1.LIZ(message);
        }
        return true;
    }

    public final void LJFF(String str) {
        LIZ();
        InterfaceC1715150uco interfaceC1715150uco = this.b;
        if (interfaceC1715150uco != null) {
            interfaceC1715150uco.LIZ(this.g, str);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onCreateConversation(Conversation conversation) {
        if (conversation != null && this.i && !conversation.isLocal()) {
            this.i = false;
            LJ("create_threadx");
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onDelMessage(Message message) {
        if (message != null && this.h.remove((Object) message)) {
            if (this.h.size() >= this.e) {
                LJFF("delete_message");
            } else {
                LJ("delete_message");
            }
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
        boolean zRemove;
        if (message != null) {
            if (LIZLLL(message)) {
                zRemove = this.h.update(message);
            } else {
                zRemove = this.h.remove((Object) message);
            }
            if (zRemove) {
                if (this.h.size() >= this.e) {
                    LJFF("recall_message");
                } else {
                    LJ("recall_message");
                }
            }
        }
    }

    public final void LJ(final String str) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.ThreadMessageModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLastNMessageAsync reason: ");
        sb.append(str);
        C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ThreadMessageModel_loadLastNMessageAsync_");
        sb2.append(str);
        String taskName = StringBuilderCache.release(sb2);
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14q7
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                this.a.LIZIZ(str);
                return Unit.INSTANCE;
            }
        };
        ITaskCallback iTaskCallback = new ITaskCallback() { // from class: X.14q8
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                this.a.LJFF(str);
            }
        };
        Executor executorLLIIIZ = C20433614qh.LJII().LLIIIZ();
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        SDKManager.o.getIIMUtilService().getTaskManager().LIZ(taskName, iTaskRunnable, iTaskCallback, executorLLIIIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20429614q3.LIZIZ(java.lang.String):void");
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onAddMessage(int i, Message message) {
        if (message != null && LIZLLL(message)) {
            LJFF("add_message");
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String str, boolean z) {
        this.h.clear();
        LJFF("clear_message");
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversation(this, conversation, i);
        if (conversation != null && this.i && !conversation.isLocal()) {
            this.i = false;
            LJ("update_thread");
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversationInternal(Conversation conversation, int i) {
        if (conversation != null && i == 11 && conversation.hasMore()) {
            if (conversation.isLocal()) {
                this.i = true;
            } else {
                LJ("update_thread");
            }
        }
    }

    @Override // X.InterfaceC20422314os
    public final void LLLZLZ(String str, List<Message> list) {
        int size;
        if (Intrinsics.areEqual(str, this.g)) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.ThreadMessageModel;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLeakRepairEnd ");
            sb.append(str);
            sb.append(" repaired: ");
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            sb.append(size);
            C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb));
            if (list != null && !list.isEmpty()) {
                LJ("leak_repaired");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    @Override // com.bytedance.im.core.model.IMessageObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUpdateMessage(java.util.List<com.bytedance.im.core.model.Message> r6, int r7) {
        /*
            r5 = this;
            if (r6 == 0) goto L44
            java.util.Iterator r4 = r6.iterator()
            r3 = 0
        L7:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r2 = r4.next()
            com.bytedance.im.core.model.Message r2 = (com.bytedance.im.core.model.Message) r2
            boolean r0 = r5.LIZLLL(r2)
            r1 = 1
            if (r0 == 0) goto L26
            com.bytedance.im.core.internal.utils.CopyOnWriteMessageSortedList r0 = r5.h
            boolean r0 = r0.update(r2)
            if (r0 != 0) goto L24
            if (r3 == 0) goto L31
        L24:
            r3 = r1
            goto L7
        L26:
            com.bytedance.im.core.internal.utils.CopyOnWriteMessageSortedList r0 = r5.h
            boolean r0 = r0.remove(r2)
            if (r0 != 0) goto L24
            if (r3 == 0) goto L31
            goto L24
        L31:
            r1 = 0
            goto L24
        L33:
            if (r3 == 0) goto L44
            com.bytedance.im.core.internal.utils.CopyOnWriteMessageSortedList r0 = r5.h
            int r2 = r0.size()
            int r1 = r5.e
            java.lang.String r0 = "update_message"
            if (r2 < r1) goto L45
            r5.LJFF(r0)
        L44:
            return
        L45:
            r5.LJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20429614q3.onUpdateMessage(java.util.List, int):void");
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
        if (!LIZJ()) {
            return;
        }
        if (list != null && !list.isEmpty() && z) {
            for (Message message : list) {
                this.j = Math.min(this.j, message.getIndex());
                if (LIZLLL(message)) {
                    this.h.update(message);
                } else {
                    this.h.remove((Object) message);
                }
            }
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.ThreadMessageModel;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadOlder ");
            sb.append(list.size());
            sb.append(" minIndex: ");
            sb.append(this.j);
            C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb));
            if (this.h.size() >= this.e) {
                LJFF("load_older_message");
                return;
            }
            C20437814rN.LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("size < ");
            sb2.append(this.e);
            sb2.append(" go load more");
            C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb2));
            LJ("load_older_message");
            return;
        }
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO2 = C20437914rO.LIZ;
        ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.ThreadMessageModel;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onLoadOlder not more ");
        sb3.append(this.g);
        C20429814q5.LIZ(c20437914rO2, imsdkModuleTag2, StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        if (i == IMEnum.StatusCode.OK && message != null && LIZLLL(message)) {
            this.h.insertOrUpdate(message);
            LJFF("send_message");
        }
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (LIZLLL((Message) obj)) {
                    arrayList.add(obj);
                }
            }
            CopyOnWriteMessageSortedList copyOnWriteMessageSortedList = this.h;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                copyOnWriteMessageSortedList.insertOrUpdate((Message) it.next());
            }
            LJFF("get_message");
        }
    }

    public C20429614q3(Message rootMsg, InterfaceC1715150uco interfaceC1715150uco, InterfaceC1715900ue1 interfaceC1715900ue1) {
        int iMax;
        Intrinsics.checkNotNullParameter(rootMsg, "rootMsg");
        this.a = rootMsg;
        this.b = interfaceC1715150uco;
        this.c = interfaceC1715900ue1;
        ImSdkThreadChatConfigExperiment imSdkThreadChatConfigExperiment = ImSdkThreadChatConfigExperiment.INSTANCE;
        int outDisplayMsgCount = imSdkThreadChatConfigExperiment.getOutDisplayMsgCount();
        this.e = outDisplayMsgCount;
        if (imSdkThreadChatConfigExperiment.isEnableShowMsgCount()) {
            iMax = Math.max(outDisplayMsgCount * 4, 20);
        } else {
            iMax = outDisplayMsgCount * 4;
        }
        this.f = iMax;
        String threadId = rootMsg.getThreadId();
        Intrinsics.checkNotNullExpressionValue(threadId, "getThreadId(...)");
        this.g = threadId;
        this.h = new CopyOnWriteMessageSortedList();
        this.j = Long.MAX_VALUE;
    }
}
