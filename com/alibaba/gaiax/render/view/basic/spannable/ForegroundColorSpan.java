package com.alibaba.gaiax.render.view.basic.spannable;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes32.dex */
public class ForegroundColorSpan extends MetricAffectingSpan {
    public final int mColor;

    public int getForegroundColor() {
        return this.mColor;
    }

    public ForegroundColorSpan(int i) {
        this.mColor = i;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.mColor);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        textPaint.setColor(this.mColor);
    }
}
