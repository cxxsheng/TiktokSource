package com.bytedance.android.gamecp.hybrid_impl;

import X.AbstractC2323601Fqd;
import X.C09SB;
import X.C09SD;
import X.C09U5;
import X.C0PIS;
import X.C19598911fM;
import X.C1EWE;
import X.C1IFS;
import X.C2412909Qu;
import X.C2415409Rt;
import X.C2420809Tv;
import X.C2547009rl;
import X.C903400ZPj;
import X.InterfaceC19641011m9;
import X.InterfaceC19717211yR;
import Y.AActionS113S1100000_14;
import Y.AOSubscribeS88S1100000_24;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp.hybrid_impl.jsb.CreateGameRoomMethod;
import com.bytedance.android.gamecp.hybrid_impl.lynx.AnnieXManager;
import com.bytedance.android.gamecp.hybrid_impl.lynx.GameCpBehaviorProvider;
import com.bytedance.android.gamecp.hybrid_impl.lynx.HybridCardRecyclePool;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxView;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCpHybridServiceImpl implements InterfaceC19641011m9 {
    @Override // X.InterfaceC19641011m9
    public void initJsBridge() {
        C0PIS.LIZ();
    }

    @Override // X.InterfaceC19641011m9
    public List<Object> getBehaviorList() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = GameCpBehaviorProvider.getBehaviorList().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public GameCpHybridServiceImpl() {
        C2412909Qu.LJ.LIZIZ();
        if (Intrinsics.areEqual("modelx", "modelx")) {
            C09U5.LJ.LIZIZ();
            C2420809Tv.LJ.LIZIZ();
            C09SB.LJ.LIZIZ();
            C2547009rl.LJ.LIZIZ();
            C2415409Rt.LJ.LIZIZ();
            C1IFS.LJ.LIZIZ();
            C09SD.LJ.LIZIZ();
        }
    }

    @Override // X.InterfaceC19641011m9
    public void onJSBridgeCreated(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C0PIS.LIZ();
        BaseStatefulMethod.Provider provider = (BaseStatefulMethod.Provider) ((LinkedHashMap) C0PIS.LIZIZ).get("gamecpLoadingDialog");
        if (provider != null) {
            manager.registerMethod("gamecpLoadingDialog", provider);
        }
    }

    @Override // X.InterfaceC19641011m9
    public Observable<GamecpSubscriberJsEvent> registerJsEventSubscriber(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Observable<GamecpSubscriberJsEvent> observableDoOnDispose = Observable.create(new AOSubscribeS88S1100000_24(objectRef, eventName, 0)).doOnDispose(new AActionS113S1100000_14(objectRef, eventName, 0));
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
        return observableDoOnDispose;
    }

    @Override // X.InterfaceC19641011m9
    public void initAnnieX(Context context, InterfaceC19717211yR interfaceC19717211yR) {
        Intrinsics.checkNotNullParameter(context, "context");
        AnnieXManager.LIZIZ(context, interfaceC19717211yR);
    }

    public <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        AnnieXManager.LIZLLL.put(name, method);
    }

    @Override // X.InterfaceC19641011m9
    public Triple<Boolean, String, Object> hookImageInterceptor(View view, String location) {
        Intrinsics.checkNotNullParameter(location, "location");
        C903400ZPj.LIZ("", "", "DEFAULT");
        return HybridCardRecyclePool.LJ(view, location, new LinkedHashMap());
    }

    public void registerMethod(String name, BaseStatefulMethod.Provider method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        AnnieXManager.LIZJ.put(name, method);
    }

    @Override // X.InterfaceC19641011m9
    public <T> void sendEventToAllJsBridges(String event, T t2) {
        Intrinsics.checkNotNullParameter(event, "event");
        HostProxy.getHostService().getBrowserService().sendEventToAllJsBridges(event, t2);
    }

    @Override // X.InterfaceC19641011m9
    public void sendJsEventToEventCenter(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Event event = new Event(eventName, System.currentTimeMillis(), null);
        event.setMapParams(map);
        EventCenter.enqueueEvent(event);
    }

    @Override // X.InterfaceC19641011m9
    public void updateData(View view, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(view instanceof AnnieXLynxView)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : data.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                linkedHashMap.put(entry.getKey(), value);
            }
        }
        ((LynxView) view).updateData(linkedHashMap);
    }

    @Override // X.InterfaceC19641011m9
    public void cancelPreloadHybridCard(long j, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        HybridCardRecyclePool hybridCardRecyclePoolLIZ = C903400ZPj.LIZ(String.valueOf(j), uniqueKey, source);
        Disposable disposable = hybridCardRecyclePoolLIZ.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        hybridCardRecyclePoolLIZ.LJI = null;
    }

    @Override // X.InterfaceC19641011m9
    public void clearHybridCard(String roomId, String uniqueKey, String source) {
        String strRelease;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(source, "PREVIEW")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(roomId);
            sb.append('-');
            sb.append(uniqueKey);
            sb.append('-');
            sb.append(source);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = source;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("uniqueKey=");
        sb2.append(uniqueKey);
        sb2.append(",source=");
        sb2.append(source);
        sb2.append(" - recycleHybridCard()");
        C1EWE.LIZIZ(4, "HybridCardRecyclePool", StringBuilderCache.release(sb2));
        Map<String, HybridCardRecyclePool> map = C903400ZPj.LIZ;
        HybridCardRecyclePool hybridCardRecyclePool = (HybridCardRecyclePool) ((LinkedHashMap) map).get(strRelease);
        if (hybridCardRecyclePool != null) {
            hybridCardRecyclePool.LJII();
        }
        map.remove(strRelease);
    }

    @Override // X.InterfaceC19641011m9
    public void resetHybridCardStatus(String roomId, String uniqueKey, String source) {
        HybridCard hybridCard;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        HybridCardRecyclePool hybridCardRecyclePoolLIZ = C903400ZPj.LIZ(roomId, uniqueKey, source);
        View view = hybridCardRecyclePoolLIZ.LIZIZ;
        if (view instanceof AnnieXLynxView) {
            new JavaOnlyArray().pushMap(JavaOnlyMap.from(MapsKt__MapsKt.emptyMap()));
            View view2 = hybridCardRecyclePoolLIZ.LIZIZ;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.anniex.ui.AnnieXLynxView");
            ((AnnieXLynxView) view2).sendEvent("setCardInitialData", new JSONObject(MapsKt__MapsKt.emptyMap()), true);
        } else if ((view instanceof HybridCard) && (hybridCard = (HybridCard) view) != null) {
            hybridCard.sendJsEvent("setCardInitialData", MapsKt__MapsKt.emptyMap());
        }
        View view3 = hybridCardRecyclePoolLIZ.LIZIZ;
        if (view3 != null) {
            PoolUtilKt.removeParent(view3);
        }
        if (!C19598911fM.LIZ.getValue().LJI()) {
            hybridCardRecyclePoolLIZ.LJII();
        }
    }

    @Override // X.InterfaceC19641011m9
    public void preloadHybridCard(Context context, long j, String uniqueKey, String source) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        HybridCardRecyclePool hybridCardRecyclePoolLIZ = C903400ZPj.LIZ(String.valueOf(j), uniqueKey, source);
        if (C19598911fM.LIZ.getValue().LJI() && (context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(hybridCardRecyclePoolLIZ.LJIIJ);
            lifecycle.addObserver(hybridCardRecyclePoolLIZ.LJIIJ);
        }
        HybridCardRecyclePool.LJI(hybridCardRecyclePoolLIZ, context);
    }

    @Override // X.InterfaceC19641011m9
    public void getHybridCard(Context context, Map<String, ? extends Object> params, String str, String source, Function3<? super View, ? super Boolean, ? super Triple<Boolean, String, ? extends Object>, Unit> afterCreate) {
        Map map;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(afterCreate, "afterCreate");
        Object obj = params.get("roomContext");
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            Object obj2 = map.get("roomId");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = map.get("uniqueKey");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            HybridCardRecyclePool hybridCardRecyclePoolLIZ = C903400ZPj.LIZ((String) obj2, (String) obj3, source);
            C19598911fM c19598911fM = C19598911fM.LIZ;
            if (!c19598911fM.getValue().LJI() || (c19598911fM.getValue().LIZLLL() && hybridCardRecyclePoolLIZ.LJFF())) {
                hybridCardRecyclePoolLIZ.LJII();
            }
            hybridCardRecyclePoolLIZ.LIZ(context, params, HybridCardRecyclePool.LIZJ(), str, afterCreate);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHybridCard  params == null ");
        sb.append(params);
        C1EWE.LIZIZ(6, "game-promote", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC19641011m9
    public AnnieXLynxView createAnnieXLynxView(Context context, String schema, Map<String, ? extends Object> map, Map<String, ? extends BaseStatefulMethod.Provider> map2, Map<String, ? extends BaseStatelessMethod<?, ?>> map3, String str, Function1<? super Triple<Boolean, String, ? extends Object>, Unit> function1, AbstractC2323601Fqd abstractC2323601Fqd) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return AnnieXManager.LIZ(context, schema, map, map2, map3, str, function1, abstractC2323601Fqd);
    }

    @Override // X.InterfaceC19641011m9
    public void openMobileGame(Context context, String str, String str2, List<String> list, boolean z, String str3, String str4, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        new CreateGameRoomMethod().LJIIJ(context, str, str2, list, true, str3, str4, function1);
    }
}
