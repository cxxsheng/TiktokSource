package X;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783920wPj {
    public EGLContext LIZ;
    public EGLConfig LIZIZ;
    public EGLDisplay LIZJ;
    public EGLSurface LIZLLL;

    public final void LIZJ() {
        C1784050wPw.LIZJ("BXSharedContext");
        EGLDisplay eGLDisplay = this.LIZJ;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext(this.LIZJ, this.LIZ);
            EGL14.eglDestroySurface(this.LIZJ, this.LIZLLL);
            EGL14.eglTerminate(this.LIZJ);
        }
        this.LIZJ = EGL14.EGL_NO_DISPLAY;
        this.LIZLLL = EGL14.EGL_NO_SURFACE;
        this.LIZ = EGL14.EGL_NO_CONTEXT;
    }

    public static void LIZ(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError != 12288) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": EGL error: 0x");
            sb.append(Integer.toHexString(iEglGetError));
            StringBuilderCache.release(sb);
            C1784050wPw.LIZIZ("BXSharedContext");
            if (iEglGetError == 12294) {
                C1784050wPw.LIZIZ("BXSharedContext");
            }
        }
    }

    public static C1783920wPj LIZIZ(EGLContext eGLContext, int i, int i2, Object obj) {
        String str;
        EGLContext eGLContext2 = eGLContext;
        C1783920wPj c1783920wPj = new C1783920wPj();
        if (eGLContext2 == null) {
            eGLContext2 = EGL14.EGL_NO_CONTEXT;
        }
        int[] iArr = {12440, 2, 12344};
        int[] iArr2 = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12339, 12610, 12344};
        iArr2[10] = 12610;
        iArr2[11] = 1;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        int[] iArr4 = {0, 1};
        int[] iArr5 = {12375, i, 12374, i2, 12344};
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        c1783920wPj.LIZJ = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            LIZ("eglGetDisplay");
        } else {
            int[] iArr6 = new int[2];
            if (!eGLContext2.equals(EGL14.EGL_NO_CONTEXT) && EGL14.eglQueryContext(c1783920wPj.LIZJ, eGLContext2, 12440, iArr6, 0)) {
                iArr[1] = iArr6[0];
            }
            if (!EGL14.eglInitialize(c1783920wPj.LIZJ, iArr4, 0, iArr4, 1)) {
                LIZ("eglInitialize");
            } else {
                String.format("eglInitialize - major: %d, minor: %d", Integer.valueOf(iArr4[0]), Integer.valueOf(iArr4[1]));
                C1784050wPw.LIZJ("BXSharedContext");
                if (!EGL14.eglChooseConfig(c1783920wPj.LIZJ, iArr2, 0, eGLConfigArr, 0, 1, iArr3, 0)) {
                    LIZ("eglChooseConfig");
                } else {
                    Object[] objArr = new Object[2];
                    objArr[0] = Integer.valueOf(iArr3[0]);
                    if (eGLContext2 == EGL14.EGL_NO_CONTEXT) {
                        str = "NO";
                    } else {
                        str = "YES";
                    }
                    objArr[1] = str;
                    String.format("Config num: %d, has sharedContext: %s", objArr);
                    C1784050wPw.LIZJ("BXSharedContext");
                    EGLConfig eGLConfig = eGLConfigArr[0];
                    c1783920wPj.LIZIZ = eGLConfig;
                    EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(c1783920wPj.LIZJ, eGLConfig, eGLContext2, iArr, 0);
                    c1783920wPj.LIZ = eGLContextEglCreateContext;
                    if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
                        LIZ("eglCreateContext");
                    } else {
                        iArr5[0] = 12344;
                        iArr5[2] = 12344;
                        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(c1783920wPj.LIZJ, c1783920wPj.LIZIZ, obj, iArr5, 0);
                        c1783920wPj.LIZLLL = eGLSurfaceEglCreateWindowSurface;
                        if (eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
                            LIZ("eglCreateSurface");
                        } else if (!EGL14.eglMakeCurrent(c1783920wPj.LIZJ, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, c1783920wPj.LIZ)) {
                            LIZ("eglMakeCurrent");
                        } else {
                            int[] iArr7 = new int[1];
                            EGL14.eglQueryContext(c1783920wPj.LIZJ, c1783920wPj.LIZ, 12440, iArr7, 0);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("EGLContext created, client version ");
                            sb.append(iArr7[0]);
                            StringBuilderCache.release(sb);
                            C1784050wPw.LIZJ("BXSharedContext");
                            return c1783920wPj;
                        }
                    }
                }
            }
        }
        c1783920wPj.LIZJ();
        return null;
    }
}
