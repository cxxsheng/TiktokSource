package com.bytedance.android.ec.common.api.abilities;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SecKillActivityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SecKillActivityType[] $VALUES;
    public static final SecKillActivityType END;
    public static final SecKillActivityType NONE;
    public static final SecKillActivityType PRE_SECKILL;
    public static final SecKillActivityType SECKILL;
    public final String value;

    public static EnumEntries<SecKillActivityType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SecKillActivityType[] values() {
        return (SecKillActivityType[]) $VALUES.clone();
    }

    static {
        SecKillActivityType secKillActivityType = new SecKillActivityType("NONE", 0, "");
        NONE = secKillActivityType;
        SecKillActivityType secKillActivityType2 = new SecKillActivityType("PRE_SECKILL", 1, "pre_seckill");
        PRE_SECKILL = secKillActivityType2;
        SecKillActivityType secKillActivityType3 = new SecKillActivityType("SECKILL", 2, "seckill");
        SECKILL = secKillActivityType3;
        SecKillActivityType secKillActivityType4 = new SecKillActivityType("END", 3, "");
        END = secKillActivityType4;
        SecKillActivityType[] secKillActivityTypeArr = {secKillActivityType, secKillActivityType2, secKillActivityType3, secKillActivityType4};
        $VALUES = secKillActivityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(secKillActivityTypeArr);
    }

    public static SecKillActivityType valueOf(String str) {
        return (SecKillActivityType) Enum.valueOf(SecKillActivityType.class, str);
    }

    public SecKillActivityType(String str, int i, String str2) {
        this.value = str2;
    }
}
