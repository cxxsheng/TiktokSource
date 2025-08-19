package com.bytedance.android.livesdk.interactivity.comment.newinput.framework;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class InputFunctionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InputFunctionType[] $VALUES;
    public static final InputFunctionType Common;
    public static final InputFunctionType Function;
    public static final InputFunctionType Special;
    public final int type;

    public static EnumEntries<InputFunctionType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static InputFunctionType[] values() {
        return (InputFunctionType[]) $VALUES.clone();
    }

    static {
        InputFunctionType inputFunctionType = new InputFunctionType("Common", 0, 1);
        Common = inputFunctionType;
        InputFunctionType inputFunctionType2 = new InputFunctionType("Special", 1, 2);
        Special = inputFunctionType2;
        InputFunctionType inputFunctionType3 = new InputFunctionType("Function", 2, 3);
        Function = inputFunctionType3;
        InputFunctionType[] inputFunctionTypeArr = {inputFunctionType, inputFunctionType2, inputFunctionType3};
        $VALUES = inputFunctionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inputFunctionTypeArr);
    }

    public static InputFunctionType valueOf(String str) {
        return (InputFunctionType) Enum.valueOf(InputFunctionType.class, str);
    }

    public InputFunctionType(String str, int i, int i2) {
        this.type = i2;
    }
}
