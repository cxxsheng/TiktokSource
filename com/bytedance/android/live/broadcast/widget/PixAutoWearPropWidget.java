package com.bytedance.android.live.broadcast.widget;

import X.C04YG;
import X.C1634230sWI;
import X.C302410BmW;
import X.InterfaceC1162204Zt;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.dialog.LivePixLoadingDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.PixActivityMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class PixAutoWearPropWidget extends LiveRecyclableWidget implements OnMessageListener {
    public final Lazy a = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(186));
    public Effect b;
    public Sticker c;
    public RoomContext d;
    public IMessageManager e;
    public LivePixLoadingDialog f;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ((CompositeDisposable) this.a.getValue()).dispose();
    }

    public final void Jg() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQm1;
        LivePixLoadingDialog livePixLoadingDialog = this.f;
        if (livePixLoadingDialog != null) {
            livePixLoadingDialog.dismiss();
        }
        RoomContext roomContext = this.d;
        if (roomContext != null && (interfaceC1162204ZtQm1 = roomContext.Qm1()) != null && interfaceC1162204ZtQm1.getValue().booleanValue()) {
            return;
        }
        ToastUtil.centerToast("由于网络原因盲盒形象生成失败，可通过PK功能入口再次发起随机连线");
        ALogger.e("PixAutoWearPropWidget", "onAddPropTimeOut");
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        RoomContext roomContext;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtUm1;
        if (!(iMessage instanceof BaseLiveMessage)) {
            return;
        }
        BaseLiveMessage baseLiveMessage = (BaseLiveMessage) iMessage;
        if (baseLiveMessage.getMessageType() == MessageType.PIX_ACTIVITY_MESSAGE && (baseLiveMessage instanceof PixActivityMessage) && (roomContext = this.d) != null && (interfaceC1162204ZtUm1 = roomContext.um1()) != null) {
            interfaceC1162204ZtUm1.setValue(Integer.valueOf(((PixActivityMessage) baseLiveMessage).a));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQm1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext roomContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRm1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRm12;
        Observable<Boolean> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        this.d = roomContextLIZLLL;
        if (roomContextLIZLLL != null && (interfaceC1162204ZtRm12 = roomContextLIZLLL.Rm1()) != null && (observableOnValueChanged3 = interfaceC1162204ZtRm12.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 348), 180))) != null) {
            ((CompositeDisposable) this.a.getValue()).add(disposableSubscribe3);
        }
        RoomContext roomContext2 = this.d;
        if (roomContext2 != null && (room = roomContext2.getRoom()) != null && (value = room.getValue()) != null && value.propsActivityType == 1 && (roomContext = this.d) != null && (interfaceC1162204ZtRm1 = roomContext.Rm1()) != null) {
            interfaceC1162204ZtRm1.setValue(Boolean.TRUE);
        }
        RoomContext roomContext3 = this.d;
        if (roomContext3 != null && (interfaceC1162204ZtQm1 = roomContext3.Qm1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtQm1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 349), 180))) != null) {
            ((CompositeDisposable) this.a.getValue()).add(disposableSubscribe2);
        }
        registerRxBus(C302410BmW.class, new AConsumerS117S0100000_30(this, 221));
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        this.e = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.PIX_ACTIVITY_MESSAGE.getIntType(), this);
        }
        RoomContext roomContext4 = this.d;
        if (roomContext4 != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) roomContext4.Q4.LIZ(roomContext4, MiddlewareRoomContext.z8[111])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 350), 180))) != null) {
            ((CompositeDisposable) this.a.getValue()).add(disposableSubscribe);
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ig(com.bytedance.android.livesdkapi.depend.model.Sticker r6, java.lang.String r7) {
        /*
            r5 = this;
            java.util.List<java.lang.String> r0 = com.bytedance.android.live.effect.api.LiveEffectContext.LJII
            com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r3 = com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type.DEFAULT
            com.bytedance.android.live.effect.api.LiveEffectContext r0 = X.C1435400nLb.LIZ(r3)
            com.bytedance.android.live.effect.api.ILiveEffectComposerManager r1 = r0.LIZ()
            java.lang.String r0 = X.C1431860nFt.LIZJ
            java.lang.String r2 = "PixAutoWearPropWidget_addCurrentSticker"
            r1.removeCurrentPanelSticker(r0, r2)
            com.bytedance.android.live.effect.api.LiveEffectContext r0 = X.C1435400nLb.LIZ(r3)
            com.bytedance.android.live.effect.api.ILiveEffectComposerManager r1 = r0.LIZ()
            java.lang.String r0 = X.C1431860nFt.LJI
            r1.removeCurrentPanelSticker(r0, r2)
            com.bytedance.android.live.effect.api.LiveEffectContext r0 = X.C1435400nLb.LIZ(r3)
            com.bytedance.android.live.effect.api.ILiveEffectComposerManager r0 = r0.LIZ()
            r0.addCurrentSticker(r7, r6, r2)
            java.lang.String r0 = r6.getSdkExtra()
            if (r0 == 0) goto L53
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L47
            r1.<init>(r0)     // Catch: org.json.JSONException -> L47
            java.lang.String r0 = "settings"
            org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: org.json.JSONException -> L47
            if (r1 == 0) goto L53
            java.lang.String r0 = "isCloudEffect"
            boolean r4 = r1.optBoolean(r0)     // Catch: org.json.JSONException -> L47
            if (r4 == 0) goto L54
            goto L64
        L47:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.bro.w.pix4"
            java.lang.String r0 = "isclo2ef"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L53:
            r4 = 0
        L54:
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r5.d
            if (r0 == 0) goto L7d
            X.04Zt r1 = r0.Qm1()
            if (r1 == 0) goto L7d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            goto L7d
        L64:
            com.bytedance.android.livesdk.chatroom.RoomContext r3 = r5.d
            if (r3 == 0) goto L7d
            X.0alE r2 = r3.P4
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.z8
            r0 = 110(0x6e, float:1.54E-43)
            r0 = r1[r0]
            java.lang.Object r1 = r2.LIZ(r3, r0)
            X.04Zu r1 = (X.InterfaceC1162304Zu) r1
            if (r1 == 0) goto L7d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L7d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "addCurrentSticker: isCloudEffect = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PixAutoWearPropWidget"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
            java.lang.Class<X.0BmY> r2 = X.C302430BmY.class
            Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
            r0 = 222(0xde, float:3.11E-43)
            r1.<init>(r5, r0)
            r5.registerRxBus(r2, r1)
            java.lang.Class<X.0n2m> r2 = X.C1423730n2m.class
            Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
            r0 = 218(0xda, float:3.05E-43)
            r1.<init>(r5, r0)
            r5.registerRxBus(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.PixAutoWearPropWidget.Ig(com.bytedance.android.livesdkapi.depend.model.Sticker, java.lang.String):void");
    }
}
