package X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.GlTextureFrameBuffer;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.video.ExternalVideoCapturer;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.capture.CameraVideoCapturer;
import com.ss.avframework.livestreamv2.capture.IExternalCameraControl;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.filter.FilterManager;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.filter.ve.LiveAlgorithmParam;
import com.ss.avframework.livestreamv2.utils.PrivacyCertManager;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.MatrixUtil;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.VideoFrameStatics;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Deque;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C625770OZo extends VideoCapturer implements VideoCapturer.VideoCapturerObserver, IVideoCapturerControl {
    public final Bundle A;
    public long B;
    public boolean C;
    public boolean D;
    public int E;
    public final RunnableC625830OZu F;
    public final boolean G;
    public final boolean H;
    public IFilterManager H0;
    public JSONObject I;

    /* renamed from: J, reason: collision with root package name */
    public String f1919J;
    public boolean K;
    public C0OZJ L;
    public boolean L0;
    public long M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public final Deque<Integer> f1920O;
    public final boolean P;
    public boolean P0;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public ILiveStream.CameraResolutionListener V0;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public int f1921X;

    /* renamed from: Y, reason: collision with root package name */
    public final LiveAlgorithmParam.RhythmicMotion f1922Y;
    public int Z;
    public final boolean a;
    public final boolean b;
    public final boolean b1;
    public final WeakReference<InterfaceC625910Oa2> c;
    public final HandlerC625760OZn d;
    public final GLThread e;
    public int f;
    public final boolean g;
    public final boolean g1;
    public final boolean h;
    public Handler i;
    public int j;
    public int k;
    public int l;
    public int n;
    public final Object o;
    public Intent p;
    public boolean p1;
    public int q;
    public int r;
    public GlRenderDrawer s;

    /* renamed from: t, reason: collision with root package name */
    public GlTextureFrameBuffer f1923t;
    public boolean u;
    public boolean u1;
    public final RunnableC625740OZl v;
    public C625990OaA v1;
    public VideoCapturer w;
    public C625970Oa8 x;
    public boolean x1;
    public ThreadUtils.ThreadChecker y;
    public C625790OZq y1;
    public final Context z;

    @Override // com.ss.avframework.engine.MediaSource
    public final int status() {
        return this.n;
    }

    public final CameraVideoCapturer LIZIZ() {
        VideoCapturer videoCapturer = this.w;
        if (videoCapturer != null && (videoCapturer instanceof CameraVideoCapturer)) {
            return (CameraVideoCapturer) videoCapturer;
        }
        return null;
    }

    public final void LJIIL() {
        VideoCapturer videoCapturer = this.w;
        if (videoCapturer != null) {
            videoCapturer.stop();
            this.w.release();
            this.w = null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final void cancelAudioFocus() {
        CameraVideoCapturer cameraVideoCapturerLIZIZ = LIZIZ();
        if (cameraVideoCapturerLIZIZ != null) {
            cameraVideoCapturerLIZIZ.cancelAudioFocus();
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final void cancelAutoFocus() {
        CameraVideoCapturer cameraVideoCapturerLIZIZ = LIZIZ();
        if (cameraVideoCapturerLIZIZ != null) {
            cameraVideoCapturerLIZIZ.cancelAudioFocus();
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final boolean currentSupportISPControl() {
        CameraVideoCapturer cameraVideoCapturerLIZIZ = LIZIZ();
        if (cameraVideoCapturerLIZIZ != null && cameraVideoCapturerLIZIZ.currentSupportISPControl()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final IVideoCapturerControl.Range getExposureCompensationRange() {
        CameraVideoCapturer cameraVideoCapturerLIZIZ = LIZIZ();
        if (cameraVideoCapturerLIZIZ != null) {
            return cameraVideoCapturerLIZIZ.getExposureCompensationRange();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final float getInCaptureRealFps() {
        VideoCapturer videoCapturer = this.w;
        if (videoCapturer != null) {
            return videoCapturer.getInCapFps();
        }
        return 0.0f;
    }

    public final void LJI() {
        LJIIL();
        this.w = new C625880OZz(this, this, this.i, this.S);
        LJIIJJI();
        this.w.start(this.j, this.k, this.l);
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final long getCameraAlgorithmState() {
        VideoCapturer videoCapturer = this.w;
        if (videoCapturer != null && (videoCapturer instanceof CameraVideoCapturer)) {
            return ((CameraVideoCapturer) videoCapturer).getCameraAlgorithmState();
        }
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final int getCameraState() {
        VideoCapturer videoCapturer = this.w;
        if (videoCapturer != null && (videoCapturer instanceof CameraVideoCapturer)) {
            return ((CameraVideoCapturer) videoCapturer).getCameraState();
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final JSONObject getRealCameraStatus() {
        IExternalCameraControl.ExternalCameraListener externalCameraListener;
        if (this.g) {
            C0OZJ c0ozj = this.L;
            if (c0ozj == null || (externalCameraListener = c0ozj.LIZ) == null) {
                return null;
            }
            return externalCameraListener.getRealCameraStatus();
        }
        CameraVideoCapturer cameraVideoCapturerLIZIZ = LIZIZ();
        if (cameraVideoCapturerLIZIZ == null) {
            return null;
        }
        return cameraVideoCapturerLIZIZ.getRealCameraStatus();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final void startLiveOneKeyProcess() {
        Bundle bundle = this.A;
        if (bundle != null && bundle.getBoolean("enableOneKeyProcess")) {
            this.f1922Y.setOpenOneKeyProcess(true);
            VideoCapturer videoCapturer = this.w;
            if (videoCapturer != null && (videoCapturer instanceof CameraVideoCapturer)) {
                ((CameraVideoCapturer) videoCapturer).startLiveOneKeyProcess();
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final void stopCameraRhythmAlgorithm() {
        this.f1922Y.setOpenRhythm(false);
        VideoCapturer videoCapturer = this.w;
        if (videoCapturer != null && (videoCapturer instanceof CameraVideoCapturer)) {
            ((CameraVideoCapturer) videoCapturer).stopCameraRhythmAlgorithm();
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final void stopLiveOneKeyProcess() {
        Bundle bundle = this.A;
        if (bundle != null && bundle.getBoolean("enableOneKeyProcess")) {
            this.f1922Y.setOpenOneKeyProcess(false);
            VideoCapturer videoCapturer = this.w;
            if (videoCapturer != null && (videoCapturer instanceof CameraVideoCapturer)) {
                ((CameraVideoCapturer) videoCapturer).stopLiveOneKeyProcess();
            }
        }
    }

    public final void LJIIIIZZ() {
        IFilterManager iFilterManager = this.H0;
        if (iFilterManager != null && this.L0) {
            boolean zIsEnable = iFilterManager.isEnable();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pauseDisableEffect --> isEnable: ");
            sb.append(zIsEnable);
            AVLog.ioi("LiveStreamVideoCapture", StringBuilderCache.release(sb));
            if (zIsEnable) {
                this.P0 = true;
                this.H0.enable(false);
                return;
            }
            return;
        }
        AVLog.ioi("LiveStreamVideoCapture", "pauseDisableEffect --> switch close");
    }

    public final void LJIIIZ() {
        QmiHandler.removeMessages2(this.d, 10001);
        QmiHandler.removeCallbacks2(this.i, this.F);
        QmiHandler.removeCallbacks2(this.i, this.v);
        this.i.post(new PrivacyCertManager.RunnableWithCert(new Runnable() { // from class: X.0OZy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIL();
                C625770OZo c625770OZo = this.a;
                C625790OZq c625790OZq = c625770OZo.y1;
                if (c625790OZq != null) {
                    c625790OZq.stop();
                    c625770OZo.y1.release();
                    c625770OZo.y1 = null;
                }
            }
        }, new int[]{0}));
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final long getAverageExposureTime() {
        IExternalCameraControl.ExternalCameraListener externalCameraListener;
        if (this.g) {
            C0OZJ c0ozj = this.L;
            if (c0ozj == null || (externalCameraListener = c0ozj.LIZ) == null) {
                return -1L;
            }
            return externalCameraListener.getAverageExposureTime();
        }
        VideoCapturer videoCapturer = this.w;
        if (videoCapturer == null || !(videoCapturer instanceof CameraVideoCapturer)) {
            return -1L;
        }
        return ((CameraVideoCapturer) videoCapturer).getAverageExposureTime();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final long getAvgFps() {
        IExternalCameraControl.ExternalCameraListener externalCameraListener;
        if (this.g) {
            C0OZJ c0ozj = this.L;
            if (c0ozj == null || (externalCameraListener = c0ozj.LIZ) == null) {
                return -1L;
            }
            return externalCameraListener.getAvgFps();
        }
        VideoCapturer videoCapturer = this.w;
        if (videoCapturer == null || !(videoCapturer instanceof CameraVideoCapturer)) {
            return -1L;
        }
        return ((CameraVideoCapturer) videoCapturer).getAvgFps();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final long getFirstFrameTime() {
        if (this.g) {
            VideoCapturer videoCapturer = this.w;
            if (videoCapturer == null || !(videoCapturer instanceof C625880OZz)) {
                return -1L;
            }
            return ((C625880OZz) videoCapturer).n;
        }
        VideoCapturer videoCapturer2 = this.w;
        if (videoCapturer2 == null || !(videoCapturer2 instanceof CameraVideoCapturer)) {
            return -1L;
        }
        return ((CameraVideoCapturer) videoCapturer2).getFirstFrameTime();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final long getISOInfo() {
        IExternalCameraControl.ExternalCameraListener externalCameraListener;
        if (this.g) {
            C0OZJ c0ozj = this.L;
            if (c0ozj == null || (externalCameraListener = c0ozj.LIZ) == null) {
                return -1L;
            }
            return externalCameraListener.getISOInfo();
        }
        VideoCapturer videoCapturer = this.w;
        if (videoCapturer == null || !(videoCapturer instanceof CameraVideoCapturer)) {
            return -1L;
        }
        return ((CameraVideoCapturer) videoCapturer).getISOInfo();
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public final void onVideoCaptureStarted() {
        InterfaceC625910Oa2 interfaceC625910Oa2;
        WeakReference<InterfaceC625910Oa2> weakReference = this.c;
        if (weakReference != null && (interfaceC625910Oa2 = weakReference.get()) != null) {
            interfaceC625910Oa2.onVideoCaptureStarted();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoCaptureStarted,device:");
        sb.append(this.f);
        AVLog.logKibana(5, "LiveStreamVideoCapture", StringBuilderCache.release(sb), null);
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public final void onVideoCaptureStopped() {
        InterfaceC625910Oa2 interfaceC625910Oa2;
        WeakReference<InterfaceC625910Oa2> weakReference = this.c;
        if (weakReference != null && (interfaceC625910Oa2 = weakReference.get()) != null) {
            interfaceC625910Oa2.onVideoCaptureStopped();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoCaptureStopped,device:");
        sb.append(this.f);
        AVLog.logKibana(5, "LiveStreamVideoCapture", StringBuilderCache.release(sb), null);
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public final synchronized void release() {
        stop();
        Handler handler = this.i;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: X.0OZx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i = this.a.V;
                    if (i > 0) {
                        GLES20.glDeleteTextures(0, new int[]{i}, 0);
                        this.a.V = 0;
                    }
                    int i2 = this.a.r;
                    if (i2 != 0) {
                        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
                    }
                    GlTextureFrameBuffer glTextureFrameBuffer = this.a.f1923t;
                    if (glTextureFrameBuffer != null) {
                        glTextureFrameBuffer.release();
                        this.a.f1923t = null;
                    }
                    GlRenderDrawer glRenderDrawer = this.a.s;
                    if (glRenderDrawer != null) {
                        glRenderDrawer.release();
                        this.a.s = null;
                    }
                }
            });
        }
        ((LinkedList) this.f1920O).clear();
        SafeHandlerThreadPoolExecutor.unlockThread(this.e);
        super.release();
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public final void stop() {
        if (this.P) {
            if (this.n == 2) {
                return;
            }
            this.n = 2;
            LJIIIZ();
            return;
        }
        synchronized (this.o) {
            if (this.n == 2) {
                return;
            }
            this.n = 2;
            LJIIIZ();
        }
    }

    public final void LIZ() {
        ByteBuffer byteBufferAllocateDirect;
        if (this.r == 0) {
            this.r = GlUtil.generateTexture(3553);
            AVLog.iod("LiveStreamVideoCapture", "clearBackgroundTex.");
            if (this.R) {
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.j * this.k * 4);
                byteBufferAllocateDirect.clear();
                byteBufferAllocateDirect.put(new byte[this.j * this.k * 4]);
                byteBufferAllocateDirect.position(0);
                byteBufferAllocateDirect.rewind();
            } else {
                byteBufferAllocateDirect = null;
            }
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.r);
            GLES20.glTexImage2D(3553, 0, 6408, this.j, this.k, 0, 6408, 5121, byteBufferAllocateDirect);
            GLES20.glBindTexture(3553, 0);
            GlUtil.checkNoGLES2Error("clearBackgroundTex");
        }
    }

    public final void LJIIJJI() {
        String str;
        VideoCapturer videoCapturer = this.w;
        if (videoCapturer != null && (videoCapturer instanceof ExternalVideoCapturer)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setupMirror: mHorizontalMirror ");
            sb.append(this.C);
            sb.append(", mVerticalMirror ");
            sb.append(this.D);
            sb.append(". ");
            String strRelease = StringBuilderCache.release(sb);
            if (videoCapturer instanceof CameraVideoCapturer) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("With ");
                if (((CameraVideoCapturer) videoCapturer).isBackCam()) {
                    str = "back camera. ";
                } else {
                    str = "front camera. ";
                }
                sb2.append(str);
                strRelease = StringBuilderCache.release(sb2);
            }
            AVLog.logToIODevice(4, "LiveStreamVideoCapture", strRelease, new Throwable());
            ExternalVideoCapturer externalVideoCapturer = (ExternalVideoCapturer) videoCapturer;
            externalVideoCapturer.enableMirror(this.C, true);
            externalVideoCapturer.enableMirror(this.D, false);
        }
    }

    public final void pause() {
        synchronized (this.o) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Pause capture, status ");
            sb.append(this.n);
            sb.append("; useProcessedFrame:");
            sb.append(this.p1);
            AVLog.iod("LiveStreamVideoCapture", StringBuilderCache.release(sb));
            this.u = false;
            if (this.q == 2) {
                this.i.post(new Runnable() { // from class: X.0OZs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final boolean z;
                        final C625770OZo c625770OZo = this.a;
                        if (c625770OZo.p1) {
                            IFilterManager iFilterManager = c625770OZo.H0;
                            boolean z2 = false;
                            if (iFilterManager != null && (iFilterManager instanceof FilterManager) && ((FilterManager) iFilterManager).getProcessedBuffer() != null) {
                                VideoFrame.TextureBuffer processedBuffer = ((FilterManager) c625770OZo.H0).getProcessedBuffer();
                                final int textureId = processedBuffer.getTextureId();
                                final int width = processedBuffer.getWidth();
                                final int height = processedBuffer.getHeight();
                                if (processedBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                final float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(processedBuffer.getTransformMatrix());
                                final boolean[] zArr = {false};
                                ThreadUtils.invokeAtFrontUninterruptibly(c625770OZo.i, new Runnable() { // from class: X.0Oa6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C625770OZo c625770OZo2 = c625770OZo;
                                        GlTextureFrameBuffer glTextureFrameBuffer = c625770OZo2.f1923t;
                                        if (glTextureFrameBuffer != null && c625770OZo2.s != null) {
                                            if (glTextureFrameBuffer.getHeight() != width || c625770OZo.f1923t.getWidth() != height) {
                                                try {
                                                    c625770OZo.f1923t.setSize(width, height);
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.LiveStreamVideoCapture$10", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                    return;
                                                }
                                            }
                                            GLES20.glBindFramebuffer(36160, c625770OZo.f1923t.getFrameBufferId());
                                            try {
                                                GlUtil.checkNoGLES2Error("bindFrameBuffer failed");
                                                int i = textureId;
                                                if (i <= 0) {
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                                                    GLES20.glClear(16384);
                                                } else if (z) {
                                                    c625770OZo.s.drawOes(i, null, fArrConvertMatrixFromAndroidGraphicsMatrix, 0, 0, width, height);
                                                } else {
                                                    c625770OZo.s.drawRgb(i, null, fArrConvertMatrixFromAndroidGraphicsMatrix, 0, 0, width, height);
                                                }
                                                GLES20.glFlush();
                                                GLES20.glBindFramebuffer(36160, 0);
                                                try {
                                                    GlUtil.checkNoGLES2Error("drawer is error.");
                                                    zArr[0] = true;
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.LiveStreamVideoCapture$10", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                }
                                            } catch (Throwable th2) {
                                                CatcherTrace.reportThrowable(th2, "c.s.av.liv2.cap.LiveStreamVideoCapture$10", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                            }
                                        }
                                    }
                                });
                                z2 = zArr[0];
                            }
                            c625770OZo.u1 = z2;
                            return;
                        }
                        VideoCapturer videoCapturer = c625770OZo.w;
                        if (videoCapturer instanceof C625840OZv) {
                            ((CameraVideoCapturer) videoCapturer).copyCurrentFrame(c625770OZo.s, c625770OZo.f1923t);
                            return;
                        }
                        if (videoCapturer instanceof C625790OZq) {
                            final C625790OZq c625790OZq = (C625790OZq) videoCapturer;
                            final GlRenderDrawer glRenderDrawer = c625770OZo.s;
                            final GlTextureFrameBuffer glTextureFrameBuffer = c625770OZo.f1923t;
                            c625790OZq.getClass();
                            if (glRenderDrawer == null || glTextureFrameBuffer == null) {
                                return;
                            }
                            ThreadUtils.invokeAtFrontUninterruptibly(c625790OZq.f.i, new Runnable() { // from class: X.0Oa7
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C625790OZq c625790OZq2 = c625790OZq;
                                    SurfaceTextureHelper surfaceTextureHelper = c625790OZq2.surfaceTextureHelper;
                                    if (surfaceTextureHelper == null) {
                                        return;
                                    }
                                    if (c625790OZq2.d == null) {
                                        c625790OZq2.d = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};
                                    }
                                    glTextureFrameBuffer.setSize(c625790OZq2.width, c625790OZq2.height);
                                    GLES20.glBindFramebuffer(36160, glTextureFrameBuffer.getFrameBufferId());
                                    GlRenderDrawer glRenderDrawer2 = glRenderDrawer;
                                    int textureId2 = surfaceTextureHelper.getTextureId();
                                    C625790OZq c625790OZq3 = c625790OZq;
                                    glRenderDrawer2.drawOes(textureId2, null, c625790OZq3.d, 0, 0, c625790OZq3.width, c625790OZq3.height);
                                    if (GLThreadManager.isNeedFinish()) {
                                        GLES20.glFinish();
                                    } else {
                                        GLES20.glFlush();
                                    }
                                    GlUtil.checkNoGLES2Error("copy screen frame failed with background.");
                                    GLES20.glBindFramebuffer(36160, 0);
                                }
                            });
                            return;
                        }
                        if (videoCapturer instanceof C625750OZm) {
                            final C625750OZm c625750OZm = (C625750OZm) videoCapturer;
                            final GlRenderDrawer glRenderDrawer2 = c625770OZo.s;
                            final GlTextureFrameBuffer glTextureFrameBuffer2 = c625770OZo.f1923t;
                            c625750OZm.getClass();
                            if (glRenderDrawer2 == null || glTextureFrameBuffer2 == null) {
                                return;
                            }
                            ThreadUtils.invokeAtFrontUninterruptibly(c625750OZm.d.i, new Runnable() { // from class: X.0Oa3
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    GlTextureFrameBuffer glTextureFrameBuffer3 = glTextureFrameBuffer2;
                                    C625770OZo c625770OZo2 = c625750OZm.d;
                                    glTextureFrameBuffer3.setSize(c625770OZo2.j, c625770OZo2.k);
                                    GLES20.glBindFramebuffer(36160, glTextureFrameBuffer2.getFrameBufferId());
                                    GlRenderDrawer glRenderDrawer3 = glRenderDrawer2;
                                    C625770OZo c625770OZo3 = c625750OZm.d;
                                    glRenderDrawer3.drawRgb(c625770OZo3.r, null, null, 0, 0, c625770OZo3.j, c625770OZo3.k);
                                    if (GLThreadManager.isNeedFinish()) {
                                        GLES20.glFinish();
                                    } else {
                                        GLES20.glFlush();
                                    }
                                    GlUtil.clearAllGLError();
                                    GlUtil.checkNoGLES2Error("copy radio frame failed with background.");
                                    GLES20.glBindFramebuffer(36160, 0);
                                }
                            });
                            return;
                        }
                        if (!(videoCapturer instanceof C625880OZz) || !c625770OZo.g) {
                            return;
                        }
                        final C625880OZz c625880OZz = (C625880OZz) videoCapturer;
                        final GlRenderDrawer glRenderDrawer3 = c625770OZo.s;
                        final GlTextureFrameBuffer glTextureFrameBuffer3 = c625770OZo.f1923t;
                        ThreadUtils.invokeAtFrontUninterruptibly(c625880OZz.o.i, new Runnable() { // from class: X.0Oa5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                GlTextureFrameBuffer glTextureFrameBuffer4 = glTextureFrameBuffer3;
                                if (glTextureFrameBuffer4 != null && glRenderDrawer3 != null) {
                                    if (glTextureFrameBuffer4.getHeight() != c625880OZz.g || glTextureFrameBuffer3.getWidth() != c625880OZz.h) {
                                        try {
                                            GlTextureFrameBuffer glTextureFrameBuffer5 = glTextureFrameBuffer3;
                                            C625880OZz c625880OZz2 = c625880OZz;
                                            glTextureFrameBuffer5.setSize(c625880OZz2.g, c625880OZz2.h);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.LiveStreamVideoCapture$ExternWrapper$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                            return;
                                        }
                                    }
                                    GLES20.glBindFramebuffer(36160, glTextureFrameBuffer3.getFrameBufferId());
                                    try {
                                        GlUtil.checkNoGLES2Error("bindFrameBuffer failed");
                                        C625880OZz c625880OZz3 = c625880OZz;
                                        int i = c625880OZz3.e;
                                        if (i <= 0) {
                                            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                                            GLES20.glClear(16384);
                                        } else if (c625880OZz3.f) {
                                            glRenderDrawer3.drawOes(i, null, null, 0, 0, c625880OZz3.g, c625880OZz3.h);
                                        } else {
                                            glRenderDrawer3.drawRgb(i, null, null, 0, 0, c625880OZz3.g, c625880OZz3.h);
                                        }
                                        GLES20.glFlush();
                                        GLES20.glBindFramebuffer(36160, 0);
                                        try {
                                            GlUtil.checkNoGLES2Error("drawer is error.");
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.LiveStreamVideoCapture$ExternWrapper$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.s.av.liv2.cap.LiveStreamVideoCapture$ExternWrapper$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                            }
                        });
                    }
                });
            }
            QmiHandler.removeMessages2(this.d, 10001);
            C625420OYf c625420OYf = new C625420OYf(this);
            c625420OYf.LIZ = this.p;
            c625420OYf.LIZIZ = PrivacyCertManager.getInstance().popCert(0);
            sendMessage(obtainMessage(10001, 0, 0, c625420OYf));
            LJIIIIZZ();
            C625990OaA c625990OaA = this.v1;
            if (c625990OaA != null) {
                int i = this.q;
                Handler handler = c625990OaA.LIZIZ;
                if (handler != null) {
                    handler.post(new RunnableC626000OaB(c625990OaA, true, i));
                }
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final int setExposureCompensation(float f) {
        CameraVideoCapturer cameraVideoCapturerLIZIZ = LIZIZ();
        if (cameraVideoCapturerLIZIZ != null) {
            return cameraVideoCapturerLIZIZ.setExposureCompensation(f);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final int toggleFlashLight(boolean z) {
        CameraVideoCapturer cameraVideoCapturerLIZIZ = LIZIZ();
        if (cameraVideoCapturerLIZIZ != null) {
            return cameraVideoCapturerLIZIZ.toggleFlashLight(z);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final void startCameraRhythmAlgorithm(LiveAlgorithmParam.RhythmicMotion rhythmicMotion) {
        this.f1922Y.setOpenRhythm(true);
        VideoCapturer videoCapturer = this.w;
        if (videoCapturer != null && (videoCapturer instanceof CameraVideoCapturer)) {
            ((CameraVideoCapturer) videoCapturer).startCameraRhythmAlgorithm(rhythmicMotion);
        }
    }

    public static long LIZLLL(long j) {
        long jCurrentTimeMillis = (System.currentTimeMillis() * 1000) - j;
        if (Math.abs(jCurrentTimeMillis) >= 5000000) {
            long jNanoTime = (System.nanoTime() / 1000) - j;
            if (Math.abs(jNanoTime) >= 5000000) {
                return 0L;
            }
            return jNanoTime;
        }
        return jCurrentTimeMillis;
    }

    public final void LJIIJ(Object obj) {
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        boolean z;
        int i;
        int i2;
        if (this.j != 0 && this.k != 0) {
            if (obj instanceof String) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile((String) obj);
                z = true;
                Matrix matrixObtainMatrix = MatrixUtil.obtainMatrix(true);
                matrixObtainMatrix.setScale(1.0f, -1.0f);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight(), matrixObtainMatrix, true);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
            } else {
                if (obj instanceof Bitmap) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = (Bitmap) obj;
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                }
                z = false;
            }
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                if (this.G) {
                    i = this.W;
                    i2 = this.f1921X;
                } else {
                    i = this.j;
                    i2 = this.k;
                }
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() == i && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() == i2) {
                    if (!z) {
                        if (this.H) {
                            Matrix matrixObtainMatrix2 = MatrixUtil.obtainMatrix(false);
                            matrixObtainMatrix2.reset();
                            matrixObtainMatrix2.setScale(1.0f, -1.0f);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), matrixObtainMatrix2, true);
                        } else {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        }
                    }
                } else {
                    float width = i / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                    float height = i2 / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                    Matrix matrixObtainMatrix3 = MatrixUtil.obtainMatrix(false);
                    matrixObtainMatrix3.reset();
                    matrixObtainMatrix3.postScale(width, height);
                    if (this.H) {
                        matrixObtainMatrix3.setScale(1.0f, -1.0f);
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), matrixObtainMatrix3, true);
                    if (z) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
                }
            }
            this.i.post(new Runnable() { // from class: X.0OZt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    C625770OZo c625770OZo = this.b;
                    Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    c625770OZo.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doSetBackGroundPhotoPath.");
                    if (bitmap != null) {
                        string = bitmap.toString();
                    } else {
                        string = "null";
                    }
                    sb.append(string);
                    AVLog.iod("LiveStreamVideoCapture", StringBuilderCache.release(sb));
                    c625770OZo.LIZ();
                    if (bitmap != null && !bitmap.isRecycled()) {
                        GLES20.glBindTexture(3553, c625770OZo.r);
                        GLUtils.texImage2D(3553, 0, bitmap, 0);
                        GLES20.glBindTexture(3553, 0);
                        bitmap.recycle();
                    }
                }
            });
            return;
        }
        AVLog.ioe("LiveStreamVideoCapture", "setBackgroundPhotoPath failed. Size is 0");
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final int queryZoomAbility(boolean z, boolean z2) {
        CameraVideoCapturer cameraVideoCapturerLIZIZ = LIZIZ();
        if (cameraVideoCapturerLIZIZ != null) {
            return cameraVideoCapturerLIZIZ.queryZoomAbility(z, z2);
        }
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final int startZoom(boolean z, float f) {
        CameraVideoCapturer cameraVideoCapturerLIZIZ = LIZIZ();
        if (cameraVideoCapturerLIZIZ != null) {
            return cameraVideoCapturerLIZIZ.startZoom(z, f);
        }
        return -1;
    }

    public final void LJIILIIL(int i, Intent intent) {
        QmiHandler.removeCallbacks2(this.i, this.F);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchVideoCaptureDevice. videoCaptureDevice : ");
        sb.append(i);
        AVLog.logKibana(5, "LiveStreamVideoCapture", StringBuilderCache.release(sb), null);
        RunnableC625830OZu runnableC625830OZu = this.F;
        runnableC625830OZu.a = i;
        runnableC625830OZu.b = intent;
        runnableC625830OZu.c = PrivacyCertManager.getInstance().popCert(0);
        this.i.post(this.F);
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public final void onVideoCaptureError(int i, Exception exc) {
        InterfaceC625910Oa2 interfaceC625910Oa2;
        WeakReference<InterfaceC625910Oa2> weakReference = this.c;
        if (weakReference != null && (interfaceC625910Oa2 = weakReference.get()) != null) {
            interfaceC625910Oa2.onVideoCaptureError(i, exc);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoCaptureError,code:");
        sb.append(i);
        sb.append(",device:");
        sb.append(this.f);
        AVLog.logKibana(5, "LiveStreamVideoCapture", StringBuilderCache.release(sb), exc);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [X.0Oa8, com.ss.avframework.buffer.SurfaceTextureHelper] */
    public final void LJFF(int i, boolean z) {
        boolean z2;
        if (i == this.f && this.w != null && !z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Ignore switching to video capture device ");
            sb.append(i);
            sb.append(" which is the same with previous.");
            AVLog.iow("LiveStreamVideoCapture", StringBuilderCache.release(sb));
            return;
        }
        ((LinkedList) this.f1920O).addLast(Integer.valueOf(i));
        this.f = i;
        if (i != 0 && this.n != 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Ignore switching to video capture device ");
            sb2.append(i);
            sb2.append(" , mStatus : ");
            sb2.append(this.n);
            AVLog.iow("LiveStreamVideoCapture", StringBuilderCache.release(sb2));
            return;
        }
        if ((this.w instanceof C625790OZq) && this.x1) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("saveScreenCapturer ");
            sb3.append(this.w);
            AVLog.iow("LiveStreamVideoCapture", StringBuilderCache.release(sb3));
            C625790OZq c625790OZq = (C625790OZq) this.w;
            this.y1 = c625790OZq;
            this.w = null;
            c625790OZq.getClass();
            AVLog.iow("LiveStreamVideoCapture", "ScreenWrapper pause");
            c625790OZq.e = true;
        }
        int i2 = this.f;
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        LJIIL();
                    } else {
                        LJIIL();
                        AVLog.ioi("LiveStreamVideoCapture", "onToRadioMode! new RadioModeWrapper()");
                        this.w = new C625750OZm(this, this, this.i);
                        LJIIJJI();
                        this.w.start(this.j, this.k, this.l);
                    }
                } else {
                    LJI();
                }
            } else if (this.x1 && this.y1 != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("recoverScreenCapturer ");
                sb4.append(this.y1);
                AVLog.iow("LiveStreamVideoCapture", StringBuilderCache.release(sb4));
                C625790OZq c625790OZq2 = this.y1;
                c625790OZq2.getClass();
                AVLog.iow("LiveStreamVideoCapture", "ScreenWrapper resume");
                c625790OZq2.a = 0L;
                c625790OZq2.b = 0L;
                c625790OZq2.c = new VideoFrameStatics(1000);
                c625790OZq2.e = false;
                this.w = this.y1;
                this.y1 = null;
            } else {
                LJIIL();
                C625790OZq c625790OZq3 = new C625790OZq(this, this.p, this);
                C625970Oa8 c625970Oa8 = this.x;
                if (c625970Oa8 != null) {
                    c625970Oa8.dispose();
                    this.x = null;
                }
                c625790OZq3.setCaptureMonitor(this.v1);
                final Handler handler = this.i;
                ?? r1 = new SurfaceTextureHelper(handler) { // from class: X.0Oa8
                    @Override // com.ss.avframework.buffer.SurfaceTextureHelper
                    public final void handlerExit() {
                    }
                };
                this.x = r1;
                c625790OZq3.initialize(r1, this.z);
                this.w = c625790OZq3;
                c625790OZq3.setVirtualDisplayName(this.f1919J);
                c625790OZq3.enableCapturePermissionsConflictOpt(this.K);
                this.w.start(this.j, this.k, this.l);
            }
        } else if (this.g) {
            LJI();
        } else {
            if (2 == i2) {
                z2 = true;
            } else {
                z2 = false;
            }
            VideoCapturer videoCapturer = this.w;
            if (videoCapturer == null || !(videoCapturer instanceof CameraVideoCapturer) || ((CameraVideoCapturer) videoCapturer).isBackCam() != z2 || z) {
                boolean z3 = this.A.getBoolean("useCamera2API");
                VideoCapturer videoCapturer2 = this.w;
                if (videoCapturer2 != null && (videoCapturer2 instanceof CameraVideoCapturer) && this.Q && !z3 && !z) {
                    ((CameraVideoCapturer) videoCapturer2).switchCamera();
                } else {
                    LJIIL();
                    if (this.V == 0) {
                        ThreadUtils.invokeAtFrontUninterruptibly(this.i, new Runnable() { // from class: X.0Oa1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.V = GlUtil.generateTexture(36197);
                            }
                        });
                    }
                    final Handler handler2 = this.i;
                    final boolean z4 = !z2;
                    final int i3 = this.V;
                    final Bundle bundle = this.A;
                    CameraVideoCapturer cameraVideoCapturer = new CameraVideoCapturer(handler2, z4, this, i3, bundle) { // from class: X.0OZv
                        public long C3;
                        public long G3;

                        @Override // com.ss.avframework.livestreamv2.capture.CameraVideoCapturer, com.ss.avframework.capture.video.VideoCapturer
                        public final int onFrame(VideoFrame.Buffer buffer, int i4, int i5, int i6, long j) {
                            if (this.C3 == 0) {
                                this.C3 = j;
                            }
                            if (this.G3 == 0) {
                                this.G3 = TimeUtils.nanoTime() / 1000;
                                long jLIZLLL = C625770OZo.LIZLLL(j);
                                if (jLIZLLL > 0) {
                                    this.G3 -= jLIZLLL;
                                }
                            }
                            long j2 = this.G3 + (j - this.C3);
                            this.G3 = j2;
                            this.C3 = j;
                            return this.H3.onFrame(buffer, i4, i5, i6, j2);
                        }

                        {
                            Context context = this.H3.z;
                        }
                    };
                    cameraVideoCapturer.setOpenAlgorithm(this.f1922Y);
                    cameraVideoCapturer.setDumpFrameParams(this.I);
                    int i4 = this.W;
                    int i5 = this.f1921X;
                    int i6 = this.N;
                    cameraVideoCapturer.f14119X = i4;
                    cameraVideoCapturer.f14120Y = i5;
                    cameraVideoCapturer.Z = i6;
                    cameraVideoCapturer.LIZIZ();
                    ILiveStream.CameraResolutionListener cameraResolutionListener = this.V0;
                    if (cameraResolutionListener != null) {
                        cameraVideoCapturer.registerChooseResolutionCallback(cameraResolutionListener);
                    }
                    this.w = cameraVideoCapturer;
                    LJIIJJI();
                    if (this.A.getBoolean("enableChooseBestCaptureResolution") && !this.A.getBoolean("disableUpdateVideoCapture")) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("adaptVideoCaptureResolution, mAdaptedWidth=");
                        sb5.append(this.W);
                        sb5.append(", mAdaptedHeight=");
                        sb5.append(this.f1921X);
                        AVLog.ioi("LiveStreamVideoCapture", StringBuilderCache.release(sb5));
                        this.j = this.W;
                        this.k = this.f1921X;
                    }
                    this.w.start(this.j, this.k, this.l);
                }
            }
        }
        C625990OaA c625990OaA = this.v1;
        if (c625990OaA != null) {
            int i7 = this.f;
            Handler handler3 = c625990OaA.LIZIZ;
            if (handler3 != null) {
                handler3.post(new RunnableC625980Oa9(c625990OaA, i7));
            }
        }
        this.U = false;
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public final void start(int i, int i2, int i3) {
        this.j = i;
        this.k = i2;
        this.l = i3;
        synchronized (this.o) {
            if (this.n == 1) {
                return;
            }
            this.n = 1;
            LJIILIIL(this.f, this.p);
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public final int setFocusAreas(int i, int i2, int i3, int i4) {
        CameraVideoCapturer cameraVideoCapturerLIZIZ = LIZIZ();
        if (cameraVideoCapturerLIZIZ != null) {
            return cameraVideoCapturerLIZIZ.setFocusAreas(i, i2, i3, i4);
        }
        return -1;
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public final void onVideoCaptureInfo(int i, int i2, int i3, String str) {
        InterfaceC625910Oa2 interfaceC625910Oa2;
        if (i == 2) {
            this.j = i2;
            this.k = i3;
        }
        WeakReference<InterfaceC625910Oa2> weakReference = this.c;
        if (weakReference != null && (interfaceC625910Oa2 = weakReference.get()) != null) {
            interfaceC625910Oa2.onVideoCaptureInfo(i, i2, i3, str);
        }
    }

    @Override // com.ss.avframework.engine.VideoSource
    public final void adaptOutputFormat(int i, int i2, int i3, TEBundle tEBundle) throws JSONException {
        this.N = i3;
        this.W = i;
        this.f1921X = i2;
        if (this.g) {
            C0OZJ c0ozj = this.L;
            if (c0ozj != null && c0ozj.LIZ != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("width", i).put("height", i2).put("fps", i3);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("PushBase", jSONObject);
                    this.L.LIZ.LIZ(jSONObject2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.LiveStreamVideoCapture", "setCameraAdaptedFormat", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        } else {
            CameraVideoCapturer cameraVideoCapturerLIZIZ = LIZIZ();
            if (cameraVideoCapturerLIZIZ != null) {
                cameraVideoCapturerLIZIZ.f14119X = i;
                cameraVideoCapturerLIZIZ.f14120Y = i2;
                cameraVideoCapturerLIZIZ.Z = i3;
                cameraVideoCapturerLIZIZ.LIZIZ();
            }
        }
        super.nativeAdaptedOutputFormat(this.W, this.f1921X, this.N, tEBundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Adapted output format ");
        sb.append(this.W);
        sb.append("x");
        sb.append(this.f1921X);
        sb.append("@");
        sb.append(i3);
        sb.append("fps");
        AVLog.logKibana(5, "LiveStreamVideoCapture", StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0OZl] */
    public C625770OZo(int i, Handler handler, InterfaceC625910Oa2 interfaceC625910Oa2, final LiveStreamBuilder liveStreamBuilder) {
        boolean z;
        Context context = liveStreamBuilder.getContext();
        this.o = new Object();
        this.r = 0;
        Bundle bundle = new Bundle();
        this.A = bundle;
        this.B = 0L;
        this.C = false;
        this.D = false;
        this.E = 0;
        this.G = true;
        this.H = false;
        this.K = false;
        this.N = 0;
        this.f1920O = new LinkedList();
        this.P = false;
        this.Q = true;
        this.R = true;
        this.S = false;
        this.T = false;
        this.U = false;
        this.f1922Y = new LiveAlgorithmParam.RhythmicMotion();
        this.Z = -1;
        this.L0 = false;
        this.P0 = false;
        this.g1 = false;
        this.p1 = false;
        this.u1 = false;
        this.x1 = false;
        this.f = i;
        this.g = liveStreamBuilder.getEnableExternalCamera();
        this.i = handler;
        this.c = new WeakReference<>(interfaceC625910Oa2);
        this.n = 0;
        this.u = true;
        this.z = context;
        this.E = this.f;
        this.a = !liveStreamBuilder.getPushBase().disableUpdateVideoCapture;
        this.b = liveStreamBuilder.getPushBase().restartCameraWhenChangeResolution;
        this.h = liveStreamBuilder.getPushBase().fixExternalCameraBgModeBitMapError;
        Handler handler2 = this.i;
        if (handler2 != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler2, new Runnable() { // from class: X.0OZr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!GlUtil.nativeIsOpenGlThread()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Thread is not a gl thread.");
                        sb.append(ThreadMethodProxy.getLooperThread(this.a.i.getLooper()).getName());
                        AVLog.logKibana(5, "LiveStreamVideoCapture", StringBuilderCache.release(sb), null);
                        this.a.i = null;
                    }
                }
            });
        }
        if (this.i == null) {
            GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("LSVideoSource");
            this.e = gLThreadLockGLThread;
            ThreadMethodProxy.start(gLThreadLockGLThread);
            this.i = gLThreadLockGLThread.getHandler();
        }
        this.v = new Runnable() { // from class: X.0OZl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i2;
                int i3;
                synchronized (this.a.o) {
                    C625770OZo c625770OZo = this.a;
                    if (!c625770OZo.u && c625770OZo.n == 1) {
                        QmiHandler.removeCallbacks2(c625770OZo.i, c625770OZo.v);
                        C625770OZo c625770OZo2 = this.a;
                        int i4 = c625770OZo2.N;
                        if (i4 <= 0) {
                            i4 = c625770OZo2.l;
                        }
                        int i5 = c625770OZo2.Z;
                        if (i5 > 0) {
                            i4 = i5;
                        } else if (i4 <= 0) {
                            i4 = 30;
                        }
                        long j = 1000 / i4;
                        long jNanoTime = System.nanoTime() / 1000;
                        C625770OZo c625770OZo3 = this.a;
                        long j2 = jNanoTime - c625770OZo3.M;
                        long j3 = (j2 - c625770OZo3.B) / 1000;
                        if (j3 < j) {
                            c625770OZo3.i.postDelayed(c625770OZo3.v, j - j3);
                            return;
                        }
                        VideoCapturer videoCapturer = c625770OZo3.w;
                        if (!(videoCapturer instanceof C625880OZz)) {
                            c625770OZo3.i.post(c625770OZo3.v);
                            return;
                        }
                        if (c625770OZo3.q == 2) {
                            if (c625770OZo3.p1) {
                                if (((C625880OZz) videoCapturer).LJFF(j2) >= 0) {
                                    C625770OZo c625770OZo4 = this.a;
                                    c625770OZo4.i.post(c625770OZo4.v);
                                    return;
                                }
                            } else if (((C625880OZz) videoCapturer).LIZLLL(j2) >= 0) {
                                C625770OZo c625770OZo5 = this.a;
                                c625770OZo5.i.post(c625770OZo5.v);
                                return;
                            }
                        }
                        AVLog.logToIODevice2(5, "LiveStreamVideoCapture", "LiveStreamVideoCapture background push video", (Throwable) null, 28, 10000);
                        C625770OZo c625770OZo6 = this.a;
                        if (c625770OZo6.G) {
                            i2 = c625770OZo6.W;
                            i3 = c625770OZo6.f1921X;
                        } else {
                            i2 = c625770OZo6.j;
                            i3 = c625770OZo6.k;
                        }
                        int i6 = c625770OZo6.r;
                        if (i6 > 0) {
                            if (c625770OZo6.g && c625770OZo6.h) {
                                ((C625880OZz) c625770OZo6.w).LJI(i6, false, i2, i3, 0, null, j2, new Bundle(), TimeUtils.currentTimeMs(), null);
                            } else {
                                ((C625880OZz) c625770OZo6.w).pushVideoFrame(i6, false, i2, i3, 0, null, j2, null, TimeUtils.currentTimeMs(), null);
                            }
                        } else {
                            AVLog.logToIODevice2(6, "LiveStreamVideoCapture", "Did not run setBackGroundPhotoPath,push null frame...", (Throwable) null, 29, 10000);
                            C625770OZo c625770OZo7 = this.a;
                            if (c625770OZo7.g && c625770OZo7.h) {
                                ((C625880OZz) c625770OZo7.w).LJI(-1, false, i2, i3, 0, null, j2, new Bundle(), TimeUtils.currentTimeMs(), null);
                            } else {
                                ((C625880OZz) c625770OZo7.w).pushVideoFrame(-1, false, i2, i3, 0, null, j2, null, TimeUtils.currentTimeMs(), null);
                            }
                        }
                        C625770OZo c625770OZo8 = this.a;
                        c625770OZo8.i.post(c625770OZo8.v);
                    }
                }
            }
        };
        if (this.i == null) {
            this.i = this.e.getHandler();
        }
        ThreadUtils.invokeAtFrontUninterruptibly(this.i, new Runnable() { // from class: X.0OZw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                this.b.y = new ThreadUtils.ThreadChecker();
                C625770OZo c625770OZo = this.b;
                LiveStreamBuilder liveStreamBuilder2 = liveStreamBuilder;
                if (liveStreamBuilder2 != null && liveStreamBuilder2.isEnableGammaCorrectionAtExternVideoCapture()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c625770OZo.s = new GlRenderDrawer(z2);
                this.b.f1923t = new GlTextureFrameBuffer(6408);
            }
        });
        final Looper looper = this.i.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0OZn
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                boolean z2;
                int i2;
                Object obj = message.obj;
                if (obj instanceof C625420OYf) {
                    C625420OYf c625420OYf = (C625420OYf) obj;
                    this.r.p = c625420OYf.LIZ;
                    PrivacyCertManager.getInstance().saveCert(0, c625420OYf.LIZIZ);
                }
                if (message.what == 10001) {
                    if (message.arg1 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C625770OZo c625770OZo = this.r;
                    c625770OZo.M = 0L;
                    if (!z2) {
                        if (!c625770OZo.g || ((i2 = c625770OZo.E) != 1 && i2 != 2)) {
                            c625770OZo.LJFF(4, false);
                        }
                        C625770OZo c625770OZo2 = this.r;
                        if (c625770OZo2.q != 4) {
                            long jNanoTime = System.nanoTime() / 1000;
                            C625770OZo c625770OZo3 = this.r;
                            c625770OZo2.M = jNanoTime - c625770OZo3.B;
                            c625770OZo3.i.post(c625770OZo3.v);
                        }
                    } else {
                        QmiHandler.removeCallbacks2(c625770OZo.i, c625770OZo.v);
                        C625770OZo c625770OZo4 = this.r;
                        int i3 = c625770OZo4.E;
                        if (i3 != 0 && (!c625770OZo4.g || (i3 != 1 && i3 != 2))) {
                            c625770OZo4.LJFF(i3, false);
                        }
                    }
                }
                PrivacyCertManager.getInstance().popCert(0);
            }
        };
        QmiHandler.setName2(transmitHandler, "LiveStreamVideoCapture_<init>_mBGMHandler");
        this.d = (HandlerC625760OZn) transmitHandler;
        this.F = new RunnableC625830OZu(this);
        this.P = liveStreamBuilder.getPushBase().captureReleaseLockOpt;
        this.Q = liveStreamBuilder.isSupportCameraSwitchInternal();
        this.S = liveStreamBuilder.isDropFramesDisabled();
        this.R = liveStreamBuilder.isUsing0ByteBufferFillTexture();
        this.G = liveStreamBuilder.getPushBase().bgPushWithAdaptedResolution;
        this.H = liveStreamBuilder.getNeedOesTo2D();
        if ((liveStreamBuilder.getPushBase().videoAlgorithm & 4) != 0 && liveStreamBuilder.getOneKeyProcessParams().enableOneKeyProcess) {
            z = true;
        } else {
            z = false;
        }
        this.T = liveStreamBuilder.getPushBase().enableScreenAudioStereoCapture;
        this.b1 = liveStreamBuilder.getPushBase().videoFrameElapseDisperse;
        this.g1 = liveStreamBuilder.getPushBase().bgModeLastFrameUseProcessedFrame;
        bundle.putBoolean("useCamera2API", liveStreamBuilder.isVECamera2API());
        bundle.putInt("cameraType", liveStreamBuilder.getCameraType());
        bundle.putBoolean("enableCameraStabilization", liveStreamBuilder.isEnableStabilization());
        bundle.putInt("camera_open_retry_cnt", liveStreamBuilder.getCameraOpenRetryCnt());
        bundle.putInt("camera_retry_start_preview_cnt", liveStreamBuilder.getCameraRetryStartPreviewCnt());
        bundle.putInt("destFps", liveStreamBuilder.isEnableResetFpsRange() ? liveStreamBuilder.getVideoFps() : 0);
        bundle.putBoolean("fixFpsRangeCompareBug", liveStreamBuilder.getVideoCaptureParams().fixFpsRangeCompareBug);
        bundle.putBoolean("enableWideFov", liveStreamBuilder.isCameraEnableWideFov());
        bundle.putBoolean("enableFallback", liveStreamBuilder.isCameraEnableFallback());
        bundle.putInt("cameraFaceAEStrategy", liveStreamBuilder.getCameraFaceAEStratety());
        bundle.putBoolean("enableWideAngle", liveStreamBuilder.isCameraEnableWideAngle());
        bundle.putInt("cameraFrameFormat", liveStreamBuilder.getCameraFrameFormat());
        bundle.putBoolean("isForceCloseCamera", liveStreamBuilder.getIsForceCloseCamera());
        bundle.putInt("camera_log_level", liveStreamBuilder.getCameraLogLevel());
        bundle.putBoolean("is_camera_open_close_sync", liveStreamBuilder.getCameraOpenCloseSync());
        bundle.putString("textureMinFilter", liveStreamBuilder.getCameraTexMinFilter());
        bundle.putInt("videoCaptureMinFps", liveStreamBuilder.getVideoCaptureMinFps());
        bundle.putInt("cameraFrameRateStrategy", liveStreamBuilder.getCameraFrameRateStrategy());
        bundle.putBoolean("enableOpenCamera1Opt", liveStreamBuilder.isEnableOpenCamera1Opt());
        bundle.putInt("requiredCameraLevel", liveStreamBuilder.getRequiredCameraLevel());
        bundle.putInt("cameraMode", liveStreamBuilder.getCameraMode());
        bundle.putBoolean("enableFrontFacingVideoContinueFocus", liveStreamBuilder.isEnableFrontCameraContinueFocus());
        bundle.putBoolean("enablePreviewTemplate", liveStreamBuilder.isEnableCameraPreviewTemplate());
        bundle.putBoolean("enableCallBackStop", liveStreamBuilder.isEnableCallbackStop());
        bundle.putBoolean("auto_cap_size", !liveStreamBuilder.getPushBase().disableUpdateVideoCapture);
        bundle.putBoolean("enableChooseBestCaptureResolution", liveStreamBuilder.getPushBase().enableChooseBestCaptureResolution);
        bundle.putBoolean("need_oes_to_2d", liveStreamBuilder.getNeedOesTo2D());
        bundle.putBoolean("try_delive_frame_with_time", liveStreamBuilder.getVideoCaptureParams().tryDeliverFrameWithTime);
        bundle.putBoolean("using_self_define_timestamp", liveStreamBuilder.getVideoCaptureParams().usingSelfDefineTimeStamp);
        bundle.putBoolean("video_frame_elapse_disperse", liveStreamBuilder.getPushBase().videoFrameElapseDisperse);
        bundle.putBoolean("enableHDR", liveStreamBuilder.getOneKeyProcessParams().enableHDR);
        bundle.putBoolean("enableDenoise", liveStreamBuilder.getOneKeyProcessParams().enableDenoise);
        bundle.putBoolean("enableAfs", liveStreamBuilder.getOneKeyProcessParams().enableAfs);
        bundle.putBoolean("enableHdrV2", liveStreamBuilder.getOneKeyProcessParams().enableHdrV2);
        bundle.putBoolean("enableAsyncProcess", liveStreamBuilder.getOneKeyProcessParams().enableAsyncProcess);
        bundle.putBoolean("enableDayScene", liveStreamBuilder.getOneKeyProcessParams().enableDayScene);
        bundle.putBoolean("enableNightScene", liveStreamBuilder.getOneKeyProcessParams().enableNightScene);
        bundle.putString("algParams", liveStreamBuilder.getOneKeyProcessParams().algParams);
        bundle.putBoolean("isFirstFrame", liveStreamBuilder.getOneKeyProcessParams().isFirstFrame);
        bundle.putBoolean("enableAlgoConfig", liveStreamBuilder.getOneKeyProcessParams().enableAlgoConfig);
        bundle.putInt("cvdetectFrames", liveStreamBuilder.getOneKeyProcessParams().cvdetectFrames);
        bundle.putBoolean("enableOneKeyProcess", z);
        bundle.putInt("est_rate_statistics_type", liveStreamBuilder.getSdkSetting().switchParams.LIZLLL());
        bundle.putBoolean("is_use_hint", liveStreamBuilder.getUseHint());
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public final int onFrame(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
        try {
            this.y.checkIsOnValidThread();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.LiveStreamVideoCapture", "onFrame", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.w("LiveStreamVideoCapture", e.toString());
        }
        long j2 = j - this.B;
        if (j2 < 0) {
            AVLog.logToIODevice2(5, "LiveStreamVideoCapture", "LiveStreamVideoCapture.onFrame drop frame: diffUs " + j2, (Throwable) null, 30, 10000);
            return -1;
        }
        this.B = j;
        synchronized (this.o) {
            if (this.n != 1) {
                AVLog.logToIODevice2(5, "LiveStreamVideoCapture", "LiveStreamVideoCapture.onFrame drop frame: " + ("status " + this.n), (Throwable) null, 32, 10000);
                return -1;
            }
            return super.onFrame(buffer, i, i2, i3, j);
        }
    }
}
