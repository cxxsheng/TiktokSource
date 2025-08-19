package com.bytedance.android.livesdk.asr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ButtonStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonStatus[] $VALUES;
    public static final ButtonStatus Recognizing;
    public static final ButtonStatus StartRecognize;
    public final String buttonText;

    public static EnumEntries<ButtonStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public static ButtonStatus[] values() {
        return (ButtonStatus[]) $VALUES.clone();
    }

    static {
        ButtonStatus buttonStatus = new ButtonStatus("Recognizing", 0, "识别中");
        Recognizing = buttonStatus;
        ButtonStatus buttonStatus2 = new ButtonStatus("StartRecognize", 1, "开始识别");
        StartRecognize = buttonStatus2;
        ButtonStatus[] buttonStatusArr = {buttonStatus, buttonStatus2};
        $VALUES = buttonStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonStatusArr);
    }

    public static ButtonStatus valueOf(String str) {
        return (ButtonStatus) Enum.valueOf(ButtonStatus.class, str);
    }

    public ButtonStatus(String str, int i, String str2) {
        this.buttonText = str2;
    }
}
