package com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class SwitchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchType[] $VALUES;
    public static final SwitchType FROM_IMAGE_TO_IMAGE;
    public static final SwitchType FROM_NONE_TO_IMAGE;
    public static final SwitchType FROM_NONE_TO_VIDEO;
    public static final SwitchType FROM_VIDEO_TO_IMAGE;
    public static final SwitchType UKNOWN;

    public static EnumEntries<SwitchType> getEntries() {
        return $ENTRIES;
    }

    public static SwitchType[] values() {
        return (SwitchType[]) $VALUES.clone();
    }

    static {
        SwitchType switchType = new SwitchType("UKNOWN", 0);
        UKNOWN = switchType;
        SwitchType switchType2 = new SwitchType("FROM_NONE_TO_IMAGE", 1);
        FROM_NONE_TO_IMAGE = switchType2;
        SwitchType switchType3 = new SwitchType("FROM_VIDEO_TO_IMAGE", 2);
        FROM_VIDEO_TO_IMAGE = switchType3;
        SwitchType switchType4 = new SwitchType("FROM_IMAGE_TO_IMAGE", 3);
        FROM_IMAGE_TO_IMAGE = switchType4;
        SwitchType switchType5 = new SwitchType("FROM_NONE_TO_VIDEO", 4);
        FROM_NONE_TO_VIDEO = switchType5;
        SwitchType[] switchTypeArr = {switchType, switchType2, switchType3, switchType4, switchType5};
        $VALUES = switchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchTypeArr);
    }

    public static SwitchType valueOf(String str) {
        return (SwitchType) Enum.valueOf(SwitchType.class, str);
    }

    public SwitchType(String str, int i) {
    }
}
