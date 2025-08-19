package com.bytedance.android.live.browser.jsbridge.state;

import X.AbstractC1428510nAU;
import X.AbstractC1428550nAY;
import X.AbstractC1428570nAa;
import X.AbstractC1428590nAc;
import X.AbstractC1428660nAj;
import X.C1428430nAM;
import X.C1428530nAW;
import X.InterfaceC1428410nAK;
import Y.AActionS414S0200000_30;
import Y.AConsumerS117S0100000_30;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.revenue.ILiveRevenueService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class StateObservingService implements IStateObservingService {
    public final Map<String, AbstractC1428660nAj<?>> LIZ;
    public final ConcurrentHashSet LIZIZ;

    @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService
    public final Map<String, InterfaceC1428410nAK> u1() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService
    public final <T> void registerStaticState(Function1<? super DataCenter, ? extends AbstractC1428550nAY<? extends T>> stateCreation) {
        Intrinsics.checkNotNullParameter(stateCreation, "stateCreation");
        this.LIZIZ.add(stateCreation);
    }

    public final <T> void LIZIZ(AbstractC1428510nAU<T> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ((ConcurrentHashMap) this.LIZ).put(state.getKey(), state);
    }

    public final synchronized <T> Observable<Unit> LIZ(AbstractC1428660nAj<T> state) {
        Observable<T> observableDoOnDispose;
        Intrinsics.checkNotNullParameter(state, "state");
        observableDoOnDispose = Observable.empty().doOnSubscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, (StateObservingService) state, 91), 337)).doOnDispose(new AActionS414S0200000_30(state, this, 2));
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
        return observableDoOnDispose;
    }

    public final synchronized <T> void LIZJ(AbstractC1428660nAj<T> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(((ConcurrentHashMap) this.LIZ).get(state.getKey()), state)) {
            ((ConcurrentHashMap) this.LIZ).remove(state.getKey());
        }
    }

    public StateObservingService(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.LIZ = new ConcurrentHashMap();
        this.LIZIZ = new ConcurrentHashSet();
        LIZ(new C1428530nAW(0)).subscribe();
        LIZ(new BaseObservableState<JsonObject>() { // from class: X.0nAy
            public final List<Disposable> e;

            @Override // X.AbstractC1428660nAj
            public final InterfaceC1428390nAI LJ() {
                return IStateObservingService.ObservableState.CurrentLiveMultiTabInfo.INSTANCE;
            }

            @Override // com.bytedance.android.live.browser.jsbridge.state.BaseObservableState
            public final void LJIIIZ() {
                Iterator it = CollectionsKt___CollectionsKt.toList(this.e).iterator();
                while (it.hasNext()) {
                    ((Disposable) it.next()).dispose();
                }
                ((ArrayList) this.e).clear();
            }

            @Override // X.AbstractC1428660nAj
            public final Object LIZIZ() {
                JsonObject jsonObject;
                JsonObject jsonObject2;
                JsonElement jsonObject3;
                InterfaceC1162304Zu interfaceC1162304Zu;
                InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyVl1;
                InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyXl1;
                C04YG c04yg = RoomContext.R9;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL == null || (interfaceC1162704ZyXl1 = roomContextLIZLLL.xl1()) == null || (jsonObject = interfaceC1162704ZyXl1.getValue()) == null) {
                    jsonObject = new JsonObject();
                }
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL2 == null || (interfaceC1162704ZyVl1 = roomContextLIZLLL2.vl1()) == null || (jsonObject2 = interfaceC1162704ZyVl1.getValue()) == null) {
                    jsonObject2 = new JsonObject();
                }
                RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL3 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL3.b7.LIZ(roomContextLIZLLL3, MiddlewareRoomContext.z8[229])) == null || (jsonObject3 = (JsonElement) interfaceC1162304Zu.getValue()) == null) {
                    jsonObject3 = new JsonObject();
                }
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.add("matchInfo", jsonObject);
                jsonObject4.add("tabInfo", jsonObject2);
                jsonObject4.add("lastMatchInfo", jsonObject3);
                return jsonObject4;
            }

            {
                InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyVl1;
                Observable<AbstractC1443570nYm<JsonObject>> observableOnValueChanged;
                Disposable disposableSubscribe;
                InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyXl1;
                Observable<AbstractC1443570nYm<JsonObject>> observableOnValueChanged2;
                Disposable disposableSubscribe2;
                InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyXl12;
                Observable<AbstractC1443570nYm<JsonObject>> observableOnValueChanged3;
                Disposable disposableSubscribe3;
                ArrayList arrayList = new ArrayList();
                this.e = arrayList;
                C04YG c04yg = RoomContext.R9;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1162704ZyXl12 = roomContextLIZLLL.xl1()) != null && (observableOnValueChanged3 = interfaceC1162704ZyXl12.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 781), 342))) != null) {
                    arrayList.add(disposableSubscribe3);
                }
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL2 != null && (interfaceC1162704ZyXl1 = roomContextLIZLLL2.xl1()) != null && (observableOnValueChanged2 = interfaceC1162704ZyXl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 782), 342))) != null) {
                    arrayList.add(disposableSubscribe2);
                }
                RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL3 != null && (interfaceC1162704ZyVl1 = roomContextLIZLLL3.vl1()) != null && (observableOnValueChanged = interfaceC1162704ZyVl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 783), 342))) != null) {
                    arrayList.add(disposableSubscribe);
                }
            }
        }).subscribe();
        LIZIZ(new AbstractC1428510nAU<JsonObject>() { // from class: X.0nAS
            @Override // X.AbstractC1428660nAj
            public final InterfaceC1428390nAI LJ() {
                return IStateObservingService.StaticState.Log.LIZIZ;
            }

            @Override // X.AbstractC1428660nAj
            public final Object LIZIZ() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                JsonObject jsonObject = new JsonObject();
                C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).filter(linkedHashMap);
                C2359291HGy.LIZLLL().getFilter(Room.class).filter(linkedHashMap);
                C2359291HGy.LIZLLL().getFilter(LiveShareLog.class).filter(linkedHashMap);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (entry.getValue() != null) {
                        jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                return jsonObject;
            }
        });
        LIZIZ(new AbstractC1428510nAU<JsonObject>() { // from class: X.0nAR
            @Override // X.AbstractC1428660nAj
            public final InterfaceC1428390nAI LJ() {
                return IStateObservingService.StaticState.AdLog.LIZIZ;
            }

            @Override // X.AbstractC1428660nAj
            public final Object LIZIZ() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                JsonObject jsonObject = new JsonObject();
                C2359291HGy.LIZLLL().getFilter(LiveAdLog.class).filter(linkedHashMap, LiveAdLog.inst());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (entry.getValue() != null) {
                        jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                return jsonObject;
            }
        });
        LIZIZ(new AbstractC1428510nAU<JsonObject>() { // from class: X.0nB8
            @Override // X.AbstractC1428660nAj
            public final InterfaceC1428390nAI LJ() {
                return IStateObservingService.StaticState.Game.LIZIZ;
            }

            @Override // X.AbstractC1428660nAj
            public final Object LIZIZ() {
                InterfaceC1162704Zy<C1464280o6B> interfaceC1162704ZyJl1;
                C1464280o6B value;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("is_gaming", Integer.valueOf(((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).isPlayingGame() ? 1 : 0));
                C1929207aJ c1929207aJ = (C1929207aJ) C183P.LJ(C1929207aJ.class, "InteractGameContext");
                if (c1929207aJ != null && (interfaceC1162704ZyJl1 = c1929207aJ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
                    jsonObject.addProperty("game_id", String.valueOf(value.LJIILL()));
                    jsonObject.addProperty("game_name", String.valueOf(value.LJIILLIIL()));
                }
                return jsonObject;
            }
        });
        LIZIZ(new AbstractC1428510nAU<JsonObject>() { // from class: X.0nAT
            @Override // X.AbstractC1428660nAj
            public final /* bridge */ /* synthetic */ Object LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1428660nAj
            public final char LIZLLL() {
                return ':';
            }

            @Override // X.AbstractC1428660nAj
            public final AbstractC1428660nAj<JsonObject> LJII() {
                return this;
            }

            @Override // X.AbstractC1428660nAj
            public final InterfaceC1428390nAI LJ() {
                return IStateObservingService.StaticState.Setting.LIZIZ;
            }

            @Override // X.AbstractC1428660nAj
            public final JsonElement LJFF(String key) {
                JsonElement jsonTree;
                Intrinsics.checkNotNullParameter(key, "key");
                JsonObject jsonObject = new JsonObject();
                for (String str : SequencesKt___SequencesKt.drop(CollectionsKt___CollectionsKt.asSequence(StringsKt__StringsKt.split$default((CharSequence) key, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null)), 1)) {
                    Gson gson2 = GsonHelper.get();
                    Gson gson3 = C937190aO2.LIZ;
                    Object objLIZLLL = C937180aO1.LIZLLL(str);
                    if (objLIZLLL != null) {
                        if (objLIZLLL instanceof JSONObject) {
                            jsonTree = GsonProtectorUtils.toJsonTree(gson2, GsonProtectorUtils.fromJson(gson2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objLIZLLL), Object.class));
                        } else if (objLIZLLL instanceof JSONArray) {
                            jsonTree = GsonProtectorUtils.toJsonTree(gson2, GsonProtectorUtils.fromJson(gson2, ((JSONArray) objLIZLLL).toString(), new TypeToken<List<? extends Object>>() { // from class: X.01ix
                            }.getType()));
                        } else if (objLIZLLL instanceof Boolean) {
                            if (((Boolean) objLIZLLL).booleanValue()) {
                                jsonTree = GsonProtectorUtils.toJsonTree(gson2, 1);
                            } else {
                                jsonTree = GsonProtectorUtils.toJsonTree(gson2, 0);
                            }
                        } else {
                            jsonTree = GsonProtectorUtils.toJsonTree(gson2, objLIZLLL);
                        }
                    } else {
                        jsonTree = null;
                    }
                    jsonObject.add(str, jsonTree);
                }
                return jsonObject;
            }
        });
        LIZIZ(new AbstractC1428510nAU<JsonObject>() { // from class: X.0nAq
            public final String c = "js_kv_methods_20191113";

            @Override // X.AbstractC1428660nAj
            public final /* bridge */ /* synthetic */ Object LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1428660nAj
            public final AbstractC1428660nAj<JsonObject> LJII() {
                return this;
            }

            @Override // X.AbstractC1428660nAj
            public final InterfaceC1428390nAI LJ() {
                return IStateObservingService.StaticState.Storage.LIZIZ;
            }

            @Override // X.AbstractC1428660nAj
            public final JsonElement LJFF(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) key, new String[]{"."}, false, 0, 6, (Object) null);
                if (listSplit$default.size() > 1) {
                    String key2 = (String) listSplit$default.get(1);
                    Intrinsics.checkNotNullParameter(key2, "key");
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C1621630sBy.LJI(), this.c, 0);
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty(key2, sharedPreferences.getString(key2, ""));
                    return jsonObject;
                }
                return super.LJFF(key);
            }
        });
        LIZIZ(new AbstractC1428510nAU<JsonObject>() { // from class: X.0nAs
            @Override // X.AbstractC1428660nAj
            public final /* bridge */ /* synthetic */ Object LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1428660nAj
            public final AbstractC1428660nAj<JsonObject> LJII() {
                return this;
            }

            @Override // X.AbstractC1428660nAj
            public final InterfaceC1428390nAI LJ() {
                return IStateObservingService.StaticState.Prefetch.LIZIZ;
            }

            @Override // X.AbstractC1428660nAj
            public final JsonElement LJFF(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                try {
                    JsonElement jsonElement = C0E5W.LIZLLL.parse(String.valueOf(((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getCacheJsonByScheme(key)));
                    Intrinsics.checkNotNullExpressionValue(jsonElement, "parse(...)");
                    return jsonElement;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.sta3.static.pre107", "gvabk", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    JsonNull INSTANCE = JsonNull.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
                    return INSTANCE;
                }
            }
        });
        ((ILiveRevenueService) ServiceManager.LJIIJ(ILiveRevenueService.class)).getHybridService().x0(gson, AFLambdaS388S0000000_30.get$arr$(174));
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService
    public final <T> void v1(final IStateObservingService.ObservableState<T> state, final T t2) {
        BaseDataObsProvider baseDataObsProvider;
        AbstractC1428590nAc abstractC1428590nAc;
        BaseObservableState baseObservableState;
        AbstractC1428570nAa abstractC1428570nAa;
        Intrinsics.checkNotNullParameter(state, "state");
        AbstractC1428660nAj abstractC1428660nAj = (AbstractC1428660nAj) ((ConcurrentHashMap) this.LIZ).get(state.getKeyString());
        if (abstractC1428660nAj != null) {
            if ((abstractC1428660nAj instanceof AbstractC1428570nAa) && (abstractC1428570nAa = (AbstractC1428570nAa) abstractC1428660nAj) != null) {
                abstractC1428570nAa.e = t2;
            }
            if ((abstractC1428660nAj instanceof BaseObservableState) && (baseObservableState = (BaseObservableState) abstractC1428660nAj) != null) {
                baseObservableState.LJIIIIZZ(t2);
            }
        } else {
            ((ConcurrentHashMap) this.LIZ).put(state.getKeyString(), new AbstractC1428570nAa<T>(state, t2) { // from class: X.0nAZ
                public final IStateObservingService.ObservableState<T> f;

                @Override // com.bytedance.android.live.browser.jsbridge.state.BaseObservableState
                public final void LJIIIZ() {
                }

                @Override // X.AbstractC1428660nAj
                public final InterfaceC1428390nAI LJ() {
                    return this.f;
                }

                {
                    super(t2);
                    this.f = state;
                }
            });
        }
        IDataProvider iDataProviderLIZ = C1428430nAM.LIZ(state.getKeyString());
        if (iDataProviderLIZ != null) {
            if ((iDataProviderLIZ instanceof AbstractC1428590nAc) && (abstractC1428590nAc = (AbstractC1428590nAc) iDataProviderLIZ) != null) {
                abstractC1428590nAc.b = t2;
            }
            if ((iDataProviderLIZ instanceof BaseDataObsProvider) && (baseDataObsProvider = (BaseDataObsProvider) iDataProviderLIZ) != null) {
                baseDataObsProvider.LJII(t2);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        C1428430nAM.LIZIZ(new AbstractC1428590nAc<T>(t2) { // from class: X.0nAb
            @Override // X.InterfaceC1428420nAL
            public final void onRelease() {
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider, com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final String key() {
                return state.getKeyString();
            }
        });
    }
}
