package X;

import Y.AConsumerS127S0100000_40;
import Y.AConsumerS194S0000000_43;
import android.content.Context;
import android.util.Pair;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.configmodel.GiftVolumeAdjustConfig;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftRoomEffectSwitchService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.ShortVideoAudioPushManager;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17yL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21245417yL extends C658060Pkn<C21245417yL> {
    public TTVideoEngine g;
    public C434700GuP h;
    public long i;
    public InterfaceC21245317yK j;
    public Disposable k;
    public C1639810sfI l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4451m;
    public boolean n;
    public final C21245517yM o;
    public final C212620182l p;

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void LIZIZ() {
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final String LJI() {
        return "TTEnginePlayerImpl";
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void reset() {
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final int getCurrentPosition() {
        return this.g.getCurrentPlaybackTime();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final VideoInfo getVideoInfo() {
        return new VideoInfo(this.g.getVideoWidth(), this.g.getVideoHeight(), this.g.getDuration());
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void pause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause() called with player : [");
        sb.append(this.g);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTEngine", StringBuilderCache.release(sb));
        this.g.pause();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void prepareAsync() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareAsync() called with player : [");
        sb.append(this.g);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTEngine", StringBuilderCache.release(sb));
        this.d.LIZ(this);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release() called with player : [");
        sb.append(this.g);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTEngine", StringBuilderCache.release(sb));
        this.g.release();
        InterfaceC21245317yK interfaceC21245317yK = this.j;
        if (interfaceC21245317yK != null) {
            interfaceC21245317yK.release();
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void start() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start() called with player : [");
        sb.append(this.g);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTEngine", StringBuilderCache.release(sb));
        this.g.play();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void stop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop() called with player : [");
        sb.append(this.g);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTEngine", StringBuilderCache.release(sb));
        this.g.stop();
    }

    public final InterfaceC20989816yD LJII() {
        InterfaceC20946216rB value;
        C17G4 c17g4Sn0 = ((C17O1) C1486680ogJ.LIZ(C17O1.class)).Sn0();
        if (c17g4Sn0 != null && c17g4Sn0.isAnchor().getValue().booleanValue() && (value = c17g4Sn0.getLiveStream().getValue()) != null) {
            return value.getLiveCore();
        }
        InterfaceC20946216rB interfaceC20946216rBLJIIJ = ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).getAudioTalkService().LJIIJ();
        if (interfaceC20946216rBLJIIJ != null) {
            return interfaceC20946216rBLJIIJ.getLiveCore();
        }
        return null;
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void LIZLLL() throws Exception {
        C21223317um.LIZ("Alpha-TTEngine", "initMediaPlayer() called");
        if (LJII() != null) {
            InterfaceC21245317yK interfaceC21245317yKLJJIIJ = LJII().LJJJLL().LJJIIJ();
            this.j = interfaceC21245317yKLJJIIJ;
            interfaceC21245317yKLJJIIJ.setQuirks(0L);
            long audioLongAddress = ShortVideoAudioPushManager.getAudioLongAddress((AudioDeviceModule.AudioRenderSink) this.j.LIZIZ(), LJII().LJIILLIIL().LLILL(), LJII().LJIILLIIL().LJLJLLL());
            if (audioLongAddress < 0) {
                audioLongAddress &= 4294967295L;
            }
            this.i = audioLongAddress;
        } else {
            this.i = 0L;
        }
        this.g = new TTVideoEngine(this.b, 0);
        this.h = new C434700GuP();
        if (!this.g.isSystemPlayer()) {
            this.g.setIntOption(4, 1);
            if (!this.o.LJI) {
                this.g.setIntOption(216, 1);
            }
            this.g.setIntOption(415, 1);
            ReadOnlyProperty readOnlyProperty = C1640800sgt.LIZJ;
            KProperty<?>[] kPropertyArr = C1640800sgt.LIZ;
            if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[1])).booleanValue()) {
                this.g.setIntOption(199, 1);
            }
            this.g.setIntOption(610, 0);
            this.g.setTag("live_gift_player");
            if (((Boolean) C1640800sgt.LJJIJLIJ.getValue(null, kPropertyArr[36])).booleanValue()) {
                TTVideoEngine tTVideoEngine = this.g;
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("value", tTVideoEngine.getTag());
                    jSONObject2.put("type", "str");
                    jSONObject2.put("traceId", tTVideoEngine.getTraceId());
                    jSONObject.put("dasp_signal_play", new JSONObject().put("dy_play_tag", jSONObject2));
                    TTVideoEngine.businessEvent(31224, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.AlphaPlayerCompatUtils", "setPlayerDaspConfiguration", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            this.g.setListener(this.p);
            if (!C1640800sgt.LIZLLL().LIZJ && (((Boolean) C20470614wf.LJ.getValue(null, C20470614wf.LIZ[3])).booleanValue() || C1640800sgt.LJII().LIZIZ())) {
                this.g.asyncInitSR(false);
                this.g.ignoreSRResolutionLimit(true);
                this.g.dynamicControlSR(true);
                this.g.setSRInitConfig(((Number) C1640800sgt.LJI.getValue(null, C1640800sgt.LIZ[5])).intValue(), C1645910sp8.LIZ().LIZIZ().LIZ(), "super", "super");
                this.g.openTextureSR(true, false);
                this.n = true;
            }
            if (C1640800sgt.LJI() == 1) {
                this.g.setIntOption(7, 1);
                C21223317um.LIZ("PlayerType", "PlayerType HARDCODE");
                return;
            } else {
                C21223317um.LIZ("PlayerType", "PlayerType SOFT DECODE");
                return;
            }
        }
        throw new Exception("create ttVideoEngine failure");
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setLooping(boolean z) {
        this.g.setLooping(z);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.182l] */
    public C21245417yL(Context context) {
        super(context);
        this.f4451m = true;
        this.p = new VideoEngineListener() { // from class: X.182l
            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onPrepare(TTVideoEngine tTVideoEngine) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onVideoStatusException(int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onPrepared(TTVideoEngine tTVideoEngine) {
                C21245417yL c21245417yL = this.a;
                InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c21245417yL.d;
                if (interfaceC657990Pkg != 0) {
                    interfaceC657990Pkg.LIZ(c21245417yL.a);
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public void onRenderStart(TTVideoEngine tTVideoEngine) {
                C21245417yL c21245417yL = this.a;
                InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf = c21245417yL.f;
                if (interfaceC657980Pkf != 0) {
                    interfaceC657980Pkf.LIZ(c21245417yL.a);
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onError(Error error) {
                C21245417yL c21245417yL = this.a;
                InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c21245417yL.e;
                if (interfaceC657970Pke != 0) {
                    interfaceC657970Pke.LIZ(error.code, error.internalCode, error.description, c21245417yL.a);
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onCompletion(TTVideoEngine tTVideoEngine) throws JSONException {
                C21245417yL c21245417yL = this.a;
                C1639810sfI c1639810sfI = c21245417yL.l;
                if (c1639810sfI != null && c1639810sfI.LIZJ) {
                    if (!c21245417yL.g.isplaybackUsedSR()) {
                        int intOption = tTVideoEngine.getIntOption(660);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("super resource is not use SR,openSR is true and reason is ");
                        sb.append(intOption);
                        C21223317um.LIZIZ("TTEnginePlayer", StringBuilderCache.release(sb), null);
                        C1640740sgn.LJIJJLI(true, false, false, "open sr failed", intOption, this.a.l.LIZLLL);
                        this.a.l.LJFF = intOption;
                    } else {
                        C21223317um.LJ("TTEnginePlayer", "super resource use SR,openSR is true", null);
                        C1640740sgn.LJIJJLI(true, true, true, "open sr success", 0, this.a.l.LIZLLL);
                    }
                } else {
                    C21223317um.LJ("TTEnginePlayer", "openSR is false", null);
                    C1639810sfI c1639810sfI2 = this.a.l;
                    if (c1639810sfI2 != null) {
                        C1640740sgn.LJIJJLI(false, false, true, "not open sr", 0, c1639810sfI2.LIZLLL);
                    }
                }
                C21245417yL c21245417yL2 = this.a;
                InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c21245417yL2.c;
                if (interfaceC657960Pkd != 0) {
                    interfaceC657960Pkd.LIZ(c21245417yL2.a);
                }
            }
        };
        this.b = context;
        this.o = C1640800sgt.LIZLLL();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setSurface(Surface surface) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSurface() called with player : [");
        sb.append(this.g);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTEngine", StringBuilderCache.release(sb));
        this.g.setSurface(surface);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setDataSource(String str) {
        Boolean value;
        boolean z;
        int i;
        float f;
        Object objLJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDataSource() called with player : [");
        sb.append(this.g);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTEngine", StringBuilderCache.release(sb));
        this.g.setLocalURL(str);
        this.g.setAudioProcessor(this.h);
        long j = this.i;
        if (j != 0) {
            this.g.setLongOption(440, j);
            this.g.setIntOption(430, 2);
        }
        if (C1646440spz.LJIIIZ().LIZJ()) {
            KProperty<Object>[] kPropertyArr = C1641900sif.LIZ;
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftRoomEffectSwitchService.class);
            } else {
                objLJFF = null;
            }
            GiftRoomEffectSwitchService giftRoomEffectSwitchService = (GiftRoomEffectSwitchService) objLJFF;
            if (giftRoomEffectSwitchService != null) {
                value = Boolean.valueOf(giftRoomEffectSwitchService.LIZ());
            } else {
                value = Boolean.TRUE;
            }
        } else if (C1644670sn8.LIZIZ() != null && C1644670sn8.LIZIZ().gl1().getValue() != null) {
            value = C1644670sn8.LIZIZ().gl1().getValue();
        } else {
            value = Boolean.TRUE;
        }
        if (value.booleanValue() && this.f4451m) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC21245317yK interfaceC21245317yK = this.j;
        if (interfaceC21245317yK != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            interfaceC21245317yK.setVolume(f);
        }
        this.g.setIsMute(!z);
        if (z) {
            if (!((Boolean) C1640800sgt.LJII.getValue(null, C1640800sgt.LIZ[6])).booleanValue()) {
                C21223317um.LIZLLL("Alpha-TTEngine", "setGiftPlayVolumeBaseOnStreamDB: returned by setting \"live_gift_sound_volume_dynamic_adjust\" not enable");
            } else {
                final C906330ZaG currentClient = ((InterfaceC926160a6F) C1486680ogJ.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
                if (currentClient == null) {
                    C21223317um.LIZLLL("Alpha-TTEngine", "setGiftPlayVolumeBaseOnStreamDB: returned by LiveRoomPlayer.getCurrentClient() = null");
                } else {
                    Disposable disposable = this.k;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.k = Single.create(new SingleOnSubscribe() { // from class: X.13uF
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(SingleEmitter singleEmitter) {
                            float maxVolume;
                            float fFloatValue;
                            float fFloatValue2;
                            C21245417yL c21245417yL = this.LIZ;
                            C0QHE c0qhe = currentClient;
                            c21245417yL.getClass();
                            GiftVolumeAdjustConfig giftVolumeAdjustConfig = (GiftVolumeAdjustConfig) C1640800sgt.LJIIIIZZ.getValue(null, C1640800sgt.LIZ[7]);
                            int voiceDB = c0qhe.getVoiceDB();
                            if (voiceDB <= giftVolumeAdjustConfig.getMinDB()) {
                                maxVolume = giftVolumeAdjustConfig.getMinVolume();
                            } else {
                                if (voiceDB > giftVolumeAdjustConfig.getMinDB() && voiceDB <= giftVolumeAdjustConfig.getLeftDB()) {
                                    float minDB = giftVolumeAdjustConfig.getMinDB();
                                    float leftDB = giftVolumeAdjustConfig.getLeftDB();
                                    float minVolume = giftVolumeAdjustConfig.getMinVolume();
                                    float f2 = (1.0f - minVolume) / (leftDB - minDB);
                                    Pair pair = new Pair(Float.valueOf(f2), Float.valueOf(minVolume - (minDB * f2)));
                                    fFloatValue = ((Float) pair.first).floatValue() * voiceDB;
                                    fFloatValue2 = ((Float) pair.second).floatValue();
                                } else if (voiceDB > giftVolumeAdjustConfig.getLeftDB() && voiceDB <= giftVolumeAdjustConfig.getRightDB()) {
                                    maxVolume = 1.0f;
                                } else if (voiceDB > giftVolumeAdjustConfig.getRightDB() && voiceDB <= giftVolumeAdjustConfig.getMaxDB()) {
                                    float rightDB = giftVolumeAdjustConfig.getRightDB();
                                    float maxVolume2 = (giftVolumeAdjustConfig.getMaxVolume() - 1.0f) / (giftVolumeAdjustConfig.getMaxDB() - rightDB);
                                    Pair pair2 = new Pair(Float.valueOf(maxVolume2), Float.valueOf(1.0f - (rightDB * maxVolume2)));
                                    fFloatValue = ((Float) pair2.first).floatValue() * voiceDB;
                                    fFloatValue2 = ((Float) pair2.second).floatValue();
                                } else {
                                    maxVolume = giftVolumeAdjustConfig.getMaxVolume();
                                }
                                maxVolume = fFloatValue + fFloatValue2;
                            }
                            singleEmitter.onSuccess(Float.valueOf(maxVolume));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("setGiftPlayVolumeBaseOnStreamDB , streamDB = ");
                            sb2.append(voiceDB);
                            sb2.append(", resultVolume = ");
                            sb2.append(maxVolume);
                            C21223317um.LIZLLL("Alpha-TTEngine", StringBuilderCache.release(sb2));
                        }
                    }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40(this, 81), new AConsumerS194S0000000_43(6));
                }
            }
        }
        boolean z2 = !C1640800sgt.LIZLLL().LIZIZ;
        C1639810sfI c1639810sfI = this.l;
        if (c1639810sfI != null) {
            if (c1639810sfI.LIZJ) {
                this.g.openTextureSR(true, true);
                C1639810sfI c1639810sfI2 = this.l;
                int i2 = c1639810sfI2.LIZ;
                if (i2 > 0 && (i = c1639810sfI2.LIZIZ) > 0) {
                    this.g.setSrMaxTexureSize(i2 * 2, i * 2);
                } else if (c1639810sfI2.LIZIZ > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("dataPath is ");
                    sb2.append(str);
                    sb2.append("and width is 0, height is");
                    sb2.append(this.l.LIZIZ);
                    C21223317um.LJ("TTEnginePlayer", StringBuilderCache.release(sb2), null);
                    this.g.setSrMaxTexureSize(2880, this.l.LIZIZ * 2);
                } else if (i2 > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("dataPath is ");
                    sb3.append(str);
                    sb3.append("and width is ");
                    sb3.append(this.l.LIZ);
                    sb3.append("height is 0");
                    C21223317um.LJ("TTEnginePlayer", StringBuilderCache.release(sb3), null);
                    this.g.setSrMaxTexureSize(this.l.LIZ * 2, 2880);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("dataPath is ");
                    sb4.append(str);
                    sb4.append("and width is 0, height is 0");
                    C21223317um.LJ("TTEnginePlayer", StringBuilderCache.release(sb4), null);
                    this.g.setSrMaxTexureSize(2880, 2880);
                }
                this.n = true;
            } else {
                this.g.openTextureSR(z2, false);
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("dataPath is ");
            sb5.append(str);
            sb5.append("and isOpenSR is ");
            sb5.append(this.l.LIZJ);
            C21223317um.LJ("TTEnginePlayer", StringBuilderCache.release(sb5), null);
            return;
        }
        this.g.openTextureSR(z2, false);
    }
}
