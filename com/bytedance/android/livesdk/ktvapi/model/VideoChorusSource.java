package com.bytedance.android.livesdk.ktvapi.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class VideoChorusSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoChorusSource[] $VALUES;
    public static final VideoChorusSource LINK_ICON;
    public static final VideoChorusSource PK_ICON;
    public static final VideoChorusSource UNKNOWN;
    public final String value;

    public static EnumEntries<VideoChorusSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static VideoChorusSource[] values() {
        return (VideoChorusSource[]) $VALUES.clone();
    }

    static {
        VideoChorusSource videoChorusSource = new VideoChorusSource("UNKNOWN", 0, "unknown");
        UNKNOWN = videoChorusSource;
        VideoChorusSource videoChorusSource2 = new VideoChorusSource("LINK_ICON", 1, "link_icon");
        LINK_ICON = videoChorusSource2;
        VideoChorusSource videoChorusSource3 = new VideoChorusSource("PK_ICON", 2, "pk_icon");
        PK_ICON = videoChorusSource3;
        VideoChorusSource[] videoChorusSourceArr = {videoChorusSource, videoChorusSource2, videoChorusSource3};
        $VALUES = videoChorusSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoChorusSourceArr);
    }

    public static VideoChorusSource valueOf(String str) {
        return (VideoChorusSource) Enum.valueOf(VideoChorusSource.class, str);
    }

    public VideoChorusSource(String str, int i, String str2) {
        this.value = str2;
    }
}
