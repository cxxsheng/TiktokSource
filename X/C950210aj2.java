package X;

import X.C950180aiz;
import X.C950210aj2;
import X.C950360ajH;
import com.bytedance.android.live.v2.Bridge;
import com.bytedance.android.live.v2.StrategyEngine;
import com.bytedance.android.live.v2.StrategyTracker;
import com.bytedance.android.live.v2.TriggerCalculateSource;
import com.bytedance.rts.foundation.Promise;
import com.bytedance.salamander.adapter.SLThread;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS186S1200000_22;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS33S0200100_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0aj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950210aj2 implements InterfaceC950260aj7 {
    public final Map<String, ArrayList<InterfaceC950280aj9>> LIZ;
    public final InterfaceC950270aj8 LIZIZ;
    public final StrategyEngine LIZJ;
    public final C2305711F6w LIZLLL;

    public static void LJIIIIZZ() {
        if (C950230aj4.LJIIJ.LJII) {
            StrategyTracker strategyTracker = StrategyTracker.LJIIIZ;
            if (strategyTracker.LJII) {
                SLThread.LIZ.runOnThread(0.0d, strategyTracker.LIZ, new ALambdaS906S0100000_22(strategyTracker, 140));
                return;
            }
            return;
        }
        StrategyTracker.LJIIIZ.LIZ();
    }

    @Override // X.InterfaceC950260aj7
    public final Object LIZIZ(String ch_name) {
        Intrinsics.checkNotNullParameter(ch_name, "ch_name");
        InterfaceC950270aj8 interfaceC950270aj8 = this.LIZIZ;
        if (interfaceC950270aj8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureCenter");
            interfaceC950270aj8 = null;
        }
        return interfaceC950270aj8.LIZIZ(ch_name);
    }

    @Override // X.InterfaceC950260aj7
    public final boolean LIZLLL(String fa_name) throws InterruptedException {
        Intrinsics.checkNotNullParameter(fa_name, "fa_name");
        C2305711F6w c2305711F6w = this.LIZLLL;
        if (c2305711F6w != null) {
            c2305711F6w.LIZ();
        }
        boolean zLIZJ = C950360ajH.LIZJ(fa_name, this.LIZ);
        C2305711F6w c2305711F6w2 = this.LIZLLL;
        if (c2305711F6w2 != null) {
            c2305711F6w2.LIZIZ();
        }
        return zLIZJ;
    }

    public static void LJII(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("init_result", 0);
        map.put("fetch_msg", "");
        map.put("init_msg", "");
        C950230aj4.LJIIJ.getClass();
        map.put("strategy_sdk_version", "2.1.0");
        Bridge.LIZLLL("livesdk_live_strategy_init", map);
    }

    public final void LJIIJ(String str) {
        StrategyEngine strategyEngine = this.LIZJ;
        if (strategyEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
            strategyEngine = null;
        }
        strategyEngine.getClass();
        if (!C950230aj4.LJIIJ.LJIIIZ && Intrinsics.areEqual(strategyEngine.LJI, str)) {
            return;
        }
        strategyEngine.LJI = str;
        ArrayList arrayList = new ArrayList();
        C950360ajH.LIZIZ(strategyEngine.LIZIZ, new ALambdaS959S0100000_22(arrayList, (ArrayList<String>) 15));
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            strategyEngine.LIZLLL((String) obj, str, TriggerCalculateSource.FeatureUpdated, true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.util.LinkedHashMap] */
    public static void LJIIIZ(final C950210aj2 c950210aj2) throws IOException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        if (c950210aj2.LIZIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureCenter");
        }
        if (objectRef.element == 0) {
            objectRef.element = new LinkedHashMap();
        }
        if (objectRef2.element == 0) {
            objectRef2.element = new LinkedHashMap();
        }
        StrategyEngine strategyEngine = c950210aj2.LIZJ;
        if (strategyEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
            strategyEngine = null;
        }
        strategyEngine.LJFF = c950210aj2;
        Bridge bridge = Bridge.LIZIZ;
        Bridge.LIZJ("[strategy-center] starting...");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22(linkedHashMap, (Map<String, Object>) 133);
        C950230aj4 c950230aj4 = C950230aj4.LJIIJ;
        c950230aj4.getClass();
        Bridge.LIZ("[strategy_tag]: StrategyConfig initConfig");
        new Promise(new ALambdaS186S1200000_22(bridge, (Bridge) "live_strategy_detail_log_filter", (String) new ArrayList(), (Object) 0)).thenPromiseOnfulfilled(new ALambdaS906S0100000_22(c950230aj4, 134), null).thenPromiseOnfulfilled(new ALambdaS906S0100000_22(c950230aj4, 135), null).catchPromise(AFLambdaS380S0000000_22.get$arr$(63)).thenPromiseOnfulfilled(new Function1<Boolean, Promise<? extends Unit>>() { // from class: com.bytedance.android.live.v2.StrategyCenter$start$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Promise<? extends Unit> invoke(Boolean bool) throws IOException {
                bool.booleanValue();
                Bridge bridge2 = Bridge.LIZIZ;
                Bridge.LIZJ("[strategy-center] load config finished.");
                Map<String, String> map = objectRef.element;
                Intrinsics.checkNotNull(map);
                Map<String, String> querys = map;
                Map<String, String> map2 = objectRef2.element;
                Intrinsics.checkNotNull(map2);
                Map<String, String> headers = map2;
                final Function1<Map<String, Object>, Unit> function1 = aLambdaS906S0100000_22;
                final C950210aj2 c950210aj22 = c950210aj2;
                final Map<String, Object> map3 = linkedHashMap;
                final long j = jCurrentTimeMillis;
                Function3<StrategyDataModel, Boolean, Map<String, Object>, Unit> function3 = new Function3<StrategyDataModel, Boolean, Map<String, Object>, Unit>() { // from class: com.bytedance.android.live.v2.StrategyCenter$start$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(StrategyDataModel strategyDataModel, Boolean bool2, Map<String, Object> map4) throws IOException {
                        StrategyDataModel strategyDataModel2 = strategyDataModel;
                        boolean zBooleanValue = bool2.booleanValue();
                        Map<String, Object> metric = map4;
                        Intrinsics.checkNotNullParameter(metric, "metric");
                        function1.invoke(metric);
                        StrategyEngine strategyEngine2 = null;
                        if (zBooleanValue) {
                            if (strategyDataModel2 == null) {
                                Bridge.LIZJ("[strategy-center] local strategy data is null!");
                            } else {
                                Bridge.LIZJ("[strategy-center] bind local strategy data.");
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                StrategyEngine strategyEngine3 = c950210aj22.LIZJ;
                                if (strategyEngine3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("engine");
                                    strategyEngine3 = null;
                                }
                                ArrayList<C950180aiz> arrayList = strategyDataModel2.LIZIZ;
                                if (arrayList == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("combine");
                                    arrayList = null;
                                }
                                Map<String, ArrayList<C950180aiz>> map5 = strategyDataModel2.LIZ;
                                if (map5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("ab_info");
                                    map5 = null;
                                }
                                strategyEngine3.LIZIZ(arrayList, map5);
                                C950360ajH.LJ(map3, "bind_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                                StrategyEngine strategyEngine4 = c950210aj22.LIZJ;
                                if (strategyEngine4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("engine");
                                } else {
                                    strategyEngine2 = strategyEngine4;
                                }
                                strategyEngine2.LJ();
                            }
                        } else if (strategyDataModel2 == null) {
                            Bridge.LIZJ("[strategy-center] remote strategy data is null!");
                            C950360ajH.LJ(map3, "bind_time", 0);
                            C950360ajH.LJ(map3, "init_duration", Long.valueOf(System.currentTimeMillis() - j));
                            C950210aj2 c950210aj23 = c950210aj22;
                            Map<String, Object> map6 = map3;
                            c950210aj23.getClass();
                            C950210aj2.LJII(map6);
                        } else {
                            Bridge.LIZJ("[strategy-center] bind remote strategy data.");
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            StrategyEngine strategyEngine5 = c950210aj22.LIZJ;
                            if (strategyEngine5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("engine");
                                strategyEngine5 = null;
                            }
                            ArrayList<C950180aiz> arrayList2 = strategyDataModel2.LIZIZ;
                            if (arrayList2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("combine");
                                arrayList2 = null;
                            }
                            Map<String, ArrayList<C950180aiz>> map7 = strategyDataModel2.LIZ;
                            if (map7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("ab_info");
                                map7 = null;
                            }
                            strategyEngine5.LIZIZ(arrayList2, map7);
                            C950360ajH.LJ(map3, "bind_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3));
                            StrategyEngine strategyEngine6 = c950210aj22.LIZJ;
                            if (strategyEngine6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("engine");
                            } else {
                                strategyEngine2 = strategyEngine6;
                            }
                            strategyEngine2.LJ();
                            Bridge.LIZJ("[strategy-center] start success!");
                            C950360ajH.LJ(map3, "init_duration", Long.valueOf(System.currentTimeMillis() - j));
                            C950210aj2 c950210aj24 = c950210aj22;
                            Map<String, Object> map8 = map3;
                            c950210aj24.getClass();
                            C950210aj2.LJII(map8);
                        }
                        return Unit.INSTANCE;
                    }
                };
                Intrinsics.checkNotNullParameter(querys, "querys");
                Intrinsics.checkNotNullParameter(headers, "headers");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Ref.LongRef longRef = new Ref.LongRef();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                return new Promise(new Bridge$getStringDataCache$1(bridge2, "k_strategy_cache_key_v2")).thenPromiseOnfulfilled(new ALambdaS33S0200100_22((Map) linkedHashMap2, (Map<String, Object>) jCurrentTimeMillis2, (long) function3, (Function3<? super StrategyDataModel, ? super Boolean, ? super Map<String, Object>, Unit>) 0), null).thenPromiseOnfulfilled(new ALambdaS245S0300000_22((Map) querys, (Map<String, String>) longRef, (Ref.LongRef) headers, (Map<String, String>) 14), null).thenPromiseOnfulfilled(new ALambdaS495S0200000_22(querys, headers, (Map<String, String>) 33), null).then(new ALambdaS245S0300000_22((Map) linkedHashMap2, (Map<String, Object>) longRef, (Ref.LongRef) function3, (Function3<? super StrategyDataModel, ? super Boolean, ? super Map<String, Object>, Unit>) 15), null).m626catch(new ALambdaS495S0200000_22((Map) linkedHashMap2, (Map<String, Object>) function3, (Function3<? super StrategyDataModel, ? super Boolean, ? super Map<String, Object>, Unit>) 34));
            }
        }, null);
    }

    @Override // X.InterfaceC950260aj7
    public final Object LIZ(String ch_name, String anchor_id) {
        Intrinsics.checkNotNullParameter(ch_name, "ch_name");
        Intrinsics.checkNotNullParameter(anchor_id, "anchor_id");
        InterfaceC950270aj8 interfaceC950270aj8 = this.LIZIZ;
        if (interfaceC950270aj8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureCenter");
            interfaceC950270aj8 = null;
        }
        return interfaceC950270aj8.LIZ(ch_name, anchor_id);
    }

    public C950210aj2(C923750a2M feature_center, C950910akA bridge) throws IOException {
        Intrinsics.checkNotNullParameter(feature_center, "feature_center");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.LIZ = new LinkedHashMap();
        this.LIZIZ = feature_center;
        Bridge.LIZIZ.LIZ = bridge;
        this.LIZJ = new StrategyEngine();
        Bridge.LIZJ("[strategy-center] init finished!");
        this.LIZLLL = new C2305711F6w();
    }

    public static void LJFF(C950210aj2 c950210aj2, Function1 updateCharacter) {
        Intrinsics.checkNotNullParameter(updateCharacter, "updateCharacter");
        StrategyEngine strategyEngine = c950210aj2.LIZJ;
        if (strategyEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
            strategyEngine = null;
        }
        strategyEngine.getClass();
        ArrayList arrayList = new ArrayList();
        updateCharacter.invoke(new ALambdaS186S1200000_22(strategyEngine, (StrategyEngine) null, (String) arrayList, (ArrayList<String>) 1));
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            strategyEngine.LIZLLL((String) obj, null, TriggerCalculateSource.FeatureUpdated, true);
        }
    }

    public final void LJ(String factor_name, C923760a2N observer) throws InterruptedException {
        Intrinsics.checkNotNullParameter(factor_name, "factor_name");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C2305711F6w c2305711F6w = this.LIZLLL;
        if (c2305711F6w != null) {
            c2305711F6w.LIZ();
        }
        if (C950360ajH.LIZJ(factor_name, this.LIZ)) {
            Object obj = ((LinkedHashMap) this.LIZ).get(factor_name);
            Intrinsics.checkNotNull(obj);
            C948920agx.LJIIJ(observer, (ArrayList) obj);
        } else {
            C950360ajH.LJ(this.LIZ, factor_name, C948920agx.LJIIJJI(observer));
        }
        C2305711F6w c2305711F6w2 = this.LIZLLL;
        if (c2305711F6w2 != null) {
            c2305711F6w2.LIZIZ();
        }
    }

    @Override // X.InterfaceC950260aj7
    public final void LIZJ(Object obj, String strategy_id, String fa_name) throws InterruptedException {
        Intrinsics.checkNotNullParameter(strategy_id, "strategy_id");
        Intrinsics.checkNotNullParameter(fa_name, "fa_name");
        C2305711F6w c2305711F6w = this.LIZLLL;
        if (c2305711F6w != null) {
            c2305711F6w.LIZ();
        }
        ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.LIZ).get(fa_name);
        if (arrayList != null && arrayList.size() != 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                Object obj2 = arrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                InterfaceC950280aj9 interfaceC950280aj9 = (InterfaceC950280aj9) obj2;
                Intrinsics.checkNotNull(obj);
                interfaceC950280aj9.LIZ(obj, fa_name);
                interfaceC950280aj9.LIZIZ(strategy_id);
            }
            C2305711F6w c2305711F6w2 = this.LIZLLL;
            if (c2305711F6w2 != null) {
                c2305711F6w2.LIZIZ();
                return;
            }
            return;
        }
        C2305711F6w c2305711F6w3 = this.LIZLLL;
        if (c2305711F6w3 != null) {
            c2305711F6w3.LIZIZ();
        }
    }

    public final Object LJI(Object obj, String fa_name, boolean z, String str) {
        Intrinsics.checkNotNullParameter(fa_name, "fa_name");
        StrategyEngine strategyEngine = this.LIZJ;
        if (strategyEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
            strategyEngine = null;
        }
        Object objLIZLLL = strategyEngine.LIZLLL(fa_name, str, TriggerCalculateSource.GetFactorValue, z);
        if (objLIZLLL != null) {
            return C939940aST.LIZ(objLIZLLL, obj);
        }
        return obj;
    }
}
