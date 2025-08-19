package com.bytedance.android.ec.core.monitor;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public interface IDurationCalculator {

    public static final class DefaultImpls {
        public static void hookBeforeReport(IDurationCalculator iDurationCalculator, Map<String, Long> durationOfMetrics) {
            Intrinsics.checkNotNullParameter(durationOfMetrics, "durationOfMetrics");
        }
    }

    Long calculateRenderDuration(Map<String, Long> map);

    void hookBeforeReport(Map<String, Long> map);
}
