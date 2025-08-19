package com.bytedance.android.live.effect.sticker.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class StickerPreviewStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerPreviewStatus[] $VALUES;
    public static final StickerPreviewStatus Downgrade;
    public static final StickerPreviewStatus None;
    public static final StickerPreviewStatus Preview;

    public static EnumEntries<StickerPreviewStatus> getEntries() {
        return $ENTRIES;
    }

    public static StickerPreviewStatus[] values() {
        return (StickerPreviewStatus[]) $VALUES.clone();
    }

    static {
        StickerPreviewStatus stickerPreviewStatus = new StickerPreviewStatus("None", 0);
        None = stickerPreviewStatus;
        StickerPreviewStatus stickerPreviewStatus2 = new StickerPreviewStatus("Downgrade", 1);
        Downgrade = stickerPreviewStatus2;
        StickerPreviewStatus stickerPreviewStatus3 = new StickerPreviewStatus("Preview", 2);
        Preview = stickerPreviewStatus3;
        StickerPreviewStatus[] stickerPreviewStatusArr = {stickerPreviewStatus, stickerPreviewStatus2, stickerPreviewStatus3};
        $VALUES = stickerPreviewStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerPreviewStatusArr);
    }

    public static StickerPreviewStatus valueOf(String str) {
        return (StickerPreviewStatus) Enum.valueOf(StickerPreviewStatus.class, str);
    }

    public StickerPreviewStatus(String str, int i) {
    }
}
