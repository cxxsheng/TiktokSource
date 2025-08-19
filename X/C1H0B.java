package X;

import android.graphics.SurfaceTexture;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* renamed from: X.1H0B, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H0B {
    public final WeakReference<C1H05> LIZ;
    public EGL10 LIZIZ;
    public EGLDisplay LIZJ;
    public EGLSurface LIZLLL;
    public EGLConfig LJ;
    public EGLContext LJFF;

    public final void LIZIZ() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.LIZLLL;
        if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            this.LIZIZ.eglMakeCurrent(this.LIZJ, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            C1H05 c1h05 = this.LIZ.get();
            if (c1h05 != null) {
                C1H0G c1h0g = c1h05.h;
                EGL10 egl10 = this.LIZIZ;
                EGLDisplay eGLDisplay = this.LIZJ;
                EGLSurface eGLSurface3 = this.LIZLLL;
                c1h0g.getClass();
                egl10.eglDestroySurface(eGLDisplay, eGLSurface3);
            }
            this.LIZLLL = null;
        }
    }

    public final void LIZJ() {
        if (this.LJFF != null) {
            C1H05 c1h05 = this.LIZ.get();
            if (c1h05 != null) {
                C1H0F c1h0f = c1h05.g;
                EGL10 egl10 = this.LIZIZ;
                EGLDisplay eGLDisplay = this.LIZJ;
                EGLContext eGLContext = this.LJFF;
                c1h0f.getClass();
                if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                    int iEglGetError = egl10.eglGetError();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("eglDestroyContex");
                    sb.append(" failed: ");
                    sb.append(iEglGetError);
                    StringBuilderCache.release(sb);
                }
            }
            this.LJFF = null;
        }
        EGLDisplay eGLDisplay2 = this.LIZJ;
        if (eGLDisplay2 != null) {
            this.LIZIZ.eglTerminate(eGLDisplay2);
            this.LIZJ = null;
        }
    }

    public final boolean LIZ() {
        try {
            if (this.LIZIZ != null) {
                if (this.LIZJ != null) {
                    if (this.LJ != null) {
                        LIZIZ();
                        C1H05 c1h05 = this.LIZ.get();
                        EGLSurface eGLSurfaceEglCreateWindowSurface = null;
                        if (c1h05 != null) {
                            C1H0G c1h0g = c1h05.h;
                            EGL10 egl10 = this.LIZIZ;
                            EGLDisplay eGLDisplay = this.LIZJ;
                            EGLConfig eGLConfig = this.LJ;
                            SurfaceTexture surfaceTexture = c1h05.getSurfaceTexture();
                            ((C1H09) c1h0g).getClass();
                            try {
                                eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, surfaceTexture, null);
                            } catch (IllegalArgumentException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.GLTextureView$DefaultWindowSurfaceFactory", "cwisur", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            }
                            this.LIZLLL = eGLSurfaceEglCreateWindowSurface;
                        } else {
                            this.LIZLLL = null;
                        }
                        EGLSurface eGLSurface = this.LIZLLL;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (!this.LIZIZ.eglMakeCurrent(this.LIZJ, eGLSurface, eGLSurface, this.LJFF)) {
                                this.LIZIZ.eglGetError();
                                return false;
                            }
                            return true;
                        }
                        this.LIZIZ.eglGetError();
                        return false;
                    }
                    throw new RuntimeException("mEglConfig not initialized");
                }
                throw new RuntimeException("eglDisplay not initialized");
            }
            throw new RuntimeException("egl not initialized");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.alp.GLTextureView$EglHelper", "createSurface", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H0B.LIZLLL():void");
    }

    public C1H0B(WeakReference<C1H05> weakReference) {
        this.LIZ = weakReference;
    }
}
