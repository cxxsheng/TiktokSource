package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class SurfaceHolderC1761250vpA implements SurfaceHolder {
    public final Surface LIZ;
    public final ArrayList<SurfaceHolder.Callback> LIZIZ;
    public final Rect LIZJ;
    public int LIZLLL;

    @Override // android.view.SurfaceHolder
    public final boolean isCreating() {
        return false;
    }

    @Override // android.view.SurfaceHolder
    public final void setFixedSize(int i, int i2) {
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
    public final Surface getSurface() {
        return this.LIZ;
    }

    @Override // android.view.SurfaceHolder
    public final Rect getSurfaceFrame() {
        return this.LIZJ;
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas() throws Surface.OutOfResourcesException, IllegalArgumentException {
        Canvas canvasLockCanvas = this.LIZ.lockCanvas(null);
        Intrinsics.checkNotNullExpressionValue(canvasLockCanvas, "surface.lockCanvas(null)");
        return canvasLockCanvas;
    }

    @Override // android.view.SurfaceHolder
    public final void setFormat(int i) {
        this.LIZLLL = i;
    }

    @Override // android.view.SurfaceHolder
    public final void unlockCanvasAndPost(Canvas canvas) {
        this.LIZ.unlockCanvasAndPost(canvas);
    }

    @Override // android.view.SurfaceHolder
    public final void addCallback(SurfaceHolder.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.add(callback);
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas(Rect rect) throws Surface.OutOfResourcesException, IllegalArgumentException {
        Canvas canvasLockCanvas = this.LIZ.lockCanvas(rect);
        Intrinsics.checkNotNullExpressionValue(canvasLockCanvas, "surface.lockCanvas(dirty)");
        return canvasLockCanvas;
    }

    @Override // android.view.SurfaceHolder
    public final void removeCallback(SurfaceHolder.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.remove(callback);
    }

    public SurfaceHolderC1761250vpA(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.LIZ = surface;
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = new Rect();
    }
}
