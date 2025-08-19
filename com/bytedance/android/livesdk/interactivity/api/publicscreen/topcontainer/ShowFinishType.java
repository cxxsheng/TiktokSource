package com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ShowFinishType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowFinishType[] $VALUES;
    public static final ShowFinishType DESTROY;
    public static final ShowFinishType INTERRUPT;
    public static final ShowFinishType NORMAL;
    public static final ShowFinishType TIMEOUT;

    public static EnumEntries<ShowFinishType> getEntries() {
        return $ENTRIES;
    }

    public static ShowFinishType[] values() {
        return (ShowFinishType[]) $VALUES.clone();
    }

    static {
        ShowFinishType showFinishType = new ShowFinishType("NORMAL", 0);
        NORMAL = showFinishType;
        ShowFinishType showFinishType2 = new ShowFinishType("TIMEOUT", 1);
        TIMEOUT = showFinishType2;
        ShowFinishType showFinishType3 = new ShowFinishType("INTERRUPT", 2);
        INTERRUPT = showFinishType3;
        ShowFinishType showFinishType4 = new ShowFinishType("DESTROY", 3);
        DESTROY = showFinishType4;
        ShowFinishType[] showFinishTypeArr = {showFinishType, showFinishType2, showFinishType3, showFinishType4};
        $VALUES = showFinishTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showFinishTypeArr);
    }

    public static ShowFinishType valueOf(String str) {
        return (ShowFinishType) Enum.valueOf(ShowFinishType.class, str);
    }

    public ShowFinishType(String str, int i) {
    }
}
