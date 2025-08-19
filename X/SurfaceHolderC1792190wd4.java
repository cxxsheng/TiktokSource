package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;

/* renamed from: X.0wd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class SurfaceHolderC1792190wd4 implements SurfaceHolder {
    public SurfaceHolder.Callback LIZ;
    public final /* synthetic */ C1792160wd1 LIZIZ;

    @Override // android.view.SurfaceHolder
    public final boolean isCreating() {
        return false;
    }

    @Override // android.view.SurfaceHolder
    public final void setFixedSize(int i, int i2) {
    }

    @Override // android.view.SurfaceHolder
    public final void setFormat(int i) {
    }

    @Override // android.view.SurfaceHolder
    public final void setKeepScreenOn(boolean z) {
    }

    @Override // android.view.SurfaceHolder
    public final void setSizeFromLayout() {
    }

    @Override // android.view.SurfaceHolder
    public final void setType(int i) {
    }

    @Override // android.view.SurfaceHolder
    public final void unlockCanvasAndPost(Canvas canvas) {
    }

    @Override // android.view.SurfaceHolder
    public final Surface getSurface() {
        return this.LIZIZ.LIZIZ;
    }

    @Override // android.view.SurfaceHolder
    public final Rect getSurfaceFrame() {
        return new Rect();
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas() {
        return new Canvas();
    }

    @Override // android.view.SurfaceHolder
    public final void addCallback(SurfaceHolder.Callback callback) {
        this.LIZ = callback;
    }

    @Override // android.view.SurfaceHolder
    public final void removeCallback(SurfaceHolder.Callback callback) {
        this.LIZ = null;
    }

    public SurfaceHolderC1792190wd4(C1792160wd1 c1792160wd1) {
        this.LIZIZ = c1792160wd1;
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas(Rect rect) {
        return new Canvas();
    }
}
