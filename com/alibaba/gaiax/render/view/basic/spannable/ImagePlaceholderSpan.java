package com.alibaba.gaiax.render.view.basic.spannable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.alibaba.gaiax.template.GXSize;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ImagePlaceholderSpan extends ReplacementSpan {
    public final int leftOffsetPX;
    public final int rightOffsetPX;
    public final int width;

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
    }

    public ImagePlaceholderSpan(int i, Float f, Float f2) {
        int iDpToIntPx;
        this.width = i;
        if (f2 != null) {
            iDpToIntPx = GXSize.Companion.dpToIntPx(f2.floatValue());
        } else {
            iDpToIntPx = 0;
        }
        this.rightOffsetPX = iDpToIntPx;
        this.leftOffsetPX = f != null ? GXSize.Companion.dpToIntPx(f.floatValue()) : 0;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        return this.width + this.rightOffsetPX + this.leftOffsetPX;
    }
}
