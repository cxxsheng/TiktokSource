package com.bytedance.android.livesdk.interactivity.service.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class UploadMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UploadMode[] $VALUES;
    public static final UploadMode IMMEDIATE;
    public static final UploadMode LOOP;
    public static final UploadMode ROOM_QUIT;
    public static final UploadMode TIMER;
    public final String mode;

    public static EnumEntries<UploadMode> getEntries() {
        return $ENTRIES;
    }

    public final String getMode() {
        return this.mode;
    }

    public static UploadMode[] values() {
        return (UploadMode[]) $VALUES.clone();
    }

    static {
        UploadMode uploadMode = new UploadMode("ROOM_QUIT", 0, "quit");
        ROOM_QUIT = uploadMode;
        UploadMode uploadMode2 = new UploadMode("LOOP", 1, "loop");
        LOOP = uploadMode2;
        UploadMode uploadMode3 = new UploadMode("TIMER", 2, "timer");
        TIMER = uploadMode3;
        UploadMode uploadMode4 = new UploadMode("IMMEDIATE", 3, "immediate");
        IMMEDIATE = uploadMode4;
        UploadMode[] uploadModeArr = {uploadMode, uploadMode2, uploadMode3, uploadMode4};
        $VALUES = uploadModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uploadModeArr);
    }

    public static UploadMode valueOf(String str) {
        return (UploadMode) Enum.valueOf(UploadMode.class, str);
    }

    public UploadMode(String str, int i, String str2) {
        this.mode = str2;
    }
}
