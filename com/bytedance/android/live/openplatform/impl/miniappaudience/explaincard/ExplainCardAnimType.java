package com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ExplainCardAnimType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExplainCardAnimType[] $VALUES;
    public static final ExplainCardAnimType SELF_CARD;
    public static final ExplainCardAnimType SMALL_CARD;
    public final int value;

    public static EnumEntries<ExplainCardAnimType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ExplainCardAnimType[] values() {
        return (ExplainCardAnimType[]) $VALUES.clone();
    }

    static {
        ExplainCardAnimType explainCardAnimType = new ExplainCardAnimType("SMALL_CARD", 0, 1);
        SMALL_CARD = explainCardAnimType;
        ExplainCardAnimType explainCardAnimType2 = new ExplainCardAnimType("SELF_CARD", 1, 2);
        SELF_CARD = explainCardAnimType2;
        ExplainCardAnimType[] explainCardAnimTypeArr = {explainCardAnimType, explainCardAnimType2};
        $VALUES = explainCardAnimTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(explainCardAnimTypeArr);
    }

    public static ExplainCardAnimType valueOf(String str) {
        return (ExplainCardAnimType) Enum.valueOf(ExplainCardAnimType.class, str);
    }

    public ExplainCardAnimType(String str, int i, int i2) {
        this.value = i2;
    }
}
