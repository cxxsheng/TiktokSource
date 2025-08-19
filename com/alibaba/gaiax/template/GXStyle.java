package com.alibaba.gaiax.template;

import X.C2283341EIv;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.template.utils.GXTemplateUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXStyle {
    public static final Companion Companion = new Companion();
    public final GXBackdropFilter backdropFilter;
    public final GXColor backgroundColor;
    public final GXLinearColor backgroundImage;
    public final GXColor borderColor;
    public final GXRoundedCorner borderRadius;
    public final GXSize borderWidth;
    public final GXBoxShadow boxShadow;
    public final Integer display;
    public final Boolean fitContent;
    public final GXColor fontColor;
    public final Typeface fontFamily;
    public final GXSize fontLineHeight;
    public final Integer fontLines;
    public final GXSize fontSize;
    public final Integer fontTextAlign;
    public final Integer fontTextDecoration;
    public final TextUtils.TruncateAt fontTextOverflow;
    public final Typeface fontWeight;
    public final Integer hidden;
    public final GXMode mode;
    public final Float opacity;
    public final Boolean overflow;
    public final C2283341EIv<GXSize> padding;

    private Object[] getObjects() {
        return new Object[]{this.fontSize, this.fontFamily, this.fontWeight, this.fontLines, this.fontColor, this.fontTextOverflow, this.fontTextAlign, this.backgroundColor, this.backgroundImage, this.opacity, this.overflow, this.display, this.hidden, this.padding, this.borderWidth, this.borderColor, this.borderRadius, this.fontLineHeight, this.fontTextDecoration, this.mode, this.boxShadow, this.backdropFilter, this.fitContent};
    }

    public final GXStyle copy(GXSize gXSize, Typeface typeface, Typeface typeface2, Integer num, GXColor gXColor, TextUtils.TruncateAt truncateAt, Integer num2, GXColor gXColor2, GXLinearColor gXLinearColor, Float f, Boolean bool, Integer num3, Integer num4, C2283341EIv<GXSize> c2283341EIv, GXSize gXSize2, GXColor gXColor3, GXRoundedCorner gXRoundedCorner, GXSize gXSize3, Integer num5, GXMode gXMode, GXBoxShadow gXBoxShadow, GXBackdropFilter gXBackdropFilter, Boolean bool2) {
        return new GXStyle(gXSize, typeface, typeface2, num, gXColor, truncateAt, num2, gXColor2, gXLinearColor, f, bool, num3, num4, c2283341EIv, gXSize2, gXColor3, gXRoundedCorner, gXSize3, num5, gXMode, gXBoxShadow, gXBackdropFilter, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GXStyle) {
            return CheckNpe.checkEqual(((GXStyle) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GXStyle:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final GXBackdropFilter getBackdropFilter() {
        return this.backdropFilter;
    }

    public final GXColor getBackgroundColor() {
        return this.backgroundColor;
    }

    public final GXLinearColor getBackgroundImage() {
        return this.backgroundImage;
    }

    public final GXColor getBorderColor() {
        return this.borderColor;
    }

    public final GXRoundedCorner getBorderRadius() {
        return this.borderRadius;
    }

    public final GXSize getBorderWidth() {
        return this.borderWidth;
    }

    public final GXBoxShadow getBoxShadow() {
        return this.boxShadow;
    }

    public final Integer getDisplay() {
        return this.display;
    }

    public final Boolean getFitContent() {
        return this.fitContent;
    }

    public final GXColor getFontColor() {
        return this.fontColor;
    }

    public final Typeface getFontFamily() {
        return this.fontFamily;
    }

    public final GXSize getFontLineHeight() {
        return this.fontLineHeight;
    }

    public final Integer getFontLines() {
        return this.fontLines;
    }

    public final GXSize getFontSize() {
        return this.fontSize;
    }

    public final Integer getFontTextAlign() {
        return this.fontTextAlign;
    }

    public final Integer getFontTextDecoration() {
        return this.fontTextDecoration;
    }

    public final TextUtils.TruncateAt getFontTextOverflow() {
        return this.fontTextOverflow;
    }

    public final Typeface getFontWeight() {
        return this.fontWeight;
    }

    public final Integer getHidden() {
        return this.hidden;
    }

    public final GXMode getMode() {
        return this.mode;
    }

    public final Float getOpacity() {
        return this.opacity;
    }

    public final Boolean getOverflow() {
        return this.overflow;
    }

    public final C2283341EIv<GXSize> getPadding() {
        return this.padding;
    }

    public GXStyle() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final boolean isEmptyStyle() {
        if (this.backgroundColor == null && this.backgroundImage == null && this.opacity == null && this.backdropFilter == null && this.overflow == null && this.borderWidth == null && this.borderColor == null && this.borderRadius == null && this.boxShadow == null) {
            return true;
        }
        return false;
    }

    public final boolean isInvisible() {
        Integer num = this.display;
        if (num == null || num.intValue() != 4) {
            Integer num2 = this.display;
            if (num2 == null || num2.intValue() != 8) {
                Integer num3 = this.hidden;
                if (num3 != null && num3.intValue() == 4) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean isEmpty() {
        if (this.fontSize == null && this.fontFamily == null && this.fontWeight == null && this.fontLines == null && this.fontColor == null && this.fontTextOverflow == null && this.fontTextAlign == null && this.backgroundColor == null && this.backgroundImage == null && this.opacity == null && this.overflow == null && this.display == null && this.hidden == null && this.padding == null && this.borderWidth == null && this.borderColor == null && this.borderRadius == null && this.fontLineHeight == null && this.fontTextDecoration == null && this.mode == null && this.fitContent == null && this.boxShadow == null) {
            return true;
        }
        return false;
    }

    public static final class Companion {
        public final GXStyle create(JSONObject css) {
            Intrinsics.checkNotNullParameter(css, "css");
            if (css.length() <= 0) {
                return new GXStyle(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            }
            GXStyleConvert companion = GXStyleConvert.Companion.getInstance();
            GXSize gXSizeFont = companion.font(css);
            Typeface typefaceFontFamily = companion.fontFamily(css);
            Typeface typefaceFontWeight = companion.fontWeight(css);
            Integer numFontLines = companion.fontLines(css);
            GXColor gXColorFontColor = companion.fontColor(css);
            TextUtils.TruncateAt truncateAtFontTextOverflow = companion.fontTextOverflow(css);
            Integer numFontTextAlign = companion.fontTextAlign(css);
            GXColor gXColorBackgroundColor = companion.backgroundColor(css);
            GXLinearColor gXLinearColorBackgroundImage = companion.backgroundImage(css);
            GXMode gXModeMode = companion.mode(css);
            return new GXStyle(gXSizeFont, typefaceFontFamily, typefaceFontWeight, numFontLines, gXColorFontColor, truncateAtFontTextOverflow, numFontTextAlign, gXColorBackgroundColor, gXLinearColorBackgroundImage, companion.opacity(css), companion.overflow(css), companion.display(css), companion.hidden(css), companion.padding(css), companion.borderWidth(css), companion.borderColor(css), companion.borderRadius(css), companion.fontLineHeight(css), companion.textDecoration(css), gXModeMode, companion.boxShadow(css), companion.backdropFilter(css), companion.fitContent(css));
        }

        public final GXStyle createByExtend(JSONObject css) {
            Boolean boolFitContent;
            Intrinsics.checkNotNullParameter(css, "css");
            if (css.length() <= 0) {
                return new GXStyle(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            }
            GXStyleConvert companion = GXStyleConvert.Companion.getInstance();
            GXSize gXSizeFont = companion.font(css);
            Typeface typefaceFontFamily = companion.fontFamily(css);
            Typeface typefaceFontWeight = companion.fontWeight(css);
            Integer numFontLines = companion.fontLines(css);
            GXColor gXColorFontColor = companion.fontColor(css);
            TextUtils.TruncateAt truncateAtFontTextOverflow = companion.fontTextOverflow(css);
            Integer numFontTextAlign = companion.fontTextAlign(css);
            GXColor gXColorBackgroundColor = companion.backgroundColor(css);
            GXLinearColor gXLinearColorBackgroundImage = companion.backgroundImage(css);
            GXMode gXModeMode = companion.mode(css);
            Float fOpacity = companion.opacity(css);
            GXRoundedCorner gXRoundedCornerBorderRadius = companion.borderRadius(css);
            Boolean boolOverflow = companion.overflow(css);
            Integer numDisplay = companion.display(css);
            Integer numHidden = companion.hidden(css);
            C2283341EIv<GXSize> c2283341EIvPadding = companion.padding(css);
            GXSize gXSizeBorderWidth = companion.borderWidth(css);
            GXColor gXColorBorderColor = companion.borderColor(css);
            GXSize gXSizeFontLineHeight = companion.fontLineHeight(css);
            Integer numTextDecoration = companion.textDecoration(css);
            GXBoxShadow gXBoxShadowBoxShadow = companion.boxShadow(css);
            GXBackdropFilter gXBackdropFilterBackdropFilter = companion.backdropFilter(css);
            GXRegisterCenter.GXIExtensionCompatibility extensionCompatibility$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionCompatibility$GaiaX();
            if (extensionCompatibility$GaiaX != null && extensionCompatibility$GaiaX.isCompatibilityDataBindingFitContent()) {
                boolFitContent = companion.fitContent(css);
            } else {
                boolFitContent = null;
            }
            return new GXStyle(gXSizeFont, typefaceFontFamily, typefaceFontWeight, numFontLines, gXColorFontColor, truncateAtFontTextOverflow, numFontTextAlign, gXColorBackgroundColor, gXLinearColorBackgroundImage, fOpacity, boolOverflow, numDisplay, numHidden, c2283341EIvPadding, gXSizeBorderWidth, gXColorBorderColor, gXRoundedCornerBorderRadius, gXSizeFontLineHeight, numTextDecoration, gXModeMode, gXBoxShadowBoxShadow, gXBackdropFilterBackdropFilter, boolFitContent);
        }

        public final GXStyle create(GXStyle lowPriorityStyle, GXStyle heightPriorityStyle) {
            Boolean fitContent;
            Intrinsics.checkNotNullParameter(lowPriorityStyle, "lowPriorityStyle");
            Intrinsics.checkNotNullParameter(heightPriorityStyle, "heightPriorityStyle");
            GXSize fontSize = heightPriorityStyle.getFontSize();
            if (fontSize == null) {
                fontSize = lowPriorityStyle.getFontSize();
            }
            Typeface fontFamily = heightPriorityStyle.getFontFamily();
            if (fontFamily == null) {
                fontFamily = lowPriorityStyle.getFontFamily();
            }
            Typeface fontWeight = heightPriorityStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = lowPriorityStyle.getFontWeight();
            }
            Integer fontLines = heightPriorityStyle.getFontLines();
            if (fontLines == null) {
                fontLines = lowPriorityStyle.getFontLines();
            }
            GXColor fontColor = heightPriorityStyle.getFontColor();
            if (fontColor == null) {
                fontColor = lowPriorityStyle.getFontColor();
            }
            TextUtils.TruncateAt fontTextOverflow = heightPriorityStyle.getFontTextOverflow();
            if (fontTextOverflow == null) {
                fontTextOverflow = lowPriorityStyle.getFontTextOverflow();
            }
            Integer fontTextAlign = heightPriorityStyle.getFontTextAlign();
            if (fontTextAlign == null) {
                fontTextAlign = lowPriorityStyle.getFontTextAlign();
            }
            GXColor backgroundColor = heightPriorityStyle.getBackgroundColor();
            if (backgroundColor == null) {
                backgroundColor = lowPriorityStyle.getBackgroundColor();
            }
            GXLinearColor backgroundImage = heightPriorityStyle.getBackgroundImage();
            if (backgroundImage == null) {
                backgroundImage = lowPriorityStyle.getBackgroundImage();
            }
            GXMode mode = heightPriorityStyle.getMode();
            if (mode == null) {
                mode = lowPriorityStyle.getMode();
            }
            Float opacity = heightPriorityStyle.getOpacity();
            if (opacity == null) {
                opacity = lowPriorityStyle.getOpacity();
            }
            Boolean overflow = heightPriorityStyle.getOverflow();
            if (overflow == null) {
                overflow = lowPriorityStyle.getOverflow();
            }
            Integer display = heightPriorityStyle.getDisplay();
            if (display == null) {
                display = lowPriorityStyle.getDisplay();
            }
            Integer hidden = heightPriorityStyle.getHidden();
            if (hidden == null) {
                hidden = lowPriorityStyle.getHidden();
            }
            C2283341EIv<GXSize> c2283341EIvCreateRectGXSizeByPriority = GXTemplateUtils.INSTANCE.createRectGXSizeByPriority(heightPriorityStyle.getPadding(), lowPriorityStyle.getPadding());
            GXSize borderWidth = heightPriorityStyle.getBorderWidth();
            if (borderWidth == null) {
                borderWidth = lowPriorityStyle.getBorderWidth();
            }
            GXColor borderColor = heightPriorityStyle.getBorderColor();
            if (borderColor == null) {
                borderColor = lowPriorityStyle.getBorderColor();
            }
            GXSize fontLineHeight = heightPriorityStyle.getFontLineHeight();
            if (fontLineHeight == null) {
                fontLineHeight = lowPriorityStyle.getFontLineHeight();
            }
            Integer fontTextDecoration = heightPriorityStyle.getFontTextDecoration();
            if (fontTextDecoration == null) {
                fontTextDecoration = lowPriorityStyle.getFontTextDecoration();
            }
            GXRoundedCorner borderRadius = heightPriorityStyle.getBorderRadius();
            if (borderRadius == null) {
                borderRadius = lowPriorityStyle.getBorderRadius();
            }
            GXBoxShadow boxShadow = heightPriorityStyle.getBoxShadow();
            if (boxShadow == null) {
                boxShadow = lowPriorityStyle.getBoxShadow();
            }
            GXBackdropFilter backdropFilter = heightPriorityStyle.getBackdropFilter();
            if (backdropFilter == null) {
                backdropFilter = lowPriorityStyle.getBackdropFilter();
            }
            GXRegisterCenter.GXIExtensionCompatibility extensionCompatibility$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionCompatibility$GaiaX();
            if (extensionCompatibility$GaiaX != null && extensionCompatibility$GaiaX.isCompatibilityDataBindingFitContent()) {
                if ((Intrinsics.areEqual(lowPriorityStyle.getFitContent(), Boolean.TRUE) && Intrinsics.areEqual(heightPriorityStyle.getFitContent(), Boolean.FALSE)) || (fitContent = heightPriorityStyle.getFitContent()) == null) {
                    fitContent = lowPriorityStyle.getFitContent();
                }
            } else {
                fitContent = heightPriorityStyle.getFitContent();
                if (fitContent == null) {
                    fitContent = lowPriorityStyle.getFitContent();
                }
            }
            return new GXStyle(fontSize, fontFamily, fontWeight, fontLines, fontColor, fontTextOverflow, fontTextAlign, backgroundColor, backgroundImage, opacity, overflow, display, hidden, c2283341EIvCreateRectGXSizeByPriority, borderWidth, borderColor, borderRadius, fontLineHeight, fontTextDecoration, mode, boxShadow, backdropFilter, fitContent);
        }
    }

    public GXStyle(GXSize gXSize, Typeface typeface, Typeface typeface2, Integer num, GXColor gXColor, TextUtils.TruncateAt truncateAt, Integer num2, GXColor gXColor2, GXLinearColor gXLinearColor, Float f, Boolean bool, Integer num3, Integer num4, C2283341EIv<GXSize> c2283341EIv, GXSize gXSize2, GXColor gXColor3, GXRoundedCorner gXRoundedCorner, GXSize gXSize3, Integer num5, GXMode gXMode, GXBoxShadow gXBoxShadow, GXBackdropFilter gXBackdropFilter, Boolean bool2) {
        this.fontSize = gXSize;
        this.fontFamily = typeface;
        this.fontWeight = typeface2;
        this.fontLines = num;
        this.fontColor = gXColor;
        this.fontTextOverflow = truncateAt;
        this.fontTextAlign = num2;
        this.backgroundColor = gXColor2;
        this.backgroundImage = gXLinearColor;
        this.opacity = f;
        this.overflow = bool;
        this.display = num3;
        this.hidden = num4;
        this.padding = c2283341EIv;
        this.borderWidth = gXSize2;
        this.borderColor = gXColor3;
        this.borderRadius = gXRoundedCorner;
        this.fontLineHeight = gXSize3;
        this.fontTextDecoration = num5;
        this.mode = gXMode;
        this.boxShadow = gXBoxShadow;
        this.backdropFilter = gXBackdropFilter;
        this.fitContent = bool2;
    }
}
