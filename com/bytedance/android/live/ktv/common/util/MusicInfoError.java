package com.bytedance.android.live.ktv.common.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MusicInfoError {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicInfoError[] $VALUES;
    public static final MusicInfoError INVALID_AUDIO_ID;
    public static final MusicInfoError INVALID_DURATION;
    public static final MusicInfoError INVALID_ID;
    public static final MusicInfoError INVALID_TITLE;
    public static final MusicInfoError LYRICS_FILE_MUSSING;
    public static final MusicInfoError SONG_FILE_MISSING;
    public final int errorCode;
    public final String errorMsg;

    public static EnumEntries<MusicInfoError> getEntries() {
        return $ENTRIES;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public static MusicInfoError[] values() {
        return (MusicInfoError[]) $VALUES.clone();
    }

    static {
        MusicInfoError musicInfoError = new MusicInfoError("SONG_FILE_MISSING", 0, 1, "both full track and accompaniment track are empty");
        SONG_FILE_MISSING = musicInfoError;
        MusicInfoError musicInfoError2 = new MusicInfoError("LYRICS_FILE_MUSSING", 1, 2, "lyrics url list is empty");
        LYRICS_FILE_MUSSING = musicInfoError2;
        MusicInfoError musicInfoError3 = new MusicInfoError("INVALID_DURATION", 2, 3, "duration is illegal");
        INVALID_DURATION = musicInfoError3;
        MusicInfoError musicInfoError4 = new MusicInfoError("INVALID_ID", 3, 4, "id is illegal");
        INVALID_ID = musicInfoError4;
        MusicInfoError musicInfoError5 = new MusicInfoError("INVALID_TITLE", 4, 5, "title is empty");
        INVALID_TITLE = musicInfoError5;
        MusicInfoError musicInfoError6 = new MusicInfoError("INVALID_AUDIO_ID", 5, 6, "audio id is illegal");
        INVALID_AUDIO_ID = musicInfoError6;
        MusicInfoError[] musicInfoErrorArr = {musicInfoError, musicInfoError2, musicInfoError3, musicInfoError4, musicInfoError5, musicInfoError6};
        $VALUES = musicInfoErrorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicInfoErrorArr);
    }

    public static MusicInfoError valueOf(String str) {
        return (MusicInfoError) Enum.valueOf(MusicInfoError.class, str);
    }

    public MusicInfoError(String str, int i, int i2, String str2) {
        this.errorCode = i2;
        this.errorMsg = str2;
    }
}
