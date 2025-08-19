package X;

import android.graphics.SurfaceTexture;
import android.os.Build;

/* renamed from: X.0vuz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764860vuz extends SurfaceTexture {
    public boolean LIZ;

    public C1764860vuz() {
        super(false);
    }

    @Override // android.graphics.SurfaceTexture
    public final boolean isReleased() {
        if (Build.VERSION.SDK_INT >= 26) {
            return super.isReleased();
        }
        return this.LIZ;
    }

    @Override // android.graphics.SurfaceTexture
    public final synchronized void detachFromGLContext() {
        if (isReleased()) {
            return;
        }
        super.detachFromGLContext();
    }

    @Override // android.graphics.SurfaceTexture
    public final synchronized long getTimestamp() {
        if (isReleased()) {
            return -1L;
        }
        return super.getTimestamp();
    }

    @Override // android.graphics.SurfaceTexture
    public final synchronized void release() {
        if (isReleased()) {
            return;
        }
        super.release();
        this.LIZ = true;
    }

    @Override // android.graphics.SurfaceTexture
    public final synchronized void releaseTexImage() {
        if (isReleased()) {
            return;
        }
        super.releaseTexImage();
    }

    @Override // android.graphics.SurfaceTexture
    public final synchronized void updateTexImage() {
        if (isReleased()) {
            return;
        }
        super.updateTexImage();
    }

    public C1764860vuz(int i) {
        super(i);
    }

    @Override // android.graphics.SurfaceTexture
    public final synchronized void attachToGLContext(int i) {
        if (isReleased()) {
            return;
        }
        super.attachToGLContext(i);
    }

    @Override // android.graphics.SurfaceTexture
    public final synchronized void getTransformMatrix(float[] fArr) {
        if (isReleased()) {
            return;
        }
        super.getTransformMatrix(fArr);
    }

    @Override // android.graphics.SurfaceTexture
    public final synchronized void setDefaultBufferSize(int i, int i2) {
        if (isReleased()) {
            return;
        }
        super.setDefaultBufferSize(i, i2);
    }
}
