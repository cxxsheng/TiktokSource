package com.bytedance.android.ec.adapter.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class ECLiveMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECLiveMode[] $VALUES;
    public static final ECLiveMode AUDIO;
    public static final ECLiveMode MEDIA;
    public static final ECLiveMode OFFICIAL_ACTIVITY;
    public static final ECLiveMode SCREEN_RECORD;
    public static final ECLiveMode THIRD_PARTY;
    public static final ECLiveMode UNDEFINED;
    public static final ECLiveMode VIDEO;
    public final boolean isStreamingBackground;
    public final boolean isUsingCamera = false;
    public final String logStreamingType;

    public static EnumEntries<ECLiveMode> getEntries() {
        return $ENTRIES;
    }

    public final String getLogStreamingType() {
        return this.logStreamingType;
    }

    public final boolean isStreamingBackground() {
        return this.isStreamingBackground;
    }

    public final boolean isUsingCamera() {
        return this.isUsingCamera;
    }

    public static ECLiveMode[] values() {
        return (ECLiveMode[]) $VALUES.clone();
    }

    static {
        ECLiveMode eCLiveMode = new ECLiveMode("VIDEO", 0, "general", false);
        VIDEO = eCLiveMode;
        ECLiveMode eCLiveMode2 = new ECLiveMode("AUDIO", 1, "general", false);
        AUDIO = eCLiveMode2;
        ECLiveMode eCLiveMode3 = new ECLiveMode("THIRD_PARTY", 2, "thirdparty", false);
        THIRD_PARTY = eCLiveMode3;
        ECLiveMode eCLiveMode4 = new ECLiveMode("SCREEN_RECORD", 3, "game", false);
        SCREEN_RECORD = eCLiveMode4;
        ECLiveMode eCLiveMode5 = new ECLiveMode("MEDIA", 4, "media", true);
        MEDIA = eCLiveMode5;
        ECLiveMode eCLiveMode6 = new ECLiveMode("OFFICIAL_ACTIVITY", 5, "official_activity", false);
        OFFICIAL_ACTIVITY = eCLiveMode6;
        ECLiveMode eCLiveMode7 = new ECLiveMode("UNDEFINED", 6, "undefined", false);
        UNDEFINED = eCLiveMode7;
        ECLiveMode[] eCLiveModeArr = {eCLiveMode, eCLiveMode2, eCLiveMode3, eCLiveMode4, eCLiveMode5, eCLiveMode6, eCLiveMode7};
        $VALUES = eCLiveModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCLiveModeArr);
    }

    public static ECLiveMode valueOf(String str) {
        return (ECLiveMode) Enum.valueOf(ECLiveMode.class, str);
    }

    public ECLiveMode(String str, int i, String str2, boolean z) {
        this.logStreamingType = str2;
        this.isStreamingBackground = z;
    }
}
