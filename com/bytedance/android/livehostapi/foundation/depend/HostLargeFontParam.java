package com.bytedance.android.livehostapi.foundation.depend;

/* loaded from: classes8.dex */
public final class HostLargeFontParam {
    public float fontScale;
    public boolean isLargeFontMode;
    public boolean isViewZoomEnable;
    public float viewZoom;

    public final float getFontScale() {
        return this.fontScale;
    }

    public final float getViewZoom() {
        return this.viewZoom;
    }

    public final boolean isLargeFontMode() {
        return this.isLargeFontMode;
    }

    public final boolean isViewZoomEnable() {
        return this.isViewZoomEnable;
    }

    public HostLargeFontParam() {
        this(false, false, 1.0f, 1.0f);
    }

    public final void setFontScale(float f) {
        this.fontScale = f;
    }

    public final void setLargeFontMode(boolean z) {
        this.isLargeFontMode = z;
    }

    public final void setViewZoom(float f) {
        this.viewZoom = f;
    }

    public final void setViewZoomEnable(boolean z) {
        this.isViewZoomEnable = z;
    }

    public HostLargeFontParam(boolean z, boolean z2, float f, float f2) {
        this.isViewZoomEnable = z;
        this.isLargeFontMode = z2;
        this.viewZoom = f;
        this.fontScale = f2;
    }
}
