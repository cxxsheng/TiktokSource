package com.alibaba.gaiax.render.view.basic.boxshadow;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GXBlurMaskShadowDrawable extends GXShadowDrawable {
    public final Paint shadowPaint;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawPath(getShadowPath(), this.shadowPaint);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXBlurMaskShadowDrawable(Path shadowPath) {
        super(shadowPath);
        Intrinsics.checkNotNullParameter(shadowPath, "shadowPath");
        Paint paint = new Paint();
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.shadowPaint = paint;
    }

    @Override // com.alibaba.gaiax.render.view.basic.boxshadow.GXShadowDrawable
    public void onShadowChange(float f, int i, boolean z) {
        BlurMaskFilter.Blur blur;
        BlurMaskFilter blurMaskFilter;
        if (getShadowInset()) {
            blur = BlurMaskFilter.Blur.INNER;
        } else {
            blur = BlurMaskFilter.Blur.NORMAL;
        }
        Paint paint = this.shadowPaint;
        if (getShadowBlur() == 0.0f) {
            blurMaskFilter = null;
        } else {
            blurMaskFilter = new BlurMaskFilter(getShadowBlur(), blur);
        }
        paint.setMaskFilter(blurMaskFilter);
        this.shadowPaint.setColor(i);
    }
}
