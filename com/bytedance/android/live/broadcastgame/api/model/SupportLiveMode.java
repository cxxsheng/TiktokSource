package com.bytedance.android.live.broadcastgame.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class SupportLiveMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SupportLiveMode[] $VALUES;
    public static final SupportLiveMode AUDIO;
    public static final SupportLiveMode MEDIA;
    public static final SupportLiveMode OBS;
    public static final SupportLiveMode SCREEN_RECORD;
    public static final SupportLiveMode UNKNOWN;
    public static final SupportLiveMode VIDEO;
    public final int value;

    public static EnumEntries<SupportLiveMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SupportLiveMode[] values() {
        return (SupportLiveMode[]) $VALUES.clone();
    }

    static {
        SupportLiveMode supportLiveMode = new SupportLiveMode("UNKNOWN", 0, -1);
        UNKNOWN = supportLiveMode;
        SupportLiveMode supportLiveMode2 = new SupportLiveMode("VIDEO", 1, 0);
        VIDEO = supportLiveMode2;
        SupportLiveMode supportLiveMode3 = new SupportLiveMode("OBS", 2, 1);
        OBS = supportLiveMode3;
        SupportLiveMode supportLiveMode4 = new SupportLiveMode("MEDIA", 3, 2);
        MEDIA = supportLiveMode4;
        SupportLiveMode supportLiveMode5 = new SupportLiveMode("AUDIO", 4, 3);
        AUDIO = supportLiveMode5;
        SupportLiveMode supportLiveMode6 = new SupportLiveMode("SCREEN_RECORD", 5, 4);
        SCREEN_RECORD = supportLiveMode6;
        SupportLiveMode[] supportLiveModeArr = {supportLiveMode, supportLiveMode2, supportLiveMode3, supportLiveMode4, supportLiveMode5, supportLiveMode6};
        $VALUES = supportLiveModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(supportLiveModeArr);
    }

    public static SupportLiveMode valueOf(String str) {
        return (SupportLiveMode) Enum.valueOf(SupportLiveMode.class, str);
    }

    public SupportLiveMode(String str, int i, int i2) {
        this.value = i2;
    }
}
