package com.bytedance.android.ec.core.monitor;

import com.bytedance.android.ec.core.monitor.IDurationCalculator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ParallelDurationCalculator implements IDurationCalculator {
    public final List<MetricNames> LIZ;

    @Override // com.bytedance.android.ec.core.monitor.IDurationCalculator
    public final void hookBeforeReport(Map<String, Long> map) {
        IDurationCalculator.DefaultImpls.hookBeforeReport(this, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParallelDurationCalculator(List<? extends MetricNames> parallelMetrics) {
        Intrinsics.checkNotNullParameter(parallelMetrics, "parallelMetrics");
        this.LIZ = parallelMetrics;
    }

    @Override // com.bytedance.android.ec.core.monitor.IDurationCalculator
    public final Long calculateRenderDuration(Map<String, Long> durationOfMetrics) {
        Long l;
        Intrinsics.checkNotNullParameter(durationOfMetrics, "durationOfMetrics");
        if (!this.LIZ.isEmpty() && (l = durationOfMetrics.get(MetricNames.DURATION.getMetricNames())) != null && l.longValue() > 0) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = this.LIZ.iterator();
            while (it.hasNext()) {
                Long l2 = durationOfMetrics.get(((MetricNames) it.next()).getMetricNames());
                if (l2 != null && l2.longValue() > 0) {
                    arrayList.add(l2);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            Iterator it2 = arrayList.iterator();
            long j = 0;
            while (it2.hasNext()) {
                long jLongValue = ((Number) it2.next()).longValue();
                if (jLongValue > j) {
                    j = jLongValue;
                }
            }
            if (j <= 0) {
                return null;
            }
            Long lValueOf = Long.valueOf(l.longValue() - j);
            if (lValueOf.longValue() > 0) {
                return lValueOf;
            }
        }
        return null;
    }
}
