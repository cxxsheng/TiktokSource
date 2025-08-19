package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;

/* renamed from: X.0HhN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class SurfaceHolderC452100HhN implements SurfaceHolder {
    @Override // android.view.SurfaceHolder
    public final Surface getSurface() {
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final Rect getSurfaceFrame() {
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final boolean isCreating() {
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final void setSizeFromLayout() {
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas() {
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas(Rect rect) {
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final void removeCallback(SurfaceHolder.Callback callback) {
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final void setFormat(int i) {
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final void setKeepScreenOn(boolean z) {
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final void setType(int i) {
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final void unlockCanvasAndPost(Canvas canvas) {
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final void addCallback(SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        throw null;
    }

    @Override // android.view.SurfaceHolder
    public final void setFixedSize(int i, int i2) {
        throw null;
    }
}
