package com.bytedance.android.live.revlink.impl.mergepk.params;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LinkmicBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkmicBizType[] $VALUES;
    public static final LinkmicBizType LinkmicBizTypeOpenGame;
    public static final LinkmicBizType LinkmicBizTypeUnknown;
    public final int type;

    public static EnumEntries<LinkmicBizType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LinkmicBizType[] values() {
        return (LinkmicBizType[]) $VALUES.clone();
    }

    static {
        LinkmicBizType linkmicBizType = new LinkmicBizType("LinkmicBizTypeUnknown", 0, 0);
        LinkmicBizTypeUnknown = linkmicBizType;
        LinkmicBizType linkmicBizType2 = new LinkmicBizType("LinkmicBizTypeOpenGame", 1, 1);
        LinkmicBizTypeOpenGame = linkmicBizType2;
        LinkmicBizType[] linkmicBizTypeArr = {linkmicBizType, linkmicBizType2};
        $VALUES = linkmicBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkmicBizTypeArr);
    }

    public static LinkmicBizType valueOf(String str) {
        return (LinkmicBizType) Enum.valueOf(LinkmicBizType.class, str);
    }

    public LinkmicBizType(String str, int i, int i2) {
        this.type = i2;
    }
}
