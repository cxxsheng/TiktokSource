package X;

import X.C1I5D;
import X.C1I5G;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import com.bytedance.android.format.audioservice.FormatAudioManagerV2;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.IAudioFrameObserver;
import com.ss.bytertc.engine.IMediaPlayerEventHandler;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.audio.IMediaPlayer;
import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioMixingType;
import com.ss.bytertc.engine.data.AudioSampleRate;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.MediaPlayerConfig;
import com.ss.bytertc.engine.data.MediaPlayerCustomSource;
import com.ss.bytertc.engine.data.PlayerError;
import com.ss.bytertc.engine.data.PlayerEvent;
import com.ss.bytertc.engine.data.PlayerState;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.AudioScenarioType;
import com.ss.bytertc.engine.utils.AudioFrame;
import com.ss.bytertc.engine.utils.IAudioFrame;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1I5G, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I5G implements C1E1L {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public boolean LIZ = true;
    public RTCEngine LIZIZ;
    public final TransmitHandler LIZJ;
    public InterfaceC644260P8r LIZLLL;
    public final Queue<C2179691ACe> LJ;
    public volatile IMediaPlayer LJFF;
    public final Queue<AudioFrame> LJI;
    public Disposable LJII;
    public volatile boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public float LJIIJ;
    public final MediaPlayerCustomSource LJIIJJI;
    public final MediaPlayerConfig LJIIL;
    public final C1I5F LJIILIIL;
    public C1I5K LJIILJJIL;
    public final C644230P8o LJIILL;
    public final C644190P8k LJIILLIIL;

    @Override // X.C1E1L
    public final void LIZ() {
        this.LIZ = false;
    }

    @Override // X.C1E1L
    public final void LIZLLL() {
        if ((!C1I5D.LIZ.getValue().LIZIZ() || this.LJIIJ > 0.0f) && !this.LJIIIIZZ) {
            this.LJIIIIZZ = true;
            ALogger.i("DigitalManAudioNewService", "----------  startPlayer");
            IMediaPlayer iMediaPlayer = this.LJFF;
            if (iMediaPlayer != null) {
                iMediaPlayer.openWithCustomSource(this.LJIIJJI, this.LJIIL);
            }
            C1I5K c1i5k = this.LJIILJJIL;
            if (c1i5k != null) {
                c1i5k.onStart();
            }
        }
    }

    @Override // X.C1E1L
    public final void destroy() {
        LJI("engine destory", true);
        this.LJFF = null;
        RTCEngine.destroyRTCEngineMulti(this.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy ");
        sb.append(this.LIZIZ);
        ALogger.d("DigitalManAudioNewService", StringBuilderCache.release(sb));
        this.LIZIZ = null;
        this.LIZLLL = null;
        this.LJIILJJIL = null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1I5F] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0P8o] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0P8k] */
    public C1I5G() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "DigitalManAudioNewService_<init>_rtcHandler");
        this.LIZJ = transmitHandler;
        this.LJ = new LinkedList();
        this.LJI = new LinkedList();
        this.LJIIJJI = new MediaPlayerCustomSource();
        this.LJIIL = new MediaPlayerConfig(AudioMixingType.AUDIO_MIXING_TYPE_PLAYOUT, 1);
        this.LJIILIIL = new IMediaPlayerEventHandler() { // from class: X.1I5F
            @Override // com.ss.bytertc.engine.IMediaPlayerEventHandler
            public void onMediaPlayerEvent(int i, PlayerEvent playerEvent, String str) {
            }

            @Override // com.ss.bytertc.engine.IMediaPlayerEventHandler
            public final void onMediaPlayerPlayingProgress(int i, long j) {
            }

            @Override // com.ss.bytertc.engine.IMediaPlayerEventHandler
            public final void onMediaPlayerStateChanged(int i, PlayerState playerState, PlayerError playerError) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMediaPlayerStateChanged ");
                sb.append(playerState);
                ALogger.d("DigitalManAudioNewService", StringBuilderCache.release(sb));
                if (playerState == PlayerState.PLAYING) {
                    Integer value = new SSettingKey<Integer>() { // from class: X.04Ts
                    }.getValue();
                    if (value.intValue() > 100) {
                        IMediaPlayer iMediaPlayer = this.LIZ.LJFF;
                        if (iMediaPlayer != null) {
                            Intrinsics.checkNotNull(value);
                            numValueOf = Integer.valueOf(iMediaPlayer.setVolume(value.intValue(), AudioMixingType.AUDIO_MIXING_TYPE_PLAYOUT));
                        } else {
                            numValueOf = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setVolume return: ");
                        sb2.append(numValueOf);
                        ALogger.i("DigitalManAudioNewService", StringBuilderCache.release(sb2));
                    }
                    final C1I5G c1i5g = this.LIZ;
                    c1i5g.getClass();
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    C1I5D c1i5d = C1I5D.LIZ;
                    c1i5g.LJII = C1631590sS2.LIZIZ(c1i5d.getValue().LIZJ(), c1i5d.getValue().LIZ(), TimeUnit.MILLISECONDS).observeOn(Schedulers.newThread()).subscribe(new AConsumerS136S0100000_49((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.digitalman.audio.DigitalManAudioNewService$startPushPCM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                            IMediaPlayer iMediaPlayer2;
                            Long l2 = l;
                            if (l2 != null) {
                                l2.longValue();
                                C1I5G c1i5g2 = c1i5g;
                                long j = jCurrentTimeMillis;
                                AudioFrame audioFrame = (AudioFrame) ((LinkedList) c1i5g2.LJI).poll();
                                if (audioFrame != null && audioFrame.samples > 0 && (iMediaPlayer2 = c1i5g2.LJFF) != null) {
                                    iMediaPlayer2.pushExternalAudioFrame(audioFrame);
                                }
                                long jLIZLLL = ((long) c1i5g2.LJIIJ) + C1I5D.LIZ.getValue().LIZLLL();
                                if (c1i5g2.LJIIIZ && c1i5g2.LJIIJ > 0.0f && ((LinkedList) c1i5g2.LJI).size() == 0 && System.currentTimeMillis() - j > jLIZLLL) {
                                    c1i5g2.LJI("play end", false);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, 5));
                }
            }
        };
        this.LJIILL = new IRTCEngineEventHandler() { // from class: X.0P8o
            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onError(int i) {
                super.onError(i);
                ALogger.i("DigitalManAudioNewService", String.valueOf(i));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onAudioDeviceStateChanged(String str, AudioDeviceType audioDeviceType, int i, int i2) {
                super.onAudioDeviceStateChanged(str, audioDeviceType, i, i2);
                if (i2 != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("deviceType ");
                    sb.append(audioDeviceType);
                    sb.append(", deviceError ");
                    sb.append(i2);
                    ALogger.e("DigitalManAudioNewService", StringBuilderCache.release(sb));
                    if (audioDeviceType == AudioDeviceType.AUDIO_DEVICE_TYPE_CAPTURE_DEVICE || audioDeviceType == AudioDeviceType.AUDIO_DEVICE_TYPE_RENDER_DEVICE) {
                        final C1I5G c1i5g = this.a;
                        c1i5g.LIZJ.post(new Runnable() { // from class: X.0P8p
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1i5g.getClass();
                            }
                        });
                    }
                }
            }
        };
        this.LJIILLIIL = new IAudioFrameObserver() { // from class: X.0P8k
            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onCaptureMixedAudioFrame(IAudioFrame iAudioFrame) {
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onMixedAudioFrame(IAudioFrame iAudioFrame) {
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onPlaybackAudioFrame(IAudioFrame iAudioFrame) {
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onRemoteUserAudioFrame(RemoteStreamKey remoteStreamKey, IAudioFrame iAudioFrame) {
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onRecordAudioFrame(IAudioFrame iAudioFrame) {
                if (iAudioFrame == null || iAudioFrame.getDataBuffer() == null) {
                    return;
                }
                final C2179691ACe c2179691ACeLIZJ = C643510P5u.LIZJ(iAudioFrame);
                ByteBuffer dataBuffer = iAudioFrame.getDataBuffer();
                Intrinsics.checkNotNullExpressionValue(dataBuffer, "getDataBuffer(...)");
                byte[] bArrLIZIZ = C643510P5u.LIZIZ(dataBuffer);
                Intrinsics.checkNotNullParameter(bArrLIZIZ, "<this>");
                ByteBuffer.wrap(bArrLIZIZ).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(new short[bArrLIZIZ.length / 2]);
                c2179691ACeLIZJ.LJFF = C643510P5u.LIZ(r2) / 60.0f;
                final C1I5G c1i5g = this.LIZ;
                c1i5g.LIZJ.post(new Runnable() { // from class: X.0P8q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((LinkedList) c1i5g.LJ).offer(c2179691ACeLIZJ);
                        InterfaceC644260P8r interfaceC644260P8r = c1i5g.LIZLLL;
                        if (interfaceC644260P8r != null) {
                            interfaceC644260P8r.LIZ(c2179691ACeLIZJ);
                        }
                    }
                });
            }
        };
    }

    @Override // X.C1E1L
    public final void LJ(FormatAudioManagerV2.AnonymousClass1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIILJJIL = listener;
    }

    @Override // X.C1E1L
    public final void LIZIZ(C1E1K callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZLLL = callBack;
        RTCEngine rTCEngine = this.LIZIZ;
        if (rTCEngine != null) {
            rTCEngine.registerAudioFrameObserver(this.LJIILLIIL);
        }
        RTCEngine rTCEngine2 = this.LIZIZ;
        if (rTCEngine2 != null) {
            rTCEngine2.setAudioScenario(AudioScenarioType.GAMESTREAMING);
        }
    }

    @Override // X.C1E1L
    public final void LIZJ(Context mContext, C644270P8s captureAudioConfig) throws JSONException {
        IMediaPlayer mediaPlayer;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(captureAudioConfig, "captureAudioConfig");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rtc.device_id", ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getServerDeviceId());
        EngineConfig engineConfig = new EngineConfig();
        engineConfig.context = mContext;
        engineConfig.appID = "65728b6328c715016ec0c5b3";
        engineConfig.parameters = jSONObject;
        this.LIZIZ = RTCEngine.createRTCEngineMulti(engineConfig, this.LJIILL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create ");
        sb.append(this.LIZIZ);
        ALogger.d("DigitalManAudioNewService", StringBuilderCache.release(sb));
        if (this.LJFF == null) {
            RTCEngine rTCEngine = this.LIZIZ;
            if (rTCEngine != null) {
                mediaPlayer = rTCEngine.getMediaPlayer(0);
            } else {
                mediaPlayer = null;
            }
            this.LJFF = mediaPlayer;
            IMediaPlayer iMediaPlayer = this.LJFF;
            if (iMediaPlayer != null) {
                iMediaPlayer.setEventHandler(this.LJIILIIL);
            }
        }
    }

    @Override // X.C1E1L
    public final void LJI(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LJIIIIZZ) {
            this.LJIIIIZZ = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("**********  stopPlay for ");
            sb.append(reason);
            ALogger.i("DigitalManAudioNewService", StringBuilderCache.release(sb));
            if (z) {
                C1I5K c1i5k = this.LJIILJJIL;
                if (c1i5k != null) {
                    c1i5k.LIZ();
                }
            } else {
                C1I5K c1i5k2 = this.LJIILJJIL;
                if (c1i5k2 != null) {
                    c1i5k2.onComplete();
                }
            }
            IMediaPlayer iMediaPlayer = this.LJFF;
            if (iMediaPlayer != null) {
                iMediaPlayer.stop();
            }
            ((LinkedList) this.LJI).clear();
            this.LJIIJ = 0.0f;
            this.LJIIIZ = false;
            Disposable disposable = this.LJII;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    @Override // X.C1E1L
    public final void LJFF(C2179691ACe c2179691ACe, boolean z) {
        this.LJIIIZ = z;
        if (!this.LJIIIIZZ && this.LJIIIZ) {
            ALogger.d("DigitalManAudioNewService", "only receive last pcm");
            return;
        }
        if (c2179691ACe != null && c2179691ACe.LIZLLL != 0) {
            ByteBuffer byteBufferSlice = c2179691ACe.LIZJ.duplicate().slice();
            byteBufferSlice.rewind();
            float f = c2179691ACe.LIZLLL / (((c2179691ACe.LIZ * c2179691ACe.LJ) * c2179691ACe.LIZIZ) / 8);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("audio interval is ");
            float f2 = 1000 * f;
            sb.append(f2);
            sb.append(", size = ");
            sb.append(c2179691ACe.LIZLLL);
            ALogger.d("DigitalManAudioNewService", StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(byteBufferSlice);
            ((LinkedList) this.LJI).offer(new AudioFrame(C643510P5u.LIZIZ(byteBufferSlice), (int) (f * c2179691ACe.LIZ), AudioSampleRate.fromId(c2179691ACe.LIZ), AudioChannel.fromId(c2179691ACe.LIZIZ)));
            this.LJIIJ += f2;
            if (this.LJIIIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("receive last audioData, audio duration is ");
                sb2.append(this.LJIIJ);
                ALogger.d("DigitalManAudioNewService", StringBuilderCache.release(sb2));
            }
            if (!this.LIZ) {
                return;
            }
            LIZLLL();
            return;
        }
        ALogger.d("DigitalManAudioNewService", "invalid audioData");
    }
}
