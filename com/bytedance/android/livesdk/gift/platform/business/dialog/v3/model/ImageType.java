package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ImageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageType[] $VALUES;
    public static final ImageType BitMap;
    public static final ImageType DynamicImage;
    public static final ImageType ImageModel;

    public static EnumEntries<ImageType> getEntries() {
        return $ENTRIES;
    }

    public static ImageType[] values() {
        return (ImageType[]) $VALUES.clone();
    }

    static {
        ImageType imageType = new ImageType("BitMap", 0);
        BitMap = imageType;
        ImageType imageType2 = new ImageType("ImageModel", 1);
        ImageModel = imageType2;
        ImageType imageType3 = new ImageType("DynamicImage", 2);
        DynamicImage = imageType3;
        ImageType[] imageTypeArr = {imageType, imageType2, imageType3};
        $VALUES = imageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageTypeArr);
    }

    public static ImageType valueOf(String str) {
        return (ImageType) Enum.valueOf(ImageType.class, str);
    }

    public ImageType(String str, int i) {
    }
}
