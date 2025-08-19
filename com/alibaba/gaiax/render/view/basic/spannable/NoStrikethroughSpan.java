package com.alibaba.gaiax.render.view.basic.spannable;

import android.text.TextPaint;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class NoStrikethroughSpan extends StrikethroughSpan {
    @Override // com.alibaba.gaiax.render.view.basic.spannable.StrikethroughSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        textPaint.setStrikeThruText(false);
    }

    @Override // com.alibaba.gaiax.render.view.basic.spannable.StrikethroughSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        textPaint.setStrikeThruText(false);
    }
}
