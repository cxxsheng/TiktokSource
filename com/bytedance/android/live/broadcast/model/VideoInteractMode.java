package com.bytedance.android.live.broadcast.model;

import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class VideoInteractMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoInteractMode[] $VALUES;
    public static final VideoInteractMode CHATROOM;
    public static final VideoInteractMode KTV;
    public static final VideoInteractMode NONE;
    public final int labelID;
    public final int linkMicScene;
    public final int order;

    public static EnumEntries<VideoInteractMode> getEntries() {
        return $ENTRIES;
    }

    public final int getLabelID() {
        return this.labelID;
    }

    public final int getLinkMicScene() {
        return this.linkMicScene;
    }

    public final int getOrder() {
        return this.order;
    }

    public static VideoInteractMode[] values() {
        return (VideoInteractMode[]) $VALUES.clone();
    }

    static {
        VideoInteractMode videoInteractMode = new VideoInteractMode("NONE", 0, 0, R.string.__res_0x7f11ab27, 0);
        NONE = videoInteractMode;
        VideoInteractMode videoInteractMode2 = new VideoInteractMode("CHATROOM", 1, 8, R.string.__res_0x7f11b24a, 1);
        CHATROOM = videoInteractMode2;
        VideoInteractMode videoInteractMode3 = new VideoInteractMode("KTV", 2, 8, R.string.__res_0x7f119eb9, 2);
        KTV = videoInteractMode3;
        VideoInteractMode[] videoInteractModeArr = {videoInteractMode, videoInteractMode2, videoInteractMode3};
        $VALUES = videoInteractModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoInteractModeArr);
    }

    public static VideoInteractMode valueOf(String str) {
        return (VideoInteractMode) Enum.valueOf(VideoInteractMode.class, str);
    }

    public VideoInteractMode(String str, int i, int i2, int i3, int i4) {
        this.linkMicScene = i2;
        this.labelID = i3;
        this.order = i4;
    }
}
