package X;

import android.media.AudioManager;
import android.os.Handler;
import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.WrapperNativeAudioBuffer;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.capture.audio.AudioCapturerAudioRecord;
import com.ss.avframework.capture.audio.AudioCapturerFromADM;
import com.ss.avframework.capture.audio.AudioCapturerOpensles;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.capture.AudioCapturerExternal;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.TimeUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* renamed from: X.0OaR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C626160OaR extends AudioCapturer implements AudioCapturer.AudioCaptureObserver {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final Handler e;
    public int f;
    public AudioCapturer g;
    public AudioTrack h;
    public C626260Oab i;
    public final MediaEngineFactory j;
    public AudioCapturer.AudioCaptureObserver k;
    public SafeHandlerThread l;
    public int n;
    public boolean o;
    public int p;
    public ByteBuffer q;
    public RunnableC626170OaS r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f1924t;
    public final Object u;
    public boolean v;
    public int w;
    public final int x;
    public final WeakReference<ILiveStream.ILiveStreamInfoListener> y;
    public ILiveStream.AudioInterruptMode z;

    public int LIZ() {
        return this.f;
    }

    @Override // com.ss.avframework.engine.MediaSource
    public int status() {
        return this.n;
    }

    public final void superRelease() {
        super.release();
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public synchronized void stop() {
        ThreadUtils.invokeAtFrontUninterruptibly(this.e, new Runnable() { // from class: X.0Oad
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ();
                this.a.n = 2;
            }
        });
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public int updateChannel() {
        AudioCapturer audioCapturer = this.g;
        if (audioCapturer != null) {
            return audioCapturer.updateChannel();
        }
        return this.b;
    }

    public final boolean LIZIZ() {
        boolean z = this.o;
        if (z && this.d == 4) {
            return false;
        }
        if (!this.mMute && this.f != 6 && !z) {
            return false;
        }
        return true;
    }

    public void LJIILIIL() {
        AVLog.iod("LiveStreamAudioCapture", "toBack");
        this.e.post(new Runnable() { // from class: X.0OaV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C626160OaR c626160OaR = this.a;
                AudioCapturer audioCapturer = c626160OaR.g;
                if (audioCapturer != null && !(audioCapturer instanceof AudioCapturerExternal)) {
                    c626160OaR.o = true;
                    c626160OaR.mADM.pause();
                    AudioCapturer audioCapturer2 = c626160OaR.g;
                    if (audioCapturer2 != null && (audioCapturer2 instanceof AudioCapturerFromADM)) {
                        c626160OaR.mADM.stopRecording();
                        return;
                    }
                    int i = c626160OaR.f;
                    c626160OaR.p = i;
                    if (i == 6 && (audioCapturer2 instanceof C626230OaY)) {
                        AVLog.iod("LiveStreamAudioCapture", "ignore switch audio capture from mute status to extern with pause on mute mode.");
                    } else {
                        c626160OaR.LJIIIZ(4);
                        c626160OaR.LJIIJ();
                    }
                }
            }
        });
    }

    public void LJIILJJIL() {
        AVLog.iod("LiveStreamAudioCapture", "toFront");
        this.e.post(new Runnable() { // from class: X.0OaT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C626160OaR c626160OaR = this.a;
                if (!c626160OaR.o) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new Exception("non background mode, ignore!"));
                    return;
                }
                c626160OaR.mADM.resume();
                c626160OaR.o = false;
                AudioCapturer audioCapturer = c626160OaR.g;
                if (audioCapturer instanceof AudioCapturerFromADM) {
                    c626160OaR.mADM.startRecording();
                } else if (c626160OaR.f == 6 && (audioCapturer instanceof C626230OaY)) {
                    AVLog.iod("LiveStreamAudioCapture", "ignore switch audio capture with resume on mute mode.");
                } else {
                    QmiHandler.removeCallbacks2(c626160OaR.e, c626160OaR.r);
                    c626160OaR.LJIIIZ(c626160OaR.p);
                }
            }
        });
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void start() {
        final Exception[] excArr = new Exception[1];
        ThreadUtils.invokeAtFrontUninterruptibly(this.e, new Runnable() { // from class: X.0OaU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b.status() == 1) {
                    return;
                }
                C626160OaR c626160OaR = this.b;
                if (c626160OaR.g != null) {
                    c626160OaR.k.onAudioCaptureError(-307, new Exception("on live audio capture status exception call."));
                    return;
                }
                try {
                    c626160OaR.LIZLLL(c626160OaR.f);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.LiveStreamAudioCapture$9", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    excArr[0] = e;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        if (excArr[0] == null) {
        } else {
            throw new IllegalStateException(excArr[0].getCause());
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        AVLog.iow("LiveStreamAudioCapture", "Release at LiveStreamAudioCapture ...");
        stop();
        ThreadUtils.invokeAtFrontUninterruptibly(this.e, new Runnable() { // from class: X.0OaW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C626260Oab c626260Oab = this.a.i;
                if (c626260Oab != null) {
                    c626260Oab.release();
                    this.a.i = null;
                }
                C626160OaR c626160OaR = this.a;
                Handler handler = c626160OaR.e;
                if (handler != null) {
                    QmiHandler.removeCallbacks2(handler, c626160OaR.r);
                }
                SafeHandlerThread safeHandlerThread = this.a.l;
                if (safeHandlerThread != null) {
                    SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread);
                    this.a.l = null;
                }
            }
        });
        synchronized (this.u) {
            super.release();
        }
        AVLog.ioi("LiveStreamAudioCapture", "Release at LiveStreamAudioCapture done");
    }

    public final void LJIIIIZZ() {
        WeakReference<ILiveStream.ILiveStreamInfoListener> weakReference;
        AudioCapturer audioCapturer = this.g;
        if (audioCapturer != null) {
            audioCapturer.setCalculatePcmPowerEventObserver(null);
            this.g.pause();
            this.g.stop();
            this.g.release();
            if ((this.g instanceof AudioCapturerAudioRecord) && (weakReference = this.y) != null && weakReference.get() != null) {
                this.y.get().onInfo(32, 0, 0);
            }
            this.g = null;
        }
        AudioTrack audioTrack = this.h;
        if (audioTrack != null) {
            audioTrack.removeAudioSink(this.i);
            this.h.release();
            this.h = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0OaS] */
    public final void LJIIJ() {
        if (this.p == 5) {
            this.s = TimeUtils.nanoTime() / 1000;
        }
        this.f1924t = (System.nanoTime() / 1000) - this.s;
        if (this.q == null) {
            int i = (this.a / 100) * this.b * (this.c / 8);
            this.q = ByteBuffer.allocateDirect(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.q.put(i2, (byte) 0);
            }
        }
        if (this.r == null) {
            this.r = new Runnable() { // from class: X.0OaS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jNanoTime = System.nanoTime() / 1000;
                    C626160OaR c626160OaR = this.a;
                    long j = jNanoTime - c626160OaR.f1924t;
                    long j2 = c626160OaR.s;
                    long j3 = j - j2;
                    if (j3 >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        AudioCapturer audioCapturer = c626160OaR.g;
                        if (audioCapturer instanceof C626230OaY) {
                            ByteBuffer byteBuffer = c626160OaR.q;
                            int i3 = c626160OaR.a;
                            audioCapturer.nativeOnData(byteBuffer, i3 / 100, i3, c626160OaR.b, j2 + ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                        } else {
                            ByteBuffer byteBuffer2 = c626160OaR.q;
                            int i4 = c626160OaR.a;
                            c626160OaR.onData(byteBuffer2, i4 / 100, i4, c626160OaR.b, j2 + ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                        }
                        if (j3 > 500000) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Audio bgm timestamp exception delta(us) ");
                            sb.append(j3);
                            AVLog.ioe("LiveStreamAudioCapture", StringBuilderCache.release(sb));
                        }
                        if (this.a.LIZIZ()) {
                            C626160OaR c626160OaR2 = this.a;
                            c626160OaR2.e.post(c626160OaR2.r);
                            return;
                        }
                        return;
                    }
                    long j4 = 10 - (j3 / 1000);
                    if (!c626160OaR.LIZIZ()) {
                        return;
                    }
                    C626160OaR c626160OaR3 = this.a;
                    c626160OaR3.e.postDelayed(c626160OaR3.r, j4);
                }
            };
        }
        QmiHandler.removeCallbacks2(this.e, this.r);
        this.e.postDelayed(this.r, 10L);
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void setVolume(double d) {
        AudioCapturer audioCapturer = this.g;
        if (audioCapturer != null) {
            audioCapturer.setVolume(d);
        }
    }

    public void LJIIJJI(final int i) {
        this.e.post(new Runnable() { // from class: X.0Oaa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.setMode(i);
                C626160OaR c626160OaR = this.b;
                c626160OaR.LJIIIZ(c626160OaR.LIZ());
            }
        });
    }

    public void LJIIL(final int i) {
        this.e.post(new Runnable() { // from class: X.0Oae
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LJIIIZ(i);
            }
        });
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void mute(final boolean z) {
        this.e.post(new Runnable() { // from class: X.0OaZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C626160OaR c626160OaR = this.b;
                if (!c626160OaR.o) {
                    c626160OaR.LJI(z);
                } else {
                    AVLog.iow("LiveStreamAudioCapture", "Could not mute when in background.");
                }
            }
        });
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback) {
        AudioCapturer audioCapturer = this.g;
        if (audioCapturer != null && (audioCapturer instanceof AudioCapturerAudioRecord)) {
            audioCapturer.unRegisterAudioRecordingCallback(audioRecordingCallback);
        }
    }

    public final void LJI(boolean z) {
        if (this.mMute == z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Ignore to repeat mute operations (");
            sb.append(z);
            sb.append(")");
            AVLog.iow("LiveStreamAudioCapture", StringBuilderCache.release(sb));
            return;
        }
        AudioCapturer audioCapturer = this.g;
        if (audioCapturer != null && !(audioCapturer instanceof AudioCapturerExternal)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Mute operation (");
            sb2.append(this.mMute);
            sb2.append(" -> ");
            sb2.append(z);
            sb2.append(") last source ");
            sb2.append(this.w);
            sb2.append(" current source ");
            sb2.append(this.f);
            String strRelease = StringBuilderCache.release(sb2);
            AVLog.iod("LiveStreamAudioCapture", strRelease);
            AVLog.logKibana(4, "LiveStreamAudioCapture", strRelease, null);
            this.mMute = z;
            if (audioCapturer instanceof AudioCapturerFromADM) {
                audioCapturer.mute(z);
            } else if (z) {
                this.w = this.f;
                LJIIIZ(6);
            } else {
                LJIIIZ(this.w);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v22, types: [X.0Oab] */
    public final void LIZLLL(int i) throws Exception {
        WeakReference<ILiveStream.ILiveStreamInfoListener> weakReference;
        LJIIIIZZ();
        if (i == 2) {
            this.g = new AudioCapturerOpensles(getMode(), this.a, this.b, this.c, this);
        } else if (i == 1) {
            this.g = new AudioCapturerAudioRecord(getMode(), this.a, this.b, this.c, this, this.x);
        } else if (i == 4) {
            final int i2 = this.a;
            final int i3 = this.b;
            final int i4 = this.c;
            final Handler handler = this.e;
            AudioCapturerExternal audioCapturerExternal = new AudioCapturerExternal(i2, i3, i4, handler, this) { // from class: X.0OaP
                public int a;

                @Override // com.ss.avframework.livestreamv2.capture.AudioCapturerExternal, com.ss.avframework.engine.MediaSource
                public final int status() {
                    return this.a;
                }

                @Override // com.ss.avframework.livestreamv2.capture.AudioCapturerExternal, com.ss.avframework.capture.audio.AudioCapturer
                public final void start() {
                    super.start();
                    this.a = 1;
                }

                @Override // com.ss.avframework.livestreamv2.capture.AudioCapturerExternal, com.ss.avframework.capture.audio.AudioCapturer
                public final synchronized void stop() {
                    super.stop();
                    this.a = 2;
                }

                @Override // com.ss.avframework.livestreamv2.capture.AudioCapturerExternal
                public final void onData(Buffer buffer, int i5, int i6, int i7, long j) {
                    this.b.onData(buffer, i5, i6, i7, j);
                }
            };
            this.g = audioCapturerExternal;
            audioCapturerExternal.setMode(getMode());
        } else if (i == 5) {
            this.g = new AudioCapturerFromADM(getMode(), this.mADM, this.a, this.b, this);
        } else if (i == 6) {
            this.g = new C626230OaY(this);
        }
        AudioCapturer audioCapturer = this.g;
        if (audioCapturer == null) {
            if (i == 0) {
                return;
            } else {
                throw new Exception("Audio capture create failed");
            }
        }
        if (this.h == null && !(audioCapturer instanceof AudioCapturerFromADM)) {
            this.h = this.j.createAudioTrack(audioCapturer);
        }
        if (this.i == null) {
            this.i = new AudioSink() { // from class: X.0Oab
                @Override // com.ss.avframework.engine.AudioSink
                public final void onNoData() {
                }

                @Override // com.ss.avframework.engine.AudioSink
                public final void onData(WrapperNativeAudioBuffer wrapperNativeAudioBuffer) {
                    this.a.LJFF(wrapperNativeAudioBuffer, wrapperNativeAudioBuffer.mSamplesPerChannel, wrapperNativeAudioBuffer.mSampleRateHz, wrapperNativeAudioBuffer.mChannel, wrapperNativeAudioBuffer.timestampUs);
                }

                @Override // com.ss.avframework.engine.AudioSink
                public final void onData(Buffer buffer, int i5, int i6, int i7, long j) {
                    this.a.onData(buffer, i5, i6, i7, j * 1000);
                }
            };
        }
        AudioTrack audioTrack = this.h;
        if (audioTrack != null) {
            audioTrack.addAudioSink(this.i);
        }
        this.g.start();
        if ((this.g instanceof AudioCapturerAudioRecord) && (weakReference = this.y) != null && weakReference.get() != null) {
            this.y.get().onInfo(32, 1, 0);
        }
        this.g.resume();
        if (this.g.status() == 1) {
            this.n = this.g.status();
            this.f = i;
            return;
        }
        throw new Exception("Audio capture status exception");
    }

    public final void LJIIIZ(final int i) {
        String strRelease;
        AudioCapturer audioCapturer;
        AudioCapturer audioCapturer2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch audio source current source ");
        sb.append(this.f);
        sb.append(" target source ");
        sb.append(i);
        sb.append(" audioSourceMode ");
        sb.append(getMode());
        sb.append(" is bgm ");
        sb.append(this.o);
        sb.append(" status ");
        sb.append(status());
        sb.append(" mAudioCapture ");
        if (this.g != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.g);
            sb2.append(" mode ");
            sb2.append(this.g.getMode());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "null";
        }
        sb.append(strRelease);
        AVLog.iod("LiveStreamAudioCapture", StringBuilderCache.release(sb));
        boolean z = true;
        if (status() != 1 && !this.v) {
            this.k.onAudioCaptureError(-304, new Exception("on live audio capture status exception call."));
            return;
        }
        if (!this.v && this.f == i && ((audioCapturer2 = this.g) == null || audioCapturer2.getMode() == getMode())) {
            return;
        }
        if (this.f == i && (audioCapturer = this.g) != null && (audioCapturer instanceof AudioCapturerFromADM) && this.mADM != null && audioCapturer.getMode() != getMode()) {
            AudioDeviceModule audioDeviceModule = this.mADM;
            if (getMode() != 7) {
                z = false;
            }
            audioDeviceModule.switchToVoIP(z);
            this.g.setMode(getMode());
            return;
        }
        LJIIIIZZ();
        try {
            LIZLLL(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.LiveStreamAudioCapture", "onSwitchSource", "java/lang/Exception", ProfileManager.VERSION);
            if (!this.v) {
                this.v = true;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Try open AudioCapture and source ");
                sb3.append(this.f);
                sb3.append(" VS ");
                sb3.append(i);
                sb3.append(" mode ");
                sb3.append(getMode());
                AVLog.iod("LiveStreamAudioCapture", StringBuilderCache.release(sb3));
                this.e.postDelayed(new Runnable() { // from class: X.0OaX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LJIIIZ(i);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Try open AudioCapture done and source ");
                        sb4.append(this.b.f);
                        sb4.append(" VS ");
                        sb4.append(i);
                        sb4.append(" mode ");
                        sb4.append(this.b.getMode());
                        AVLog.iod("LiveStreamAudioCapture", StringBuilderCache.release(sb4));
                        this.b.v = false;
                    }
                }, 200L);
            } else {
                this.k.onAudioCaptureError(-305, e);
                this.n = 2;
                return;
            }
        }
        this.n = 1;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void registerAudioRecordingCallback(Executor executor, AudioManager.AudioRecordingCallback audioRecordingCallback) {
        AudioCapturer audioCapturer = this.g;
        if (audioCapturer != null && (audioCapturer instanceof AudioCapturerAudioRecord)) {
            audioCapturer.registerAudioRecordingCallback(executor, audioRecordingCallback);
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer.AudioCaptureObserver
    public void onAudioCaptureError(int i, Exception exc) {
        this.n = 2;
        AudioCapturer.AudioCaptureObserver audioCaptureObserver = this.k;
        if (audioCaptureObserver != null) {
            audioCaptureObserver.onAudioCaptureError(i, exc);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioCaptureError,code:");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this);
        AVLog.logKibana(5, "LiveStreamAudioCapture", StringBuilderCache.release(sb), exc);
    }

    public void LJFF(WrapperNativeAudioBuffer wrapperNativeAudioBuffer, int i, int i2, int i3, long j) {
        synchronized (this.u) {
            nativeOnData(wrapperNativeAudioBuffer, i, i2, i3, j);
            this.s = j;
        }
    }

    public void onData(Buffer buffer, int i, int i2, int i3, long j) {
        synchronized (this.u) {
            if (buffer.isDirect()) {
                nativeOnData(buffer, i, i2, i3, j);
                this.s = j;
            } else {
                throw new AndroidRuntimeException("A direct ByteBuffer is needed.");
            }
        }
    }

    public C626160OaR(int i, int i2, int i3, int i4, int i5, int i6, AudioCapturer.AudioCaptureObserver audioCaptureObserver, MediaEngineFactory mediaEngineFactory, int i7) {
        this.u = new Object();
        this.v = false;
        this.z = ILiveStream.AudioInterruptMode.AUDIO_INTERRUPT_MODE_SDK_CONTROLLED;
        this.a = i4;
        this.b = i5;
        this.c = i6;
        this.e = null;
        this.f = i2;
        this.x = i3;
        this.p = i2;
        this.w = i2;
        this.k = audioCaptureObserver;
        this.j = mediaEngineFactory;
        setMode(i);
        this.d = i7;
        SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LiveStreamAudioCapture");
        this.l = safeHandlerThreadLockThread;
        ThreadMethodProxy.start(safeHandlerThreadLockThread);
        this.e = this.l.getHandler();
    }

    public C626160OaR(int i, int i2, int i3, int i4, int i5, int i6, AudioCapturer.AudioCaptureObserver audioCaptureObserver, MediaEngineFactory mediaEngineFactory, int i7, ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener) {
        this(i, i2, i3, i4, i5, i6, audioCaptureObserver, mediaEngineFactory, i7);
        this.y = new WeakReference<>(iLiveStreamInfoListener);
    }
}
