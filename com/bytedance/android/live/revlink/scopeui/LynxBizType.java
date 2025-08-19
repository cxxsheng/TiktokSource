package com.bytedance.android.live.revlink.scopeui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class LynxBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxBizType[] $VALUES;
    public static final LynxBizType BreakThrough;
    public static final LynxBizType DynamicCentral;
    public static final LynxBizType Hybrid;

    public static EnumEntries<LynxBizType> getEntries() {
        return $ENTRIES;
    }

    public static LynxBizType[] values() {
        return (LynxBizType[]) $VALUES.clone();
    }

    static {
        LynxBizType lynxBizType = new LynxBizType("DynamicCentral", 0);
        DynamicCentral = lynxBizType;
        LynxBizType lynxBizType2 = new LynxBizType("Hybrid", 1);
        Hybrid = lynxBizType2;
        LynxBizType lynxBizType3 = new LynxBizType("BreakThrough", 2);
        BreakThrough = lynxBizType3;
        LynxBizType[] lynxBizTypeArr = {lynxBizType, lynxBizType2, lynxBizType3};
        $VALUES = lynxBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxBizTypeArr);
    }

    public static LynxBizType valueOf(String str) {
        return (LynxBizType) Enum.valueOf(LynxBizType.class, str);
    }

    public LynxBizType(String str, int i) {
    }
}
