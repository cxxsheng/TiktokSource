package X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import javax.microedition.khronos.egl.EGL10;

/* renamed from: X.0wRd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785100wRd {
    public final InterfaceC1785090wRc LIZ;

    public final void finalize() throws Throwable {
        try {
            InterfaceC1785090wRc interfaceC1785090wRc = this.LIZ;
            if (interfaceC1785090wRc != null) {
                interfaceC1785090wRc.finalize();
            }
        } finally {
            super.finalize();
        }
    }

    public C1785100wRd(final Object obj) {
        if (C1784140wQ5.LIZ) {
            this.LIZ = new InterfaceC1785090wRc(obj) { // from class: X.0wQ7
                public EGLDisplay LIZ;
                public EGLContext LIZIZ;
                public EGLConfig LIZJ;

                @Override // X.InterfaceC1785090wRc
                public final void finalize() {
                    if (this.LIZ != EGL14.EGL_NO_DISPLAY) {
                        release();
                    }
                }

                @Override // X.InterfaceC1785090wRc
                public final Object LIZ() {
                    EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.LIZ, this.LIZJ, new int[]{12375, 1, 12374, 1, 12344}, 0);
                    LJII("eglCreatePbufferSurface");
                    if (eGLSurfaceEglCreatePbufferSurface != null) {
                        return eGLSurfaceEglCreatePbufferSurface;
                    }
                    throw new RuntimeException("surface was null");
                }

                @Override // X.InterfaceC1785090wRc
                public final void release() {
                    EGLDisplay eGLDisplay = this.LIZ;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                        EGL14.eglDestroyContext(this.LIZ, this.LIZIZ);
                        EGL14.eglReleaseThread();
                        EGL14.eglTerminate(this.LIZ);
                    }
                    this.LIZ = EGL14.EGL_NO_DISPLAY;
                    this.LIZIZ = EGL14.EGL_NO_CONTEXT;
                    this.LIZJ = null;
                }

                @Override // X.InterfaceC1785090wRc
                public final void LIZJ(Object obj2) {
                    EGL14.eglDestroySurface(this.LIZ, (EGLSurface) obj2);
                }

                @Override // X.InterfaceC1785090wRc
                public final boolean LJ(Object obj2) {
                    return EGL14.eglSwapBuffers(this.LIZ, (EGLSurface) obj2);
                }

                @Override // X.InterfaceC1785090wRc
                public final void LIZLLL(Object obj2) {
                    EGLSurface eGLSurface = (EGLSurface) obj2;
                    if (EGL14.eglMakeCurrent(this.LIZ, eGLSurface, eGLSurface, this.LIZIZ)) {
                    } else {
                        throw new RuntimeException("eglMakeCurrent failed");
                    }
                }

                @Override // X.InterfaceC1785090wRc
                public final Object LJFF(Object obj2) {
                    if (!(obj2 instanceof Surface) && !(obj2 instanceof SurfaceTexture)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invalid surface: ");
                        sb.append(obj2);
                        throw new RuntimeException(StringBuilderCache.release(sb));
                    }
                    EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.LIZ, this.LIZJ, obj2, new int[]{12344}, 0);
                    LJII("eglCreateWindowSurface");
                    if (eGLSurfaceEglCreateWindowSurface != null) {
                        return eGLSurfaceEglCreateWindowSurface;
                    }
                    throw new RuntimeException("surface was null");
                }

                public final void LJII(String str) {
                    int iEglGetError = EGL14.eglGetError();
                    if (iEglGetError == 12288) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(": EGL error: 0x");
                    sb.append(Integer.toHexString(iEglGetError));
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }

                {
                    EGLConfig eGLConfig;
                    EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
                    this.LIZ = eGLDisplay;
                    this.LIZIZ = EGL14.EGL_NO_CONTEXT;
                    if (eGLDisplay == EGL14.EGL_NO_DISPLAY) {
                        obj = obj == null ? EGL14.EGL_NO_CONTEXT : obj;
                        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                        this.LIZ = eGLDisplayEglGetDisplay;
                        if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                            int[] iArr = {0, 1};
                            if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                                if (this.LIZIZ == EGL14.EGL_NO_CONTEXT) {
                                    EGLConfig[] eGLConfigArr = new EGLConfig[1];
                                    if (EGL14.eglChooseConfig(this.LIZ, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344, 0, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0) && (eGLConfig = eGLConfigArr[0]) != null) {
                                        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.LIZ, eGLConfig, (EGLContext) obj, new int[]{12440, 2, 12344}, 0);
                                        LJII("eglCreateContext");
                                        this.LIZJ = eGLConfig;
                                        this.LIZIZ = eGLContextEglCreateContext;
                                        return;
                                    }
                                    throw new RuntimeException("Unable to find a suitable EGLConfig");
                                }
                                return;
                            }
                            this.LIZ = null;
                            throw new RuntimeException("unable to initialize EGL14");
                        }
                        throw new RuntimeException("unable to get EGL14 display");
                    }
                    throw new RuntimeException("EGL already set up");
                }

                @Override // X.InterfaceC1785090wRc
                public final int LJI(int i, Object obj2) {
                    int[] iArr = new int[1];
                    EGL14.eglQuerySurface(this.LIZ, (EGLSurface) obj2, i, iArr, 0);
                    return iArr[0];
                }

                @Override // X.InterfaceC1785090wRc
                public final void LIZIZ(long j, Object obj2) {
                    try {
                        EGLExt.eglPresentationTimeANDROID(this.LIZ, (EGLSurface) obj2, j);
                    } catch (NoClassDefFoundError e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.egl.egl3", "sepre37ti", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                    }
                }
            };
        } else {
            this.LIZ = new InterfaceC1785090wRc(obj) { // from class: X.1H0D
                public javax.microedition.khronos.egl.EGLDisplay LIZ;
                public javax.microedition.khronos.egl.EGLContext LIZIZ;
                public javax.microedition.khronos.egl.EGLConfig LIZJ;
                public final EGL10 LIZLLL;

                @Override // X.InterfaceC1785090wRc
                public final void LIZIZ(long j, Object obj2) {
                }

                @Override // X.InterfaceC1785090wRc
                public final void finalize() {
                    if (this.LIZ != EGL10.EGL_NO_DISPLAY) {
                        release();
                    }
                }

                @Override // X.InterfaceC1785090wRc
                public final Object LIZ() {
                    javax.microedition.khronos.egl.EGLSurface eGLSurfaceEglCreatePbufferSurface = this.LIZLLL.eglCreatePbufferSurface(this.LIZ, this.LIZJ, new int[]{12375, 1, 12374, 1, 12344});
                    LJII("eglCreatePbufferSurface");
                    if (eGLSurfaceEglCreatePbufferSurface != null) {
                        return eGLSurfaceEglCreatePbufferSurface;
                    }
                    throw new RuntimeException("surface was null");
                }

                @Override // X.InterfaceC1785090wRc
                public final void release() {
                    javax.microedition.khronos.egl.EGLDisplay eGLDisplay = this.LIZ;
                    if (eGLDisplay != EGL10.EGL_NO_DISPLAY) {
                        EGL10 egl10 = this.LIZLLL;
                        javax.microedition.khronos.egl.EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
                        this.LIZLLL.eglDestroyContext(this.LIZ, this.LIZIZ);
                        this.LIZLLL.eglTerminate(this.LIZ);
                    }
                    this.LIZ = EGL10.EGL_NO_DISPLAY;
                    this.LIZIZ = EGL10.EGL_NO_CONTEXT;
                    this.LIZJ = null;
                }

                @Override // X.InterfaceC1785090wRc
                public final void LIZJ(Object obj2) {
                    this.LIZLLL.eglDestroySurface(this.LIZ, (javax.microedition.khronos.egl.EGLSurface) obj2);
                }

                @Override // X.InterfaceC1785090wRc
                public final boolean LJ(Object obj2) {
                    return this.LIZLLL.eglSwapBuffers(this.LIZ, (javax.microedition.khronos.egl.EGLSurface) obj2);
                }

                @Override // X.InterfaceC1785090wRc
                public final void LIZLLL(Object obj2) {
                    javax.microedition.khronos.egl.EGLSurface eGLSurface = (javax.microedition.khronos.egl.EGLSurface) obj2;
                    if (this.LIZLLL.eglMakeCurrent(this.LIZ, eGLSurface, eGLSurface, this.LIZIZ)) {
                    } else {
                        throw new RuntimeException("eglMakeCurrent failed");
                    }
                }

                @Override // X.InterfaceC1785090wRc
                public final Object LJFF(Object obj2) {
                    if (!(obj2 instanceof Surface) && !(obj2 instanceof SurfaceTexture)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invalid surface: ");
                        sb.append(obj2);
                        throw new RuntimeException(StringBuilderCache.release(sb));
                    }
                    javax.microedition.khronos.egl.EGLSurface eGLSurfaceEglCreateWindowSurface = this.LIZLLL.eglCreateWindowSurface(this.LIZ, this.LIZJ, obj2, new int[]{12344});
                    LJII("eglCreateWindowSurface");
                    if (eGLSurfaceEglCreateWindowSurface != null) {
                        return eGLSurfaceEglCreateWindowSurface;
                    }
                    throw new RuntimeException("surface was null");
                }

                public final void LJII(String str) {
                    int iEglGetError = this.LIZLLL.eglGetError();
                    if (iEglGetError == 12288) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(": EGL error: 0x");
                    sb.append(Integer.toHexString(iEglGetError));
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }

                {
                    javax.microedition.khronos.egl.EGLConfig eGLConfig;
                    this.LIZ = EGL10.EGL_NO_DISPLAY;
                    this.LIZIZ = EGL10.EGL_NO_CONTEXT;
                    EGL10 egl10 = (EGL10) javax.microedition.khronos.egl.EGLContext.getEGL();
                    this.LIZLLL = egl10;
                    if (this.LIZ == EGL10.EGL_NO_DISPLAY) {
                        obj = obj == null ? EGL10.EGL_NO_CONTEXT : obj;
                        javax.microedition.khronos.egl.EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                        this.LIZ = eGLDisplayEglGetDisplay;
                        if (eGLDisplayEglGetDisplay != EGL10.EGL_NO_DISPLAY) {
                            if (egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                                if (this.LIZIZ == EGL10.EGL_NO_CONTEXT) {
                                    javax.microedition.khronos.egl.EGLConfig[] eGLConfigArr = new javax.microedition.khronos.egl.EGLConfig[1];
                                    if (egl10.eglChooseConfig(this.LIZ, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, 12344, 0, 12344}, eGLConfigArr, 1, new int[1]) && (eGLConfig = eGLConfigArr[0]) != null) {
                                        javax.microedition.khronos.egl.EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(this.LIZ, eGLConfig, (javax.microedition.khronos.egl.EGLContext) obj, new int[]{12440, 2, 12344});
                                        LJII("eglCreateContext");
                                        this.LIZJ = eGLConfig;
                                        this.LIZIZ = eGLContextEglCreateContext;
                                        return;
                                    }
                                    throw new RuntimeException("Unable to find a suitable EGLConfig");
                                }
                                return;
                            }
                            this.LIZ = null;
                            throw new RuntimeException("unable to initialize EGL10");
                        }
                        throw new RuntimeException("unable to get EGL10 display");
                    }
                    throw new RuntimeException("EGL already set up");
                }

                @Override // X.InterfaceC1785090wRc
                public final int LJI(int i, Object obj2) {
                    int[] iArr = new int[1];
                    this.LIZLLL.eglQuerySurface(this.LIZ, (javax.microedition.khronos.egl.EGLSurface) obj2, i, iArr);
                    return iArr[0];
                }
            };
        }
    }
}
