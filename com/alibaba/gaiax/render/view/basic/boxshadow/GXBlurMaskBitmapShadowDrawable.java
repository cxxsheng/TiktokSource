package com.alibaba.gaiax.render.view.basic.boxshadow;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GXBlurMaskBitmapShadowDrawable extends GXBitmapShadowDrawable {
    public final Paint shadowPaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXBlurMaskBitmapShadowDrawable(Path shadowPath) {
        super(shadowPath);
        Intrinsics.checkNotNullParameter(shadowPath, "shadowPath");
        Paint paint = new Paint();
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.shadowPaint = paint;
    }

    @Override // com.alibaba.gaiax.render.view.basic.boxshadow.GXBitmapShadowDrawable
    public void onDrawBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        float f = 2;
        canvas.translate(getShadowBlur() * f, getShadowBlur() * f);
        canvas.drawPath(getShadowPath(), this.shadowPaint);
    }

    @Override // com.alibaba.gaiax.render.view.basic.boxshadow.GXBitmapShadowDrawable, com.alibaba.gaiax.render.view.basic.boxshadow.GXShadowDrawable
    public void onShadowChange(float f, int i, boolean z) {
        BlurMaskFilter.Blur blur;
        BlurMaskFilter blurMaskFilter;
        super.onShadowChange(f, i, z);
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
