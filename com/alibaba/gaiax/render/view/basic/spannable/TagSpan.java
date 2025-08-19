package com.alibaba.gaiax.render.view.basic.spannable;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.render.view.basic.richtext.TagInfo;
import com.alibaba.gaiax.template.GXSize;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class TagSpan extends ReplacementSpan {
    public static final Companion Companion = new Companion();
    public final AnchorPoint align;
    public final Integer backgroundColor;
    public final float cornerRadiusPX;
    public final int height;
    public final int leftOffsetPX;
    public final int leftPaddingPX;
    public final int offset;
    public final int rightOffsetPX;
    public final int rightPaddingPX;
    public final Integer strokeColor;
    public final Float strokeWidthPX;

    public enum AnchorPoint {
        CENTER,
        BOTTOM,
        TOP
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AnchorPoint.values().length];
            $EnumSwitchMapping$0 = iArr;
            AnchorPoint anchorPoint = AnchorPoint.CENTER;
            iArr[anchorPoint.ordinal()] = 1;
            AnchorPoint anchorPoint2 = AnchorPoint.TOP;
            iArr[anchorPoint2.ordinal()] = 2;
            AnchorPoint anchorPoint3 = AnchorPoint.BOTTOM;
            iArr[anchorPoint3.ordinal()] = 3;
            int[] iArr2 = new int[AnchorPoint.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[anchorPoint.ordinal()] = 1;
            iArr2[anchorPoint2.ordinal()] = 2;
            iArr2[anchorPoint3.ordinal()] = 3;
        }
    }

    public static final class Companion {
        public final AnchorPoint getAnchorPoint(String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1383228885) {
                    if (iHashCode != -1364013995) {
                        if (iHashCode == 115029 && str.equals("top")) {
                            return AnchorPoint.TOP;
                        }
                    } else if (str.equals("center")) {
                        return AnchorPoint.CENTER;
                    }
                } else if (str.equals("bottom")) {
                    return AnchorPoint.BOTTOM;
                }
            }
            return AnchorPoint.CENTER;
        }

        public final boolean needBuildTagSpan(TagInfo tagInfo) {
            Float right_offset;
            Float right_padding;
            Float left_padding;
            String background_color;
            String stroke_color;
            Float stroke_width;
            if (tagInfo == null) {
                return false;
            }
            Float left_offset = tagInfo.getLeft_offset();
            if ((left_offset == null || left_offset.floatValue() <= 0.0f) && (((right_offset = tagInfo.getRight_offset()) == null || right_offset.floatValue() <= 0.0f) && (((right_padding = tagInfo.getRight_padding()) == null || right_padding.floatValue() <= 0.0f) && (((left_padding = tagInfo.getLeft_padding()) == null || left_padding.floatValue() <= 0.0f) && (((background_color = tagInfo.getBackground_color()) == null || background_color.length() == 0) && (((stroke_color = tagInfo.getStroke_color()) == null || stroke_color.length() == 0) && ((stroke_width = tagInfo.getStroke_width()) == null || stroke_width.floatValue() <= 0.0f))))))) {
                return false;
            }
            return true;
        }
    }

    public TagSpan(TagInfo tagInfo) {
        int iDpToIntPx;
        int iDpToIntPx2;
        int iDpToIntPx3;
        int iDpToIntPx4;
        int iDpToIntPx5;
        Float fValueOf;
        float fDpToPx;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        Float height = tagInfo.getHeight();
        if (height != null) {
            iDpToIntPx = GXSize.Companion.dpToIntPx(height.floatValue());
        } else {
            iDpToIntPx = 0;
        }
        this.height = iDpToIntPx;
        this.align = Companion.getAnchorPoint(tagInfo.getAlign());
        Float offset = tagInfo.getOffset();
        if (offset != null) {
            iDpToIntPx2 = GXSize.Companion.dpToIntPx(offset.floatValue());
        } else {
            iDpToIntPx2 = 0;
        }
        this.offset = iDpToIntPx2;
        Float left_offset = tagInfo.getLeft_offset();
        if (left_offset != null) {
            iDpToIntPx3 = GXSize.Companion.dpToIntPx(left_offset.floatValue());
        } else {
            iDpToIntPx3 = 0;
        }
        this.leftOffsetPX = iDpToIntPx3;
        Float right_offset = tagInfo.getRight_offset();
        if (right_offset != null) {
            iDpToIntPx4 = GXSize.Companion.dpToIntPx(right_offset.floatValue());
        } else {
            iDpToIntPx4 = 0;
        }
        this.rightOffsetPX = iDpToIntPx4;
        Float left_padding = tagInfo.getLeft_padding();
        if (left_padding != null) {
            iDpToIntPx5 = GXSize.Companion.dpToIntPx(left_padding.floatValue());
        } else {
            iDpToIntPx5 = 0;
        }
        this.leftPaddingPX = iDpToIntPx5;
        Float right_padding = tagInfo.getRight_padding();
        this.rightPaddingPX = right_padding != null ? GXSize.Companion.dpToIntPx(right_padding.floatValue()) : 0;
        Float stroke_width = tagInfo.getStroke_width();
        if (stroke_width != null) {
            fValueOf = Float.valueOf(GXSize.Companion.dpToPx(stroke_width.floatValue()));
        } else {
            fValueOf = null;
        }
        this.strokeWidthPX = fValueOf;
        Float corner_radius = tagInfo.getCorner_radius();
        if (corner_radius != null) {
            fDpToPx = GXSize.Companion.dpToPx(corner_radius.floatValue());
        } else {
            fDpToPx = 0.0f;
        }
        this.cornerRadiusPX = fDpToPx;
        String background_color = tagInfo.getBackground_color();
        if (background_color != null) {
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(background_color));
        } else {
            numValueOf = null;
        }
        this.backgroundColor = numValueOf;
        String stroke_color = tagInfo.getStroke_color();
        this.strokeColor = stroke_color != null ? Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(stroke_color)) : null;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        return ((int) paint.measureText(charSequence, i, i2)) + this.leftOffsetPX + this.rightOffsetPX + this.leftPaddingPX + this.rightPaddingPX;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x010a  */
    @Override // android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r21, java.lang.CharSequence r22, int r23, int r24, float r25, int r26, int r27, int r28, android.graphics.Paint r29) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.render.view.basic.spannable.TagSpan.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
    }
}
