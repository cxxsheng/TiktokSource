package com.bytedance.android.live.impl;

import X.C908450Zdg;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.impl.processor.BaseFactorProcessor;
import com.bytedance.android.live.impl.strategy.Strategy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public /* synthetic */ class StrategyManager$getFactor$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public StrategyManager$getFactor$2(Object obj) {
        super(1, obj, StrategyManager.class, "updateCharacter", "updateCharacter(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        List<String> listDistinct;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        if (!((Boolean) StrategyManager.LJIILLIIL.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCharacter chName ");
            sb.append(p0);
            ALogger.i("strategy_tag", StringBuilderCache.release(sb));
        }
        Strategy strategy = StrategyManager.LIZIZ;
        if (strategy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strategy");
            strategy = null;
        }
        List<String> factorsByChName = strategy.getFactorsByChName(p0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (factorsByChName != null && (listDistinct = CollectionsKt___CollectionsKt.distinct(factorsByChName)) != null) {
            for (String str : listDistinct) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) StrategyManager.LJ;
                if (concurrentHashMap.containsKey(str) && concurrentHashMap.get(str) != null) {
                    Object obj = concurrentHashMap.get(str);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.strategy.api.StrategyMutableLiveData<kotlin.Any>");
                    C908450Zdg<Object> c908450Zdg = (C908450Zdg) obj;
                    Map<String, BaseFactorProcessor> map = StrategyManager.LIZJ;
                    if (map.containsKey(str)) {
                        BaseFactorProcessor baseFactorProcessor = (BaseFactorProcessor) ((LinkedHashMap) map).get(str);
                        if (baseFactorProcessor != null) {
                            baseFactorProcessor.LJI(str, c908450Zdg, linkedHashMap, StrategyManager.LJIIJJI);
                        }
                    } else {
                        StrategyManager.LIZLLL.LJI(str, c908450Zdg, linkedHashMap, StrategyManager.LJIIJJI);
                    }
                }
            }
        }
    }
}
