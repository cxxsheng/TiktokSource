package com.bytedance.android.ec.core.bullet.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class MetricNames {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MetricNames[] $VALUES;
    public static final MetricNames DURATION;
    public final String metricNames = "duration";

    public static EnumEntries<MetricNames> getEntries() {
        return $ENTRIES;
    }

    public final String getMetricNames() {
        return this.metricNames;
    }

    public static MetricNames[] values() {
        return (MetricNames[]) $VALUES.clone();
    }

    static {
        MetricNames metricNames = new MetricNames();
        DURATION = metricNames;
        MetricNames[] metricNamesArr = {metricNames};
        $VALUES = metricNamesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(metricNamesArr);
    }

    public static MetricNames valueOf(String str) {
        return (MetricNames) Enum.valueOf(MetricNames.class, str);
    }
}
