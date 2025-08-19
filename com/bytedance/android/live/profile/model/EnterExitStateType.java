package com.bytedance.android.live.profile.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class EnterExitStateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterExitStateType[] $VALUES;
    public static final EnterExitStateType COMPLETE;
    public static final EnterExitStateType ENTER_END;
    public static final EnterExitStateType ENTER_START;
    public static final EnterExitStateType EXIT_END;
    public static final EnterExitStateType EXIT_START;
    public static final EnterExitStateType INIT;
    public static final EnterExitStateType SLIDE_DISMISS;
    public static final EnterExitStateType WILL_ENTER;

    public static EnumEntries<EnterExitStateType> getEntries() {
        return $ENTRIES;
    }

    public static EnterExitStateType[] values() {
        return (EnterExitStateType[]) $VALUES.clone();
    }

    static {
        EnterExitStateType enterExitStateType = new EnterExitStateType("INIT", 0);
        INIT = enterExitStateType;
        EnterExitStateType enterExitStateType2 = new EnterExitStateType("WILL_ENTER", 1);
        WILL_ENTER = enterExitStateType2;
        EnterExitStateType enterExitStateType3 = new EnterExitStateType("ENTER_START", 2);
        ENTER_START = enterExitStateType3;
        EnterExitStateType enterExitStateType4 = new EnterExitStateType("ENTER_END", 3);
        ENTER_END = enterExitStateType4;
        EnterExitStateType enterExitStateType5 = new EnterExitStateType("EXIT_START", 4);
        EXIT_START = enterExitStateType5;
        EnterExitStateType enterExitStateType6 = new EnterExitStateType("EXIT_END", 5);
        EXIT_END = enterExitStateType6;
        EnterExitStateType enterExitStateType7 = new EnterExitStateType("SLIDE_DISMISS", 6);
        SLIDE_DISMISS = enterExitStateType7;
        EnterExitStateType enterExitStateType8 = new EnterExitStateType("COMPLETE", 7);
        COMPLETE = enterExitStateType8;
        EnterExitStateType[] enterExitStateTypeArr = {enterExitStateType, enterExitStateType2, enterExitStateType3, enterExitStateType4, enterExitStateType5, enterExitStateType6, enterExitStateType7, enterExitStateType8};
        $VALUES = enterExitStateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterExitStateTypeArr);
    }

    public static EnterExitStateType valueOf(String str) {
        return (EnterExitStateType) Enum.valueOf(EnterExitStateType.class, str);
    }

    public EnterExitStateType(String str, int i) {
    }
}
