package X;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21287418Cf extends AbstractC21287518Cg {
    @Override // X.AbstractC21287518Cg
    public final boolean LIZIZ(AbstractC21288118Cm tracePoint) {
        Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
        return tracePoint instanceof C19893412ll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC21287518Cg
    public final void LIZ(List<? extends AbstractC21288118Cm> targetList, Map<String, Object> dataMap) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(targetList, "targetList");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (AbstractC21288118Cm abstractC21288118Cm : CollectionsKt___CollectionsKt.reversed(targetList)) {
            Intrinsics.checkNotNull(abstractC21288118Cm, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.PerformanceTracePoint");
            C19893412ll c19893412ll = (C19893412ll) abstractC21288118Cm;
            String str = c19893412ll.LIZ;
            long j = c19893412ll.LIZLLL;
            if (linkedHashMap.containsKey(str)) {
                Long l = (Long) linkedHashMap.get(str);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                linkedHashMap2.put(str, Long.valueOf(jLongValue - j));
            }
            linkedHashMap.put(str, Long.valueOf(j));
        }
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            dataMap.put(entry.getKey(), entry.getValue());
        }
    }
}
