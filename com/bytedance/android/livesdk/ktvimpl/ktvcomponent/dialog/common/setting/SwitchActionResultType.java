package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class SwitchActionResultType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchActionResultType[] $VALUES;
    public static final SwitchActionResultType CLOSE_TYPE;
    public static final SwitchActionResultType FAILED_TYPE;
    public static final SwitchActionResultType OPEN_TYPE;
    public final String value;

    public static EnumEntries<SwitchActionResultType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SwitchActionResultType[] values() {
        return (SwitchActionResultType[]) $VALUES.clone();
    }

    static {
        SwitchActionResultType switchActionResultType = new SwitchActionResultType("OPEN_TYPE", 0, "open");
        OPEN_TYPE = switchActionResultType;
        SwitchActionResultType switchActionResultType2 = new SwitchActionResultType("CLOSE_TYPE", 1, "close");
        CLOSE_TYPE = switchActionResultType2;
        SwitchActionResultType switchActionResultType3 = new SwitchActionResultType("FAILED_TYPE", 2, "failed");
        FAILED_TYPE = switchActionResultType3;
        SwitchActionResultType[] switchActionResultTypeArr = {switchActionResultType, switchActionResultType2, switchActionResultType3};
        $VALUES = switchActionResultTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchActionResultTypeArr);
    }

    public static SwitchActionResultType valueOf(String str) {
        return (SwitchActionResultType) Enum.valueOf(SwitchActionResultType.class, str);
    }

    public SwitchActionResultType(String str, int i, String str2) {
        this.value = str2;
    }
}
