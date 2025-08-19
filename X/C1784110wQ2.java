package X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import javax.microedition.khronos.opengles.GL10;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0wQ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784110wQ2 implements GLSurfaceView.Renderer {
    public final GLSurfaceView a;
    public SurfaceTexture b;
    public int c;
    public final C1784090wQ0 d;
    public final C1784090wQ0 e;
    public EGLDisplay f;
    public EGLContext g;
    public Surface h;
    public EGLSurface i;
    public float[] j;
    public final float[] k;
    public final float[] l;

    /* renamed from: m, reason: collision with root package name */
    public final float[] f3750m;
    public EGLDisplay n;
    public EGLContext o;
    public EGLSurface p;

    public final void LIZIZ() {
        if (this.h != null && this.p == null) {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            this.n = eGLDisplayEglGetDisplay;
            int[] iArr = new int[2];
            EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            EGL14.eglChooseConfig(this.n, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
            EGLConfig eGLConfig = eGLConfigArr[0];
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.n, eGLConfig, this.g, new int[]{12440, 2, 12344}, 0);
            this.o = eGLContextEglCreateContext;
            if (Intrinsics.areEqual(eGLContextEglCreateContext, EGL14.EGL_NO_CONTEXT)) {
                C1EWD.LIZJ(4, "AVRecordGLSurfaceView", "create sharecontext error");
            } else {
                C1EWD.LIZJ(4, "AVRecordGLSurfaceView", "create sharecontext success");
            }
            EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.n, eGLConfig, this.h, new int[]{12344}, 0);
            this.p = eGLSurfaceEglCreateWindowSurface;
            EGL14.eglMakeCurrent(this.n, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.o);
            this.e.LIZJ(this.c);
            EGLDisplay eGLDisplay = this.f;
            EGLSurface eGLSurface = this.i;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.g);
        }
    }

    public C1784110wQ2(GLSurfaceView glSurfaceView) {
        Intrinsics.checkNotNullParameter(glSurfaceView, "glSurfaceView");
        this.a = glSurfaceView;
        this.d = new C1784090wQ0();
        this.e = new C1784090wQ0();
        this.k = new float[16];
        this.l = new float[16];
        this.f3750m = new float[16];
    }

    public static void LIZ(String op) {
        Intrinsics.checkNotNullParameter(op, "op");
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(op);
            sb.append(": glError 0x");
            sb.append(Integer.toHexString(iGlGetError));
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("msg:");
            sb2.append(strRelease);
            C1EWD.LIZJ(4, "AVRecordGLSurfaceView", StringBuilderCache.release(sb2));
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl) {
        Intrinsics.checkNotNullParameter(gl, "gl");
        try {
            LIZIZ();
            SurfaceTexture surfaceTexture = this.b;
            if (surfaceTexture != null && !surfaceTexture.isReleased()) {
                SurfaceTexture surfaceTexture2 = this.b;
                if (surfaceTexture2 != null) {
                    surfaceTexture2.updateTexImage();
                }
                this.d.LIZIZ(this.f3750m);
                EGLSurface eGLSurface = this.p;
                if (eGLSurface != null && this.h != null) {
                    EGL14.eglMakeCurrent(this.n, eGLSurface, eGLSurface, this.o);
                    LIZ("eglMakeCurrent1");
                    this.e.LIZIZ(this.f3750m);
                    EGL14.eglSwapBuffers(this.n, this.p);
                    LIZ("eglSwapBuffers");
                    EGLDisplay eGLDisplay = this.f;
                    EGLSurface eGLSurface2 = this.i;
                    EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, this.g);
                    LIZ("eglMakeCurrent2");
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.avrecord.AVRecordGLSurfaceView$MirrorRenderer", "odrafra", "java/lang/Throwable", ProfileManager.VERSION);
            C1EWD.LIZLLL("AVRecordGLSurfaceView", "onDrawFrame", th);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, javax.microedition.khronos.egl.EGLConfig eGLConfig) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        this.c = i;
        this.d.LIZJ(i);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.c);
        this.b = surfaceTexture;
        Intrinsics.checkNotNull(surfaceTexture);
        TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(surfaceTexture, new SurfaceTexture.OnFrameAvailableListener() { // from class: X.0wQ3
            public DelegateOnFrameAvailableListener _d_p;

            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.a.a.requestRender();
            }
        });
        new Surface(this.b);
        this.g = EGL14.eglGetCurrentContext();
        this.f = EGL14.eglGetCurrentDisplay();
        this.i = EGL14.eglGetCurrentSurface(12377);
        LIZIZ();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl, int i, int i2) {
        Intrinsics.checkNotNullParameter(gl, "gl");
        GLES20.glViewport(0, 0, i, i2);
        float f = i / i2;
        if (0.5625f > f) {
            Matrix.orthoM(this.l, 0, (-f) / 0.5625f, f / 0.5625f, -1.0f, 1.0f, 1.0f, 3.0f);
        } else {
            Matrix.orthoM(this.l, 0, -1.0f, 1.0f, (-0.5625f) / f, 0.5625f / f, 1.0f, 3.0f);
        }
        Matrix.setLookAtM(this.k, 0, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        if (this.j == null) {
            float[] fArr = new float[16];
            this.j = fArr;
            Matrix.setIdentityM(fArr, 0);
        }
        Matrix.multiplyMM(this.f3750m, 0, this.k, 0, this.j, 0);
        float[] fArr2 = this.f3750m;
        Matrix.multiplyMM(fArr2, 0, this.l, 0, fArr2, 0);
    }
}
