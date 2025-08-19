package com.bytedance.android.live.recharge.platform.model;

import X.C21191017pZ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class NoPasswordPayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoPasswordPayType[] $VALUES;
    public static final C21191017pZ Companion;
    public static final NoPasswordPayType NOT_USE_NO_PASSWORD;
    public static final NoPasswordPayType USE_DY_OR_ZFB_PAY;
    public static final NoPasswordPayType USE_ONE_STEP_PAY;
    public static final NoPasswordPayType USE_RECHARGE_PANEL;
    public final int value;

    public static EnumEntries<NoPasswordPayType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NoPasswordPayType[] values() {
        return (NoPasswordPayType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.17pZ] */
    static {
        NoPasswordPayType noPasswordPayType = new NoPasswordPayType("NOT_USE_NO_PASSWORD", 0, 0);
        NOT_USE_NO_PASSWORD = noPasswordPayType;
        NoPasswordPayType noPasswordPayType2 = new NoPasswordPayType("USE_DY_OR_ZFB_PAY", 1, 1);
        USE_DY_OR_ZFB_PAY = noPasswordPayType2;
        NoPasswordPayType noPasswordPayType3 = new NoPasswordPayType("USE_ONE_STEP_PAY", 2, 2);
        USE_ONE_STEP_PAY = noPasswordPayType3;
        NoPasswordPayType noPasswordPayType4 = new NoPasswordPayType("USE_RECHARGE_PANEL", 3, 3);
        USE_RECHARGE_PANEL = noPasswordPayType4;
        NoPasswordPayType[] noPasswordPayTypeArr = {noPasswordPayType, noPasswordPayType2, noPasswordPayType3, noPasswordPayType4};
        $VALUES = noPasswordPayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noPasswordPayTypeArr);
        Companion = new Object() { // from class: X.17pZ
        };
    }

    public static NoPasswordPayType valueOf(String str) {
        return (NoPasswordPayType) Enum.valueOf(NoPasswordPayType.class, str);
    }

    public NoPasswordPayType(String str, int i, int i2) {
        this.value = i2;
    }
}
