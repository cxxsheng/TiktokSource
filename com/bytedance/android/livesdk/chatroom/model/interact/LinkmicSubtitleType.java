package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LinkmicSubtitleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkmicSubtitleType[] $VALUES;
    public static final LinkmicSubtitleType Enlarged;
    public static final LinkmicSubtitleType Room;

    public static EnumEntries<LinkmicSubtitleType> getEntries() {
        return $ENTRIES;
    }

    public static LinkmicSubtitleType[] values() {
        return (LinkmicSubtitleType[]) $VALUES.clone();
    }

    static {
        LinkmicSubtitleType linkmicSubtitleType = new LinkmicSubtitleType("Room", 0);
        Room = linkmicSubtitleType;
        LinkmicSubtitleType linkmicSubtitleType2 = new LinkmicSubtitleType("Enlarged", 1);
        Enlarged = linkmicSubtitleType2;
        LinkmicSubtitleType[] linkmicSubtitleTypeArr = {linkmicSubtitleType, linkmicSubtitleType2};
        $VALUES = linkmicSubtitleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkmicSubtitleTypeArr);
    }

    public static LinkmicSubtitleType valueOf(String str) {
        return (LinkmicSubtitleType) Enum.valueOf(LinkmicSubtitleType.class, str);
    }

    public LinkmicSubtitleType(String str, int i) {
    }
}
