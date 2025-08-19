package com.bytedance.android.live.ktv.common.speech;

import X.C12M5;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C1637570sbg;
import X.C1E2Q;
import X.C1E4A;
import X.C1E4B;
import X.C644880PBb;
import X.C644890PBc;
import X.C945080aal;
import X.InterfaceC639450Ovs;
import X.InterfaceC644870PBa;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.api.KtvCommonApi;
import com.bytedance.android.live.ktv.common.model.api.SearchFingerprintResponse;
import com.bytedance.android.live.ktv.common.speech.LyricsRecognizer;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.bytedance.speech.speechengine.SpeechEngineGenerator;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS28S0300100_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class LyricsRecognizer implements InterfaceC644870PBa {
    public SpeechEngine LIZ;
    public long LIZIZ;
    public SpeechEngine LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public C1E2Q LJI;
    public InterfaceC639450Ovs LJII;
    public boolean LJIIJJI;
    public C1E4A LJIIL;
    public String LJIILIIL;
    public C644890PBc LJFF = new C644890PBc(0, 0);
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(68));
    public byte[] LJIIIZ = new byte[0];
    public boolean LJIIJ = true;
    public final CompositeDisposable LJIILJJIL = new CompositeDisposable();

    @Override // X.InterfaceC644870PBa
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC644870PBa
    public final boolean LIZJ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC644870PBa
    public final String getAppId() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC644870PBa
    public final void LIZLLL() {
        LiveCore liveCore;
        AudioDeviceModule adm;
        ALogger.i("LyricsRecognizer", "stopRecognize");
        this.LJIIJJI = false;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LJII;
        if (interfaceC639450Ovs != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null && (adm = liveCore.getADM()) != null) {
            adm.removeAudioSink(1, this.LJI, 8000, 1);
        }
        this.LJI = null;
    }

    @Override // X.InterfaceC644870PBa
    public final void destroyEngine() {
        LiveCore liveCore;
        AudioDeviceModule adm;
        LiveCore liveCore2;
        AudioDeviceModule adm2;
        ALogger.i("LyricsRecognizer", "destroyEngine");
        this.LJ = false;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LJII;
        if (interfaceC639450Ovs != null && (liveCore2 = interfaceC639450Ovs.getLiveCore()) != null && (adm2 = liveCore2.getADM()) != null) {
            adm2.enableAudioAEDReport(-1, 0.5f);
        }
        C1E2Q c1e2q = this.LJI;
        if (c1e2q != null) {
            InterfaceC639450Ovs interfaceC639450Ovs2 = this.LJII;
            if (interfaceC639450Ovs2 != null && (liveCore = interfaceC639450Ovs2.getLiveCore()) != null && (adm = liveCore.getADM()) != null) {
                adm.removeAudioSink(1, c1e2q, 8000, 1);
            }
            this.LJI = null;
        }
        SpeechEngine speechEngine = this.LIZ;
        if (speechEngine != null) {
            speechEngine.destroyEngine();
        }
        this.LIZIZ = -1L;
        this.LIZ = null;
        SpeechEngine speechEngine2 = this.LIZJ;
        if (speechEngine2 != null) {
            speechEngine2.destroyEngine();
        }
        this.LIZLLL = -1L;
        this.LIZJ = null;
        this.LJII = null;
        this.LJIILJJIL.clear();
    }

    @Override // X.InterfaceC644870PBa
    public final void initEngine() {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        if (!this.LJ) {
            this.LJ = true;
            SpeechEngine speechEngineGenerator = SpeechEngineGenerator.getInstance();
            Integer numValueOf4 = null;
            if (speechEngineGenerator != null) {
                this.LIZ = speechEngineGenerator;
                this.LIZIZ = speechEngineGenerator.createEngine();
                SpeechEngine speechEngine = this.LIZ;
                if (speechEngine != null) {
                    speechEngine.setOptionString("log_level", "TRACE");
                }
                SpeechEngine speechEngine2 = this.LIZ;
                if (speechEngine2 != null) {
                    speechEngine2.setOptionString("debug_path", "");
                }
                SpeechEngine speechEngine3 = this.LIZ;
                if (speechEngine3 != null) {
                    speechEngine3.setOptionString("engine_name", "afp");
                }
                SpeechEngine speechEngine4 = this.LIZ;
                if (speechEngine4 != null) {
                    numValueOf2 = Integer.valueOf(speechEngine4.initEngine());
                    if (numValueOf2 != null && numValueOf2.intValue() == 0) {
                        SpeechEngine speechEngine5 = this.LIZ;
                        if (speechEngine5 != null) {
                            numValueOf3 = Integer.valueOf(speechEngine5.resetEngine(this.LIZIZ));
                        } else {
                            numValueOf3 = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reset fp engine, ret = ");
                        sb.append(numValueOf3);
                        ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb));
                    }
                } else {
                    numValueOf2 = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init fp engine error, ret = ");
                sb2.append(numValueOf2);
                ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb2));
            }
            SpeechEngine speechEngineGenerator2 = SpeechEngineGenerator.getInstance();
            if (speechEngineGenerator2 != null) {
                this.LIZJ = speechEngineGenerator2;
                this.LIZLLL = speechEngineGenerator2.createEngine();
                SpeechEngine speechEngine6 = this.LIZJ;
                if (speechEngine6 != null) {
                    speechEngine6.setOptionString("log_level", "TRACE");
                }
                SpeechEngine speechEngine7 = this.LIZJ;
                if (speechEngine7 != null) {
                    speechEngine7.setOptionString("debug_path", "");
                }
                SpeechEngine speechEngine8 = this.LIZJ;
                if (speechEngine8 != null) {
                    speechEngine8.setOptionString("engine_name", "coversong");
                }
                SpeechEngine speechEngine9 = this.LIZJ;
                if (speechEngine9 != null) {
                    numValueOf = Integer.valueOf(speechEngine9.initEngine());
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        SpeechEngine speechEngine10 = this.LIZJ;
                        if (speechEngine10 != null) {
                            numValueOf4 = Integer.valueOf(speechEngine10.resetEngine(this.LIZLLL));
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("reset cover engine, ret = ");
                        sb3.append(numValueOf4);
                        ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb3));
                        return;
                    }
                } else {
                    numValueOf = null;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("init cover engine error, ret = ");
                sb4.append(numValueOf);
                ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb4));
            }
        }
    }

    @Override // X.InterfaceC644870PBa
    public final void LJ(C644880PBb listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC644870PBa
    public final void LJFF(ConstraintLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    @Override // X.InterfaceC644870PBa
    public final void onSei(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    public static void LJIIIZ(C1E4A c1e4a, C1E4B c1e4b) {
        C1486130ofQ c1486130ofQ;
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ClientStartMatchTime", c1e4a.LJI);
        jSONObject.put("MatchEndTime", c1e4a.LIZLLL);
        jSONObject.put("ArtistName", c1e4a.LJIIIZ);
        jSONObject.put("SongName", c1e4a.LJII);
        jSONObject.put("FullDuration", c1e4a.LJ);
        if (c1e4b.LIZJ) {
            jSONObject.put("FullPlayURL", c1e4a.LIZJ);
            jSONObject.put("LyricType", c1e4a.LJIIIIZZ);
        }
        Bundle bundle = new Bundle();
        bundle.putString("event_name", "onReceiveLiveRoomLyric");
        bundle.putString("live_message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        String str = c1e4b.LIZIZ;
        if (str != null && (c1486130ofQ = C1606010rmm.LIZIZ) != null && (iHostLiveOpenPlatformLJIJJ = c1486130ofQ.LJIJJ()) != null) {
            iHostLiveOpenPlatformLJIJJ.dispatchStaticCommand(str, "command_live_message", bundle);
        }
    }

    @Override // X.InterfaceC644870PBa
    public final void LIZIZ(Context context, ConstraintLayout parent, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    @Override // X.InterfaceC644870PBa
    public final void LJI(Client client, InterfaceC639450Ovs interfaceC639450Ovs, final C1E4B recognitionParams) {
        AudioDeviceModule adm;
        AudioDeviceModule adm2;
        Intrinsics.checkNotNullParameter(recognitionParams, "recognitionParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRecognize, source: ");
        sb.append(recognitionParams.LIZ);
        sb.append(", appId: ");
        sb.append(recognitionParams.LIZIZ);
        ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb));
        this.LJII = interfaceC639450Ovs;
        this.LJFF = new C644890PBc(0, 0);
        this.LJIILIIL = recognitionParams.LIZIZ;
        if (interfaceC639450Ovs != null) {
            LiveCore liveCore = interfaceC639450Ovs.getLiveCore();
            if (liveCore != null && (adm2 = liveCore.getADM()) != null) {
                adm2.enableAudioAEDReport(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0.5f);
            }
            LiveCore liveCore2 = interfaceC639450Ovs.getLiveCore();
            if (liveCore2 != null && (adm = liveCore2.getADM()) != null) {
                adm.setAudioInformationObserver(new AudioDeviceModule.AudioInfoObserver() { // from class: X.1E49
                    @Override // com.ss.avframework.engine.AudioDeviceModule.AudioInfoObserver
                    public final void onAudioRhythmUpdate(float f, float f2) {
                    }

                    @Override // com.ss.avframework.engine.AudioDeviceModule.AudioInfoObserver
                    public final void onAudioVADStateUpdate(int i) {
                    }

                    /* JADX WARN: Type inference failed for: r0v7, types: [X.1E2Q] */
                    @Override // com.ss.avframework.engine.AudioDeviceModule.AudioInfoObserver
                    public final void onAudioAEDStateUpdate(int i) {
                        LiveCore liveCore3;
                        AudioDeviceModule adm3;
                        final LyricsRecognizer lyricsRecognizer = this.a;
                        final C1E4B c1e4b = recognitionParams;
                        if (lyricsRecognizer.LJFF.LIZ(i)) {
                            if (lyricsRecognizer.LJFF.LIZIZ()) {
                                ALogger.i("LyricsRecognizer", "startLyricsRecognize");
                                lyricsRecognizer.LJIIJJI = true;
                                lyricsRecognizer.LJIIIZ = new byte[0];
                                lyricsRecognizer.LJIIJ = true;
                                lyricsRecognizer.LJI = new AudioSink() { // from class: X.1E2Q
                                    @Override // com.ss.avframework.engine.AudioSink
                                    public final void onNoData() {
                                    }

                                    @Override // com.ss.avframework.engine.AudioSink
                                    public final void onData(Buffer buffer, int i2, int i3, int i4, long j) {
                                        if (buffer instanceof ByteBuffer) {
                                            LyricsRecognizer lyricsRecognizer2 = lyricsRecognizer;
                                            ByteBuffer byteBuffer = (ByteBuffer) buffer;
                                            C1E4B c1e4b2 = c1e4b;
                                            SpeechEngine speechEngine = lyricsRecognizer2.LIZ;
                                            SpeechEngine speechEngine2 = lyricsRecognizer2.LIZJ;
                                            if (speechEngine != null && speechEngine2 != null && byteBuffer != null) {
                                                if (lyricsRecognizer2.LJIIIZ.length < ((Number) lyricsRecognizer2.LJIIIIZZ.getValue()).intValue()) {
                                                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                                                    byteBufferDuplicate.position(0);
                                                    byte[] bArr = new byte[byteBuffer.capacity()];
                                                    byteBufferDuplicate.get(bArr);
                                                    lyricsRecognizer2.LJIIIZ = ArraysKt___ArraysJvmKt.plus(lyricsRecognizer2.LJIIIZ, bArr);
                                                }
                                                if (lyricsRecognizer2.LJIIJ && lyricsRecognizer2.LJIIIZ.length >= ((Number) lyricsRecognizer2.LJIIIIZZ.getValue()).intValue()) {
                                                    lyricsRecognizer2.LJIIJ = false;
                                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                                    byte[] bArr2 = lyricsRecognizer2.LJIIIZ;
                                                    byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length);
                                                    Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                                                    if (lyricsRecognizer2.LJIIJJI) {
                                                        speechEngine.resetEngine();
                                                        speechEngine.processAudio(bArrCopyOf, bArrCopyOf.length, true);
                                                        String strFetchResult = speechEngine.fetchResult(1201);
                                                        JSONObject jSONObject = new JSONObject(strFetchResult);
                                                        int iOptInt = jSONObject.optInt("err_code");
                                                        if (iOptInt < 0) {
                                                            StringBuilder sb2 = StringBuilderCache.get();
                                                            sb2.append("getSongInfoByFp fetchResult error, code: ");
                                                            sb2.append(iOptInt);
                                                            ALogger.e("LyricsRecognizer", StringBuilderCache.release(sb2));
                                                            SpeechEngine speechEngine3 = lyricsRecognizer2.LIZJ;
                                                            if (speechEngine3 != null) {
                                                                lyricsRecognizer2.LJII(jCurrentTimeMillis, c1e4b2, speechEngine3, bArrCopyOf);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                                                        if (jSONArrayOptJSONArray == null) {
                                                            ALogger.e("LyricsRecognizer", "getSongInfoByFp featureList is null");
                                                            return;
                                                        }
                                                        int length = jSONArrayOptJSONArray.length();
                                                        String strRelease = "";
                                                        for (int i5 = 0; i5 < length; i5++) {
                                                            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i5);
                                                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append(strRelease);
                                                            sb3.append(jSONObject2.optString("fingerprint"));
                                                            strRelease = StringBuilderCache.release(sb3);
                                                        }
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("fp resultCode = ");
                                                        sb4.append(iOptInt);
                                                        sb4.append(", result=");
                                                        sb4.append(strFetchResult);
                                                        sb4.append(", musicFeature len: ");
                                                        sb4.append(strRelease.length());
                                                        sb4.append(", resultByteArray size=");
                                                        sb4.append(bArrCopyOf.length);
                                                        ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb4));
                                                        CompositeDisposable compositeDisposable = lyricsRecognizer2.LJIILJJIL;
                                                        Observable<C12M5<SearchFingerprintResponse>> observableSearchFingerprint = ((KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class)).searchFingerprint(strRelease, 1L, c1e4b2.LIZ);
                                                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                                                        compositeDisposable.add(observableSearchFingerprint.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS28S0300100_49(lyricsRecognizer2, jCurrentTimeMillis, bArrCopyOf, c1e4b2, 1), 39), new AConsumerS136S0100000_49((Function1) new ALambdaS28S0300100_49(lyricsRecognizer2, jCurrentTimeMillis, bArrCopyOf, c1e4b2, 2), 39)));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                };
                                InterfaceC639450Ovs interfaceC639450Ovs2 = lyricsRecognizer.LJII;
                                if (interfaceC639450Ovs2 != null && (liveCore3 = interfaceC639450Ovs2.getLiveCore()) != null && (adm3 = liveCore3.getADM()) != null) {
                                    adm3.addAudioSink(1, lyricsRecognizer.LJI, 8000, 1);
                                    return;
                                }
                                return;
                            }
                            lyricsRecognizer.LIZLLL();
                        }
                    }
                });
            }
        }
    }

    public final void LJII(long j, C1E4B c1e4b, SpeechEngine speechEngine, byte[] bArr) {
        if (!this.LJIIJJI) {
            return;
        }
        speechEngine.resetEngine();
        speechEngine.processAudio(bArr, bArr.length, true);
        String strFetchResult = speechEngine.fetchResult(1301);
        JSONObject jSONObject = new JSONObject(strFetchResult);
        int iOptInt = jSONObject.optInt("err_code");
        if (iOptInt < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSongInfoByCover fetchResult error, code: ");
            sb.append(iOptInt);
            ALogger.e("LyricsRecognizer", StringBuilderCache.release(sb));
            C1E4A c1e4a = this.LJIIL;
            if (c1e4a != null) {
                Intrinsics.checkNotNull(c1e4a);
                LJIIIZ(c1e4a, c1e4b);
                return;
            }
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        if (jSONArrayOptJSONArray == null) {
            ALogger.e("LyricsRecognizer", "getSongInfoByCover featureList is null");
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        String strRelease = "";
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(jSONObject2.optString("fingerprint"));
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cover resultCode = ");
        sb3.append(iOptInt);
        sb3.append(", result=");
        sb3.append(strFetchResult);
        sb3.append(", resultByteArray size=");
        sb3.append(bArr.length);
        ALogger.i("LyricsRecognizer", StringBuilderCache.release(sb3));
        CompositeDisposable compositeDisposable = this.LJIILJJIL;
        Observable<C12M5<SearchFingerprintResponse>> observableSearchFingerprint = ((KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class)).searchFingerprint(strRelease, 2L, c1e4b.LIZ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableSearchFingerprint.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS28S0300100_49(this, j, bArr, c1e4b, 0), 39), new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, c1e4b, 11), 39)));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x013a A[PHI: r5
      0x013a: PHI (r5v4 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:16:0x0043, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(java.util.List<X.C2577209wd> r22, long r23, int r25, byte[] r26, X.C1E4B r27) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.speech.LyricsRecognizer.LJIIIIZZ(java.util.List, long, int, byte[], X.1E4B):boolean");
    }
}
