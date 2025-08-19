package X;

import android.media.AudioManager;
import android.util.AndroidRuntimeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.WrapperNativeAudioBuffer;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.Buffer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* renamed from: X.0Oai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C626330Oai extends C626160OaR {
    public boolean A;
    public boolean B;
    public final AtomicBoolean C;
    public final boolean D;

    @Override // X.C626160OaR
    public final int LIZ() {
        return 5;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public final void pause() {
    }

    @Override // X.C626160OaR, com.ss.avframework.capture.audio.AudioCapturer
    public final void registerAudioRecordingCallback(Executor executor, AudioManager.AudioRecordingCallback audioRecordingCallback) {
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public final void resume() {
    }

    @Override // X.C626160OaR, com.ss.avframework.engine.MediaSource
    public final int status() {
        return 1;
    }

    @Override // X.C626160OaR, com.ss.avframework.capture.audio.AudioCapturer
    public final void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback) {
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public final int getMode() {
        if (this.mADM.isVoIPMode()) {
            return 7;
        }
        return 1;
    }

    @Override // X.C626160OaR, com.ss.avframework.capture.audio.AudioCapturer
    public final synchronized void start() {
        this.e.post(new Runnable() { // from class: X.0Oag
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.C.get()) {
                    C626330Oai c626330Oai = this.a;
                    if (!c626330Oai.A) {
                        c626330Oai.mADM.startRecording();
                        AVLog.iod("LiveStreamAudioCaptureFromADM", "start recording.");
                        this.a.A = true;
                    }
                }
            }
        });
    }

    @Override // X.C626160OaR, com.ss.avframework.capture.audio.AudioCapturer
    public final synchronized void stop() {
        this.e.post(new Runnable() { // from class: X.0Oam
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C626330Oai c626330Oai = this.a;
                if (!c626330Oai.B && c626330Oai.A) {
                    c626330Oai.B = true;
                    AudioDeviceModule audioDeviceModule = c626330Oai.mADM;
                    if (audioDeviceModule != null) {
                        audioDeviceModule.stopRecording();
                    }
                    this.a.A = false;
                    AVLog.iod("LiveStreamAudioCaptureFromADM", "stop recording.");
                }
            }
        });
    }

    @Override // X.C626160OaR
    public final void LJIILIIL() {
        if (this.z == ILiveStream.AudioInterruptMode.AUDIO_INTERRUPT_MODE_USER_CONTROLLED) {
            return;
        }
        this.e.post(new Runnable() { // from class: X.0Oah
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                if (!this.a.C.get()) {
                    C626330Oai c626330Oai = this.a;
                    if (!c626330Oai.B) {
                        AudioDeviceModule audioDeviceModule = c626330Oai.mADM;
                        if (c626330Oai.d == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        audioDeviceModule.disableLocalAudioStream(z);
                        this.a.mADM.pause();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("toBackground with stop recording (");
                        sb.append(this.a.A);
                        sb.append(") and disable stream (");
                        sb.append(this.a.mADM.isDisableLocalAudioStream());
                        sb.append(")");
                        AVLog.iod("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb));
                    }
                }
            }
        });
    }

    @Override // X.C626160OaR
    public final void LJIILJJIL() {
        if (this.z == ILiveStream.AudioInterruptMode.AUDIO_INTERRUPT_MODE_USER_CONTROLLED) {
            return;
        }
        this.e.post(new Runnable() { // from class: X.0Oaj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                if (!this.a.C.get()) {
                    C626330Oai c626330Oai = this.a;
                    if (!c626330Oai.B) {
                        c626330Oai.mADM.disableLocalAudioStream(false);
                        this.a.mADM.resume();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("toFront with ");
                        if (this.a.A) {
                            str = "start recording ";
                        } else {
                            str = "stop recording";
                        }
                        sb.append(str);
                        AVLog.iod("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb));
                    }
                }
            }
        });
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public final float getVolume() {
        AudioDeviceModule audioDeviceModule = this.mADM;
        if (!this.C.get() && audioDeviceModule != null) {
            return audioDeviceModule.getMicVolume();
        }
        return 1.0f;
    }

    @Override // X.C626160OaR, com.ss.avframework.capture.audio.AudioCapturer
    public final int updateChannel() {
        if (this.C.get()) {
            return 1;
        }
        return this.mADM.getParameter().getInt("audio_channels");
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public final boolean isMute() {
        final boolean[] zArr = {false};
        ThreadUtils.invokeAtFrontUninterruptibly(this.e, new Runnable() { // from class: X.0Oan
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioDeviceModule audioDeviceModule;
                if (!this.b.C.get() && (audioDeviceModule = this.b.mADM) != null) {
                    zArr[0] = audioDeviceModule.isMute();
                }
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("microphone is mute ");
        sb.append(zArr[0]);
        AVLog.ioi("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb));
        return zArr[0];
    }

    @Override // X.C626160OaR, com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.bytedance.velivepusher.engine.NativeObject
    public final synchronized void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release this ");
        sb.append(this);
        AVLog.iod("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb));
        if (this.C.get()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LiveStreamAudioCapture already released.");
            sb2.append(this);
            AVLog.e("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb2));
            return;
        }
        this.C.set(true);
        if (this.D && this.mADM != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("LiveStreamAudioCapture setMicMute in release.");
            sb3.append(this);
            AVLog.i("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb3));
            this.mADM.setMicMute(true);
        }
        stop();
        this.k = null;
        long[] jArr = {-1};
        jArr[0] = ThreadUtils.invokeAtFrontUninterruptibly(this.e, new Runnable() { // from class: X.0Oao
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        }, PageSessionHandleDelay.DEFAULT);
        SafeHandlerThreadPoolExecutor.unlockThread(this.l);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("release this ");
        sb4.append(this);
        sb4.append(" done, ret ");
        sb4.append(jArr[0]);
        AVLog.iod("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb4));
        superRelease();
    }

    @Override // com.ss.avframework.engine.AudioSource
    public final void setCaptureMonitor(C625990OaA c625990OaA) {
        AudioDeviceModule audioDeviceModule = this.mADM;
        if (audioDeviceModule != null) {
            audioDeviceModule.setCaptureMonitor(c625990OaA);
        }
    }

    @Override // X.C626160OaR
    public final void LJIIJJI(final int i) {
        this.e.post(new Runnable() { // from class: X.0Oak
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                if (!this.b.C.get()) {
                    C626330Oai c626330Oai = this.b;
                    if (!c626330Oai.B) {
                        if (7 == i) {
                            z = true;
                        } else {
                            z = false;
                        }
                        AudioDeviceModule audioDeviceModule = c626330Oai.mADM;
                        if (audioDeviceModule != null) {
                            audioDeviceModule.switchToVoIP(z);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("switch to VoIP ");
                        sb.append(z);
                        AVLog.iod("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb));
                    }
                }
            }
        });
    }

    @Override // X.C626160OaR, com.ss.avframework.capture.audio.AudioCapturer
    public final void mute(final boolean z) {
        this.e.post(new Runnable() { // from class: X.0Oal
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (!this.b.C.get()) {
                    C626330Oai c626330Oai = this.b;
                    if (!c626330Oai.B) {
                        c626330Oai.mADM.setMicMute(z);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("set microphone mute ");
                        sb.append(z);
                        AVLog.iod("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb));
                    }
                }
            }
        });
    }

    @Override // X.C626160OaR
    public final void LJIIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ignore switch capture(");
        sb.append(i);
        sb.append(") on ADM mode.");
        AVLog.iow("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public final void setAudioQuantizeGapPeriod(long j) {
        AudioDeviceModule audioDeviceModule = this.mADM;
        if (!this.C.get() && audioDeviceModule != null) {
            TEBundle parameter = audioDeviceModule.getParameter();
            parameter.setInt("adm_audio_record_power_gap_ms", (int) j);
            audioDeviceModule.setParameter(parameter);
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public final void setMode(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ignore switch mode(");
        sb.append(i);
        sb.append(") on ADM mode.");
        AVLog.iow("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb));
    }

    @Override // X.C626160OaR, com.ss.avframework.capture.audio.AudioCapturer
    public final void setVolume(double d) {
        AudioDeviceModule audioDeviceModule = this.mADM;
        if (!this.C.get() && audioDeviceModule != null) {
            audioDeviceModule.setMicVolume((float) d);
        }
    }

    @Override // X.C626160OaR, com.ss.avframework.capture.audio.AudioCapturer.AudioCaptureObserver
    public final void onAudioCaptureError(int i, Exception exc) {
        AudioCapturer.AudioCaptureObserver audioCaptureObserver = this.k;
        if (audioCaptureObserver != null) {
            audioCaptureObserver.onAudioCaptureError(i, exc);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioCaptureError,code:");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this);
        AVLog.logKibana(5, "LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb), exc);
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public final void setOutputFormat(int i, int i2, int i3) {
        nativeAdaptedOutputFormat(i, i2, i3);
    }

    @Override // X.C626160OaR
    public final void LJFF(WrapperNativeAudioBuffer wrapperNativeAudioBuffer, int i, int i2, int i3, long j) {
        throw new AndroidRuntimeException("Not should be here.");
    }

    @Override // X.C626160OaR
    public final void onData(Buffer buffer, int i, int i2, int i3, long j) {
        throw new AndroidRuntimeException("Not should be here.");
    }

    public C626330Oai(int i, int i2, int i3, int i4, int i5, int i6, AudioCapturer.AudioCaptureObserver audioCaptureObserver, int i7, AudioDeviceModule audioDeviceModule, boolean z) {
        super(i, i2, i3, i4, i5, i6, audioCaptureObserver, null, i7);
        this.C = new AtomicBoolean(false);
        this.mADM = audioDeviceModule;
        this.D = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Create LiveStreamAudioCaptureFromADM with bgmMode ");
        sb.append(i7);
        sb.append(" source ");
        sb.append(i2);
        sb.append(" this ");
        sb.append(this);
        AVLog.iod("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb));
    }
}
