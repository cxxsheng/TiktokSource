package com.bytedance.android.ec.window.base.common.p006const;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowVolumeTypes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowVolumeTypes[] $VALUES;
    public static final WindowVolumeTypes MUTE;
    public static final WindowVolumeTypes UNMUTE;
    public final int type;

    public static EnumEntries<WindowVolumeTypes> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static WindowVolumeTypes[] values() {
        return (WindowVolumeTypes[]) $VALUES.clone();
    }

    static {
        WindowVolumeTypes windowVolumeTypes = new WindowVolumeTypes("MUTE", 0, 2);
        MUTE = windowVolumeTypes;
        WindowVolumeTypes windowVolumeTypes2 = new WindowVolumeTypes("UNMUTE", 1, 1);
        UNMUTE = windowVolumeTypes2;
        WindowVolumeTypes[] windowVolumeTypesArr = {windowVolumeTypes, windowVolumeTypes2};
        $VALUES = windowVolumeTypesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowVolumeTypesArr);
    }

    public static WindowVolumeTypes valueOf(String str) {
        return (WindowVolumeTypes) Enum.valueOf(WindowVolumeTypes.class, str);
    }

    public WindowVolumeTypes(String str, int i, int i2) {
        this.type = i2;
    }
}
