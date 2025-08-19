package com.bytedance.android.live.broadcast.minigame;

import X.C1447160neZ;
import X.C1606420rnR;
import X.C2359291HGy;
import X.C945150aas;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1447000neJ;
import X.InterfaceC1447010neK;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.os.Message;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.BroadcastMiniGameApi;
import com.bytedance.android.live.broadcast.api.model.LatestBanRecord;
import com.bytedance.android.live.broadcast.api.model.MiniGame;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.minigame.CanStartLiveStatus;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class MiniGameStartLiveViewModel extends PreviewDataContext {
    public static final C1447160neZ u;
    public static final /* synthetic */ KProperty<Object>[] v;
    public InterfaceC1447010neK f;
    public InterfaceC1447010neK g;
    public InterfaceC1447010neK h;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f5603t;
    public final InterfaceC1447000neJ e = new BroadcastService().getBroadcastStartLiveService();
    public final Context i = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).context();
    public final C951570alE j = C1606420rnR.LIZ(this, new Room(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE k = C1606420rnR.LIZ(this, LiveMode.SCREEN_RECORD, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE l = C1606420rnR.LIZ(this, new MiniGame(null, null), AFLambdaS390S0000000_32.get$arr$(332));

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5602m = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE n = C1606420rnR.LIZ(this, new C945150aas(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE o = C1606420rnR.LIZ(this, CanStartLiveStatus.CAN_LIVE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE p = C1606420rnR.LIZ(this, new LatestBanRecord(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE q = C1606420rnR.LIZ(this, new Message(), AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<CanStartLiveStatus> bl1() {
        return (InterfaceC1162204Zt) this.o.LIZ(this, v[5]);
    }

    public final InterfaceC1162204Zt<Message> cl1() {
        return (InterfaceC1162204Zt) this.q.LIZ(this, v[7]);
    }

    public final InterfaceC1162204Zt<MiniGame> dl1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, v[2]);
    }

    public final InterfaceC1162204Zt<Boolean> fl1() {
        return (InterfaceC1162204Zt) this.f5603t.LIZ(this, v[10]);
    }

    public final InterfaceC1162204Zt<Room> getRoom() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, v[0]);
    }

    public final InterfaceC1162204Zt<Boolean> gl1() {
        return (InterfaceC1162204Zt) this.s.LIZ(this, v[9]);
    }

    public final InterfaceC1162204Zt<LiveMode> hl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, v[1]);
    }

    public final void el1() {
        Disposable disposableSubscribe = ((BroadcastMiniGameApi) LiveBroadcastBaseClient.LIZ(BroadcastMiniGameApi.class)).getLatestBanRecord(2L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 158), 99), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 159), 99));
        if (disposableSubscribe != null) {
            Zk1(disposableSubscribe);
        }
    }

    public final void il1() {
        Disposable disposableSubscribe = ((BroadcastMiniGameApi) LiveBroadcastBaseClient.LIZ(BroadcastMiniGameApi.class)).getCertificationStatus().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, BalanceExecutionNormalLow.ID), 99), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 161), 99));
        if (disposableSubscribe != null) {
            Zk1(disposableSubscribe);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MiniGameStartLiveViewModel.class, "room", "getRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MiniGameStartLiveViewModel.class, "liveMode", "getLiveMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MiniGameStartLiveViewModel.class, "currentMiniGame", "getCurrentMiniGame()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MiniGameStartLiveViewModel.class, MiPushMessage.KEY_TITLE, "getTitle()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MiniGameStartLiveViewModel.class, "cover", "getCover()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MiniGameStartLiveViewModel.class, "canStartLiveStatus", "getCanStartLiveStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(MiniGameStartLiveViewModel.class, "banRecord", "getBanRecord()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(MiniGameStartLiveViewModel.class, "createRoomStatus", "getCreateRoomStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(MiniGameStartLiveViewModel.class, "realNameVerifyStatus", "getRealNameVerifyStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(MiniGameStartLiveViewModel.class, "liveIllegal", "getLiveIllegal()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(MiniGameStartLiveViewModel.class, "liveAgreement", "getLiveAgreement()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
        u = new C1447160neZ();
    }

    public MiniGameStartLiveViewModel() {
        Boolean bool = Boolean.FALSE;
        this.r = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.s = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f5603t = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }

    public final void al1(HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        hl1().getValue();
        C2359291HGy.LIZLLL().sendLog("livesdk_live_take_room_start");
        Disposable disposableSubscribe = ((BroadcastMiniGameApi) LiveBroadcastBaseClient.LIZ(BroadcastMiniGameApi.class)).createMiniGameRoom(params).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 156), 99), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 157), 99));
        if (disposableSubscribe != null) {
            Zk1(disposableSubscribe);
        }
    }
}
