package com.bytedance.android.live.broadcastgame.opengame.runtime;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LaunchMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LaunchMode[] $VALUES;
    public static final LaunchMode FROM_DEBUG;
    public static final LaunchMode FROM_PANEL;
    public static final LaunchMode FROM_PREVIEW;

    public static EnumEntries<LaunchMode> getEntries() {
        return $ENTRIES;
    }

    public static LaunchMode[] values() {
        return (LaunchMode[]) $VALUES.clone();
    }

    static {
        LaunchMode launchMode = new LaunchMode("FROM_PANEL", 0);
        FROM_PANEL = launchMode;
        LaunchMode launchMode2 = new LaunchMode("FROM_DEBUG", 1);
        FROM_DEBUG = launchMode2;
        LaunchMode launchMode3 = new LaunchMode("FROM_PREVIEW", 2);
        FROM_PREVIEW = launchMode3;
        LaunchMode[] launchModeArr = {launchMode, launchMode2, launchMode3};
        $VALUES = launchModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(launchModeArr);
    }

    public static LaunchMode valueOf(String str) {
        return (LaunchMode) Enum.valueOf(LaunchMode.class, str);
    }

    public LaunchMode(String str, int i) {
    }
}
