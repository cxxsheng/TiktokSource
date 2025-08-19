package com.bytedance.android.live.openplatform.impl.miniappaudience.entrancemonitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class EntranceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntranceType[] $VALUES;
    public static final EntranceType Shelf;
    public final String value = "shelf";

    public static EnumEntries<EntranceType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EntranceType[] values() {
        return (EntranceType[]) $VALUES.clone();
    }

    static {
        EntranceType entranceType = new EntranceType();
        Shelf = entranceType;
        EntranceType[] entranceTypeArr = {entranceType};
        $VALUES = entranceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entranceTypeArr);
    }

    public static EntranceType valueOf(String str) {
        return (EntranceType) Enum.valueOf(EntranceType.class, str);
    }
}
