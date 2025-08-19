package com.bytedance.android.live.revlink.impl.pk.feedview.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class ILiveRoomMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ILiveRoomMode[] $VALUES;
    public static final ILiveRoomMode Acquaintance;
    public static final ILiveRoomMode Audio;
    public static final ILiveRoomMode Media;
    public static final ILiveRoomMode Normal;
    public static final ILiveRoomMode Screenshot;
    public static final ILiveRoomMode ThirdParty;
    public final long value;

    public static EnumEntries<ILiveRoomMode> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static ILiveRoomMode[] values() {
        return (ILiveRoomMode[]) $VALUES.clone();
    }

    static {
        ILiveRoomMode iLiveRoomMode = new ILiveRoomMode("Normal", 0, 0L);
        Normal = iLiveRoomMode;
        ILiveRoomMode iLiveRoomMode2 = new ILiveRoomMode("ThirdParty", 1, 1L);
        ThirdParty = iLiveRoomMode2;
        ILiveRoomMode iLiveRoomMode3 = new ILiveRoomMode("Media", 2, 2L);
        Media = iLiveRoomMode3;
        ILiveRoomMode iLiveRoomMode4 = new ILiveRoomMode("Audio", 3, 3L);
        Audio = iLiveRoomMode4;
        ILiveRoomMode iLiveRoomMode5 = new ILiveRoomMode("Screenshot", 4, 4L);
        Screenshot = iLiveRoomMode5;
        ILiveRoomMode iLiveRoomMode6 = new ILiveRoomMode("Acquaintance", 5, 5L);
        Acquaintance = iLiveRoomMode6;
        ILiveRoomMode[] iLiveRoomModeArr = {iLiveRoomMode, iLiveRoomMode2, iLiveRoomMode3, iLiveRoomMode4, iLiveRoomMode5, iLiveRoomMode6};
        $VALUES = iLiveRoomModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iLiveRoomModeArr);
    }

    public static ILiveRoomMode valueOf(String str) {
        return (ILiveRoomMode) Enum.valueOf(ILiveRoomMode.class, str);
    }

    public ILiveRoomMode(String str, int i, long j) {
        this.value = j;
    }
}
