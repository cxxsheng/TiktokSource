package com.bytedance.android.live.impl.monitor;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class StrategyTracingMonitor {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(362));

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.util.Map r5) {
        /*
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3 = r5
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.String r4 = "init_result"
            java.lang.Object r1 = r3.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto Lb2
            java.lang.String r0 = "0"
            boolean r1 = r1.equals(r0)
            r0 = 1
            if (r1 != r0) goto Lb2
        L1b:
            java.lang.String r2 = "strategy_id"
            if (r0 == 0) goto L22
            r3.get(r2)
        L22:
            kotlin.Lazy r0 = com.bytedance.android.live.impl.monitor.StrategyTracingMonitor.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L98
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Strategy init success:"
            r1.append(r0)
            java.lang.Object r0 = r3.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = "; fetch_result "
            r1.append(r0)
            java.lang.String r0 = "fetch_result"
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = "Current strategy config id :"
            r1.append(r0)
            java.lang.Object r0 = r3.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = ";Use cache:"
            r1.append(r0)
            java.lang.String r0 = "init_by_cache"
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "strategy_tag"
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "config fetch time:"
            r2.append(r0)
            long r0 = com.bytedance.android.live.impl.strategy.StrategySource.LIZJ
            r2.append(r0)
            java.lang.String r0 = ";jsonUseTime:"
            r2.append(r0)
            long r0 = com.bytedance.android.live.impl.strategy.StrategySource.LIZLLL
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
        L98:
            r1 = 300(0x12c, double:1.48E-321)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Observable r3 = io.reactivex.Observable.timer(r1, r0)
            kotlin.jvm.internal.ALambdaS889S0100000_5 r2 = new kotlin.jvm.internal.ALambdaS889S0100000_5
            r0 = 24
            r2.<init>(r5, r0)
            Y.AConsumerS109S0100000_22 r1 = new Y.AConsumerS109S0100000_22
            r0 = 15
            r1.<init>(r2, r0)
            r3.subscribe(r1)
            return
        Lb2:
            r0 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.monitor.StrategyTracingMonitor.LIZ(java.util.Map):void");
    }
}
