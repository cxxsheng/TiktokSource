package X;

import O.O;
import Y.AComparatorS85S0000000_34;
import Y.AObjectS513S0100000_34;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMOnGetMsgAsyncExp;
import com.ss.android.ugc.aweme.im.sdk.chat.arrive.ArriveMsgReport;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.LastMessageProperty;
import com.ss.android.ugc.aweme.im.sdk.module.session.like.DmFlavorHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.DiffAction;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusUpdateHelper;
import com.ss.android.ugc.aweme.im.security.privicy.ImAbSendMessageCheckExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vN6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743850vN6 implements InterfaceC534120KqN {
    public static volatile C1743850vN6 a;

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LIZ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
        C529980Kjh.LIZIZ(this, str, str2, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onAddMessage(int i, Message message) {
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String str, boolean z) {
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
    public final void onLoadOlder(List<Message> list, boolean z) {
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
    public final void onQueryMessage(List<Message> list, int i, String str) {
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRegisterStickObserver(List list) {
        C529980Kjh.LJIILJJIL(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) {
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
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

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onDelMessage(Message message) {
        LastMessageProperty lastMessagePropertyLJIIIIZZ;
        String message_id;
        Gson gson = C1743770vMy.LIZ;
        if (message != null) {
            C1743770vMy.LIZIZ.getClass();
            if (message.isSelf()) {
                try {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
                    if (conversationLJII != null && (lastMessagePropertyLJIIIIZZ = C1743770vMy.LJIIIIZZ(conversationLJII)) != null && (message_id = lastMessagePropertyLJIIIIZZ.getMessage_id()) != null && message_id.equals(message.getUuid())) {
                        Message message2 = lastMessagePropertyLJIIIIZZ.getMessage();
                        if (message2 != null) {
                            message2.setDeleted(1);
                        }
                        Map<String, String> localExt = conversationLJII.getLocalExt();
                        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                        localExt.put("a:s_latest_message_property", C1743770vMy.LIZ.toJson(lastMessagePropertyLJIIIIZZ));
                        conversationLJII.setLocalExt(localExt);
                        String conversationId = conversationLJII.getConversationId();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onDeleteMessage :");
                        sb.append(conversationId);
                        CrashlyticsWrapper.log(3, "DmHelper", StringBuilderCache.release(sb));
                        Intrinsics.checkNotNull(conversationId);
                        C1754620veT.LIZ(conversationId).LJJ(localExt, null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.lik.dmf", "odelme", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                    CrashlyticsWrapper.catchException(e);
                }
            }
        }
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
        LastMessageProperty lastMessagePropertyLJIIIIZZ;
        String message_id;
        Map<String, String> ext;
        Gson gson = C1743770vMy.LIZ;
        if (message != null) {
            DmFlavorHelper dmFlavorHelper = C1743770vMy.LIZIZ;
            if (message.isSelf()) {
                try {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
                    if (conversationLJII != null && (lastMessagePropertyLJIIIIZZ = C1743770vMy.LJIIIIZZ(conversationLJII)) != null && (message_id = lastMessagePropertyLJIIIIZZ.getMessage_id()) != null && message_id.equals(message.getUuid())) {
                        Message message2 = lastMessagePropertyLJIIIIZZ.getMessage();
                        if (message2 != null) {
                            ext = message2.getExt();
                        } else {
                            ext = null;
                        }
                        Intrinsics.checkNotNull(ext);
                        ext.put("s:is_recalled", "true");
                        lastMessagePropertyLJIIIIZZ.getMessage().setExt(ext);
                        Map<String, String> localExt = conversationLJII.getLocalExt();
                        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                        localExt.put("a:s_latest_message_property", C1743770vMy.LIZ.toJson(lastMessagePropertyLJIIIIZZ));
                        conversationLJII.setLocalExt(localExt);
                        String conversationId = conversationLJII.getConversationId();
                        CrashlyticsWrapper.log(3, "DmHelper", O.C("onRecallMessage :", conversationId));
                        Intrinsics.checkNotNull(conversationId);
                        C1754620veT.LIZ(conversationId).LJJ(localExt, null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.lik.dmf", "orec15me", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            }
        }
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> message, int i) {
        String message_id;
        Message message2;
        Map<String, String> ext;
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("90");
        C1738040vDj.LIZIZ.incrementAndGet();
        Gson gson = C1743770vMy.LIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        for (Message message3 : message) {
            C1743770vMy.LIZIZ.getClass();
            Intrinsics.checkNotNullParameter(message3, "message");
            try {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(message3.getConversationId());
                if (conversationLJII != null) {
                    Gson gson2 = C1743770vMy.LIZ;
                    LastMessageProperty lastMessagePropertyLJIIIIZZ = C1743770vMy.LJIIIIZZ(conversationLJII);
                    if (lastMessagePropertyLJIIIIZZ != null && (message_id = lastMessagePropertyLJIIIIZZ.getMessage_id()) != null && message_id.equals(message3.getUuid()) && (message2 = lastMessagePropertyLJIIIIZZ.getMessage()) != null && (ext = message2.getExt()) != null && !Intrinsics.areEqual(ext.get("s:edit_info"), message3.getExt().get("s:edit_info"))) {
                        lastMessagePropertyLJIIIIZZ.getMessage().setContent(message3.getContent());
                        ext.put("s:edit_info", message3.getExt().get("s:edit_info"));
                        lastMessagePropertyLJIIIIZZ.getMessage().setExt(ext);
                        Map<String, String> localExt = conversationLJII.getLocalExt();
                        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                        localExt.put("a:s_latest_message_property", C1743770vMy.LIZ.toJson(lastMessagePropertyLJIIIIZZ));
                        conversationLJII.setLocalExt(localExt);
                        String conversationId = conversationLJII.getConversationId();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onEditMessage :");
                        sb.append(conversationId);
                        CrashlyticsWrapper.log(3, "DmHelper", StringBuilderCache.release(sb));
                        Intrinsics.checkNotNull(conversationId);
                        C1754620veT.LIZ(conversationId).LJJ(localExt, null);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.lik.dmf", "oedme", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                CrashlyticsWrapper.catchException(e);
            }
        }
        PlatformAbility.LIZIZ.getInnerPush().LJIJJLI(message);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onGetFirstStrangerMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
        C1743870vN8.LIZ(list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(final List<Message> list, final int i, final ReceiveMsgExtra receiveMsgExtra) {
        List<Long> list2 = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("230");
        C1738040vDj.LIZJ.incrementAndGet();
        if (((Boolean) IMOnGetMsgAsyncExp.LIZIZ.getValue()).booleanValue()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final long jLIZ = C1737530vCu.LIZ();
            ImTask.callInBackground("GlobalMsgObserver-onGetMessage", new Callable() { // from class: X.0vN7
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    List<Message> list3 = list;
                    int i2 = i;
                    ReceiveMsgExtra receiveMsgExtra2 = receiveMsgExtra;
                    long j = jCurrentTimeMillis;
                    long j2 = jLIZ;
                    ArriveMsgReport.LIZ(list3, Integer.valueOf(i2), receiveMsgExtra2.metrics, j);
                    C532230KnK.LIZ(list3);
                    if (((Boolean) IMOnGetMsgAsyncExp.LIZLLL.getValue()).booleanValue()) {
                        PlatformAbility.LIZIZ.getInnerPush().LJIJ(list3, i2, receiveMsgExtra2);
                    }
                    C20553215Nv.LIZIZ.LJJIIZ().LJIIJ().onGetMessage(list3, i2, receiveMsgExtra2);
                    C532210KnI.a.onGetMessage(list3, i2, receiveMsgExtra2);
                    PlatformAbility.LIZIZ.getInnerPush().LJJ(i2, list3);
                    C525190Kby.LIZ(i2, list3);
                    C1733910v74.a.getClass();
                    C1733910v74.LIZ(list3);
                    ImSceneSayHelloHelper.LJIIJJI(list3);
                    ImTask.INSTANCE.postWorkHandler(new RunnableC569970MGy(list3, i2, receiveMsgExtra2));
                    ((UserActiveStatusUpdateHelper) UserActiveStatusManager.LJIIJJI.getValue()).LIZLLL(list3);
                    C1743870vN8.LIZ(list3);
                    C1855070yGU.LIZIZ.LJIIIIZZ().LJJI(i2, j2, list3);
                    return null;
                }
            });
            if (!((Boolean) IMOnGetMsgAsyncExp.LIZLLL.getValue()).booleanValue()) {
                PlatformAbility.LIZIZ.getInnerPush().LJIJ(list, i, receiveMsgExtra);
            }
        } else {
            ArriveMsgReport.LIZ(list, Integer.valueOf(i), receiveMsgExtra.metrics, System.currentTimeMillis());
            C532230KnK.LIZ(list);
            PlatformAbility.LIZIZ.getInnerPush().LJIJ(list, i, receiveMsgExtra);
            C20553215Nv.LIZIZ.LJJIIZ().LJIIJ().onGetMessage(list, i, receiveMsgExtra);
            C532210KnI.a.onGetMessage(list, i, receiveMsgExtra);
            final long jLIZ2 = C1737530vCu.LIZ();
            ImTask.callInBackground("GlobalMsgObserver_onGetMessage", new Callable() { // from class: X.0vN9
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    List list3 = list;
                    int i2 = i;
                    long j = jLIZ2;
                    PlatformAbility.LIZIZ.getInnerPush().LJJ(i2, list3);
                    C525190Kby.LIZ(i2, list3);
                    C1855070yGU.LIZIZ.LJIIIIZZ().LJJI(i2, j, list3);
                    return null;
                }
            });
            C1733910v74.a.getClass();
            C1733910v74.LIZ(list);
            ImSceneSayHelloHelper.LJIIJJI(list);
            ImTask.INSTANCE.postWorkHandler(new RunnableC569970MGy(list, i, receiveMsgExtra));
            ((UserActiveStatusUpdateHelper) UserActiveStatusManager.LJIIJJI.getValue()).LIZLLL(list);
            C1743870vN8.LIZ(list);
        }
        new AObjectS513S0100000_34(list, 3);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(final Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
        Map mapLIZ;
        Map mapLIZ2;
        if (message != null && message.isSelf()) {
            Integer numValueOf = null;
            if (map != null) {
                try {
                    mapLIZ = C1743840vN5.LIZ(map);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.pro167", "dif", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            } else {
                mapLIZ = null;
            }
            if (map2 == null) {
                mapLIZ2 = null;
            } else {
                mapLIZ2 = C1743840vN5.LIZ(map2);
            }
            ArrayList arrayList = new ArrayList();
            List listLIZIZ = C1743840vN5.LIZIZ(mapLIZ, mapLIZ2, DiffAction.REMOVE);
            List listLIZIZ2 = C1743840vN5.LIZIZ(mapLIZ2, mapLIZ, DiffAction.ADD);
            if (listLIZIZ != null) {
                arrayList.addAll(listLIZIZ);
            }
            if (listLIZIZ2 != null) {
                arrayList.addAll(listLIZIZ2);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (C1712640uYl.LIZIZ(((C1743830vN4) next).LIZ.LIZIZ)) {
                    arrayList2.add(next);
                }
            }
            if (mapLIZ2 != null) {
                numValueOf = Integer.valueOf(mapLIZ2.size());
            }
            C1743890vNA c1743890vNA = new C1743890vNA(arrayList2, numValueOf);
            List<C1743830vN4> list = c1743890vNA.LIZ;
            if (list == null || list.size() != 0) {
                PlatformAbility.LIZIZ.getInnerPush().LJJIFFI(message, c1743890vNA);
                final List<C1743830vN4> list2 = c1743890vNA.LIZ;
                if (list2 != null) {
                    C1723450uqC.LIZ().LJIIIIZZ(message.getConversationId(), new IRequestListener<Conversation>() { // from class: X.0vN3
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation) {
                            String string;
                            LocalPropertyItem localPropertyItem;
                            String idempotent_id;
                            Conversation conversation2 = conversation;
                            if (conversation2 != null) {
                                List<C1743830vN4> list3 = list2;
                                Message message2 = message;
                                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list3, new AComparatorS85S0000000_34(2));
                                Map<String, String> localExt = conversation2.getLocalExt();
                                if (localExt == null) {
                                    localExt = new LinkedHashMap<>();
                                }
                                C1743830vN4 c1743830vN4 = (C1743830vN4) CollectionsKt___CollectionsKt.last(listSortedWith);
                                int i = C0UI5.LIZ[c1743830vN4.LIZIZ.ordinal()];
                                if (i != 1) {
                                    if (i == 2) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(" del ");
                                        sb.append(conversation2.getConversationShortId());
                                        IMLog.i("DmHelper", StringBuilderCache.release(sb));
                                        Gson gson = C1743770vMy.LIZ;
                                        LastMessageProperty lastMessagePropertyLJIIIIZZ = C1743770vMy.LJIIIIZZ(conversation2);
                                        if (lastMessagePropertyLJIIIIZZ != null) {
                                            idempotent_id = lastMessagePropertyLJIIIIZZ.getIdempotent_id();
                                        } else {
                                            idempotent_id = null;
                                        }
                                        if (TextUtils.equals(idempotent_id, c1743830vN4.LIZ.LIZ.idempotent_id)) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("saveLastProperty called ,remove ");
                                            sb2.append(message2.getUuid());
                                            CrashlyticsWrapper.log(3, "DmHelper", StringBuilderCache.release(sb2));
                                            localExt.remove("a:s_latest_message_property");
                                        } else {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("saveLastProperty called ,not remove ");
                                            sb3.append(message2.getUuid());
                                            CrashlyticsWrapper.log(3, "DmHelper", StringBuilderCache.release(sb3));
                                        }
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                                    String conversationId = conversation2.getConversationId();
                                    c20433414qfLIZ.getClass();
                                    boolean zIsConversationForeground = C20433614qh.LJ().isConversationForeground(conversationId);
                                    LocalPropertyItem localPropertyItem2 = c1743830vN4.LIZ.LIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(localPropertyItem2.idempotent_id);
                                    sb4.append(" saveLastProperty called ,add ");
                                    sb4.append(conversation2.getConversationShortId());
                                    IMLog.i("DmHelper", StringBuilderCache.release(sb4));
                                    Gson gson2 = C1743770vMy.LIZ;
                                    String str = localPropertyItem2.key;
                                    String str2 = localPropertyItem2.idempotent_id;
                                    Long l = localPropertyItem2.create_time;
                                    String str3 = localPropertyItem2.value;
                                    Long l2 = localPropertyItem2.uid;
                                    if (l2 != null) {
                                        string = l2.toString();
                                    } else {
                                        string = null;
                                    }
                                    localExt.put("a:s_latest_message_property", GsonProtectorUtils.toJson(gson2, new LastMessageProperty(str, str2, l, str3, string, localPropertyItem2.sec_uid, localPropertyItem2.msgUuid, message2, zIsConversationForeground ? 1 : 0)));
                                    if (zIsConversationForeground && message2.isSelf()) {
                                        String conversationId2 = conversation2.getConversationId();
                                        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                                        EventBusWrapper.post(new C1715140ucn(conversationId2));
                                    }
                                }
                                conversation2.setLocalExt(localExt);
                                String conversationId3 = conversation2.getConversationId();
                                Intrinsics.checkNotNull(conversationId3);
                                String string2 = null;
                                C1754620veT.LIZ(conversationId3).LJJ(localExt, null);
                                C1743790vN0 c1743790vN0 = c1743830vN4.LIZ;
                                if (c1743790vN0 != null && (localPropertyItem = c1743790vN0.LIZ) != null) {
                                    UserActiveStatusUpdateHelper userActiveStatusUpdateHelper = (UserActiveStatusUpdateHelper) UserActiveStatusManager.LJIIJJI.getValue();
                                    Long l3 = localPropertyItem.uid;
                                    if (l3 != null) {
                                        string2 = l3.toString();
                                    }
                                    userActiveStatusUpdateHelper.LIZJ(message2, string2, localPropertyItem.create_time);
                                }
                            }
                        }
                    });
                }
            }
        }
        PlatformAbility.LIZIZ.getInnerPush().LJJII(message);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0103  */
    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSendMessage(int r14, com.bytedance.im.core.model.Message r15, com.bytedance.im.core.model.SendMsgMetrics r16) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1743850vN6.onSendMessage(int, com.bytedance.im.core.model.Message, com.bytedance.im.core.model.SendMsgMetrics):void");
    }

    @Override // X.InterfaceC534120KqN
    public final void onPreSendMessage(String cid, List<C1733220v5x> list, boolean z, C1724660us9 c1724660us9) {
        for (C1733220v5x c1733220v5x : list) {
            List<InterfaceC1744250vNk> list2 = C1744180vNd.LIZ;
            Intrinsics.checkNotNullParameter(cid, "cid");
            if (ImAbSendMessageCheckExperiment.LIZ()) {
                C1744090vNU c1744090vNU = C1744090vNU.LIZ;
                C1744100vNV c1744100vNVLIZLLL = c1744090vNU.LIZLLL(c1733220v5x);
                C1744130vNY c1744130vNY = new C1744130vNY(cid, Integer.valueOf(C1754270vdu.LIZIZ().LJIILL(c1733220v5x)), c1724660us9, null);
                if (c1724660us9 != null) {
                    C1744180vNd.LIZIZ.put(c1724660us9, C1744260vNl.LIZ);
                }
                C1744180vNd.LIZ(c1744130vNY, c1744100vNVLIZLLL);
                c1744090vNU.LIZIZ(c1733220v5x, cid);
            }
        }
    }
}
