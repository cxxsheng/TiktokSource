package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class DIYCardSelectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DIYCardSelectType[] $VALUES;
    public static final DIYCardSelectType IDLE = new DIYCardSelectType("IDLE", 0, -1);
    public static final DIYCardSelectType DEFAULT_SELECT = new DIYCardSelectType("DEFAULT_SELECT", 1, 1);
    public static final DIYCardSelectType CLICK_SELECT = new DIYCardSelectType("CLICK_SELECT", 2, 2);
    public static final DIYCardSelectType RECOMMEND_SELECT = new DIYCardSelectType("RECOMMEND_SELECT", 3, 3);
    public static final DIYCardSelectType CARD_NAME_SELECT = new DIYCardSelectType("CARD_NAME_SELECT", 4, 4);

    public static final /* synthetic */ DIYCardSelectType[] $values() {
        return new DIYCardSelectType[]{IDLE, DEFAULT_SELECT, CLICK_SELECT, RECOMMEND_SELECT, CARD_NAME_SELECT};
    }

    public static EnumEntries<DIYCardSelectType> getEntries() {
        return $ENTRIES;
    }

    public static DIYCardSelectType[] values() {
        return (DIYCardSelectType[]) $VALUES.clone();
    }

    static {
        DIYCardSelectType[] dIYCardSelectTypeArr$values = $values();
        $VALUES = dIYCardSelectTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(dIYCardSelectTypeArr$values);
    }

    public static DIYCardSelectType valueOf(String str) {
        return (DIYCardSelectType) Enum.valueOf(DIYCardSelectType.class, str);
    }

    public DIYCardSelectType(String str, int i, int i2) {
    }
}
