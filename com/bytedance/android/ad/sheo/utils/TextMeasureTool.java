package com.bytedance.android.ad.sheo.utils;

import android.content.Context;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes40.dex */
public final class TextMeasureTool {
    public static final Companion Companion = new Companion();
    public final Context context;

    public static final class Companion {
    }

    public final Context getContext() {
        return this.context;
    }

    public TextMeasureTool(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final float calculateTextHeightOneLine(Context context, float f, int i, float f2) {
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setStrokeWidth(((i * 100) - 400.0f) / 300.0f);
        textPaint.setTextSize(SHUtils.sp2Px(context, f));
        textPaint.setLetterSpacing(f2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return SHUtils.INSTANCE.px2dp(context, fontMetrics.bottom - fontMetrics.top);
    }

    private final float calculateTextWidth(Context context, String str, float f, int i, float f2) {
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setTextSize(SHUtils.sp2Px(context, f));
        textPaint.setLetterSpacing(f2);
        return SHUtils.INSTANCE.px2dp(context, textPaint.measureText(str));
    }

    private final float calculateTextHeight(Context context, String str, float f, int i, int i2, float f2, float f3, int i3) {
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setStrokeWidth(((i * 100) - 400.0f) / 300.0f);
        textPaint.setTextSize(SHUtils.sp2Px(context, f));
        textPaint.setLetterSpacing(f3);
        Intrinsics.checkNotNullExpressionValue(StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, i3).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(f2, 1.0f).setEllipsize(TextUtils.TruncateAt.END).setEllipsizedWidth(10).setMaxLines(i2), "obtain(text, 0, text.len…   .setMaxLines(maxLines)");
        return SHUtils.INSTANCE.px2dp(context, r2.build().getHeight());
    }

    public final float[] measureText(String str, float f, int i, int i2, float f2, float f3, float f4, int i3, float f5, int i4) {
        int i5;
        float fCalculateTextWidth;
        int i6;
        float fCalculateTextHeightOneLine = f5;
        String text = str;
        Intrinsics.checkNotNullParameter(text, "text");
        int i7 = i;
        float f6 = f;
        TextMeasureTool textMeasureTool = this;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    i5 = 1;
                    fCalculateTextWidth = 0.0f;
                } else {
                    Context context = textMeasureTool.context;
                    i5 = 1;
                    textMeasureTool = textMeasureTool;
                    text = text;
                    f6 = f6;
                    i7 = i7;
                    fCalculateTextWidth = RangesKt___RangesKt.coerceAtMost(textMeasureTool.calculateTextWidth(context, text, f6, i7, f3), f4);
                }
            } else {
                i5 = 1;
                fCalculateTextWidth = f4;
            }
        } else {
            i5 = 1;
            Context context2 = textMeasureTool.context;
            textMeasureTool = textMeasureTool;
            text = text;
            f6 = f6;
            i7 = i7;
            fCalculateTextWidth = textMeasureTool.calculateTextWidth(context2, text, f6, i7, f3);
        }
        if (i4 != 0) {
            if (i4 != i5) {
                if (i4 != 2) {
                    i6 = 2;
                    fCalculateTextHeightOneLine = 0.0f;
                } else if (i3 != 0 && i2 != i5) {
                    i6 = 2;
                    fCalculateTextHeightOneLine = RangesKt___RangesKt.coerceAtMost(textMeasureTool.calculateTextHeight(textMeasureTool.context, text, f6, i7, i2, f2, f3, (int) f4), fCalculateTextHeightOneLine);
                } else {
                    i6 = 2;
                    fCalculateTextHeightOneLine = RangesKt___RangesKt.coerceAtMost(textMeasureTool.calculateTextHeightOneLine(textMeasureTool.context, f6, i7, f3), fCalculateTextHeightOneLine);
                }
            } else {
                i6 = 2;
            }
        } else {
            i6 = 2;
            if (i3 != 0 && i2 != i5) {
                fCalculateTextHeightOneLine = textMeasureTool.calculateTextHeight(textMeasureTool.context, text, f6, i7, i2, f2, f3, (int) f4);
            } else {
                fCalculateTextHeightOneLine = textMeasureTool.calculateTextHeightOneLine(textMeasureTool.context, f6, i7, f3);
            }
        }
        float[] fArr = new float[i6];
        fArr[0] = fCalculateTextWidth + i5;
        fArr[i5] = fCalculateTextHeightOneLine;
        return fArr;
    }
}
