package com.bytedance.android.live.effect.sticker.ui.stickerdialogv2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class StickerLoadingStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerLoadingStatus[] $VALUES;
    public static final StickerLoadingStatus Error;
    public static final StickerLoadingStatus Loading;
    public static final StickerLoadingStatus Normal;

    public static EnumEntries<StickerLoadingStatus> getEntries() {
        return $ENTRIES;
    }

    public static StickerLoadingStatus[] values() {
        return (StickerLoadingStatus[]) $VALUES.clone();
    }

    static {
        StickerLoadingStatus stickerLoadingStatus = new StickerLoadingStatus("Normal", 0);
        Normal = stickerLoadingStatus;
        StickerLoadingStatus stickerLoadingStatus2 = new StickerLoadingStatus("Loading", 1);
        Loading = stickerLoadingStatus2;
        StickerLoadingStatus stickerLoadingStatus3 = new StickerLoadingStatus("Error", 2);
        Error = stickerLoadingStatus3;
        StickerLoadingStatus[] stickerLoadingStatusArr = {stickerLoadingStatus, stickerLoadingStatus2, stickerLoadingStatus3};
        $VALUES = stickerLoadingStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerLoadingStatusArr);
    }

    public static StickerLoadingStatus valueOf(String str) {
        return (StickerLoadingStatus) Enum.valueOf(StickerLoadingStatus.class, str);
    }

    public StickerLoadingStatus(String str, int i) {
    }
}
