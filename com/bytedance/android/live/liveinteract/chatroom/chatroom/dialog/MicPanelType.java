package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class MicPanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MicPanelType[] $VALUES;
    public static final MicPanelType AUDIO_COMMON_WINDOW_LAYOUT;
    public static final MicPanelType UNKNOWN;
    public static final MicPanelType VIDEO_COMMON_WINDOW_LAYOUT;

    public static EnumEntries<MicPanelType> getEntries() {
        return $ENTRIES;
    }

    public static MicPanelType[] values() {
        return (MicPanelType[]) $VALUES.clone();
    }

    static {
        MicPanelType micPanelType = new MicPanelType("UNKNOWN", 0);
        UNKNOWN = micPanelType;
        MicPanelType micPanelType2 = new MicPanelType("VIDEO_COMMON_WINDOW_LAYOUT", 1);
        VIDEO_COMMON_WINDOW_LAYOUT = micPanelType2;
        MicPanelType micPanelType3 = new MicPanelType("AUDIO_COMMON_WINDOW_LAYOUT", 2);
        AUDIO_COMMON_WINDOW_LAYOUT = micPanelType3;
        MicPanelType[] micPanelTypeArr = {micPanelType, micPanelType2, micPanelType3};
        $VALUES = micPanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(micPanelTypeArr);
    }

    public static MicPanelType valueOf(String str) {
        return (MicPanelType) Enum.valueOf(MicPanelType.class, str);
    }

    public MicPanelType(String str, int i) {
    }
}
