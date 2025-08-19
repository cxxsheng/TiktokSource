package com.bytedance.android.livesdk.chatroom.progressbar.utils;

import X.C04YG;
import X.C06HF;
import X.C06XW;
import X.C06XX;
import X.C06XZ;
import X.C06YA;
import X.C06YG;
import X.C06Z7;
import X.C1461740o25;
import X.C1627510sLS;
import X.C1674706aM;
import X.C1718006hL;
import X.C2465909eg;
import X.C270180Abd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1585630rFu;
import X.InterfaceC1702406ep;
import Y.AActionS571S0100000_3;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LivePlaybackContext extends C1627510sLS implements OnMessageListener, Observer<KVData> {
    public final DataCenter b;
    public final RoomContext c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final CompositeDisposable g;
    public final Lazy h;

    public final IVisibilityControlService Zk1() {
        return (IVisibilityControlService) this.d.getValue();
    }

    public final boolean cl1() {
        InterfaceC1162704Zy<Function0<Boolean>> interfaceC1162704ZySn1;
        Function0<Boolean> value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.b, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZySn1 = roomContextLIZLLL.Sn1()) != null && (value = interfaceC1162704ZySn1.getValue()) != null && value.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    public final void dl1() {
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZJ;
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epQf;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C06XZ c06xz = C1718006hL.E;
        DataCenter dataCenter = this.b;
        c06xz.getClass();
        C1718006hL c1718006hLLIZ = C06XZ.LIZ(dataCenter);
        Boolean value = null;
        if (c1718006hLLIZ != null && (interfaceC1162204ZtZk1 = c1718006hLLIZ.Zk1()) != null) {
            value = interfaceC1162204ZtZk1.getValue();
        }
        if (Intrinsics.areEqual(value, Boolean.FALSE)) {
            ToastUtil.centerToast(C06XW.LIZ.getValue().LIZIZ);
        }
        IPlayerProgressService iPlayerProgressServiceLLILL = ((C06Z7) ServiceManager.LJIIJ(C06Z7.class)).LLILL(this.b);
        if (iPlayerProgressServiceLLILL != null) {
            iPlayerProgressServiceLLILL.setAtLatest(true);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.b, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1583400rCJLIZJ = C1674706aM.LIZJ(roomContextLIZLLL)) != null && (interfaceC1702406epQf = interfaceC1583400rCJLIZJ.Qf()) != null) {
            interfaceC1702406epQf.LIZ(AFLambdaS388S0000000_30.get$arr$(273));
        }
        IVisibilityControlBrickService iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class);
        if (iVisibilityControlBrickService != null && (iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(this.b)) != null) {
            iVisibilityControlServiceProvideVisibilityControlService.shutdownPlayback(this.b);
        }
    }

    public final void al1() {
        InterfaceC1162204Zt<Integer> cleanMode;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        RoomContext roomContext;
        InterfaceC1162204Zt<Integer> cleanMode2;
        Disposable disposableLIZ;
        IPlayerProgressService iPlayerProgressServiceLLILL;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Disposable disposableLIZ2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        MutableLiveData<Boolean> stopped;
        C06YA.p.getClass();
        if (!C06YG.LIZ()) {
            return;
        }
        IPlayerProgressService iPlayerProgressServiceLLILL2 = ((C06Z7) ServiceManager.LJIIJ(C06Z7.class)).LLILL(this.b);
        IMessageManager iMessageManagerLJ = C1461740o25.LJ(this.b);
        if (iMessageManagerLJ != null) {
            iMessageManagerLJ.addMessageListener(MessageType.LIVE_PLAY_BACK_SIGNAL.getIntType(), this);
        }
        this.b.observe("data_link_state", this, true);
        ILivePlayerClient iLivePlayerClientPlayer = LivePlatformPlayerManager.curRoomPlayer(DataCenterExtensionsKt.room(this.b).getRoomId(), false).player();
        IRoomEventHub eventHub = null;
        if (iLivePlayerClientPlayer != null && (eventHub = iLivePlayerClientPlayer.getEventHub()) != null && (stopped = eventHub.getStopped()) != null) {
            stopped.observeForever((androidx.lifecycle.Observer) this.h.getValue());
        }
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            C1718006hL.E.getClass();
            C1718006hL c1718006hLLIZ = C06XZ.LIZ(dataCenter);
            if (c1718006hLLIZ != null && (interfaceC1162204ZtZk1 = c1718006hLLIZ.Zk1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(eventHub, this, 35), 138))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.g);
            }
        }
        C06YA c06ya = (C06YA) this.e.getValue();
        if (c06ya != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) c06ya.i.LIZ(c06ya, C06YA.q[5])) != null && (disposableLIZ2 = DataContextExtensionKt.LIZ(interfaceC1162204Zt, new ALambdaS887S0100000_3(this, 231))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ2, this.g);
        }
        C06Z7 c06z7 = (C06Z7) ServiceManager.getService(C06Z7.class);
        if (c06z7 != null && (iPlayerProgressServiceLLILL = c06z7.LLILL(this.b)) != null) {
            iPlayerProgressServiceLLILL.addProgressChangeListener((C06XX) this.f.getValue());
        }
        if (DataCenterExtensionsKt.isPortrait(this.b, true) && (roomContext = this.c) != null && (cleanMode2 = roomContext.getCleanMode()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(cleanMode2, new ALambdaS887S0100000_3(this, 232))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.g);
        }
        RoomContext roomContext2 = this.c;
        if (roomContext2 != null && (cleanMode = roomContext2.getCleanMode()) != null && (observableOnValueChanged = cleanMode.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, iPlayerProgressServiceLLILL2, 36), 138))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.g);
        }
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS571S0100000_3(this, 9)), this.g);
    }

    public static boolean bl1(int i) {
        if (!C270180Abd.LIZ(i, 2) && !C270180Abd.LIZ(i, 4) && !C270180Abd.LIZ(i, 8) && !C270180Abd.LIZ(i, 16) && !C270180Abd.LIZ(i, 32) && !C270180Abd.LIZ(i, 64) && !C270180Abd.LIZ(i, 128) && !C270180Abd.LIZ(i, 256)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        C06YA c06yaLJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        if (iMessage != null && (iMessage instanceof C2465909eg)) {
            C06YA c06yaLJI2 = C06HF.LJI(this.b);
            if (c06yaLJI2 != null && (interfaceC1162204ZtDl1 = c06yaLJI2.dl1()) != null && interfaceC1162204ZtDl1.getValue().booleanValue()) {
                if (!((C2465909eg) iMessage).LJIILJJIL()) {
                    ALogger.i("shutdownPlayback", "shutdown playback because of RealTimePlayBackMessage");
                    dl1();
                    return;
                }
                return;
            }
            C06YA c06yaLJI3 = C06HF.LJI(this.b);
            if (c06yaLJI3 == null || (interfaceC1162204ZtCl1 = c06yaLJI3.cl1()) == null || !interfaceC1162204ZtCl1.getValue().booleanValue() || (c06yaLJI = C06HF.LJI(this.b)) == null) {
                return;
            }
            c06yaLJI.hl1();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        C06YA c06yaLJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl12;
        C06YA c06yaLJI2;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 872172481 && key.equals("data_link_state")) {
            Integer num = (Integer) this.b.get("data_link_state", (String) 0);
            C06YA c06yaLJI3 = C06HF.LJI(this.b);
            if (c06yaLJI3 != null && (interfaceC1162204ZtCl12 = c06yaLJI3.cl1()) != null && interfaceC1162204ZtCl12.getValue().booleanValue()) {
                Intrinsics.checkNotNull(num);
                if (bl1(num.intValue()) && (c06yaLJI2 = C06HF.LJI(this.b)) != null && c06yaLJI2.al1()) {
                    ALogger.i("shutdownPlayback", "shutdown playback because of DATA_LINK_STATE");
                    dl1();
                    return;
                }
            }
            C06YA c06yaLJI4 = C06HF.LJI(this.b);
            if (c06yaLJI4 == null || (interfaceC1162204ZtCl1 = c06yaLJI4.cl1()) == null || !interfaceC1162204ZtCl1.getValue().booleanValue()) {
                return;
            }
            Intrinsics.checkNotNull(num);
            if (!bl1(num.intValue()) || (c06yaLJI = C06HF.LJI(this.b)) == null) {
                return;
            }
            c06yaLJI.hl1();
        }
    }

    public LivePlaybackContext(DataCenter dataCenter, RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        this.c = roomContext;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 96));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 95));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 97));
        this.g = new CompositeDisposable();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 98));
    }
}
