package com.bytedance.android.gamecp.base.gamedetail;

import X.C19622911jE;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class ShowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowType[] $VALUES;
    public static final C19622911jE Companion;
    public static final ShowType FLOAT;
    public static final ShowType NORMAL;
    public static final ShowType SPLIT_SCREEN;
    public final int type;

    public static EnumEntries<ShowType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ShowType[] values() {
        return (ShowType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.11jE] */
    static {
        ShowType showType = new ShowType("NORMAL", 0, 0);
        NORMAL = showType;
        ShowType showType2 = new ShowType("FLOAT", 1, 1);
        FLOAT = showType2;
        ShowType showType3 = new ShowType("SPLIT_SCREEN", 2, 2);
        SPLIT_SCREEN = showType3;
        ShowType[] showTypeArr = {showType, showType2, showType3};
        $VALUES = showTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showTypeArr);
        Companion = new Object() { // from class: X.11jE
        };
    }

    public static ShowType valueOf(String str) {
        return (ShowType) Enum.valueOf(ShowType.class, str);
    }

    public ShowType(String str, int i, int i2) {
        this.type = i2;
    }
}
