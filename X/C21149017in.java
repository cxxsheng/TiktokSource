package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS323S0100000_32;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.recharge.nopassword.NoPasswordScene;
import com.bytedance.android.live.recharge.panel.RechargeBizScene;
import com.bytedance.android.live.recharge.platform.model.DiamondBuyPanelSignInfoData;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.random.RandomKt;
import kotlin.ranges.LongRange;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17in, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21149017in implements InterfaceC21149817iv, C07VH {
    public final CompositeDisposable a = new CompositeDisposable();
    public final C21149517is b = new Object() { // from class: X.17is
    };
    public final C21149617it c;
    public final C21149117io d;
    public final C1636720saJ e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.a.clear();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.17is] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0saJ] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.17it] */
    public C21149017in() {
        ?? r1 = new Object() { // from class: X.17it
        };
        this.c = r1;
        this.d = new C21149117io(r1);
        this.e = new Object() { // from class: X.0saJ
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21149817iv
    public final void LJJJJLI() {
        boolean z;
        getClass();
        C21149217ip c21149217ip = C21146917iS.LIZ;
        if (c21149217ip.LIZLLL) {
            long jLongValue = ((Number) C1649400sul.LIZIZ.getValue(null, C1649400sul.LIZ[0])).longValue();
            if (System.currentTimeMillis() - jLongValue > 86400000) {
                z = true;
            } else {
                z = false;
            }
            if (jLongValue == 0 || z) {
                getClass();
                long jNextLong = RandomKt.nextLong(RandomKt.Random(System.currentTimeMillis()), new LongRange(0L, c21149217ip.LJ)) * 1000;
                Scheduler schedulerComputation = Schedulers.computation();
                Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                Observable<Long> observableTimer = Observable.timer(jNextLong, TimeUnit.MILLISECONDS, schedulerComputation);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable<Long> observableSubscribeOn = observableTimer.subscribeOn(schedulerIo);
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                DisposableKt.bind(observableSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS323S0100000_32(this, 20), 244)), this.a);
            }
        }
    }

    @Override // X.InterfaceC21149817iv
    public final NoPasswordScene LJJIIJ(C21155217jn params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.d.LIZ(params);
    }

    @Override // X.InterfaceC21149817iv
    public final boolean LJJJLL(C21155217jn params) {
        Intrinsics.checkNotNullParameter(params, "params");
        getClass();
        getClass();
        C21149217ip c21149217ip = C21146917iS.LIZ;
        if (c21149217ip.LIZ && params.LIZLLL <= c21149217ip.LIZJ) {
            C21149117io c21149117io = this.d;
            c21149117io.getClass();
            if (c21149117io.LIZIZ.contains(c21149117io.LIZ(params))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC21149817iv
    public final Single<C21165117lO> LJIIJJI(long j, RechargeBizScene bizScene) {
        String idString;
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        String idStr;
        C17G4 roomContext2;
        IRoomBase iRoomBaseSF02;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        String str = "";
        if (interfaceC1487320ohL == null || (roomContext2 = interfaceC1487320ohL.getRoomContext()) == null || (iRoomBaseSF02 = roomContext2.sF0()) == null || (owner = iRoomBaseSF02.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("anchor_id", idString);
        InterfaceC1487320ohL interfaceC1487320ohL2 = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL2 != null && (roomContext = interfaceC1487320ohL2.getRoomContext()) != null && (iRoomBaseSF0 = roomContext.sF0()) != null && (idStr = iRoomBaseSF0.getIdStr()) != null) {
            str = idStr;
        }
        linkedHashMap.put("room_id", str);
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(bizScene.getScene()).toString());
        c1635670sYc.LIZ("amount", Long.valueOf(j).toString());
        String json = GsonProtectorUtils.toJson(Json.getGson(), linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        c1635670sYc.LIZ(MiPushMessage.KEY_EXTRA, json);
        C21068417Pz.LIZ(c1643180skj, false);
        Single<C21165117lO> singleSingleOrError = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/wallet_diamond_api/diamond_buy_panel_sign_info/", TypesJVMKt.getJavaType(Reflection.typeOf(DiamondBuyPanelSignInfoData.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(53), 55)).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        return singleSingleOrError;
    }
}
