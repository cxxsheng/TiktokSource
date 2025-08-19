package com.bytedance.android.live.openplatform.api.utils.image;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class ImageTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageTag[] $VALUES;
    public static final ImageTag EXPLAIN_CARD_COVER;
    public static final ImageTag SMALL_CARD_IN;
    public static final ImageTag SMALL_CARD_OUT;
    public static final ImageTag SMALL_CARD_OUT_V2;
    public static final ImageTag SNOW_FLAKE;
    public static final ImageTag SPREAD_FLOWERS;
    public static final ImageTag UNKNOWN;
    public final int tagInt;

    public static EnumEntries<ImageTag> getEntries() {
        return $ENTRIES;
    }

    public final int getTagInt() {
        return this.tagInt;
    }

    public static ImageTag[] values() {
        return (ImageTag[]) $VALUES.clone();
    }

    static {
        ImageTag imageTag = new ImageTag("UNKNOWN", 0, 0);
        UNKNOWN = imageTag;
        ImageTag imageTag2 = new ImageTag("SNOW_FLAKE", 1, 1);
        SNOW_FLAKE = imageTag2;
        ImageTag imageTag3 = new ImageTag("SPREAD_FLOWERS", 2, 2);
        SPREAD_FLOWERS = imageTag3;
        ImageTag imageTag4 = new ImageTag("SMALL_CARD_OUT", 3, 3);
        SMALL_CARD_OUT = imageTag4;
        ImageTag imageTag5 = new ImageTag("SMALL_CARD_IN", 4, 4);
        SMALL_CARD_IN = imageTag5;
        ImageTag imageTag6 = new ImageTag("EXPLAIN_CARD_COVER", 5, 5);
        EXPLAIN_CARD_COVER = imageTag6;
        ImageTag imageTag7 = new ImageTag("SMALL_CARD_OUT_V2", 6, 6);
        SMALL_CARD_OUT_V2 = imageTag7;
        ImageTag[] imageTagArr = {imageTag, imageTag2, imageTag3, imageTag4, imageTag5, imageTag6, imageTag7};
        $VALUES = imageTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageTagArr);
    }

    public static ImageTag valueOf(String str) {
        return (ImageTag) Enum.valueOf(ImageTag.class, str);
    }

    public ImageTag(String str, int i, int i2) {
        this.tagInt = i2;
    }
}
