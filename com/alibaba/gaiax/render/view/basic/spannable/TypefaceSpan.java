package com.alibaba.gaiax.render.view.basic.spannable;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TypefaceSpan extends MetricAffectingSpan {
    public final Typeface typeface;

    public final Typeface getTypeface() {
        return this.typeface;
    }

    private final void apply(TextPaint textPaint) {
        textPaint.setTypeface(this.typeface);
    }

    public TypefaceSpan(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        this.typeface = typeface;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        apply(ds);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint paint) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        apply(paint);
    }
}
