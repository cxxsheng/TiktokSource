package X;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Looper;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.commonbiz.tts.EndStatus;
import com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayStatus;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.ByteArrayInputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210540hUv {
    public AudioTrack LIZ;
    public int LIZIZ;
    public PthreadHandlerThreadV2 LJ;
    public HandlerC1210550hUw LJI;
    public PlayStatus LIZJ = PlayStatus.IDLED;
    public final C1206820hOv<byte[]> LIZLLL = new C1206820hOv<>();
    public EndStatus LJFF = EndStatus.NONE;
    public final int LJII = 1;

    public final void LIZLLL() throws IllegalStateException {
        AudioTrack audioTrack = this.LIZ;
        if (audioTrack == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
            audioTrack = null;
        }
        if (audioTrack.getState() == 1) {
            LIZJ();
            HandlerC1210550hUw handlerC1210550hUw = this.LJI;
            if (handlerC1210550hUw != null) {
                handlerC1210550hUw.sendEmptyMessage(this.LJII);
            }
        }
    }

    public final void LIZIZ() throws IllegalStateException {
        AudioTrack audioTrack = this.LIZ;
        AudioTrack audioTrack2 = null;
        if (audioTrack == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
            audioTrack = null;
        }
        if (audioTrack.getState() == 1) {
            this.LIZJ = PlayStatus.PAUSED;
            AudioTrack audioTrack3 = this.LIZ;
            if (audioTrack3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
                audioTrack3 = null;
            }
            audioTrack3.pause();
            AudioTrack audioTrack4 = this.LIZ;
            if (audioTrack4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
            } else {
                audioTrack2 = audioTrack4;
            }
            audioTrack2.flush();
        }
    }

    public final void LIZJ() throws IllegalStateException {
        AudioTrack audioTrack = this.LIZ;
        AudioTrack audioTrack2 = null;
        if (audioTrack == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
            audioTrack = null;
        }
        if (audioTrack.getState() == 1) {
            this.LIZJ = PlayStatus.CAN_PLAY;
            AudioTrack audioTrack3 = this.LIZ;
            if (audioTrack3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
            } else {
                audioTrack2 = audioTrack3;
            }
            audioTrack2.play();
        }
    }

    public final void LJ() throws IllegalStateException {
        AudioTrack audioTrack = this.LIZ;
        AudioTrack audioTrack2 = null;
        if (audioTrack == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
            audioTrack = null;
        }
        if (audioTrack.getState() == 1) {
            this.LIZJ = PlayStatus.IDLED;
            AudioTrack audioTrack3 = this.LIZ;
            if (audioTrack3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
                audioTrack3 = null;
            }
            audioTrack3.stop();
            AudioTrack audioTrack4 = this.LIZ;
            if (audioTrack4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
            } else {
                audioTrack2 = audioTrack4;
            }
            audioTrack2.flush();
            this.LIZLLL.LIZ.clear();
            this.LJFF = EndStatus.NONE;
        }
    }

    public final void LJFF(float f) {
        AudioTrack audioTrack = this.LIZ;
        AudioTrack audioTrack2 = null;
        if (audioTrack == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
            audioTrack = null;
        }
        PlaybackParams playbackParams = audioTrack.getPlaybackParams();
        Intrinsics.checkNotNullExpressionValue(playbackParams, "getPlaybackParams(...)");
        playbackParams.setSpeed(f);
        AudioTrack audioTrack3 = this.LIZ;
        if (audioTrack3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
        } else {
            audioTrack2 = audioTrack3;
        }
        audioTrack2.setPlaybackParams(playbackParams);
    }

    public final void LIZ(final InterfaceC1206760hOp interfaceC1206760hOp) {
        this.LIZLLL.LIZ.clear();
        this.LIZJ = PlayStatus.IDLED;
        int minBufferSize = AudioTrack.getMinBufferSize(16000, 4, 2);
        this.LIZIZ = minBufferSize;
        if (minBufferSize <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioTrackManager, AudioTrack.getMinBufferSize失败，获取的bufferSize:");
            sb.append(this.LIZIZ);
            sb.append("。将采用默认的bufferSize:8192。 sampleRate:");
            sb.append(16000);
            sb.append(", channelConfig:");
            sb.append(4);
            sb.append(", audioFormat:");
            sb.append(2);
            C1200500hEj.LIZLLL(StringBuilderCache.release(sb));
            this.LIZIZ = 8192;
        }
        AudioTrack audioTrack = new AudioTrack(new AudioAttributes.Builder().setUsage(1).setContentType(2).build(), new AudioFormat.Builder().setSampleRate(16000).setChannelMask(4).setEncoding(2).build(), this.LIZIZ, 1, 0);
        this.LIZ = audioTrack;
        if (audioTrack.getState() != 1) {
            C1200500hEj.LIZLLL("AudioTrackManager AudioTrack initialization failed");
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("audio");
        this.LJ = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.LJ;
        if (pthreadHandlerThreadV22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerThread");
            pthreadHandlerThreadV22 = null;
        }
        final Looper looper = pthreadHandlerThreadV22.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0hUw
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) throws Throwable {
                byte[] bArrPoll;
                InterfaceC1206760hOp interfaceC1206760hOp2;
                int i;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == this.r.LJII) {
                    while (!this.r.LIZLLL.LIZ.isEmpty()) {
                        C1210540hUv c1210540hUv = this.r;
                        if (c1210540hUv.LIZJ == PlayStatus.CAN_PLAY) {
                            C1206820hOv<byte[]> c1206820hOv = c1210540hUv.LIZLLL;
                            Throwable th = null;
                            if (!c1206820hOv.LIZ.isEmpty()) {
                                bArrPoll = c1206820hOv.LIZ.poll();
                            } else {
                                bArrPoll = null;
                            }
                            byte[] bArr = bArrPoll;
                            if (bArr != null) {
                                C1210540hUv c1210540hUv2 = this.r;
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                                try {
                                    byte[] bArr2 = new byte[c1210540hUv2.LIZIZ];
                                    while (c1210540hUv2.LIZJ == PlayStatus.CAN_PLAY && (i = byteArrayInputStream.read(bArr2)) != -1) {
                                        AudioTrack audioTrack2 = c1210540hUv2.LIZ;
                                        if (audioTrack2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
                                            audioTrack2 = null;
                                        }
                                        audioTrack2.write(bArr2, 0, i);
                                    }
                                    if (c1210540hUv2.LIZJ == PlayStatus.PAUSED) {
                                        byte[] bArr3 = new byte[byteArrayInputStream.available()];
                                        byteArrayInputStream.read(bArr3);
                                        c1210540hUv2.LIZLLL.LIZ.addFirst(bArr3);
                                    }
                                    CloseableKt.closeFinally(byteArrayInputStream, null);
                                } catch (Throwable th2) {
                                    try {
                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ai.commonbiz.tts1.AudioTrackManager$init$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_tts_AudioTrackManager$init$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                    try {
                                        throw th2;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        th = th2;
                                        CloseableKt.closeFinally(byteArrayInputStream, th);
                                        throw th;
                                    }
                                }
                            }
                            if (this.r.LJFF != EndStatus.NONE && !(!r2.LIZLLL.LIZ.isEmpty())) {
                                C1210540hUv c1210540hUv3 = this.r;
                                if (c1210540hUv3.LIZJ == PlayStatus.CAN_PLAY && (interfaceC1206760hOp2 = interfaceC1206760hOp) != null) {
                                    interfaceC1206760hOp2.LIZ(c1210540hUv3.LJFF);
                                }
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "AudioTrackManager_init");
        this.LJI = (HandlerC1210550hUw) transmitHandler;
    }
}
