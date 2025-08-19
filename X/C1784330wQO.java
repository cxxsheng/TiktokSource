package X;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wQO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784330wQO {
    public EGLDisplay LIZ;
    public EGLContext LIZIZ;
    public EGLConfig LIZJ;

    public final void finalize() throws Throwable {
        try {
            if (this.LIZ != EGL14.EGL_NO_DISPLAY) {
                RecorderLog.LJI("EglCore", "WARNING: EglCore was not explicitly released -- state may be leaked");
                LIZJ();
            }
        } finally {
            super.finalize();
        }
    }

    public final void LIZJ() {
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

    public static void LIZ(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError != 12288) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": EGL error: 0x");
            sb.append(Integer.toHexString(iEglGetError));
            RecorderLog.LIZIZ("EglCore", StringBuilderCache.release(sb));
        }
    }

    public final EGLConfig LIZIZ(int i, int i2) {
        int i3;
        if (i2 >= 3) {
            i3 = 68;
        } else {
            i3 = 4;
        }
        int[] iArr = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, i3, 12344, 0, 12344};
        if ((i & 1) != 0) {
            iArr[10] = 12610;
            iArr[11] = 1;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.LIZ, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unable to find RGB8888 / ");
            sb.append(i2);
            sb.append(" EGLConfig");
            RecorderLog.LJI("EglCore", StringBuilderCache.release(sb));
            return null;
        }
        return eGLConfigArr[0];
    }

    public C1784330wQO(EGLContext eGLContext, int i) {
        this.LIZ = EGL14.EGL_NO_DISPLAY;
        EGLContext eGLContext2 = EGL14.EGL_NO_CONTEXT;
        this.LIZIZ = eGLContext2;
        if (eGLContext == eGLContext2) {
            RecorderLog.LIZIZ("EglCore", "sharedContext is invalid.");
        }
        if (this.LIZ != EGL14.EGL_NO_DISPLAY) {
            RecorderLog.LJFF("EglCore", new RuntimeException("EGL already set up"));
        }
        eGLContext = eGLContext == null ? EGL14.EGL_NO_CONTEXT : eGLContext;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.LIZ = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            RecorderLog.LJFF("EglCore", new RuntimeException("unable to get EGL14 display"));
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.LIZ, iArr, 0, iArr, 1)) {
            this.LIZ = null;
            RecorderLog.LJFF("EglCore", new RuntimeException("unable to initialize EGL14"));
        }
        if ((i & 2) != 0) {
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("EglCore", "Trying GLES 3");
            }
            EGLConfig eGLConfigLIZIZ = LIZIZ(i, 3);
            if (eGLConfigLIZIZ != null) {
                EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.LIZ, eGLConfigLIZIZ, eGLContext, new int[]{12440, 3, 12344}, 0);
                if (EGL14.eglGetError() == 12288) {
                    if (RecorderLog.LIZJ()) {
                        RecorderLog.LIZ("EglCore", "Got GLES 3 config");
                    }
                    this.LIZJ = eGLConfigLIZIZ;
                    this.LIZIZ = eGLContextEglCreateContext;
                }
            }
        }
        if (this.LIZIZ == EGL14.EGL_NO_CONTEXT) {
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("EglCore", "Trying GLES 2");
            }
            EGLConfig eGLConfigLIZIZ2 = LIZIZ(i, 2);
            if (eGLConfigLIZIZ2 == null) {
                RecorderLog.LJFF("EglCore", new RuntimeException("Unable to find a suitable EGLConfig"));
            }
            EGLContext eGLContextEglCreateContext2 = EGL14.eglCreateContext(this.LIZ, eGLConfigLIZIZ2, eGLContext, new int[]{12440, 2, 12344}, 0);
            LIZ("eglCreateContext");
            this.LIZJ = eGLConfigLIZIZ2;
            this.LIZIZ = eGLContextEglCreateContext2;
        }
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.LIZ, this.LIZIZ, 12440, iArr2, 0);
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EGLContext created, client version ");
            sb.append(iArr2[0]);
            RecorderLog.LIZ("EglCore", StringBuilderCache.release(sb));
        }
    }
}
