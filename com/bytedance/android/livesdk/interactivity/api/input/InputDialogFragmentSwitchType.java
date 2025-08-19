package com.bytedance.android.livesdk.interactivity.api.input;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class InputDialogFragmentSwitchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InputDialogFragmentSwitchType[] $VALUES;
    public static final InputDialogFragmentSwitchType FADE;
    public static final InputDialogFragmentSwitchType NONE;
    public static final InputDialogFragmentSwitchType SLIDE_RIGHT;
    public final String typeName;

    public static EnumEntries<InputDialogFragmentSwitchType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static InputDialogFragmentSwitchType[] values() {
        return (InputDialogFragmentSwitchType[]) $VALUES.clone();
    }

    static {
        InputDialogFragmentSwitchType inputDialogFragmentSwitchType = new InputDialogFragmentSwitchType("NONE", 0, "none");
        NONE = inputDialogFragmentSwitchType;
        InputDialogFragmentSwitchType inputDialogFragmentSwitchType2 = new InputDialogFragmentSwitchType("SLIDE_RIGHT", 1, "slide_right");
        SLIDE_RIGHT = inputDialogFragmentSwitchType2;
        InputDialogFragmentSwitchType inputDialogFragmentSwitchType3 = new InputDialogFragmentSwitchType("FADE", 2, "fade");
        FADE = inputDialogFragmentSwitchType3;
        InputDialogFragmentSwitchType[] inputDialogFragmentSwitchTypeArr = {inputDialogFragmentSwitchType, inputDialogFragmentSwitchType2, inputDialogFragmentSwitchType3};
        $VALUES = inputDialogFragmentSwitchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inputDialogFragmentSwitchTypeArr);
    }

    public static InputDialogFragmentSwitchType valueOf(String str) {
        return (InputDialogFragmentSwitchType) Enum.valueOf(InputDialogFragmentSwitchType.class, str);
    }

    public InputDialogFragmentSwitchType(String str, int i, String str2) {
        this.typeName = str2;
    }
}
