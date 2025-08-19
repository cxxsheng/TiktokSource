package com.alibaba.gaiax.render.view.basic.spannable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import com.alibaba.gaiax.template.GXSize;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes32.dex */
public final class SymbolOptSpan extends ReplacementSpan {
    public final int DEFAULT_PADDING;
    public final Context context;
    public float emptySpaceWidth;
    public int padding;
    public final List<Character> symbols;
    public float textWidth;

    public final Context getContext() {
        return this.context;
    }

    public final int getDEFAULT_PADDING() {
        return this.DEFAULT_PADDING;
    }

    public final float getEmptySpaceWidth() {
        return this.emptySpaceWidth;
    }

    public final int getPadding() {
        return this.padding;
    }

    public final List<Character> getSymbols() {
        return this.symbols;
    }

    public final float getTextWidth() {
        return this.textWidth;
    }

    public final void setEmptySpaceWidth(float f) {
        this.emptySpaceWidth = f;
    }

    public final void setPadding(int i) {
        this.padding = i;
    }

    public final void setTextWidth(float f) {
        this.textWidth = f;
    }

    public SymbolOptSpan(Context context, List<Character> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.symbols = list;
        int iDpToIntPx = GXSize.Companion.dpToIntPx(4.0f);
        this.DEFAULT_PADDING = iDpToIntPx;
        this.padding = iDpToIntPx;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (charSequence == null) {
            return 0;
        }
        char cCharAt = charSequence.charAt(i);
        this.padding = MathKt__MathJVMKt.roundToInt(this.DEFAULT_PADDING * ((paint.getTextSize() / ((TextPaint) paint).density) / 15.0f));
        Rect rect = new Rect();
        float[] fArr = new float[1];
        paint.getTextBounds(String.valueOf(cCharAt), 0, 1, rect);
        paint.getTextWidths(String.valueOf(cCharAt), 0, 1, fArr);
        this.emptySpaceWidth = fArr[0] - rect.width();
        float fWidth = rect.width();
        this.textWidth = fWidth;
        return ((int) fWidth) + this.padding;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2 = f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (charSequence != null) {
            char cCharAt = charSequence.charAt(i);
            List<Character> list = this.symbols;
            if (list != null && list.contains(Character.valueOf(cCharAt))) {
                f2 -= this.emptySpaceWidth;
            }
            f2 += this.padding / 2;
        }
        canvas.drawText(String.valueOf(charSequence), i, i2, f2, i4, paint);
    }
}
