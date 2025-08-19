package com.bytedance.android.livesdk.link.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ButtonStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonStatus[] $VALUES;
    public static final ButtonStatus Forbidden;
    public static final ButtonStatus Normal;

    public static EnumEntries<ButtonStatus> getEntries() {
        return $ENTRIES;
    }

    public static ButtonStatus[] values() {
        return (ButtonStatus[]) $VALUES.clone();
    }

    static {
        ButtonStatus buttonStatus = new ButtonStatus("Normal", 0);
        Normal = buttonStatus;
        ButtonStatus buttonStatus2 = new ButtonStatus("Forbidden", 1);
        Forbidden = buttonStatus2;
        ButtonStatus[] buttonStatusArr = {buttonStatus, buttonStatus2};
        $VALUES = buttonStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonStatusArr);
    }

    public static ButtonStatus valueOf(String str) {
        return (ButtonStatus) Enum.valueOf(ButtonStatus.class, str);
    }

    public ButtonStatus(String str, int i) {
    }
}
