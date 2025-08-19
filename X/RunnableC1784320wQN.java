package X;

import android.media.Image;
import android.media.ImageReader;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.UnityRecorderV2;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.json.JSONException;

/* renamed from: X.0wQN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1784320wQN extends AbstractC1784360wQR implements Runnable {
    public static long A;
    public static long B;
    public static long C;
    public static final float[] z = new float[16];
    public CallbackRunnable _d_p;
    public C1784380wQT j;
    public C1784330wQO k;
    public C1784300wQL l;

    /* renamed from: m, reason: collision with root package name */
    public int f3751m;
    public final C1784430wQY n;
    public volatile HandlerC1784310wQM o;
    public volatile EGLContext p;
    public volatile boolean q;
    public volatile boolean r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1784420wQX f3752t;
    public int u;
    public volatile TransmitThread v;
    public final InterfaceC1784410wQW w;
    public volatile Surface x;
    public int y;

    @Override // java.lang.Runnable
    public final void run() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlesTextureReader", "run() mHandler = new EncoderHandler(this);");
        }
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0wQM
            public final WeakReference<RunnableC1784320wQN> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                this.r = new WeakReference<>(this);
            }

            public final void LJI(Message message) throws JSONException {
                int i = message.what;
                Object obj = message.obj;
                RunnableC1784320wQN runnableC1784320wQN = this.r.get();
                if (runnableC1784320wQN == null) {
                    RecorderLog.LJI("GlesTextureReader", "EncoderHandler.handleMessage: encoder is null");
                }
                int i2 = 0;
                switch (i) {
                    case 0:
                        runnableC1784320wQN.LIZLLL((EGLContext) obj);
                        break;
                    case 1:
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("GlesTextureReader", "handleStopRecording");
                        }
                        runnableC1784320wQN.q = false;
                        runnableC1784320wQN.LJ();
                        runnableC1784320wQN.LIZ();
                        break;
                    case 2:
                        if (RecorderLog.LIZJ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("before handleFrameAvailable ts=");
                            sb.append((message.arg1 << 32) | (message.arg2 & 4294967295L));
                            RecorderLog.LIZ("GlesTextureReader", StringBuilderCache.release(sb));
                        }
                        long jNanoTime = (System.nanoTime() - RunnableC1784320wQN.A) - RunnableC1784320wQN.C;
                        if (RecorderLog.LIZJ()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handleFrameAvailable pt=");
                            sb2.append(jNanoTime);
                            RecorderLog.LIZ("GlesTextureReader", StringBuilderCache.release(sb2));
                        }
                        if (runnableC1784320wQN.l == null) {
                            RecorderLog.LIZIZ("GlesTextureReader", "handleFrameAvailable full screen is null");
                            C1784450wQa.LIZ().LIZIZ(0, 11300, jNanoTime / 1000, null);
                            break;
                        } else {
                            float[] fArr = RunnableC1784320wQN.z;
                            Matrix.setIdentityM(fArr, 0);
                            C1784300wQL c1784300wQL = runnableC1784320wQN.l;
                            int i3 = runnableC1784320wQN.f3751m;
                            C1784280wQJ c1784280wQJ = c1784300wQL.LIZIZ;
                            float[] fArr2 = C1784290wQK.LIZ;
                            FloatBuffer vertexArray = c1784300wQL.LIZ.getVertexArray();
                            int vertexCount = c1784300wQL.LIZ.getVertexCount();
                            int coordsPerVertex = c1784300wQL.LIZ.getCoordsPerVertex();
                            int vertexStride = c1784300wQL.LIZ.getVertexStride();
                            FloatBuffer texCoordArray = c1784300wQL.LIZ.getTexCoordArray();
                            int texCoordStride = c1784300wQL.LIZ.getTexCoordStride();
                            c1784280wQJ.getClass();
                            C1784290wQK.LIZ("draw start");
                            GLES20.glUseProgram(C1784280wQJ.LJIIJJI);
                            C1784290wQK.LIZ("glUseProgram");
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(c1784280wQJ.LJII, i3);
                            GLES20.glUniformMatrix4fv(c1784280wQJ.LIZ, 1, false, fArr2, 0);
                            C1784290wQK.LIZ("glUniformMatrix4fv");
                            GLES20.glUniformMatrix4fv(c1784280wQJ.LIZIZ, 1, false, fArr, 0);
                            C1784290wQK.LIZ("glUniformMatrix4fv");
                            GLES20.glEnableVertexAttribArray(c1784280wQJ.LJFF);
                            C1784290wQK.LIZ("glEnableVertexAttribArray");
                            GLES20.glVertexAttribPointer(c1784280wQJ.LJFF, coordsPerVertex, 5126, false, vertexStride, (Buffer) vertexArray);
                            C1784290wQK.LIZ("glVertexAttribPointer");
                            GLES20.glEnableVertexAttribArray(c1784280wQJ.LJI);
                            C1784290wQK.LIZ("glEnableVertexAttribArray");
                            GLES20.glVertexAttribPointer(c1784280wQJ.LJI, 2, 5126, false, texCoordStride, (Buffer) texCoordArray);
                            C1784290wQK.LIZ("glVertexAttribPointer");
                            int i4 = c1784280wQJ.LIZJ;
                            if (i4 >= 0) {
                                GLES20.glUniform1fv(i4, 9, c1784280wQJ.LJIIIIZZ, 0);
                                GLES20.glUniform2fv(c1784280wQJ.LIZLLL, 9, c1784280wQJ.LJIIIZ, 0);
                                GLES20.glUniform1f(c1784280wQJ.LJ, c1784280wQJ.LJIIJ);
                            }
                            GLES20.glDrawArrays(5, 0, vertexCount);
                            C1784290wQK.LIZ("glDrawArrays");
                            GLES20.glDisableVertexAttribArray(c1784280wQJ.LJFF);
                            GLES20.glDisableVertexAttribArray(c1784280wQJ.LJI);
                            GLES20.glBindTexture(c1784280wQJ.LJII, 0);
                            GLES20.glUseProgram(0);
                            C1784380wQT c1784380wQT = runnableC1784320wQN.j;
                            if (c1784380wQT != null) {
                                EGLExt.eglPresentationTimeANDROID(c1784380wQT.LIZ.LIZ, c1784380wQT.LIZIZ, jNanoTime);
                                if (!EGL14.eglSwapBuffers(c1784380wQT.LIZ.LIZ, c1784380wQT.LIZIZ) && RecorderLog.LIZJ()) {
                                    RecorderLog.LIZ("GlUtil", "WARNING: swapBuffers() failed");
                                }
                            }
                            if (RecorderLog.LIZJ()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("handleFrameAvailable end pt=");
                                sb3.append(jNanoTime);
                                RecorderLog.LIZ("GlesTextureReader", StringBuilderCache.release(sb3));
                                break;
                            }
                        }
                        break;
                    case 3:
                        int i5 = message.arg1;
                        if (RecorderLog.LIZJ()) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("handleSetTexture ");
                            sb4.append(i5);
                            RecorderLog.LIZ("GlesTextureReader", StringBuilderCache.release(sb4));
                        }
                        runnableC1784320wQN.f3751m = i5;
                        break;
                    case 4:
                        EGLContext eGLContext = (EGLContext) message.obj;
                        if (RecorderLog.LIZJ()) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("handleUpdatedSharedContext ");
                            sb5.append(eGLContext);
                            RecorderLog.LIZ("GlesTextureReader", StringBuilderCache.release(sb5));
                        }
                        C1784380wQT c1784380wQT2 = runnableC1784320wQN.j;
                        C1784330wQO c1784330wQO = c1784380wQT2.LIZ;
                        EGLSurface eGLSurface = c1784380wQT2.LIZIZ;
                        EGLDisplay eGLDisplay = c1784330wQO.LIZ;
                        EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
                        EGL14.eglDestroySurface(c1784330wQO.LIZ, eGLSurface);
                        c1784380wQT2.LIZIZ = EGL14.EGL_NO_SURFACE;
                        C1784300wQL c1784300wQL2 = runnableC1784320wQN.l;
                        if (c1784300wQL2.LIZIZ != null) {
                            c1784300wQL2.LIZIZ = null;
                        }
                        runnableC1784320wQN.k.LIZJ();
                        C1784330wQO c1784330wQO2 = new C1784330wQO(eGLContext, 1);
                        runnableC1784320wQN.k = c1784330wQO2;
                        C1784380wQT c1784380wQT3 = runnableC1784320wQN.j;
                        if (c1784380wQT3.LIZJ == null) {
                            RecorderLog.LJFF("GlUtil", new RuntimeException("not yet implemented for SurfaceTexture"));
                        }
                        c1784380wQT3.LIZ = c1784330wQO2;
                        c1784380wQT3.LIZ(c1784380wQT3.LIZJ);
                        runnableC1784320wQN.j.LIZIZ();
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("GlesTextureReader", "#handleUpdatedSharedContext before mFullScreen = new FullFrameRec");
                        }
                        if (runnableC1784320wQN.l == null) {
                            C1784280wQJ c1784280wQJ2 = new C1784280wQJ(0);
                            int i6 = runnableC1784320wQN.n.LIZ;
                            if (i6 == 1 || i6 == 3) {
                                i2 = 2;
                            }
                            runnableC1784320wQN.l = new C1784300wQL(c1784280wQJ2, i2);
                        }
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("GlesTextureReader", "#handleUpdatedSharedContext before mFullScreen = new FullFrameRec");
                            break;
                        }
                        break;
                    case 5:
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("GlesTextureReader", "case MSG_QUIT");
                        }
                        ThreadMethodProxy.quit(Looper.myLooper());
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("GlesTextureReader", "after quit");
                            break;
                        }
                        break;
                    case 6:
                        InterfaceC1784420wQX interfaceC1784420wQX = runnableC1784320wQN.f3752t;
                        if (interfaceC1784420wQX != null) {
                            ((UnityRecorderV2) interfaceC1784420wQX).LIZLLL();
                            break;
                        }
                        break;
                    default:
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("Unhandled msg what=");
                        sb6.append(i);
                        RecorderLog.LJFF("GlesTextureReader", new RuntimeException(StringBuilderCache.release(sb6)));
                        break;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "GlesTextureReader_run_mHandler");
        this.o = (HandlerC1784310wQM) transmitHandler;
        this.q = true;
        LIZLLL(this.p);
        Looper.loop();
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlesTextureReader", "Encoder thread exiting");
        }
        this.s = false;
        this.q = false;
        this.o = null;
    }

    public final void LJFF() {
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlesTextureReader", "#stopRecording");
        }
        if (!this.s) {
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("GlesTextureReader", "Already call stop method");
                return;
            }
            return;
        }
        this.s = false;
        HandlerC1784310wQM handlerC1784310wQM = this.o;
        if (handlerC1784310wQM != null) {
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("GlesTextureReader", "send MSG_STOP_RECORDING & MSG_QUIT");
            }
            QmiHandler.removeMessages2(handlerC1784310wQM, 2);
            handlerC1784310wQM.sendMessage(handlerC1784310wQM.obtainMessage(1));
            return;
        }
        if (!this.r) {
            return;
        }
        this.r = false;
        LIZ();
    }

    public final synchronized void LJ() {
        boolean z2;
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlesTextureReader", "#releaseReader");
        }
        HandlerC1784310wQM handlerC1784310wQM = this.o;
        if (handlerC1784310wQM != null) {
            QmiHandler.removeMessages2(handlerC1784310wQM, 2);
        }
        LIZIZ();
        boolean z3 = true;
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#releaseReader mInputWindowSurface is null:");
            if (this.j == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            RecorderLog.LIZ("GlesTextureReader", StringBuilderCache.release(sb));
        }
        C1784380wQT c1784380wQT = this.j;
        if (c1784380wQT != null) {
            C1784330wQO c1784330wQO = c1784380wQT.LIZ;
            EGLSurface eGLSurface = c1784380wQT.LIZIZ;
            EGLDisplay eGLDisplay = c1784330wQO.LIZ;
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroySurface(c1784330wQO.LIZ, eGLSurface);
            c1784380wQT.LIZIZ = EGL14.EGL_NO_SURFACE;
            Surface surface = c1784380wQT.LIZJ;
            if (surface != null) {
                if (c1784380wQT.LIZLLL) {
                    surface.release();
                }
                c1784380wQT.LIZJ = null;
            }
            this.j = null;
        }
        if (RecorderLog.LIZJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#releaseReader mFullScreen is null:");
            if (this.l != null) {
                z3 = false;
            }
            sb2.append(z3);
            RecorderLog.LIZ("GlesTextureReader", StringBuilderCache.release(sb2));
        }
    }

    public final void LIZLLL(EGLContext eGLContext) {
        Surface surface;
        int i;
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlesTextureReader", "handleStartRecording");
        }
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlesTextureReader", "#prepare");
        }
        if (this.k == null) {
            this.k = new C1784330wQO(eGLContext, 3);
        }
        if (this.x != null) {
            surface = this.x;
        } else {
            if (!this.h) {
                this.h = true;
                ImageReader imageReaderNewInstance = ImageReader.newInstance(this.b, this.c, 1, 1);
                this.a = imageReaderNewInstance;
                imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: X.0wQQ
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader) throws JSONException {
                        if (RecorderLog.LIZJ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onImageAvailable, current thread is ");
                            sb.append(ThreadMethodProxy.currentThread().getName());
                            RecorderLog.LIZ("RgbaReaderBase", StringBuilderCache.release(sb));
                        }
                        long timestamp = -1;
                        try {
                            Image imageAcquireNextImage = this.a.acquireNextImage();
                            if (imageAcquireNextImage != null && this.h) {
                                timestamp = imageAcquireNextImage.getTimestamp();
                                if (RecorderLog.LIZJ()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onImageAvailable: get image pts(ns)=");
                                    sb2.append(timestamp);
                                    RecorderLog.LIZ("RgbaReaderBase", StringBuilderCache.release(sb2));
                                }
                                if (RecorderLog.LIZJ()) {
                                    RecorderLog.LIZ("RgbaReaderBase", "getRgbaFromImage");
                                }
                                byte[] bArrLIZJ = this.LIZJ(imageAcquireNextImage);
                                if (bArrLIZJ != null && this.i != null) {
                                    if (RecorderLog.LIZJ()) {
                                        RecorderLog.LIZ("RgbaReaderBase", "Image onImageAvailable image");
                                    }
                                    ((UnityRecorderV2) this.i).LIZ(imageAcquireNextImage.getWidth(), timestamp, bArrLIZJ, imageAcquireNextImage.getHeight());
                                }
                                if (RecorderLog.LIZJ()) {
                                    RecorderLog.LIZ("RgbaReaderBase", "Image onImageAvailable closeimage");
                                }
                                imageAcquireNextImage.close();
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.gre3.gra3.com.RgbaReaderBase$1", "oimava", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            RecorderLog.ILogger iLogger = RecorderLog.LIZ;
                            if (iLogger != null) {
                                iLogger.w(RecorderLog.LIZLLL("RgbaReaderBase"), "Failed to convert image.", e);
                            } else {
                                RecorderLog.LIZLLL("RgbaReaderBase");
                            }
                            C1784450wQa.LIZ().LIZIZ(0, 11400, timestamp / 1000, null);
                        }
                    }
                }, null);
            }
            surface = this.a.getSurface();
        }
        C1784380wQT c1784380wQT = this.j;
        if (c1784380wQT != null) {
            C1784330wQO c1784330wQO = c1784380wQT.LIZ;
            EGLSurface eGLSurface = c1784380wQT.LIZIZ;
            EGLDisplay eGLDisplay = c1784330wQO.LIZ;
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroySurface(c1784330wQO.LIZ, eGLSurface);
            c1784380wQT.LIZIZ = EGL14.EGL_NO_SURFACE;
            Surface surface2 = c1784380wQT.LIZJ;
            if (surface2 != null) {
                if (c1784380wQT.LIZLLL) {
                    surface2.release();
                }
                c1784380wQT.LIZJ = null;
            }
            this.j = null;
        }
        C1784380wQT c1784380wQT2 = new C1784380wQT(this.k, surface);
        this.j = c1784380wQT2;
        c1784380wQT2.LIZIZ();
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlesTextureReader", "#prepare before mFullScreen = new FullFrameRec");
        }
        if (this.l == null) {
            C1784280wQJ c1784280wQJ = new C1784280wQJ(this.y);
            int i2 = this.n.LIZ;
            if (i2 != 1 && i2 != 3) {
                i = 0;
            } else {
                i = 2;
            }
            this.l = new C1784300wQL(c1784280wQJ, i);
        }
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlesTextureReader", "#prepare after mFullScreen = new FullFrameRec");
        }
    }

    public RunnableC1784320wQN(UnityRecorderV2 unityRecorderV2, C1784430wQY c1784430wQY, UnityRecorderV2 unityRecorderV22) {
        super(unityRecorderV2);
        this.n = c1784430wQY;
        this.f3752t = unityRecorderV22;
        this.w = unityRecorderV2;
    }
}
