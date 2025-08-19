package com.bytedance.android.live.context;

import X.AbstractC1620850sAi;
import X.C04YG;
import X.C1611310rvK;
import X.C1620840sAh;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1611180rv7;
import X.InterfaceC1620800sAd;
import X.InterfaceC1620830sAg;
import X.InterfaceC1620880sAl;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import Y.AActionS205S0300000_32;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.context.LiveExpRoomContext;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.observer.ExpBizPerfObserver;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.experience.log.ExpOptLog;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class LiveExpRoomContext extends AbstractC1620850sAi implements InterfaceC1620880sAl {
    public static final /* synthetic */ int i = 0;
    public final DataCenter c;
    public final Lazy d;
    public final CompositeDisposable e;
    public final Lazy f;
    public final C1620840sAh g;
    public final Map<InterfaceC1611180rv7, Pair<ExpBizPerfObserver, Disposable>> h;

    @Override // X.InterfaceC1620870sAk
    public final C1620840sAh wP() {
        return this.g;
    }

    @Override // X.InterfaceC1620870sAk
    public final List<InterfaceC1620830sAg> QX0() {
        return (List) this.f.getValue();
    }

    public static final class Companion {
        public static InterfaceC1620880sAl LIZ() {
            InterfaceC1702506eq interfaceC1702506eq;
            C1627510sLS c1627510sLSLJFF = C183P.LJFF("LiveExpRoomContext");
            if (c1627510sLSLJFF == null) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.Z5.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[174])) != null) {
                    c1627510sLSLJFF = (C1627510sLS) interfaceC1702506eq.getValue();
                } else {
                    c1627510sLSLJFF = null;
                }
            }
            if (!(c1627510sLSLJFF instanceof InterfaceC1620880sAl)) {
                return null;
            }
            return (InterfaceC1620880sAl) c1627510sLSLJFF;
        }

        public static void LIZIZ(Function1 action) {
            InterfaceC1702406ep interfaceC1702406ep;
            Intrinsics.checkNotNullParameter(action, "action");
            InterfaceC1620880sAl interfaceC1620880sAlLIZ = LIZ();
            if (interfaceC1620880sAlLIZ != null) {
                action.invoke(interfaceC1620880sAlLIZ);
                return;
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL == null || (interfaceC1702406ep = (InterfaceC1702406ep) roomContextLIZLLL.Z5.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[174])) == null) {
                return;
            }
            interfaceC1702406ep.LIZ(new ALambdaS916S0100000_32(action, 14));
        }
    }

    public final void Zk1() {
        boolean z;
        long jLIZIZ;
        Object second;
        Map<String, String> map;
        String str;
        Lazy lazy = PlatformExpUtils.LIZIZ;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((C1611310rvK) value).LIZJ()) {
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            int i2 = 0;
            if (filter != null && (map = filter.getMap()) != null && (str = map.get("action_type")) != null && str.equals("click")) {
                z = true;
                Object value2 = lazy.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                jLIZIZ = ((C1611310rvK) value2).LIZ();
            } else {
                z = false;
                Object value3 = lazy.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                jLIZIZ = ((C1611310rvK) value3).LIZIZ();
            }
            ExpOptLog expOptLog = ExpOptLog.LIZ;
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZLLL((String) this.d.getValue());
            simpleAlogArgsBuilder.LIZJ("延迟启动降级框架流程");
            Pair[] pairArr = {TuplesKt.to("是否为点击进房", Boolean.valueOf(z)), TuplesKt.to("delayTime", Long.valueOf(jLIZIZ))};
            do {
                Pair pair = pairArr[i2];
                if (pair != null && (second = pair.getSecond()) != null) {
                    simpleAlogArgsBuilder.LIZ(second, (String) pair.getFirst());
                }
                i2++;
            } while (i2 < 2);
            ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
            Observable<Long> observableTimer = Observable.timer(jLIZIZ * 1000, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 16), 7), new AConsumerS119S0100000_32((Function1) AFLambdaS380S0000000_22.get$arr$(32), 7)), this.e);
            return;
        }
        this.b.start();
    }

    public LiveExpRoomContext(MiddlewareRoomContext roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.c = dataCenter;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(4));
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.e = compositeDisposable;
        C183Q.LIZ("LiveExpRoomContext", this);
        RxUtilKt.LIZIZ(Yk1().subscribe(new Action() { // from class: X.0sAf
            @Override // io.reactivex.functions.Action
            public final void run() throws JSONException {
                LiveExpRoomContext liveExpRoomContext = this.a;
                Map<InterfaceC1611180rv7, Pair<ExpBizPerfObserver, Disposable>> map = liveExpRoomContext.h;
                ArrayList arrayList = new ArrayList(map.size());
                Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(((Pair) ((Map.Entry) it.next()).getValue()).getSecond());
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Disposable) it2.next()).dispose();
                }
                ((LinkedHashMap) liveExpRoomContext.h).clear();
                Iterator<T> it3 = this.a.QX0().iterator();
                while (it3.hasNext()) {
                    ((InterfaceC1620830sAg) it3.next()).onRelease();
                }
                ExpOptLog.LIZ.getClass();
                if (!ExpOptLog.LIZJ.isEmpty()) {
                    ExpOptLog.LIZIZ(this.a.c);
                }
                this.a.e.clear();
            }
        }), compositeDisposable);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 9));
        this.g = new C1620840sAh();
        this.h = new LinkedHashMap();
    }

    @Override // X.InterfaceC1620880sAl
    public final void unregisterExpBizListener(InterfaceC1611180rv7 scene, InterfaceC1620800sAd listener) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Pair pair = (Pair) ((LinkedHashMap) this.h).get(scene);
        if (pair != null && (disposable = (Disposable) pair.getSecond()) != null) {
            ExpOptLog expOptLog = ExpOptLog.LIZ;
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZLLL((String) this.d.getValue());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scene.getDesc());
            sb.append(" 业务反注册了体验性能回调");
            simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
            ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1620880sAl
    public final Disposable registerExpBizListener(InterfaceC1611180rv7 scene, InterfaceC1620800sAd listener) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ExpOptLog expOptLog = ExpOptLog.LIZ;
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL((String) this.d.getValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene.getDesc());
        sb.append(" 业务注册了体验性能回调");
        simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
        ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
        Pair pair = (Pair) ((LinkedHashMap) this.h).get(scene);
        if (pair == null || (disposable = (Disposable) pair.getSecond()) == null) {
            ExpBizPerfObserver expBizPerfObserver = new ExpBizPerfObserver(scene, listener);
            Disposable disposableLIZ = Disposables.LIZ(new AActionS205S0300000_32(this.g.LIZ.LIZIZ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(expBizPerfObserver, 15), 7)), this, scene, 0));
            Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
            this.h.put(scene, TuplesKt.to(expBizPerfObserver, disposableLIZ));
            return disposableLIZ;
        }
        return disposable;
    }
}
