package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class SwitchItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchItemType[] $VALUES;
    public static final SwitchItemType AUDIENCE_SING;
    public static final SwitchItemType HIDE_LYRICS_FOR_SUBTITLE;
    public static final SwitchItemType KTV_CHALLENGE;
    public static final SwitchItemType MULTI_CHORUS;
    public static final SwitchItemType UNKNOWN;
    public final int value;

    public static EnumEntries<SwitchItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SwitchItemType[] values() {
        return (SwitchItemType[]) $VALUES.clone();
    }

    static {
        SwitchItemType switchItemType = new SwitchItemType("UNKNOWN", 0, 0);
        UNKNOWN = switchItemType;
        SwitchItemType switchItemType2 = new SwitchItemType("AUDIENCE_SING", 1, 1);
        AUDIENCE_SING = switchItemType2;
        SwitchItemType switchItemType3 = new SwitchItemType("MULTI_CHORUS", 2, 2);
        MULTI_CHORUS = switchItemType3;
        SwitchItemType switchItemType4 = new SwitchItemType("KTV_CHALLENGE", 3, 3);
        KTV_CHALLENGE = switchItemType4;
        SwitchItemType switchItemType5 = new SwitchItemType("HIDE_LYRICS_FOR_SUBTITLE", 4, 4);
        HIDE_LYRICS_FOR_SUBTITLE = switchItemType5;
        SwitchItemType[] switchItemTypeArr = {switchItemType, switchItemType2, switchItemType3, switchItemType4, switchItemType5};
        $VALUES = switchItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchItemTypeArr);
    }

    public static SwitchItemType valueOf(String str) {
        return (SwitchItemType) Enum.valueOf(SwitchItemType.class, str);
    }

    public SwitchItemType(String str, int i, int i2) {
        this.value = i2;
    }
}
