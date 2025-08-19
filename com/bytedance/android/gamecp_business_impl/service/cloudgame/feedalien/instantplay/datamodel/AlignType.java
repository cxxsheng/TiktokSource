package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel;

import X.C1680490tiu;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class AlignType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlignType[] $VALUES;
    public static final AlignType CENTER;
    public static final C1680490tiu Companion;
    public static final AlignType END;
    public static final AlignType START;
    public final int value;

    public static EnumEntries<AlignType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlignType[] values() {
        return (AlignType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0tiu] */
    static {
        AlignType alignType = new AlignType("CENTER", 0, 0);
        CENTER = alignType;
        AlignType alignType2 = new AlignType("START", 1, 1);
        START = alignType2;
        AlignType alignType3 = new AlignType("END", 2, 2);
        END = alignType3;
        AlignType[] alignTypeArr = {alignType, alignType2, alignType3};
        $VALUES = alignTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(alignTypeArr);
        Companion = new Object() { // from class: X.0tiu
        };
    }

    public static AlignType valueOf(String str) {
        return (AlignType) Enum.valueOf(AlignType.class, str);
    }

    public AlignType(String str, int i, int i2) {
        this.value = i2;
    }
}
