package com.bd.im.model.group.tag;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DisplayTagSwitch {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisplayTagSwitch[] $VALUES;
    public static final DisplayTagSwitch CLOSE;
    public static final DisplayTagSwitch OPEN;

    /* renamed from: switch, reason: not valid java name */
    public final String f1switch;

    public static EnumEntries<DisplayTagSwitch> getEntries() {
        return $ENTRIES;
    }

    public final String getSwitch() {
        return this.f1switch;
    }

    public static DisplayTagSwitch[] values() {
        return (DisplayTagSwitch[]) $VALUES.clone();
    }

    static {
        DisplayTagSwitch displayTagSwitch = new DisplayTagSwitch("OPEN", 0, ProfileManager.VERSION);
        OPEN = displayTagSwitch;
        DisplayTagSwitch displayTagSwitch2 = new DisplayTagSwitch("CLOSE", 1, "0");
        CLOSE = displayTagSwitch2;
        DisplayTagSwitch[] displayTagSwitchArr = {displayTagSwitch, displayTagSwitch2};
        $VALUES = displayTagSwitchArr;
        $ENTRIES = EnumEntriesKt.enumEntries(displayTagSwitchArr);
    }

    public static DisplayTagSwitch valueOf(String str) {
        return (DisplayTagSwitch) Enum.valueOf(DisplayTagSwitch.class, str);
    }

    public DisplayTagSwitch(String str, int i, String str2) {
        this.f1switch = str2;
    }
}
