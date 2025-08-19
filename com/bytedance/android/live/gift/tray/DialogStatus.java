package com.bytedance.android.live.gift.tray;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DialogStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialogStatus[] $VALUES;
    public static final DialogStatus DIALOG_CLOSE;
    public static final DialogStatus DIALOG_OPEN;

    public static EnumEntries<DialogStatus> getEntries() {
        return $ENTRIES;
    }

    public static DialogStatus[] values() {
        return (DialogStatus[]) $VALUES.clone();
    }

    static {
        DialogStatus dialogStatus = new DialogStatus("DIALOG_OPEN", 0);
        DIALOG_OPEN = dialogStatus;
        DialogStatus dialogStatus2 = new DialogStatus("DIALOG_CLOSE", 1);
        DIALOG_CLOSE = dialogStatus2;
        DialogStatus[] dialogStatusArr = {dialogStatus, dialogStatus2};
        $VALUES = dialogStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dialogStatusArr);
    }

    public static DialogStatus valueOf(String str) {
        return (DialogStatus) Enum.valueOf(DialogStatus.class, str);
    }

    public DialogStatus(String str, int i) {
    }
}
