package X;

import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.GlTextureFrameBuffer;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.video.ExternalVideoCapturer;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.livestreamv2.capture.IExternalCameraControl;
import com.ss.avframework.livestreamv2.filter.FilterManager;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.ScopeMonitor;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.VideoFrameStatics;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.0OZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C625880OZz extends ExternalVideoCapturer {
    public int a;
    public float[] b;
    public final VideoFrameStatics c;
    public boolean d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public long i;
    public Bundle j;
    public long k;
    public Map<String, Object> l;
    public long n;
    public final /* synthetic */ C625770OZo o;

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public final float getInCapFps() {
        return this.c.getRealRatePerSecond();
    }

    @Override // com.ss.avframework.capture.video.ExternalVideoCapturer, com.bytedance.velivepusher.engine.NativeObject
    public final synchronized void release() {
        if (this.mBufferAlreadyReturn) {
            GLES20.glFinish();
        } else {
            this.o.i.post(new Runnable() { // from class: X.0Oa0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AVLog.iow("LiveStreamVideoCapture", "Release texture on new post.");
                    GLES20.glFinish();
                }
            });
        }
        super.release();
    }

    @Override // com.ss.avframework.capture.video.ExternalVideoCapturer, com.ss.avframework.capture.video.VideoCapturer
    public final void stop() {
        C0OZJ c0ozj;
        IExternalCameraControl.ExternalCameraListener externalCameraListener;
        C625770OZo c625770OZo = this.o;
        if (c625770OZo.g && (c0ozj = c625770OZo.L) != null && (externalCameraListener = c0ozj.LIZ) != null && c625770OZo.U) {
            externalCameraListener.stopCamera();
        }
        super.stop();
    }

    @Override // com.ss.avframework.capture.video.ExternalVideoCapturer
    public final void returnTexture() {
        C625770OZo c625770OZo = this.o;
        if (c625770OZo.g) {
            c625770OZo.y.checkIsOnValidThread();
            this.mBufferAlreadyReturn = true;
            Bundle bundle = this.j;
            if (bundle != null) {
                bundle.putLong("returnTextureMs", TimeUtils.currentTimeMs());
            }
            if (this.mStatus == 1 && this.d) {
                pushVideoFrame(this.e, this.f, this.g, this.h, this.a, this.b, this.i, this.j, this.k, this.l);
                return;
            }
            return;
        }
        super.returnTexture();
    }

    public final int LIZLLL(long j) {
        String str;
        GlTextureFrameBuffer glTextureFrameBuffer = this.o.f1923t;
        if (glTextureFrameBuffer == null) {
            return -1;
        }
        int width = glTextureFrameBuffer.getWidth();
        int height = glTextureFrameBuffer.getHeight();
        if (width >= 1 && height >= 1 && this.mBufferAlreadyReturn) {
            return super.pushVideoFrame(glTextureFrameBuffer.getTextureId(), false, glTextureFrameBuffer.getWidth(), glTextureFrameBuffer.getHeight(), this.a, this.b, j, null, TimeUtils.currentTimeMs(), null);
        }
        if (this.mBufferAlreadyReturn) {
            str = "never push any frame.";
        } else {
            str = "current texture not return.";
        }
        AVLog.w("LiveStreamVideoCapture", str);
        return -1;
    }

    public final int LJFF(long j) {
        String str;
        GlTextureFrameBuffer glTextureFrameBuffer = this.o.f1923t;
        if (glTextureFrameBuffer == null) {
            return -1;
        }
        int width = glTextureFrameBuffer.getWidth();
        int height = glTextureFrameBuffer.getHeight();
        if (width >= 1 && height >= 1 && this.mBufferAlreadyReturn) {
            C625770OZo c625770OZo = this.o;
            if (c625770OZo.u1) {
                ((FilterManager) c625770OZo.H0).setSkipAllVideoProcess(true);
            }
            int iPushVideoFrame = super.pushVideoFrame(glTextureFrameBuffer.getTextureId(), false, glTextureFrameBuffer.getWidth(), glTextureFrameBuffer.getHeight(), 0, null, j, null, TimeUtils.currentTimeMs(), null);
            ((FilterManager) this.o.H0).setSkipAllVideoProcess(false);
            return iPushVideoFrame;
        }
        if (this.mBufferAlreadyReturn) {
            str = "never push any frame.";
        } else {
            str = "current texture not return.";
        }
        AVLog.w("LiveStreamVideoCapture", str);
        return -1;
    }

    @Override // com.ss.avframework.capture.video.ExternalVideoCapturer, com.ss.avframework.capture.video.VideoCapturer
    public final void start(int i, int i2, int i3) {
        C0OZJ c0ozj;
        IExternalCameraControl.ExternalCameraListener externalCameraListener;
        C625770OZo c625770OZo = this.o;
        if (c625770OZo.g && (c0ozj = c625770OZo.L) != null && (externalCameraListener = c0ozj.LIZ) != null && c625770OZo.U) {
            externalCameraListener.LIZIZ(i, i2, i3, c625770OZo.f);
        }
        super.start(i, i2, i3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C625880OZz(C625770OZo c625770OZo, VideoCapturer.VideoCapturerObserver videoCapturerObserver, Handler handler, boolean z) {
        super(videoCapturerObserver, handler);
        this.o = c625770OZo;
        enableSigalMode(!z);
        if (c625770OZo.g) {
            this.c = new VideoFrameStatics(5000, c625770OZo.A.getInt("est_rate_statistics_type", 2));
        } else {
            this.c = new VideoFrameStatics(1000);
        }
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public final int onFrame(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
        return this.o.onFrame(buffer, i, i2, i3, j);
    }

    public final int LJI(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle, long j2, Map map) {
        if (this.o.g) {
            if (bundle == null) {
                return -1;
            }
            this.d = true;
            if (this.n == 0) {
                this.n = j2;
            }
        }
        return pushVideoFrame(i, z, i2, i3, i4, fArr, j, bundle, j2, map);
    }

    @Override // com.ss.avframework.capture.video.ExternalVideoCapturer
    public final int pushVideoFrame(final int i, final boolean z, final int i2, final int i3, int i4, float[] fArr, final long j, final Bundle bundle, final long j2, Map<String, Object> map) {
        final int[] iArr = {-1};
        if (!this.o.g) {
            this.c.add();
        }
        C625770OZo c625770OZo = this.o;
        if (c625770OZo.g) {
            this.e = i;
            this.f = z;
            this.g = i2;
            this.h = i3;
            this.a = i4;
            this.b = fArr;
            this.l = map;
            if (this.mStatus == 1 && c625770OZo.n == 1 && this.d) {
                if (!this.mBufferAlreadyReturn && isSigBufferMode()) {
                    this.i = j;
                    this.j = bundle;
                    this.k = j2;
                    return iArr[0];
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("drop frame: mBufferAlreadyReturn ");
                sb.append(this.mBufferAlreadyReturn);
                sb.append(", mStatus ");
                sb.append(this.mStatus);
                sb.append(", LiveStreamVideoCapture.this.mStatus ");
                sb.append(this.o.n);
                AVLog.logToIODevice2(5, "LiveStreamVideoCapture", StringBuilderCache.release(sb), (Throwable) null, 23, 10000);
                return iArr[0];
            }
        } else if ((!this.mBufferAlreadyReturn && isSigBufferMode()) || this.mStatus != 1 || this.o.n != 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("drop frame: mBufferAlreadyReturn ");
            sb2.append(this.mBufferAlreadyReturn);
            sb2.append(", mStatus ");
            sb2.append(this.mStatus);
            sb2.append(", LiveStreamVideoCapture.this.mStatus ");
            sb2.append(this.o.n);
            AVLog.logToIODevice2(5, "LiveStreamVideoCapture", StringBuilderCache.release(sb2), (Throwable) null, 23, 10000);
            return iArr[0];
        }
        if (this.o.g) {
            this.d = false;
            this.c.add();
        }
        blockingWaitBufferReturn("ExternWrapper push texture");
        this.a = i4;
        this.b = fArr;
        ThreadUtils.invokeAtFrontUninterruptibly(this.o.i, new Runnable() { // from class: X.0Oa4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC625910Oa2 interfaceC625910Oa2;
                C625880OZz c625880OZz = this.i;
                C625770OZo c625770OZo2 = c625880OZz.o;
                if (c625770OZo2.g) {
                    int[] iArr2 = iArr;
                    int i5 = i;
                    boolean z2 = z;
                    int i6 = i2;
                    int i7 = i3;
                    int i8 = c625880OZz.a;
                    float[] fArr2 = c625880OZz.b;
                    long j3 = j;
                    Bundle bundle2 = bundle;
                    long j4 = j2;
                    if (bundle2 != null) {
                        long j5 = bundle2.getLong("CaptureMS");
                        long j6 = bundle2.getLong("StartCameraCaptureMS");
                        long j7 = bundle2.getLong("FinishCameraCaptureMS");
                        long j8 = bundle2.getLong("StartProcessorMS");
                        long j9 = bundle2.getLong("FinishUpdateTexImageMS");
                        long j10 = bundle2.getLong("returnTextureMs");
                        long j11 = 0;
                        if (j5 > 0 && j6 >= j5 && j7 >= j5 && j8 >= j5 && j9 >= j5) {
                            long j12 = j9 - j5;
                            if (j4 >= j12) {
                                if (j10 > j5) {
                                    j11 = j10 - j5;
                                }
                                j4 -= j12;
                                ScopeMonitor.CalcElapse(1, j4, ((j6 - j5) + j4) - j11);
                                ScopeMonitor.CalcElapse(2, j4, ((j7 - j5) + j4) - j11);
                                if (c625880OZz.o.b1) {
                                    ScopeMonitor.CalcElapseCrossPeriod(3, j4, (j8 - j5) + j4);
                                } else {
                                    ScopeMonitor.CalcElapse(3, j4, (j8 - j5) + j4);
                                }
                                ScopeMonitor.CalcElapse(4, j4, j12 + j4);
                            }
                        }
                    }
                    iArr2[0] = super/*com.ss.avframework.capture.video.ExternalVideoCapturer*/.pushVideoFrame(i5, z2, i6, i7, i8, fArr2, j3, null, j4, this.i.l);
                    return;
                }
                GlTextureFrameBuffer glTextureFrameBuffer = c625770OZo2.f1923t;
                if (glTextureFrameBuffer != null && c625770OZo2.s != null) {
                    if (glTextureFrameBuffer.getHeight() != i3 || this.i.o.f1923t.getWidth() != i2) {
                        try {
                            this.i.o.f1923t.setSize(i2, i3);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.LiveStreamVideoCapture$ExternWrapper$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("drop frame: textureFrameBuffer setSize failed (");
                            sb3.append(e.getMessage());
                            sb3.append(") w ");
                            sb3.append(i2);
                            sb3.append(" h ");
                            sb3.append(i3);
                            AVLog.logToIODevice2(6, "LiveStreamVideoCapture", StringBuilderCache.release(sb3), (Throwable) null, 25, 10000);
                            WeakReference<InterfaceC625910Oa2> weakReference = this.i.o.c;
                            if (weakReference != null && (interfaceC625910Oa2 = weakReference.get()) != null) {
                                interfaceC625910Oa2.onVideoCaptureError(-200, e);
                                return;
                            }
                            return;
                        }
                    }
                    GLES20.glBindFramebuffer(36160, this.i.o.f1923t.getFrameBufferId());
                    try {
                        GlUtil.checkNoGLES2Error("bindFrameBuffer failed");
                        int i9 = i;
                        if (i9 <= 0) {
                            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                            GLES20.glClear(16384);
                        } else if (z) {
                            this.i.o.s.drawOes(i9, null, null, 0, 0, i2, i3);
                        } else {
                            this.i.o.s.drawRgb(i9, null, null, 0, 0, i2, i3);
                        }
                        GLES20.glFlush();
                        GLES20.glBindFramebuffer(36160, 0);
                        try {
                            GlUtil.checkNoGLES2Error("drawer is error.");
                            int[] iArr3 = iArr;
                            C625880OZz c625880OZz2 = this.i;
                            int textureId = c625880OZz2.o.f1923t.getTextureId();
                            int i10 = i2;
                            int i11 = i3;
                            C625880OZz c625880OZz3 = this.i;
                            iArr3[0] = super/*com.ss.avframework.capture.video.ExternalVideoCapturer*/.pushVideoFrame(textureId, false, i10, i11, c625880OZz3.a, c625880OZz3.b, j, bundle, TimeUtils.currentTimeMs(), this.i.l);
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.LiveStreamVideoCapture$ExternWrapper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("drop frame: Drawer is error with ignore frame timestamp ");
                            sb4.append(j);
                            AVLog.logToIODevice2(6, "LiveStreamVideoCapture", StringBuilderCache.release(sb4), (Throwable) null, 27, 10000);
                            return;
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.av.liv2.cap.LiveStreamVideoCapture$ExternWrapper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("drop frame: bindFrameBuffer faild (tex:");
                        sb5.append(this.i.o.f1923t.getTextureId());
                        sb5.append(" fb:");
                        sb5.append(this.i.o.f1923t.getFrameBufferId());
                        sb5.append(" w:");
                        sb5.append(i2);
                        sb5.append(" h:");
                        sb5.append(i3);
                        AVLog.logToIODevice2(6, "LiveStreamVideoCapture", StringBuilderCache.release(sb5), (Throwable) null, 26, 10000);
                        return;
                    }
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("drop frame: mTextureFrameBuffer ");
                sb6.append(this.i.o.f1923t);
                sb6.append(", mDrawer ");
                sb6.append(this.i.o.s);
                AVLog.logToIODevice2(5, "LiveStreamVideoCapture", StringBuilderCache.release(sb6), (Throwable) null, 24, 10000);
            }
        });
        return iArr[0];
    }
}
