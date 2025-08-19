package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class RitTagUI implements Serializable {

    @SerializedName("background")
    public final RitTagUIBackground background;

    @SerializedName("ui_items")
    public final List<RitTagUIItem> uiItems;

    public static final class RitTagUIItem implements Serializable {

        @SerializedName("image")
        public final ECUrlModel image;

        @SerializedName("item_type")
        public final UIItemType itemType;

        @SerializedName("radius")
        public final float[] radius;

        @SerializedName("splitor")
        public final SplitItem split;

        @SerializedName("text")
        public final TextItem text;

        public static final class SplitItem implements Serializable {

            @SerializedName("color")
            public final String color;

            @SerializedName("splitor_style")
            public final SplitStyle splitStyle;

            public final String getColor() {
                return this.color;
            }

            public final SplitStyle getSplitStyle() {
                return this.splitStyle;
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            public static final class SplitStyle {
                public static final /* synthetic */ EnumEntries $ENTRIES;
                public static final /* synthetic */ SplitStyle[] $VALUES;

                @SerializedName("2")
                public static final SplitStyle DASH;

                @SerializedName("3")
                public static final SplitStyle DOT;

                @SerializedName("0")
                public static final SplitStyle NONE;

                @SerializedName(ProfileManager.VERSION)
                public static final SplitStyle STROKE;

                public static EnumEntries<SplitStyle> getEntries() {
                    return $ENTRIES;
                }

                public static SplitStyle[] values() {
                    return (SplitStyle[]) $VALUES.clone();
                }

                static {
                    SplitStyle splitStyle = new SplitStyle("NONE", 0);
                    NONE = splitStyle;
                    SplitStyle splitStyle2 = new SplitStyle("STROKE", 1);
                    STROKE = splitStyle2;
                    SplitStyle splitStyle3 = new SplitStyle("DASH", 2);
                    DASH = splitStyle3;
                    SplitStyle splitStyle4 = new SplitStyle("DOT", 3);
                    DOT = splitStyle4;
                    SplitStyle[] splitStyleArr = {splitStyle, splitStyle2, splitStyle3, splitStyle4};
                    $VALUES = splitStyleArr;
                    $ENTRIES = EnumEntriesKt.enumEntries(splitStyleArr);
                }

                public static SplitStyle valueOf(String str) {
                    return (SplitStyle) Enum.valueOf(SplitStyle.class, str);
                }

                public SplitStyle(String str, int i) {
                }
            }

            public SplitItem(SplitStyle splitStyle, String color) {
                Intrinsics.checkNotNullParameter(color, "color");
                this.splitStyle = splitStyle;
                this.color = color;
            }
        }

        public static final class TextItem implements Serializable {

            @SerializedName("padding")
            public final float[] padding;

            @SerializedName("text")
            public final String text;

            @SerializedName("text_bg_color")
            public final String textBgColor;

            @SerializedName("text_border_color")
            public final String textBorderColor;

            @SerializedName("text_color")
            public final String textColor;

            @SerializedName("weight")
            public final FontWeight weight;

            public final String getText() {
                return this.text;
            }

            public final String getTextBgColor() {
                return this.textBgColor;
            }

            public final String getTextBorderColor() {
                return this.textBorderColor;
            }

            public final String getTextColor() {
                return this.textColor;
            }

            public final FontWeight getWeight() {
                return this.weight;
            }

            public final Float bottomPadding() {
                float[] fArr = this.padding;
                if (fArr != null) {
                    return ArraysKt___ArraysKt.getOrNull(fArr, 2);
                }
                return null;
            }

            public final Float leftPadding() {
                float[] fArr = this.padding;
                if (fArr != null) {
                    return ArraysKt___ArraysKt.getOrNull(fArr, 3);
                }
                return null;
            }

            public final Float rightPadding() {
                float[] fArr = this.padding;
                if (fArr != null) {
                    return ArraysKt___ArraysKt.getOrNull(fArr, 1);
                }
                return null;
            }

            public final Float topPadding() {
                float[] fArr = this.padding;
                if (fArr != null) {
                    return ArraysKt___ArraysKt.getOrNull(fArr, 0);
                }
                return null;
            }

            public TextItem(String str, String str2, String str3, String str4, float[] fArr, FontWeight fontWeight) {
                this.text = str;
                this.textBgColor = str2;
                this.textBorderColor = str3;
                this.textColor = str4;
                this.padding = fArr;
                this.weight = fontWeight;
            }
        }

        public final ECUrlModel getImage() {
            return this.image;
        }

        public final UIItemType getItemType() {
            return this.itemType;
        }

        public final float[] getRadius() {
            return this.radius;
        }

        public final SplitItem getSplit() {
            return this.split;
        }

        public final TextItem getText() {
            return this.text;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class FontWeight {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ FontWeight[] $VALUES;

            @SerializedName(ProfileManager.VERSION)
            public static final FontWeight BOLD;

            @SerializedName("0")
            public static final FontWeight REGULAR;

            public static EnumEntries<FontWeight> getEntries() {
                return $ENTRIES;
            }

            public static FontWeight[] values() {
                return (FontWeight[]) $VALUES.clone();
            }

            static {
                FontWeight fontWeight = new FontWeight("REGULAR", 0);
                REGULAR = fontWeight;
                FontWeight fontWeight2 = new FontWeight("BOLD", 1);
                BOLD = fontWeight2;
                FontWeight[] fontWeightArr = {fontWeight, fontWeight2};
                $VALUES = fontWeightArr;
                $ENTRIES = EnumEntriesKt.enumEntries(fontWeightArr);
            }

            public static FontWeight valueOf(String str) {
                return (FontWeight) Enum.valueOf(FontWeight.class, str);
            }

            public FontWeight(String str, int i) {
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class UIItemType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ UIItemType[] $VALUES;

            @SerializedName(ProfileManager.VERSION)
            public static final UIItemType IMAGE;

            @SerializedName("2")
            public static final UIItemType SPLIT;

            @SerializedName("0")
            public static final UIItemType TEXT;

            public static EnumEntries<UIItemType> getEntries() {
                return $ENTRIES;
            }

            public static UIItemType[] values() {
                return (UIItemType[]) $VALUES.clone();
            }

            static {
                UIItemType uIItemType = new UIItemType("TEXT", 0);
                TEXT = uIItemType;
                UIItemType uIItemType2 = new UIItemType("IMAGE", 1);
                IMAGE = uIItemType2;
                UIItemType uIItemType3 = new UIItemType("SPLIT", 2);
                SPLIT = uIItemType3;
                UIItemType[] uIItemTypeArr = {uIItemType, uIItemType2, uIItemType3};
                $VALUES = uIItemTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(uIItemTypeArr);
            }

            public static UIItemType valueOf(String str) {
                return (UIItemType) Enum.valueOf(UIItemType.class, str);
            }

            public UIItemType(String str, int i) {
            }
        }

        public RitTagUIItem(UIItemType uIItemType, float[] fArr, TextItem textItem, SplitItem splitItem, ECUrlModel eCUrlModel) {
            this.itemType = uIItemType;
            this.radius = fArr;
            this.text = textItem;
            this.split = splitItem;
            this.image = eCUrlModel;
        }
    }

    public static final class RitTagUIBackground implements Serializable {

        @SerializedName("bg_color")
        public final String bgColor;

        @SerializedName("border_color")
        public final String borderColor;

        @SerializedName("height")
        public final Integer height;

        @SerializedName("padding")
        public final float[] padding;

        @SerializedName("radius")
        public final float[] radius;

        public final String getBgColor() {
            return this.bgColor;
        }

        public final String getBorderColor() {
            return this.borderColor;
        }

        public final Integer getHeight() {
            return this.height;
        }

        public final float[] getRadius() {
            return this.radius;
        }

        public final Float bottomPadding() {
            float[] fArr = this.padding;
            if (fArr != null) {
                return ArraysKt___ArraysKt.getOrNull(fArr, 2);
            }
            return null;
        }

        public final Float leftPadding() {
            float[] fArr = this.padding;
            if (fArr != null) {
                return ArraysKt___ArraysKt.getOrNull(fArr, 3);
            }
            return null;
        }

        public final Float rightPadding() {
            float[] fArr = this.padding;
            if (fArr != null) {
                return ArraysKt___ArraysKt.getOrNull(fArr, 1);
            }
            return null;
        }

        public final Float topPadding() {
            float[] fArr = this.padding;
            if (fArr != null) {
                return ArraysKt___ArraysKt.getOrNull(fArr, 0);
            }
            return null;
        }

        public RitTagUIBackground(String str, String str2, Integer num, float[] fArr, float[] fArr2) {
            this.bgColor = str;
            this.borderColor = str2;
            this.height = num;
            this.radius = fArr;
            this.padding = fArr2;
        }
    }

    public final RitTagUIBackground getBackground() {
        return this.background;
    }

    public final List<RitTagUIItem> getUiItems() {
        return this.uiItems;
    }

    public RitTagUI(RitTagUIBackground ritTagUIBackground, List<RitTagUIItem> list) {
        this.background = ritTagUIBackground;
        this.uiItems = list;
    }
}
