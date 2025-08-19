package X;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;

/* renamed from: X.0wPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783980wPp {
    public static final C1783980wPp LIZJ = C1783990wPq.LIZ;
    public int LIZ;
    public boolean LIZIZ;

    public final int LIZ() {
        if (this.LIZ == 0 && !this.LIZIZ) {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            int[] iArr = new int[2];
            EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12351, 12430, 12329, 0, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0);
            if (iArr2[0] == 0) {
                this.LIZIZ = true;
            }
            EGLConfig eGLConfig = eGLConfigArr[0];
            EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, 64, 12374, 64, 12344}, 0);
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
            int[] iArr3 = new int[1];
            GLES20.glGetIntegerv(3379, iArr3, 0);
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
            EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
            EGL14.eglTerminate(eGLDisplayEglGetDisplay);
            int i = iArr3[0];
            if (i == 0) {
                this.LIZIZ = true;
            }
            this.LIZ = i;
        }
        int i2 = this.LIZ;
        if (i2 == 0) {
            this.LIZ = 2048;
        } else if (i2 > 20480) {
            this.LIZ = 20480;
        }
        return this.LIZ;
    }
}
