package com.bytedance.android.gamecp.host_api.model.intruducecard2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DispatchStrategyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DispatchStrategyType[] $VALUES;
    public static final DispatchStrategyType NORMAL;
    public static final DispatchStrategyType RANDOM;
    public final int type;

    public static EnumEntries<DispatchStrategyType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static DispatchStrategyType[] values() {
        return (DispatchStrategyType[]) $VALUES.clone();
    }

    static {
        DispatchStrategyType dispatchStrategyType = new DispatchStrategyType("NORMAL", 0, 1);
        NORMAL = dispatchStrategyType;
        DispatchStrategyType dispatchStrategyType2 = new DispatchStrategyType("RANDOM", 1, 2);
        RANDOM = dispatchStrategyType2;
        DispatchStrategyType[] dispatchStrategyTypeArr = {dispatchStrategyType, dispatchStrategyType2};
        $VALUES = dispatchStrategyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dispatchStrategyTypeArr);
    }

    public static DispatchStrategyType valueOf(String str) {
        return (DispatchStrategyType) Enum.valueOf(DispatchStrategyType.class, str);
    }

    public DispatchStrategyType(String str, int i, int i2) {
        this.type = i2;
    }
}
