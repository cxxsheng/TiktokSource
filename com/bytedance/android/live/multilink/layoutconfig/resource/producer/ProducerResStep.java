package com.bytedance.android.live.multilink.layoutconfig.resource.producer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class ProducerResStep {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProducerResStep[] $VALUES;
    public static final ProducerResStep GeckoOffline;
    public static final ProducerResStep LocalAssets;
    public static final ProducerResStep LocalCache;

    public static EnumEntries<ProducerResStep> getEntries() {
        return $ENTRIES;
    }

    public static ProducerResStep[] values() {
        return (ProducerResStep[]) $VALUES.clone();
    }

    static {
        ProducerResStep producerResStep = new ProducerResStep("LocalCache", 0);
        LocalCache = producerResStep;
        ProducerResStep producerResStep2 = new ProducerResStep("GeckoOffline", 1);
        GeckoOffline = producerResStep2;
        ProducerResStep producerResStep3 = new ProducerResStep("LocalAssets", 2);
        LocalAssets = producerResStep3;
        ProducerResStep[] producerResStepArr = {producerResStep, producerResStep2, producerResStep3};
        $VALUES = producerResStepArr;
        $ENTRIES = EnumEntriesKt.enumEntries(producerResStepArr);
    }

    public static ProducerResStep valueOf(String str) {
        return (ProducerResStep) Enum.valueOf(ProducerResStep.class, str);
    }

    public ProducerResStep(String str, int i) {
    }
}
