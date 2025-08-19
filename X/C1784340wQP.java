package X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wQP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1784340wQP {
    public C1784330wQO LIZ;
    public EGLSurface LIZIZ = EGL14.EGL_NO_SURFACE;

    public final void LIZIZ() {
        C1784330wQO c1784330wQO = this.LIZ;
        EGLSurface eGLSurface = this.LIZIZ;
        if (c1784330wQO.LIZ == EGL14.EGL_NO_DISPLAY && RecorderLog.LIZJ()) {
            RecorderLog.LIZ("EglCore", "NOTE: makeCurrent w/o display");
        }
        if (!EGL14.eglMakeCurrent(c1784330wQO.LIZ, eGLSurface, eGLSurface, c1784330wQO.LIZIZ)) {
            RecorderLog.LJFF("EglCore", new RuntimeException("eglMakeCurrent failed"));
        }
    }

    public C1784340wQP(C1784330wQO c1784330wQO) {
        this.LIZ = c1784330wQO;
    }

    public final void LIZ(Object obj) {
        if (this.LIZIZ != EGL14.EGL_NO_SURFACE) {
            RecorderLog.LJFF("GlUtil", new IllegalStateException("surface already created"));
        }
        C1784330wQO c1784330wQO = this.LIZ;
        c1784330wQO.getClass();
        if (!(obj instanceof Surface) && !(obj instanceof SurfaceTexture)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid surface: ");
            sb.append(obj);
            RecorderLog.LJFF("EglCore", new RuntimeException(StringBuilderCache.release(sb)));
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(c1784330wQO.LIZ, c1784330wQO.LIZJ, obj, new int[]{12344}, 0);
        C1784330wQO.LIZ("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface == null) {
            RecorderLog.LJFF("EglCore", new RuntimeException("surface was null"));
        }
        this.LIZIZ = eGLSurfaceEglCreateWindowSurface;
    }
}
