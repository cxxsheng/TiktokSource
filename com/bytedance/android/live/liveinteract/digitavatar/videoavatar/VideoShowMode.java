package com.bytedance.android.live.liveinteract.digitavatar.videoavatar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class VideoShowMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoShowMode[] $VALUES;
    public static final VideoShowMode AUDIO;
    public static final VideoShowMode DIGIT_AVATAR;
    public static final VideoShowMode VIDEO;
    public int source;
    public final int type;

    public VideoShowMode() {
        throw null;
    }

    public static EnumEntries<VideoShowMode> getEntries() {
        return $ENTRIES;
    }

    public final int getSource() {
        return this.source;
    }

    public final int getType() {
        return this.type;
    }

    public static VideoShowMode[] values() {
        return (VideoShowMode[]) $VALUES.clone();
    }

    static {
        VideoShowMode videoShowMode = new VideoShowMode("VIDEO", 0, 1, 0, 2, null);
        VIDEO = videoShowMode;
        VideoShowMode videoShowMode2 = new VideoShowMode("AUDIO", 1, 2, 0, 2, null);
        AUDIO = videoShowMode2;
        VideoShowMode videoShowMode3 = new VideoShowMode("DIGIT_AVATAR", 2, 3, 0, 2, null);
        DIGIT_AVATAR = videoShowMode3;
        VideoShowMode[] videoShowModeArr = {videoShowMode, videoShowMode2, videoShowMode3};
        $VALUES = videoShowModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoShowModeArr);
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public static VideoShowMode valueOf(String str) {
        return (VideoShowMode) Enum.valueOf(VideoShowMode.class, str);
    }

    public VideoShowMode(String str, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        i3 = (i4 & 2) != 0 ? 0 : i3;
        this.type = i2;
        this.source = i3;
    }
}
