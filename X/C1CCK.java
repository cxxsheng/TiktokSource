package X;

import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.SurfaceHolder;

/* renamed from: X.1CCK, reason: invalid class name */
/* loaded from: classes43.dex */
public interface C1CCK {
    void onBindSurface(SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder);

    void onSurfaceDestroyed();

    void onSurfaceSizeChanged(int i, int i2, int i3, int i4);

    boolean onTouchEvent(MotionEvent motionEvent);
}
