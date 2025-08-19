package com.bytedance.android.live.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TriggerCalculateSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerCalculateSource[] $VALUES;
    public static final TriggerCalculateSource FeatureUpdated;
    public static final TriggerCalculateSource GetFactorValue;
    public final long value;

    public static EnumEntries<TriggerCalculateSource> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static TriggerCalculateSource[] values() {
        return (TriggerCalculateSource[]) $VALUES.clone();
    }

    static {
        TriggerCalculateSource triggerCalculateSource = new TriggerCalculateSource("FeatureUpdated", 0, 1L);
        FeatureUpdated = triggerCalculateSource;
        TriggerCalculateSource triggerCalculateSource2 = new TriggerCalculateSource("GetFactorValue", 1, 2L);
        GetFactorValue = triggerCalculateSource2;
        TriggerCalculateSource[] triggerCalculateSourceArr = {triggerCalculateSource, triggerCalculateSource2};
        $VALUES = triggerCalculateSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerCalculateSourceArr);
    }

    public static TriggerCalculateSource valueOf(String str) {
        return (TriggerCalculateSource) Enum.valueOf(TriggerCalculateSource.class, str);
    }

    public TriggerCalculateSource(String str, int i, long j) {
        this.value = j;
    }
}
