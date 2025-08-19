package com.bytedance.android.live.videocapture.control;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class VideoCaptureType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoCaptureType[] $VALUES;
    public static final VideoCaptureType BYTE_CAST_SINK_CAPTURE;
    public static final VideoCaptureType LIVE_VIDEO_CAPTURE;

    public static EnumEntries<VideoCaptureType> getEntries() {
        return $ENTRIES;
    }

    public static VideoCaptureType[] values() {
        return (VideoCaptureType[]) $VALUES.clone();
    }

    static {
        VideoCaptureType videoCaptureType = new VideoCaptureType("LIVE_VIDEO_CAPTURE", 0);
        LIVE_VIDEO_CAPTURE = videoCaptureType;
        VideoCaptureType videoCaptureType2 = new VideoCaptureType("BYTE_CAST_SINK_CAPTURE", 1);
        BYTE_CAST_SINK_CAPTURE = videoCaptureType2;
        VideoCaptureType[] videoCaptureTypeArr = {videoCaptureType, videoCaptureType2};
        $VALUES = videoCaptureTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoCaptureTypeArr);
    }

    public static VideoCaptureType valueOf(String str) {
        return (VideoCaptureType) Enum.valueOf(VideoCaptureType.class, str);
    }

    public VideoCaptureType(String str, int i) {
    }
}
