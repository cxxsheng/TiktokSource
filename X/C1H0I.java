package X;

import android.graphics.Rect;
import android.opengl.GLES20;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.livestreamv2.ILiveStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H0I, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H0I {
    public final Surface LIZ;
    public final String LIZIZ;
    public TransmitHandler LIZJ;
    public InterfaceC639450Ovs LIZLLL;
    public final C1468270oCc LJ;
    public EGL10 LJFF;
    public EGLDisplay LJI;
    public EGLContext LJII;
    public EGLSurface LJIIIIZZ;
    public EGLContext LJIIIZ;
    public int LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final FloatBuffer LJIILIIL;
    public final FloatBuffer LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;

    public final void LIZ() {
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.LJIILL);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.LJIIJ);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10242, 10497);
        GLES20.glTexParameteri(3553, 10243, 10497);
        GLES20.glUniform1i(this.LJIJ, 0);
        GLES20.glEnableVertexAttribArray(this.LJIILLIIL);
        GLES20.glVertexAttribPointer(this.LJIILLIIL, 2, 5126, false, 0, (Buffer) this.LJIILIIL);
        GLES20.glEnableVertexAttribArray(this.LJIIZILJ);
        GLES20.glVertexAttribPointer(this.LJIIZILJ, 2, 5126, false, 0, (Buffer) this.LJIILJJIL);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.LJIILLIIL);
        GLES20.glDisableVertexAttribArray(this.LJIIZILJ);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, 0);
        GLES20.glFlush();
        EGL10 egl10 = this.LJFF;
        if (egl10 != null) {
            egl10.eglSwapBuffers(this.LJI, this.LJIIIIZZ);
        }
    }

    public final void LIZIZ() {
        EGLDisplay eGLDisplayEglGetDisplay;
        EGLContext eGLContextEglCreateContext;
        EGLSurface eGLSurfaceEglCreateWindowSurface;
        InterfaceC1162204Zt<Rect> interfaceC1162204ZtZk1;
        Rect value;
        if (!this.LIZ.isValid()) {
            C268930AZc.LIZIZ(this.LIZIZ, "littleWindowSurface invalid", null);
            return;
        }
        EGL10 egl10 = this.LJFF;
        if (egl10 != null) {
            eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        } else {
            eGLDisplayEglGetDisplay = null;
        }
        this.LJI = eGLDisplayEglGetDisplay;
        if (Intrinsics.areEqual(eGLDisplayEglGetDisplay, EGL10.EGL_NO_DISPLAY)) {
            C268930AZc.LIZIZ(this.LIZIZ, "littleWindowSurface eglGetDisplay failed", null);
            return;
        }
        int[] iArr = new int[2];
        EGL10 egl102 = this.LJFF;
        if (egl102 != null && !egl102.eglInitialize(this.LJI, iArr)) {
            C268930AZc.LIZIZ(this.LIZIZ, "littleWindowSurface eglInitialize failed", null);
            return;
        }
        int[] iArr2 = {MessageConstant.CommandId.COMMAND_NOTIFICATION_ADVANCE, 32, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12339, 4, 12344};
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        EGL10 egl103 = this.LJFF;
        if (egl103 != null && !egl103.eglChooseConfig(this.LJI, iArr2, eGLConfigArr, 1, iArr3)) {
            C268930AZc.LIZIZ(this.LIZIZ, "liveSurface eglChooseConfig failed", null);
            return;
        }
        int[] iArr4 = {12440, 2, 12344};
        EGL10 egl104 = this.LJFF;
        if (egl104 != null) {
            eGLContextEglCreateContext = egl104.eglCreateContext(this.LJI, eGLConfigArr[0], this.LJIIIZ, iArr4);
        } else {
            eGLContextEglCreateContext = null;
        }
        this.LJII = eGLContextEglCreateContext;
        if (Intrinsics.areEqual(eGLContextEglCreateContext, EGL10.EGL_NO_CONTEXT)) {
            C268930AZc.LIZIZ(this.LIZIZ, "littleWindowSurface eglCreateContext failed", null);
            return;
        }
        EGL10 egl105 = this.LJFF;
        if (egl105 != null) {
            eGLSurfaceEglCreateWindowSurface = egl105.eglCreateWindowSurface(this.LJI, eGLConfigArr[0], this.LIZ, new int[]{12344});
        } else {
            eGLSurfaceEglCreateWindowSurface = null;
        }
        this.LJIIIIZZ = eGLSurfaceEglCreateWindowSurface;
        if (Intrinsics.areEqual(eGLSurfaceEglCreateWindowSurface, EGL10.EGL_NO_SURFACE)) {
            C268930AZc.LIZIZ(this.LIZIZ, "littleWindowSurface eglCreateWindowSurface failed", null);
            return;
        }
        EGL10 egl106 = this.LJFF;
        if (egl106 != null) {
            EGLDisplay eGLDisplay = this.LJI;
            EGLSurface eGLSurface = this.LJIIIIZZ;
            if (!egl106.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.LJII)) {
                C268930AZc.LIZIZ(this.LIZIZ, "littleWindowSurface initEGL eglMakeCurrent failed", null);
                return;
            }
        }
        int iLIZJ = LIZJ(35633, this.LJIIJJI);
        int iLIZJ2 = LIZJ(35632, this.LJIIL);
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.LJIILL = iGlCreateProgram;
        if (iGlCreateProgram == 0) {
            C268930AZc.LIZIZ(this.LIZIZ, "glCreateProgram failed", null);
            return;
        }
        GLES20.glAttachShader(iGlCreateProgram, iLIZJ);
        GLES20.glAttachShader(this.LJIILL, iLIZJ2);
        GLES20.glLinkProgram(this.LJIILL);
        int[] iArr5 = new int[1];
        GLES20.glGetProgramiv(this.LJIILL, 35714, iArr5, 0);
        if (iArr5[0] != 1) {
            String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(this.LJIILL);
            GLES20.glDeleteProgram(this.LJIILL);
            String str = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("glLinkProgram failed, error:");
            sb.append(strGlGetProgramInfoLog);
            C268930AZc.LIZIZ(str, StringBuilderCache.release(sb), null);
            return;
        }
        this.LJIIZILJ = GLES20.glGetAttribLocation(this.LJIILL, "aTextureCoord");
        this.LJIILLIIL = GLES20.glGetAttribLocation(this.LJIILL, "aPosition");
        this.LJIJ = GLES20.glGetUniformLocation(this.LJIILL, "sTexture");
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ == null || (interfaceC1162204ZtZk1 = c1461850o2GLIZ.Zk1()) == null || (value = interfaceC1162204ZtZk1.getValue()) == null) {
            return;
        }
        GLES20.glViewport(0, 0, value.width(), value.height());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0oCc] */
    public C1H0I(Surface littleWindowSurface) {
        Intrinsics.checkNotNullParameter(littleWindowSurface, "littleWindowSurface");
        this.LIZ = littleWindowSurface;
        this.LIZIZ = "CameraPreviewRenderer";
        this.LJ = new ILiveStream.ITextureFrameAvailableListener() { // from class: X.0oCc
            @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
            public final void onTextureFrameAvailable(final EGLContext eGLContext, final int i, boolean z, int i2, int i3, long j, float[] fArr, Object... extraDatas) {
                Intrinsics.checkNotNullParameter(extraDatas, "extraDatas");
                final C1H0I c1h0i = this.a;
                TransmitHandler transmitHandler = c1h0i.LIZJ;
                if (transmitHandler != null) {
                    transmitHandler.post(new Runnable() { // from class: X.0oCd
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1H0I c1h0i2 = c1h0i;
                            if (c1h0i2.LJIIJ == 0) {
                                c1h0i2.LJIIIZ = eGLContext;
                                c1h0i2.LJIIJ = i;
                                try {
                                    c1h0i2.LIZIZ();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min61.cas.CameraPreviewRenderer$previewTextureFrameAvailableListener$1$onTextureFrameAvailable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    C1H0I c1h0i3 = c1h0i;
                                    c1h0i3.LJIIJ = 0;
                                    C268930AZc.LIZIZ(c1h0i3.LIZIZ, "initEGL failed", e);
                                    return;
                                }
                            }
                            try {
                                c1h0i.LIZ();
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.l.o.im.min61.cas.CameraPreviewRenderer$previewTextureFrameAvailableListener$1$onTextureFrameAvailable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                C268930AZc.LIZIZ(c1h0i.LIZIZ, "drawTexture failed", e2);
                            }
                        }
                    });
                }
            }
        };
        this.LJIIJJI = "\n        attribute vec4 aPosition;\n        attribute vec2 aTextureCoord;\n        varying vec2 vTextureCoord;\n\n        void main() {\n            gl_Position = aPosition;\n            vTextureCoord = aTextureCoord;\n        }\n    ";
        this.LJIIL = "\n        precision mediump float;\n        varying vec2 vTextureCoord;\n        uniform sampler2D sTexture;\n\n        void main() {\n            gl_FragColor = texture2D(sTexture, vTextureCoord);\n        }\n    ";
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.LJIILIIL = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer2.put(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        this.LJIILJJIL = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.position(0);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("mg_cast_camera_preview_EGLRender");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "CameraPreviewRenderer_<init>_renderHandler");
        this.LIZJ = transmitHandler;
        EGL egl = EGLContext.getEGL();
        Intrinsics.checkNotNull(egl, "null cannot be cast to non-null type javax.microedition.khronos.egl.EGL10");
        this.LJFF = (EGL10) egl;
    }

    public final int LIZJ(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        if (iGlCreateShader == 0) {
            String str2 = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("glCreateShader failed, type: ");
            sb.append(i);
            sb.append(", source: ");
            sb.append(str);
            C268930AZc.LIZIZ(str2, StringBuilderCache.release(sb), null);
            return 0;
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
            GLES20.glDeleteShader(iGlCreateShader);
            String str3 = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("glCompileShader failed, error:");
            sb2.append(strGlGetShaderInfoLog);
            C268930AZc.LIZIZ(str3, StringBuilderCache.release(sb2), null);
        }
        return iGlCreateShader;
    }
}
