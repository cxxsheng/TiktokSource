package com.bytedance.android.live.gift.tray;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class TrayMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrayMode[] $VALUES;
    public static final TrayMode AUDIO_GIFT;
    public static final TrayMode EQUAL_VIDEO_TALK;
    public static final TrayMode GAME;
    public static final TrayMode HOT_COMMENT;
    public static final TrayMode IDLE;
    public static final TrayMode MEDIA;
    public static final TrayMode MULTI_PK;
    public static final TrayMode PK;
    public static final TrayMode PLATFORM;
    public static final TrayMode VIDEO_CHORUS;
    public static final TrayMode VS_BAR;

    public static EnumEntries<TrayMode> getEntries() {
        return $ENTRIES;
    }

    public static TrayMode[] values() {
        return (TrayMode[]) $VALUES.clone();
    }

    static {
        TrayMode trayMode = new TrayMode("IDLE", 0);
        IDLE = trayMode;
        TrayMode trayMode2 = new TrayMode("AUDIO_GIFT", 1);
        AUDIO_GIFT = trayMode2;
        TrayMode trayMode3 = new TrayMode("MULTI_PK", 2);
        MULTI_PK = trayMode3;
        TrayMode trayMode4 = new TrayMode("EQUAL_VIDEO_TALK", 3);
        EQUAL_VIDEO_TALK = trayMode4;
        TrayMode trayMode5 = new TrayMode("PLATFORM", 4);
        PLATFORM = trayMode5;
        TrayMode trayMode6 = new TrayMode("GAME", 5);
        GAME = trayMode6;
        TrayMode trayMode7 = new TrayMode("MEDIA", 6);
        MEDIA = trayMode7;
        TrayMode trayMode8 = new TrayMode("PK", 7);
        PK = trayMode8;
        TrayMode trayMode9 = new TrayMode("HOT_COMMENT", 8);
        HOT_COMMENT = trayMode9;
        TrayMode trayMode10 = new TrayMode("VS_BAR", 9);
        VS_BAR = trayMode10;
        TrayMode trayMode11 = new TrayMode("VIDEO_CHORUS", 10);
        VIDEO_CHORUS = trayMode11;
        TrayMode[] trayModeArr = {trayMode, trayMode2, trayMode3, trayMode4, trayMode5, trayMode6, trayMode7, trayMode8, trayMode9, trayMode10, trayMode11};
        $VALUES = trayModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trayModeArr);
    }

    public static TrayMode valueOf(String str) {
        return (TrayMode) Enum.valueOf(TrayMode.class, str);
    }

    public TrayMode(String str, int i) {
    }
}
