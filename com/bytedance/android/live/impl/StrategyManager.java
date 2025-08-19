package com.bytedance.android.live.impl;

import X.C908450Zdg;
import X.C923690a2G;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.impl.monitor.StrategyTracingMonitor;
import com.bytedance.android.live.impl.processor.BaseFactorProcessor;
import com.bytedance.android.live.impl.strategy.Strategy;
import com.bytedance.android.live.impl.strategy.StrategySource;
import com.bytedance.android.live.strategy.api.CombineInfo;
import com.bytedance.android.live.strategy.api.StrategyInitObserver;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.api.IUtilsCommonService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes16.dex */
public final class StrategyManager {
    public static Strategy LIZIZ;
    public static volatile boolean LJIIJ;
    public static volatile boolean LJIIJJI;
    public static volatile boolean LJIILIIL;
    public static final StrategyManager LIZ = new StrategyManager();
    public static final Map<String, BaseFactorProcessor> LIZJ = new LinkedHashMap();
    public static final C923690a2G LIZLLL = new BaseFactorProcessor() { // from class: X.0a2G
        @Override // com.bytedance.android.live.impl.processor.BaseFactorProcessor
        public final LiveData LJ(CombineInfo info, LiveData data) {
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(data, "data");
            return data;
        }
    };
    public static final Map<String, Object> LJ = new ConcurrentHashMap();
    public static final Set<String> LJFF = new LinkedHashSet();
    public static long LJI = -1;
    public static long LJII = -1;
    public static final Set<String> LJIIIIZZ = new LinkedHashSet();
    public static final List<StrategyInitObserver> LJIIIZ = new ArrayList();
    public static volatile boolean LJIIL = true;
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(22));
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(327));
    public static final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(326));
    public static final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(30));

    public final void LIZJ() {
        if (!((Boolean) LJIILJJIL.getValue()).booleanValue()) {
            return;
        }
        if ((LJIIJ && !LJIIJJI) || !LJIIL) {
            return;
        }
        LJIIL = false;
        LJI = System.currentTimeMillis() - ((IUtilsCommonService) ServiceManager.LJIIJ(IUtilsCommonService.class)).startTimeOfSDKInitTracer();
        LJII = System.currentTimeMillis();
        try {
            int i = StrategySource.LIZ;
            StrategySource.LIZIZ(new StrategyManager$init$1(this));
            Iterator it = ((ConcurrentHashMap) LJ).entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.bytedance.android.live.strategy.api.StrategyMutableLiveData<kotlin.Any>");
                if (!((C908450Zdg) value).hasActiveObservers()) {
                    it.remove();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.str30", "in", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.w("strategy_tag", e.getMessage(), e);
            LJIIJ = false;
            Lazy lazy = StrategyTracingMonitor.LIZ;
            StrategyTracingMonitor.LIZ(LIZ(this, -1, 0L, String.valueOf(e.getMessage()), 2));
            Iterator it2 = ((ArrayList) LJIIIZ).iterator();
            while (it2.hasNext()) {
                ((StrategyInitObserver) it2.next()).onFailed();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object] */
    public static void LJ(List list, boolean z) {
        if (!((Boolean) LJIILLIIL.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCharacter ");
            sb.append(list);
            ALogger.i("strategy_tag", StringBuilderCache.release(sb));
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Strategy strategy = LIZIZ;
                if (strategy == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("strategy");
                } else {
                    List<String> factorsByChName = strategy.getFactorsByChName(str);
                    if (factorsByChName != null) {
                        arrayList.addAll(factorsByChName);
                    }
                }
            }
        }
        List<String> listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
        if (listDistinct != null) {
            for (String str2 : listDistinct) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJ;
                if (concurrentHashMap.containsKey(str2) && concurrentHashMap.get(str2) != null) {
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    ?? r1 = concurrentHashMap.get(str2);
                    Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type com.bytedance.android.live.strategy.api.StrategyMutableLiveData<kotlin.Any>");
                    objectRef2.element = r1;
                    if (new SettingKey<Boolean>() { // from class: X.04Xc
                        {
                            Boolean bool = Boolean.FALSE;
                            Boolean bool2 = Boolean.TRUE;
                        }
                    }.getValue().booleanValue()) {
                        if (z) {
                            String[] value = new SettingKey<String[]>() { // from class: X.0ZXG
                                {
                                    String[] strArr = {"float_video_resolution", "video_resolution", "preview_video_resolution", "resolution_memory_enable", "small_window_resolution", "float_video_resolution_inner", "use_new_resolution"};
                                    String[] strArr2 = {"float_video_resolution", "video_resolution", "preview_video_resolution", "resolution_memory_enable", "small_window_resolution", "float_video_resolution_inner", "use_new_resolution"};
                                }
                            }.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            if (ArraysKt___ArraysKt.contains(value, str2)) {
                            }
                        }
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new StrategyManager$updateCharacter$3$1(str2, objectRef2, objectRef, null), 3, null);
                    }
                    Map<String, BaseFactorProcessor> map = LIZJ;
                    if (map.containsKey(str2)) {
                        BaseFactorProcessor baseFactorProcessor = (BaseFactorProcessor) ((LinkedHashMap) map).get(str2);
                        if (baseFactorProcessor != null) {
                            baseFactorProcessor.LJI(str2, (C908450Zdg) objectRef2.element, (Map) objectRef.element, LJIIJJI);
                        }
                    } else {
                        LIZLLL.LJI(str2, (C908450Zdg) objectRef2.element, (Map) objectRef.element, LJIIJJI);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00e6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.live.impl.strategy.Strategy r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.StrategyManager.LIZLLL(com.bytedance.android.live.impl.strategy.Strategy, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> androidx.lifecycle.LiveData<T> LIZIZ(java.lang.String r19, T r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.StrategyManager.LIZIZ(java.lang.String, java.lang.Object, boolean, boolean):androidx.lifecycle.LiveData");
    }

    public static Map LIZ(StrategyManager strategyManager, int i, long j, String str, int i2) {
        String strValueOf;
        if ((i2 & 2) != 0) {
            j = -1;
        }
        String str2 = "";
        if ((i2 & 4) != 0) {
            str = "";
        }
        strategyManager.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i == 0) {
            Strategy strategy = LIZIZ;
            if (strategy == null) {
                Intrinsics.throwUninitializedPropertyAccessException("strategy");
                strategy = null;
            }
            String id = strategy.getId();
            if (id != null) {
                str2 = id;
            }
        }
        linkedHashMap.put("strategy_id", str2);
        linkedHashMap.put("init_duration", String.valueOf(System.currentTimeMillis() - ((IUtilsCommonService) ServiceManager.LJIIJ(IUtilsCommonService.class)).startTimeOfSDKInitTracer()));
        linkedHashMap.put("init_by_cache", String.valueOf(LJIIJJI));
        linkedHashMap.put("fetch_result", String.valueOf(StrategySource.LIZ));
        linkedHashMap.put("init_result", String.valueOf(i));
        linkedHashMap.put("fetch_msg", StrategySource.LIZIZ);
        linkedHashMap.put("init_msg", str);
        linkedHashMap.put("strategy_fetch_time", String.valueOf(StrategySource.LIZJ));
        linkedHashMap.put("json_parse_time", String.valueOf(StrategySource.LIZLLL));
        linkedHashMap.put("init_source_time", String.valueOf(j));
        linkedHashMap.put("trigger_init_duration", String.valueOf(LJI));
        if (!LJIIJJI) {
            strValueOf = String.valueOf(System.currentTimeMillis() - LJII);
        } else {
            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        linkedHashMap.put("init_function_time", strValueOf);
        return linkedHashMap;
    }
}
