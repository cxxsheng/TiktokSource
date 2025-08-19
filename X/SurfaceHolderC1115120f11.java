package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f11, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class SurfaceHolderC1115120f11 implements SurfaceHolder {
    public final SurfaceHolder LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final List<SurfaceHolder.Callback> LJFF;

    @Override // android.view.SurfaceHolder
    public final void setType(int i) {
    }

    @Override // android.view.SurfaceHolder
    public final boolean isCreating() {
        return this.LIZ.isCreating();
    }

    @Override // android.view.SurfaceHolder
    public final void setSizeFromLayout() {
        this.LIZ.setSizeFromLayout();
    }

    @Override // android.view.SurfaceHolder
    public final Surface getSurface() {
        Surface surface = this.LIZ.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        return surface;
    }

    @Override // android.view.SurfaceHolder
    public final Rect getSurfaceFrame() {
        Rect surfaceFrame = this.LIZ.getSurfaceFrame();
        Intrinsics.checkNotNullExpressionValue(surfaceFrame, "getSurfaceFrame(...)");
        return surfaceFrame;
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas() {
        Canvas canvasLockCanvas = this.LIZ.lockCanvas();
        Intrinsics.checkNotNullExpressionValue(canvasLockCanvas, "lockCanvas(...)");
        return canvasLockCanvas;
    }

    @Override // android.view.SurfaceHolder
    public final void setFormat(int i) {
        this.LIZ.setFormat(i);
    }

    @Override // android.view.SurfaceHolder
    public final void setKeepScreenOn(boolean z) {
        this.LIZ.setKeepScreenOn(z);
    }

    @Override // android.view.SurfaceHolder
    public final void removeCallback(SurfaceHolder.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.LJFF).remove(callback);
    }

    @Override // android.view.SurfaceHolder
    public final void unlockCanvasAndPost(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LIZ.unlockCanvasAndPost(canvas);
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas(Rect dirty) {
        Intrinsics.checkNotNullParameter(dirty, "dirty");
        Canvas canvasLockCanvas = this.LIZ.lockCanvas(dirty);
        Intrinsics.checkNotNullExpressionValue(canvasLockCanvas, "lockCanvas(...)");
        return canvasLockCanvas;
    }

    public SurfaceHolderC1115120f11(SurfaceHolder target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = new ArrayList();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0f12
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    SurfaceHolderC1115120f11 surfaceHolderC1115120f11 = this.a;
                    surfaceHolderC1115120f11.LIZIZ = true;
                    Iterator it = ((ArrayList) surfaceHolderC1115120f11.LJFF).iterator();
                    while (it.hasNext()) {
                        ((SurfaceHolder.Callback) it.next()).surfaceCreated(holder);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                SurfaceHolderC1115120f11 surfaceHolderC1115120f11 = this.a;
                surfaceHolderC1115120f11.LIZIZ = false;
                Iterator it = ((ArrayList) surfaceHolderC1115120f11.LJFF).iterator();
                while (it.hasNext()) {
                    ((SurfaceHolder.Callback) it.next()).surfaceDestroyed(holder);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                SurfaceHolderC1115120f11 surfaceHolderC1115120f11 = this.a;
                surfaceHolderC1115120f11.LIZJ = i;
                surfaceHolderC1115120f11.LIZLLL = i2;
                surfaceHolderC1115120f11.LJ = i3;
                Iterator it = ((ArrayList) surfaceHolderC1115120f11.LJFF).iterator();
                while (it.hasNext()) {
                    ((SurfaceHolder.Callback) it.next()).surfaceChanged(holder, i, i2, i3);
                }
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        target.addCallback(callback);
    }

    @Override // android.view.SurfaceHolder
    public final void addCallback(SurfaceHolder.Callback callback) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((ArrayList) this.LJFF).contains(callback)) {
            ((ArrayList) this.LJFF).add(callback);
        }
        if (this.LIZIZ) {
            callback.surfaceCreated(this);
            int i3 = this.LIZJ;
            if (i3 != -1 && (i = this.LIZLLL) != -1 && (i2 = this.LJ) != -1) {
                callback.surfaceChanged(this, i3, i, i2);
            }
        }
    }

    @Override // android.view.SurfaceHolder
    public final void setFixedSize(int i, int i2) {
        this.LIZ.setFixedSize(i, i2);
    }
}
