package X;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* renamed from: X.0wQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784590wQo {
    public EGLSurface LIZ;
    public Surface LIZIZ;
    public final C1784630wQs LIZJ;

    public C1784590wQo(Surface surface, C1784630wQs c1784630wQs) {
        this.LIZ = EGL14.EGL_NO_SURFACE;
        this.LIZIZ = surface;
        this.LIZJ = c1784630wQs;
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(c1784630wQs.LIZ, c1784630wQs.LIZJ[0], surface, new int[]{12344}, 0);
        C1784030wPu.LIZJ("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            this.LIZ = eGLSurfaceEglCreateWindowSurface;
            return;
        }
        throw new RuntimeException("surface was null");
    }
}
