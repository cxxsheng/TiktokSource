package com.bytedance.android.live.recharge.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ChargeScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChargeScene[] $VALUES;
    public static final ChargeScene GIFT_NO_BALANCE;
    public final String value = "gift_no_balance";

    public static EnumEntries<ChargeScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ChargeScene[] values() {
        return (ChargeScene[]) $VALUES.clone();
    }

    static {
        ChargeScene chargeScene = new ChargeScene();
        GIFT_NO_BALANCE = chargeScene;
        ChargeScene[] chargeSceneArr = {chargeScene};
        $VALUES = chargeSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chargeSceneArr);
    }

    public static ChargeScene valueOf(String str) {
        return (ChargeScene) Enum.valueOf(ChargeScene.class, str);
    }
}
