package com.bytedance.android.live.liveinteract.videotalk.quickinteract;

import X.AbstractC19783912Ly;
import X.C0A2M;
import X.C0C2Y;
import X.C0CB7;
import X.C0CIP;
import X.C0CJG;
import X.C0Q6W;
import X.C12M5;
import X.C1472005il;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC311300C2b;
import X.InterfaceC311380C2j;
import X.RunnableC311290C2a;
import Y.AConsumerS94S0100000_6;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.message.model.IGiftIconFlashMessage;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S1300100_6;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class QuickInteractWidget extends MiddlewareRoomWidget implements InterfaceC311380C2j, OnMessageListener {
    public static long e = -1;
    public static final /* synthetic */ int f = 0;
    public final LinkedList<QuickInteractTask> a = new LinkedList<>();
    public final CompositeDisposable b = new CompositeDisposable();
    public InterfaceC311300C2b c;
    public final TransmitHandler d;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC311380C2j
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // X.InterfaceC311380C2j
    public final void l0() {
        this.d.post(new RunnableC311290C2a(this));
    }

    public final void Jg() {
        QuickInteractTask quickInteractTask = (QuickInteractTask) CollectionsKt___CollectionsKt.lastOrNull((List) this.a);
        this.a.clear();
        if (quickInteractTask != null) {
            quickInteractTask.LIZJ = 0L;
            InterfaceC311300C2b interfaceC311300C2b = this.c;
            if (interfaceC311300C2b != null) {
                interfaceC311300C2b.LIZ(quickInteractTask);
            }
        }
    }

    public QuickInteractWidget() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QuickInteractWidget_<init>_mMainThreadHandler");
        this.d = transmitHandler;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        super.onDestroy();
        Jg();
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(this);
        }
        this.b.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(QuickInteractWidget$onCreate$pair$1.INSTANCE);
        C0C2Y c0c2y = (C0C2Y) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c0c2y.b.LIZ(c0c2y, C0C2Y.c[0])).LIZLLL(this);
        C183Q.LIZ("quick_interact_service", (C1627510sLS) pairLIZ.getFirst());
        this.b.add((Disposable) pairLIZ.getSecond());
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS889S0100000_5(this, 55));
        }
        Jg();
    }

    @Override // X.InterfaceC311380C2j
    public final void d9(C0CJG c0cjg) {
        Jg();
        this.c = c0cjg;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC311300C2b interfaceC311300C2b;
        if ((iMessage instanceof IGiftIconFlashMessage) && (interfaceC311300C2b = this.c) != null) {
            interfaceC311300C2b.LIZIZ((IGiftIconFlashMessage) iMessage);
        }
    }

    @Override // X.InterfaceC311380C2j
    public final void w0(QuickInteractTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.d.post(new RunnableC311290C2a(this));
    }

    @Override // X.InterfaceC311380C2j
    public final void Y1(QuickInteractTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Integer num = task.LJIIJJI;
        if (num != null && num.intValue() == 1) {
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            TalkRoomLogUtils.LLIIJLIL("on_seat", task.LIZLLL);
        }
    }

    public final void Ig(QuickInteractTask quickInteractTask) {
        QuickInteractTask quickInteractTask2 = (QuickInteractTask) CollectionsKt___CollectionsKt.lastOrNull((List) this.a);
        if (quickInteractTask2 != null && quickInteractTask2.LIZJ <= 0) {
            this.a.removeLast();
        }
        if (this.a.size() > ((Number) C0Q6W.f1999X.getValue(null, C0Q6W.LIZ[281])).intValue()) {
            this.a.removeFirst();
        }
        this.a.addLast(quickInteractTask);
        this.d.post(new RunnableC311290C2a(this));
    }

    @Override // X.InterfaceC311380C2j
    public final void q6(String emojiID) {
        long id;
        IRoom value;
        Intrinsics.checkNotNullParameter(emojiID, "emojiID");
        String str = (String) C0Q6W.m1.getValue(null, C0Q6W.LIZ[348]);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
        if (room != null && (value = room.getValue()) != null) {
            id = value.getId();
        } else {
            id = 0;
        }
        linkedHashMap.put("room_id", String.valueOf(id));
        linkedHashMap.put("emoji_id", emojiID);
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.context, C1472005il.LIZIZ(str, linkedHashMap));
    }

    @Override // X.InterfaceC311380C2j
    public final void zd(QuickInteractTask task, boolean z) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!z) {
            Ig(task);
            return;
        }
        QuickInteractTask quickInteractTask = (QuickInteractTask) CollectionsKt___CollectionsKt.lastOrNull((List) this.a);
        if (quickInteractTask != null && TextUtils.equals(quickInteractTask.LIZIZ, task.LIZIZ) && quickInteractTask.LJI == task.LJI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("drop task for equal, task: ");
            sb.append(task.LIZIZ);
            sb.append("  last: ");
            sb.append(quickInteractTask.LIZIZ);
            ALogger.e("quick_interact_service", StringBuilderCache.release(sb));
            return;
        }
        Ig(task);
    }

    @Override // X.InterfaceC311380C2j
    public final void g5(QuickInteractTask task, String requestPage, Function1<? super Integer, Unit> onFinished) {
        long id;
        IRoom value;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        String str = task.LJIIJ;
        if (((Number) C0Q6W.f2000Y.getValue(null, C0Q6W.LIZ[282])).intValue() != 0 && str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleSchemaClick schema:");
            sb.append(str);
            ALogger.i("[quick_interact]", StringBuilderCache.release(sb));
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(this.context, Uri.parse(str));
            }
            Integer num = task.LJIIJJI;
            if (num != null && num.intValue() == 1) {
                TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LLIIJI("on_seat", task.LIZLLL);
                return;
            }
            return;
        }
        long j = e;
        if (j == -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
            if (room != null && (value = room.getValue()) != null) {
                id = value.getId();
            } else {
                id = 0;
            }
            Observable talkRoomEmojiList$default = LinkApi.CC.getTalkRoomEmojiList$default(linkApi, id, C309430Bxq.LJ(), 1, 4, null, 16, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(talkRoomEmojiList$default.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS1S1300100_6(jCurrentTimeMillis, (long) this, (QuickInteractWidget) task, (QuickInteractTask) requestPage, (String) onFinished, (Function1<? super Integer, Unit>) 0), 192), new AConsumerS94S0100000_6((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, (long) onFinished, (Function1<? super AbstractC19783912Ly, Unit>) 29), 192)), this.b);
            return;
        }
        l3(j, task.LIZLLL, requestPage, onFinished);
    }

    @Override // X.InterfaceC311380C2j
    public final void l3(final long j, final String toUserID, final String requestPage, final Function1 onFinished) {
        long id;
        IRoom value;
        Intrinsics.checkNotNullParameter(toUserID, "toUserID");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
        if (room != null && (value = room.getValue()) != null) {
            id = value.getId();
        } else {
            id = 0;
        }
        Observable<C12M5<C0A2M>> observableSendTalkRoomInteractEmoji = linkApi.sendTalkRoomInteractEmoji(id, j, C309430Bxq.LJ(), 1, toUserID, toUserID);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableSendTalkRoomInteractEmoji.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<C0A2M>, Unit>() { // from class: com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractWidget$sendQuickInteract$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v2, types: [com.bytedance.android.live.api.IImageModel, com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract, com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask$Source, com.bytedance.android.livesdkapi.message.Text, java.lang.CharSequence, java.lang.Integer, java.lang.String] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<C0A2M> c12m5) throws JSONException {
                C12M5<C0A2M> c12m52 = c12m5;
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                long j2 = j;
                long j3 = jCurrentTimeMillis;
                String str = c12m52.logId;
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJLJL(0, j2, j3, str);
                Object obj = null;
                IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
                ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = c12m52.LIZJ.LIZ;
                Intrinsics.checkNotNull(iLinkMicDynamicEmojiMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage");
                int i = 1;
                iLinkMicDynamicEmojiMessage.setCurrUserIsAnchor(DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false));
                if (iMessageManager != null) {
                    iMessageManager.insertMessage(iLinkMicDynamicEmojiMessage);
                }
                TalkRoomLogUtils.LJIIJJI(DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false), requestPage, C309430Bxq.LJ(), iLinkMicDynamicEmojiMessage.getDynamicEmojiFlex(), null, null);
                C0CB7.LJLJJI(c12m52.LIZJ.LIZ.getMessageId(), iLinkMicDynamicEmojiMessage.getDynamicEmojiFlex());
                QuickInteractWidget quickInteractWidget = this;
                String sendGiftId = toUserID;
                quickInteractWidget.getClass();
                Intrinsics.checkNotNullParameter(sendGiftId, "sendGiftId");
                Iterator<QuickInteractTask> itDescendingIterator = quickInteractWidget.a.descendingIterator();
                if (itDescendingIterator.hasNext()) {
                    QuickInteractTask next = itDescendingIterator.next();
                    if (Intrinsics.areEqual(next.LIZLLL, sendGiftId)) {
                        next.LIZJ = 0L;
                    }
                }
                while (itDescendingIterator.hasNext()) {
                    if (Intrinsics.areEqual(itDescendingIterator.next().LIZLLL, sendGiftId)) {
                        itDescendingIterator.remove();
                    }
                }
                InterfaceC311300C2b interfaceC311300C2b = quickInteractWidget.c;
                if (interfaceC311300C2b != null) {
                    interfaceC311300C2b.LIZ(new QuickInteractTask(C309430Bxq.LJJJJZI(), null, 0L, sendGiftId, null, null, 0, null, true, null, null, null, null, 7862));
                }
                InterfaceC311300C2b interfaceC311300C2b2 = quickInteractWidget.c;
                if (interfaceC311300C2b2 != null) {
                    obj = null;
                    sendGiftId = sendGiftId;
                    i = 1;
                    interfaceC311300C2b2.LIZ(new QuickInteractTask(C309430Bxq.LJJJJZI(), null, 0L, sendGiftId, null, null, 1, null, true, null, null, null, null, 7862));
                }
                InterfaceC311300C2b interfaceC311300C2b3 = quickInteractWidget.c;
                int i2 = i;
                if (interfaceC311300C2b3 != null) {
                    ?? r6 = obj;
                    boolean z = i == true ? 1 : 0;
                    interfaceC311300C2b3.LIZ(new QuickInteractTask(C309430Bxq.LJJJJZI(), r6, 0L, sendGiftId, r6, r6, 2, r6, z, r6, r6, r6, r6, 7862));
                    i2 = z;
                }
                onFinished.invoke(Integer.valueOf(i2));
                return Unit.INSTANCE;
            }
        }, 192), new AConsumerS94S0100000_6((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractWidget$sendQuickInteract$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Throwable r9) throws org.json.JSONException {
                /*
                    r8 = this;
                    r7 = r9
                    java.lang.Throwable r7 = (java.lang.Throwable) r7
                    com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractWidget r0 = r8.this$0
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
                    r0.getClass()
                    boolean r0 = r7 instanceof com.bytedance.android.live.base.exception.ApiServerException
                    r2 = 0
                    if (r0 == 0) goto L3f
                    r1 = r7
                    com.bytedance.android.live.base.exception.ApiServerException r1 = (com.bytedance.android.live.base.exception.ApiServerException) r1
                    java.lang.String r0 = r1.getPrompt()
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L3f
                    java.lang.String r0 = r1.getPrompt()
                    com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
                L24:
                    com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor r0 = com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LIZ
                    long r3 = r3
                    long r5 = r5
                    r0.getClass()
                    com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LJLJJLL(r2, r3, r5, r7)
                    X.C0CB7.LJLJI(r7, r2)
                    kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r1 = r7
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                    r1.invoke(r0)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L3f:
                    com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractWidget r0 = r8.this$0
                    android.content.Context r0 = r0.context
                    com.bytedance.android.live.core.utils.ExceptionUtils.handleException(r0, r7)
                    goto L24
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractWidget$sendQuickInteract$2.invoke(java.lang.Object):java.lang.Object");
            }
        }, 192)), this.b);
    }
}
