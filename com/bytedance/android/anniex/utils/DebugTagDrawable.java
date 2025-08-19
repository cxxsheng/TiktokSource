package com.bytedance.android.anniex.utils;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import com.GlobalProxyLancet;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DebugTagDrawable extends Drawable {
    public final Integer LIZ;
    public final TextPaint LIZIZ;
    public int LIZJ;
    public String LIZLLL;

    public DebugTagDrawable() {
        this(0);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "PixelFormat.OPAQUE", imports = {"android.graphics.PixelFormat"}))
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public final String getText() {
        return this.LIZLLL;
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZLLL = text;
        invalidateSelf();
    }

    public DebugTagDrawable(int i) {
        this.LIZ = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#a63182f2"));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(UnitExtKt.getDp2px(10.0f));
        textPaint.setColor(-1);
        textPaint.setTextAlign(Paint.Align.LEFT);
        this.LIZIZ = textPaint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        String str = this.LIZLLL;
        if (str == null) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        Integer num = this.LIZ;
        if (num != null) {
            num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new BackgroundColorSpan(this.LIZ.intValue()), 0, str.length(), 33);
        }
        StaticLayout staticLayout = new StaticLayout(spannableString, this.LIZIZ, getBounds().width(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        if (staticLayout.getLineCount() > 0) {
            this.LIZJ = staticLayout.getHeight();
        }
        canvas.save();
        canvas.translate(0.0f, getBounds().height() - this.LIZJ);
        staticLayout.draw(canvas);
        canvas.restore();
    }
}
