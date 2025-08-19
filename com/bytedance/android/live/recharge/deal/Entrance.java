package com.bytedance.android.live.recharge.deal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Entrance {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Entrance[] $VALUES;
    public static final Entrance Recharge;
    public static final Entrance Unknown;
    public static final Entrance Wallet;
    public final int value;

    public static EnumEntries<Entrance> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Entrance[] values() {
        return (Entrance[]) $VALUES.clone();
    }

    static {
        Entrance entrance = new Entrance("Unknown", 0, 0);
        Unknown = entrance;
        Entrance entrance2 = new Entrance("Wallet", 1, 1);
        Wallet = entrance2;
        Entrance entrance3 = new Entrance("Recharge", 2, 2);
        Recharge = entrance3;
        Entrance[] entranceArr = {entrance, entrance2, entrance3};
        $VALUES = entranceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entranceArr);
    }

    public static Entrance valueOf(String str) {
        return (Entrance) Enum.valueOf(Entrance.class, str);
    }

    public Entrance(String str, int i, int i2) {
        this.value = i2;
    }
}
