package X;

import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationAuditUnReadResult;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KnL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532240KnL extends AbstractC1754370ve4 implements InterfaceC534120KqN {
    public static final C532240KnL a;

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

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
        C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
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

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
        C529980Kjh.LJIILLIIL(this, message, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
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

    @Override // X.AbstractC1754370ve4
    public final void LIZ() {
        IMLog.i("clean do nothing");
    }

    @Override // X.AbstractC1754370ve4
    public final void LIZJ() {
        IMLog.i("signalFromLoginUserChanged do nothing");
    }

    @Override // X.AbstractC1754370ve4
    public final void LIZLLL() {
        IMLog.i("tryRefreshEnterGroupReviewCell do nothing");
    }

    static {
        C532240KnL c532240KnL = new C532240KnL();
        a = c532240KnL;
        C532290KnQ.LIZIZ();
        GlobalMsgObserver.a.addObserver(c532240KnL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0KnO] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0Jja] */
    @Override // X.AbstractC1754370ve4
    public final void LIZIZ(List<Conversation> list) {
        Member member;
        Member member2;
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("EnterGroupApplyManagerV2_tryDeleteOldCell", true);
        C1859830yOA.LJIIIIZZ().getClass();
        C1859830yOA.LJFF("enter_group_review_cell_session_id_1", traceLog);
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("before conversationList ");
            sb.append(list.size());
            IMLog.i(StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Conversation conversation = (Conversation) obj;
                if (conversation.isGroupChat() && (((member = conversation.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue()) || ((member2 = conversation.getMember()) != null && member2.getRole() == GroupRole.MANAGER.getValue()))) {
                    arrayList.add(obj);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("after conversationList ");
            sb2.append(arrayList.size());
            IMLog.i(StringBuilderCache.release(sb2));
            if (arrayList.isEmpty()) {
                IMLog.i("onQueryConversation no need to query");
                return;
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((Conversation) it.next()).getConversationShortId()));
            }
            final List conversationIdList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onQueryConversation queryConvList ");
            sb3.append(conversationIdList);
            IMLog.i(StringBuilderCache.release(sb3));
            InterfaceC532250KnM.LIZ.getClass();
            C1730040v0p.LIZ.getClass();
            C532280KnP c532280KnP = C532280KnP.LIZIZ;
            final ?? r2 = new IRequestListener<ConversationAuditUnReadResult>() { // from class: X.0Jja
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onFailure error ");
                    sb4.append(error);
                    IMLog.i(StringBuilderCache.release(sb4));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(ConversationAuditUnReadResult conversationAuditUnReadResult) {
                    ConversationAuditUnReadResult conversationAuditUnReadResult2 = conversationAuditUnReadResult;
                    if (conversationAuditUnReadResult2 == null) {
                        IMLog.i("getUnReadAudit onSuccess result is null");
                        return;
                    }
                    Map<Long, Long> map = conversationAuditUnReadResult2.LIZLLL;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getUnReadAudit onSuccess result ");
                    sb4.append(map);
                    IMLog.i(StringBuilderCache.release(sb4));
                    if (map.isEmpty()) {
                        IMLog.i("getUnReadAudit onSuccess unreadConversationApply.isEmpty");
                        return;
                    }
                    Iterator<T> it2 = conversationIdList.iterator();
                    while (it2.hasNext()) {
                        long jLongValue = ((Number) it2.next()).longValue();
                        long jLongValue2 = 0;
                        if (!map.containsKey(Long.valueOf(jLongValue))) {
                            C532240KnL c532240KnL = C532240KnL.a;
                            Long lValueOf = Long.valueOf(jLongValue);
                            c532240KnL.getClass();
                            C532240KnL.LJ(0L, lValueOf, "net");
                        } else {
                            Long l = map.get(Long.valueOf(jLongValue));
                            if (l != null) {
                                jLongValue2 = l.longValue();
                            }
                            C532240KnL c532240KnL2 = C532240KnL.a;
                            Long lValueOf2 = Long.valueOf(jLongValue);
                            c532240KnL2.getClass();
                            C532240KnL.LJ(jLongValue2, lValueOf2, "net");
                        }
                    }
                }
            };
            Intrinsics.checkNotNullParameter(conversationIdList, "conversationIdList");
            C20433614qh.LIZLLL().LLZZLLIL(new IRequestListener<ConversationAuditUnReadResult>() { // from class: X.0KnO
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    error.LIZIZ = 2;
                    r2.onFailure(error);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(ConversationAuditUnReadResult conversationAuditUnReadResult) {
                    ConversationAuditUnReadResult conversationAuditUnReadResult2 = conversationAuditUnReadResult;
                    if (conversationAuditUnReadResult2 != null) {
                        conversationAuditUnReadResult2.LIZIZ = 2;
                    }
                    r2.onSuccess(conversationAuditUnReadResult2);
                }
            }, conversationIdList);
        }
    }

    public static void LJ(long j, Long l, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(l);
        if (conversationLJI != null) {
            long jLJLILLLLZI = ConversationExtKt.LJLILLLLZI(conversationLJI);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setUnreadCountToLocal name,conversationShortId ");
            sb.append(conversationLJI.getConversationShortId());
            sb.append(' ');
            sb.append(conversationLJI.getCoreInfo().getName());
            sb.append(" count ");
            sb.append(j);
            sb.append(" currentCount ");
            sb.append(jLJLILLLLZI);
            sb.append(" from ");
            sb.append(from);
            IMLog.i(StringBuilderCache.release(sb));
            if (j != jLJLILLLLZI) {
                ConversationExtKt.LLLII(conversationLJI, "a:new_enter_group_count", String.valueOf(j), true);
                final int i = (int) j;
                EventBusWrapper.post(new Object(i) { // from class: X.01Gs
                    public final int LIZ;

                    public final Object[] LIZ() {
                        return new Object[]{Integer.valueOf(this.LIZ)};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C348301Gs) {
                            return CheckNpe.checkEqual(((C348301Gs) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("EnterGroupApplyEvent:%s", LIZ());
                    }

                    {
                        this.LIZ = i;
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
        ArrayList arrayList;
        Integer numValueOf;
        Integer numValueOf2;
        SystemContent systemContent;
        C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Message) obj).getMsgType() == 1) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetMessage start，after size ");
        if (arrayList != null) {
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final Message message = (Message) it.next();
                BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
                if (baseContentLJLIL != null) {
                    numValueOf2 = Integer.valueOf(baseContentLJLIL.getType());
                } else {
                    numValueOf2 = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onGetMessage msg type ");
                sb2.append(message.getMsgType());
                sb2.append(" type ");
                sb2.append(numValueOf2);
                IMLog.i(StringBuilderCache.release(sb2));
                if (numValueOf2 != null && numValueOf2.intValue() == 157 && (baseContentLJLIL instanceof SystemContent) && (systemContent = (SystemContent) baseContentLJLIL) != null) {
                    final int enterGroupApplyUnreadCount = systemContent.getEnterGroupApplyUnreadCount();
                    Task.delay(100L).continueWith(new Continuation() { // from class: X.0Jjb
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            C532240KnL c532240KnL = C532240KnL.a;
                            Long lValueOf = Long.valueOf(message.getConversationShortId());
                            long j = enterGroupApplyUnreadCount;
                            c532240KnL.getClass();
                            C532240KnL.LJ(j, lValueOf, "notice");
                            return Unit.INSTANCE;
                        }
                    }, ThreadPoolHelper.getIOExecutor());
                }
            }
        }
    }
}
