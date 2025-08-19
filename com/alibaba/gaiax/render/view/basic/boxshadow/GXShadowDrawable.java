package com.alibaba.gaiax.render.view.basic.boxshadow;

import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class GXShadowDrawable extends Drawable {
    public float shadowBlur;
    public int shadowColor;
    public boolean shadowInset;
    public final Path shadowPath;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void invalidateCache() {
    }

    public abstract void onShadowChange(float f, int i, boolean z);

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public final float getShadowBlur() {
        return this.shadowBlur;
    }

    public final int getShadowColor() {
        return this.shadowColor;
    }

    public final boolean getShadowInset() {
        return this.shadowInset;
    }

    public final Path getShadowPath() {
        return this.shadowPath;
    }

    public GXShadowDrawable(Path shadowPath) {
        Intrinsics.checkNotNullParameter(shadowPath, "shadowPath");
        this.shadowPath = shadowPath;
    }

    public void setShadowBlur(float f) {
        this.shadowBlur = f;
        onShadowChange(f, this.shadowColor, this.shadowInset);
    }

    public void setShadowColor(int i) {
        this.shadowColor = i;
        onShadowChange(this.shadowBlur, i, this.shadowInset);
    }

    public void setShadowInset(boolean z) {
        this.shadowInset = z;
        onShadowChange(this.shadowBlur, this.shadowColor, z);
    }
}
