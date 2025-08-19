package com.bytedance.android.live.effect.sticker.ui.stickerdialogv2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class StickerNormalTabDataSourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerNormalTabDataSourceType[] $VALUES;
    public static final StickerNormalTabDataSourceType Campaign;
    public static final StickerNormalTabDataSourceType Favorite;
    public static final StickerNormalTabDataSourceType Normal;

    public static EnumEntries<StickerNormalTabDataSourceType> getEntries() {
        return $ENTRIES;
    }

    public static StickerNormalTabDataSourceType[] values() {
        return (StickerNormalTabDataSourceType[]) $VALUES.clone();
    }

    static {
        StickerNormalTabDataSourceType stickerNormalTabDataSourceType = new StickerNormalTabDataSourceType("Normal", 0);
        Normal = stickerNormalTabDataSourceType;
        StickerNormalTabDataSourceType stickerNormalTabDataSourceType2 = new StickerNormalTabDataSourceType("Favorite", 1);
        Favorite = stickerNormalTabDataSourceType2;
        StickerNormalTabDataSourceType stickerNormalTabDataSourceType3 = new StickerNormalTabDataSourceType("Campaign", 2);
        Campaign = stickerNormalTabDataSourceType3;
        StickerNormalTabDataSourceType[] stickerNormalTabDataSourceTypeArr = {stickerNormalTabDataSourceType, stickerNormalTabDataSourceType2, stickerNormalTabDataSourceType3};
        $VALUES = stickerNormalTabDataSourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerNormalTabDataSourceTypeArr);
    }

    public static StickerNormalTabDataSourceType valueOf(String str) {
        return (StickerNormalTabDataSourceType) Enum.valueOf(StickerNormalTabDataSourceType.class, str);
    }

    public StickerNormalTabDataSourceType(String str, int i) {
    }
}
