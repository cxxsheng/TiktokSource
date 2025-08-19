package com.alibaba.gaiax.render.view.basic.boxshadow;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class GXBitmapShadowDrawable extends GXShadowDrawable {
    public Bitmap bitmap;
    public boolean bitmapDrawOver;

    @Override // com.alibaba.gaiax.render.view.basic.boxshadow.GXShadowDrawable
    public void invalidateCache() {
        this.bitmapDrawOver = false;
    }

    public abstract void onDrawBitmap(Bitmap bitmap);

    private final void createBitmap() {
        float f = 4;
        int iWidth = (int) (getBounds().width() + (getShadowBlur() * f));
        int iHeight = (int) (getBounds().height() + (getShadowBlur() * f));
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            if (bitmap.getWidth() >= iWidth && bitmap.getHeight() >= iHeight) {
                return;
            } else {
                bitmap.recycle();
            }
        }
        this.bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iWidth, iHeight, Bitmap.Config.ARGB_8888);
        invalidateCache();
    }

    @Override // com.alibaba.gaiax.render.view.basic.boxshadow.GXShadowDrawable
    public void setShadowBlur(float f) {
        super.setShadowBlur(f);
        invalidateCache();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXBitmapShadowDrawable(Path shadowPath) {
        super(shadowPath);
        Intrinsics.checkNotNullParameter(shadowPath, "shadowPath");
    }

    private final void drawBitmap(Bitmap bitmap) {
        if (this.bitmapDrawOver) {
            return;
        }
        onDrawBitmap(bitmap);
        this.bitmapDrawOver = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        invalidateCache();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        createBitmap();
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            drawBitmap(bitmap);
            float f = 2;
            canvas.drawBitmap(bitmap, (-getShadowBlur()) * f, (-getShadowBlur()) * f, (Paint) null);
        }
    }

    @Override // com.alibaba.gaiax.render.view.basic.boxshadow.GXShadowDrawable
    public void onShadowChange(float f, int i, boolean z) {
        invalidateCache();
    }
}
