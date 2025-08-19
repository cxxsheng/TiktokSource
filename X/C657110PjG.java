package X;

import Y.ARunnableS351S0100000_15;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.view.Surface;
import com.bytedance.android.live.broadcast.stream.capture.OpenGLUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.utils.ThreadUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;
import t.TimonTransmit;

/* renamed from: X.0PjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657110PjG implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {
    public DelegateOnFrameAvailableListener _d_p;
    public final GLSurfaceView a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final FloatBuffer i;
    public final FloatBuffer j;
    public final FloatBuffer k;
    public InterfaceC657090PjE l;

    /* renamed from: m, reason: collision with root package name */
    public SurfaceTexture f1970m;
    public List<InterfaceC637850OtI> n;
    public int o = 36197;
    public EGLContext p;
    public GLThread q;

    public final void finalize() throws Throwable {
        GLThread gLThread = this.q;
        if (gLThread != null) {
            gLThread.quit();
            this.q = null;
        }
        super.finalize();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.a.requestRender();
    }

    public C657110PjG(GLSurfaceView gLSurfaceView) {
        float f;
        float f2;
        float f3;
        this.a = gLSurfaceView;
        gLSurfaceView.setEGLContextClientVersion(2);
        gLSurfaceView.setPreserveEGLContextOnPause(true);
        gLSurfaceView.setEGLContextFactory(new GLSurfaceView.EGLContextFactory() { // from class: X.0OjS
            @Override // android.opengl.GLSurfaceView.EGLContextFactory
            public final void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
                if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                    GLThread gLThread = this.LIZ.q;
                    if (gLThread != null) {
                        gLThread.quit();
                        this.LIZ.q = null;
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("eglDestroyContext");
                sb.append(egl10.eglGetError());
                throw new RuntimeException(StringBuilderCache.release(sb));
            }

            @Override // android.opengl.GLSurfaceView.EGLContextFactory
            public final EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
                int[] iArr = {12440, 2, 12344};
                EGLContext[] eGLContextArr = {null};
                C657110PjG c657110PjG = this.LIZ;
                if (c657110PjG.q == null) {
                    c657110PjG.q = new GLThread("ImageCaptureThread");
                    ThreadMethodProxy.start(this.LIZ.q);
                }
                ThreadUtils.invokeAtFrontUninterruptibly(this.LIZ.q.getHandler(), new ARunnableS351S0100000_15(eGLContextArr, 13));
                if (eGLContextArr[0] == null) {
                    eGLContextArr[0] = EGL10.EGL_NO_CONTEXT;
                }
                this.LIZ.p = egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContextArr[0], iArr);
                return this.LIZ.p;
            }
        });
        gLSurfaceView.setRenderer(this);
        gLSurfaceView.setRenderMode(0);
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.i = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(C657120PjH.LIZJ);
        floatBufferAsFloatBuffer.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.j = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(C657120PjH.LIZ);
        floatBufferAsFloatBuffer2.position(0);
        float[] fArr = C657120PjH.LIZIZ;
        float[] fArr2 = new float[8];
        if (fArr[0] == 0.0f) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        fArr2[0] = f;
        fArr2[1] = fArr[1];
        if (fArr[2] == 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        fArr2[2] = f2;
        fArr2[3] = fArr[3];
        if (fArr[4] == 0.0f) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        fArr2[4] = f3;
        fArr2[5] = fArr[5];
        fArr2[6] = fArr[6] == 0.0f ? 1.0f : 0.0f;
        fArr2[7] = fArr[7];
        FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.k = floatBufferAsFloatBuffer3;
        floatBufferAsFloatBuffer3.put(fArr2);
        floatBufferAsFloatBuffer3.position(0);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        this.f1970m.updateTexImage();
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.b);
        this.i.position(0);
        GLES20.glVertexAttribPointer(this.c, 2, 5126, false, 0, (Buffer) this.i);
        GLES20.glEnableVertexAttribArray(this.c);
        this.j.position(0);
        GLES20.glVertexAttribPointer(this.e, 2, 5126, false, 0, (Buffer) this.j);
        GLES20.glEnableVertexAttribArray(this.e);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f);
        GLES20.glUniform1i(this.d, 0);
        GLES20.glDrawArrays(5, 0, 4);
        OpenGLUtils.checkGlError("ImageCapture");
        int i = this.f;
        if (3553 == this.o) {
            GLES20.glBindFramebuffer(36160, this.g);
            this.k.position(0);
            GLES20.glVertexAttribPointer(this.e, 2, 5126, false, 0, (Buffer) this.k);
            GLES20.glEnableVertexAttribArray(this.e);
            GLES20.glDrawArrays(5, 0, 4);
            OpenGLUtils.checkGlError("ImageCapture");
            GLES20.glBindFramebuffer(36160, 0);
            i = this.h;
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            List<InterfaceC637850OtI> list = this.n;
            if (list == null) {
                return;
            }
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((InterfaceC637850OtI) it.next()).LIZIZ(i, this.o, this.a.getWidth(), this.a.getHeight(), jCurrentTimeMillis, this.p);
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.b = OpenGLUtils.loadProgram("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n\nvarying vec2 textureCoordinate;\n\nvoid main()\n{\n   textureCoordinate = inputTextureCoordinate.xy;\n   gl_Position = position;\n}", "#extension GL_OES_EGL_image_external : require\n\nprecision mediump float;\nvarying vec2 textureCoordinate;\nuniform samplerExternalOES inputImageTexture;\n\nvoid main()\n{\n gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceCreated: OES programId=");
        sb.append(this.b);
        StringBuilderCache.release(sb);
        this.c = GLES20.glGetAttribLocation(this.b, "position");
        this.d = GLES20.glGetUniformLocation(this.b, "inputImageTexture");
        this.e = GLES20.glGetAttribLocation(this.b, "inputTextureCoordinate");
        this.f = OpenGLUtils.getExternalOESTextureID();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSurfaceCreated: OES textureId=");
        sb2.append(this.f);
        StringBuilderCache.release(sb2);
        OpenGLUtils.checkGlError("ImageCapture");
        if (3553 == this.o) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.g = iArr[0];
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onSurfaceCreated: frameBuffer=");
            sb3.append(this.g);
            StringBuilderCache.release(sb3);
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr2, 0);
            this.h = iArr2[0];
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onSurfaceCreated: frameBufferTextureId=");
            sb4.append(this.h);
            StringBuilderCache.release(sb4);
            int i = this.h;
            int i2 = this.g;
            int width = this.a.getWidth();
            int height = this.a.getHeight();
            GLES20.glBindTexture(3553, i);
            GLES20.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, null);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLES20.glBindFramebuffer(36160, i2);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f);
        this.f1970m = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(this.a.getWidth(), this.a.getHeight());
        TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.f1970m, this);
        final Surface surface = new Surface(this.f1970m);
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0PjF
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC657090PjE interfaceC657090PjE = this.a.l;
                if (interfaceC657090PjE != null) {
                    interfaceC657090PjE.LIZ();
                }
            }
        });
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }
}
