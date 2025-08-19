package com.bytedance.android.atm.impl.sampling;

import X.C21427818mf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class SamplingMethod {
    public static final /* synthetic */ SamplingMethod[] $VALUES;
    public static final C21427818mf Companion;
    public static final SamplingMethod Random;
    public final int value = 1;

    public static SamplingMethod valueOf(String str) {
        return (SamplingMethod) Enum.valueOf(SamplingMethod.class, str);
    }

    public static SamplingMethod[] values() {
        return (SamplingMethod[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.18mf] */
    static {
        SamplingMethod samplingMethod = new SamplingMethod();
        Random = samplingMethod;
        $VALUES = new SamplingMethod[]{samplingMethod};
        Companion = new Object() { // from class: X.18mf
        };
    }
}
