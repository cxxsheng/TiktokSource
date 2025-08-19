package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0f15, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class SurfaceHolderC1115160f15 implements SurfaceHolder {
    public final SurfaceHolder LIZ;
    public boolean LIZIZ;
    public InterfaceC1115180f17 LJFF;
    public int LIZJ = -1;
    public int LIZLLL = -1;
    public int LJ = -1;
    public final List<SurfaceHolder.Callback> LJI = new CopyOnWriteArrayList();

    @Override // android.view.SurfaceHolder
    public final void setType(int i) {
    }

    @Override // android.view.SurfaceHolder
    public final Surface getSurface() {
        return this.LIZ.getSurface();
    }

    @Override // android.view.SurfaceHolder
    public final Rect getSurfaceFrame() {
        return this.LIZ.getSurfaceFrame();
    }

    @Override // android.view.SurfaceHolder
    public final boolean isCreating() {
        return this.LIZ.isCreating();
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas() {
        return this.LIZ.lockCanvas();
    }

    @Override // android.view.SurfaceHolder
    public final void setSizeFromLayout() {
        this.LIZ.setSizeFromLayout();
    }

    @Override // android.view.SurfaceHolder
    public final void removeCallback(SurfaceHolder.Callback callback) {
        ((CopyOnWriteArrayList) this.LJI).remove(callback);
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
    public final void unlockCanvasAndPost(Canvas canvas) {
        this.LIZ.unlockCanvasAndPost(canvas);
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas(Rect rect) {
        return this.LIZ.lockCanvas(rect);
    }

    public SurfaceHolderC1115160f15(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0f16
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    SurfaceHolderC1115160f15 surfaceHolderC1115160f15 = this.a;
                    surfaceHolderC1115160f15.LIZIZ = true;
                    InterfaceC1115180f17 interfaceC1115180f17 = surfaceHolderC1115160f15.LJFF;
                    if (interfaceC1115180f17 != null) {
                        interfaceC1115180f17.LIZJ(surfaceHolderC1115160f15.LJI);
                    }
                    Iterator it = ((CopyOnWriteArrayList) this.a.LJI).iterator();
                    while (it.hasNext()) {
                        ((SurfaceHolder.Callback) it.next()).surfaceCreated(surfaceHolder2);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder2) {
                SurfaceHolderC1115160f15 surfaceHolderC1115160f15 = this.a;
                surfaceHolderC1115160f15.LIZIZ = false;
                InterfaceC1115180f17 interfaceC1115180f17 = surfaceHolderC1115160f15.LJFF;
                if (interfaceC1115180f17 != null) {
                    interfaceC1115180f17.LIZ(surfaceHolderC1115160f15.LJI);
                }
                Iterator it = ((CopyOnWriteArrayList) this.a.LJI).iterator();
                while (it.hasNext()) {
                    ((SurfaceHolder.Callback) it.next()).surfaceDestroyed(surfaceHolder2);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder2, int i, int i2, int i3) {
                SurfaceHolderC1115160f15 surfaceHolderC1115160f15 = this.a;
                surfaceHolderC1115160f15.LIZJ = i;
                surfaceHolderC1115160f15.LIZLLL = i2;
                surfaceHolderC1115160f15.LJ = i3;
                InterfaceC1115180f17 interfaceC1115180f17 = surfaceHolderC1115160f15.LJFF;
                if (interfaceC1115180f17 != null) {
                    interfaceC1115180f17.LIZIZ(surfaceHolderC1115160f15.LJI);
                }
                Iterator it = ((CopyOnWriteArrayList) this.a.LJI).iterator();
                while (it.hasNext()) {
                    ((SurfaceHolder.Callback) it.next()).surfaceChanged(surfaceHolder2, i, i2, i3);
                }
            }
        };
        this.LIZ = surfaceHolder;
        CallbackContextCarrier.captureAndSet(callback);
        surfaceHolder.addCallback(callback);
    }

    @Override // android.view.SurfaceHolder
    public final void addCallback(SurfaceHolder.Callback callback) {
        int i;
        int i2;
        if (!((CopyOnWriteArrayList) this.LJI).contains(callback)) {
            ((CopyOnWriteArrayList) this.LJI).add(callback);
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
