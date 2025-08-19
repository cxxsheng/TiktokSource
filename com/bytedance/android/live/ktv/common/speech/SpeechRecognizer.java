package com.bytedance.android.live.ktv.common.speech;

import X.C04O3;
import X.C08KX;
import X.C0P0R;
import X.C0PYR;
import X.C0PYT;
import X.C12M5;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C1E4A;
import X.C1E4B;
import X.C2577209wd;
import X.C270760AcZ;
import X.C644880PBb;
import X.C648650PPo;
import X.C649740PTt;
import X.C652110PbC;
import X.C945080aal;
import X.InterfaceC639450Ovs;
import X.InterfaceC644870PBa;
import X.InterfaceC670430QBi;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.api.KtvCommonApi;
import com.bytedance.android.live.ktv.common.model.api.SearchFingerprintResponse;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.model.OrderSongTurnOnConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.component.lyric.ViewPainter;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.bytedance.speech.speechengine.SpeechEngineGenerator;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS1S0402100_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS6S0210100_49;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class SpeechRecognizer implements InterfaceC644870PBa {
    public C08KX LIZ;
    public boolean LIZIZ;
    public InterfaceC639450Ovs LIZJ;
    public Client LIZLLL;
    public SpeechEngine LJ;
    public long LJFF;
    public SpeechEngine LJI;
    public long LJII;
    public Disposable LJIIIZ;
    public Disposable LJIIJ;
    public Disposable LJIIJJI;
    public C0PYR LJIIL;
    public C1E4A LJIILIIL;
    public C1E4A LJIILJJIL;
    public C1E4A LJIILL;
    public InterfaceC670430QBi LJIILLIIL;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public AudienceLyricsRecognizer LJJIFFI;
    public final CompositeDisposable LJIIIIZZ = new CompositeDisposable();
    public final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(69));
    public byte[] LJIJ = new byte[0];
    public boolean LJIJI = true;
    public boolean LJIJJ = true;
    public final Map<String, String> LJJI = new LinkedHashMap();

    public void LJIJI() {
    }

    public void LJIJJ() {
    }

    @Override // X.InterfaceC644870PBa
    public final String getAppId() {
        return null;
    }

    @Override // X.InterfaceC644870PBa
    public final boolean LIZJ() {
        return this.LJIL;
    }

    public int LJIIJ() {
        return ((Number) this.LJIIZILJ.getValue()).intValue();
    }

    @Override // X.InterfaceC644870PBa
    public final boolean LIZ() {
        if (C270760AcZ.LJIIIIZZ()) {
            return this.LJJ;
        }
        AudienceLyricsRecognizer audienceLyricsRecognizer = this.LJJIFFI;
        if (audienceLyricsRecognizer != null && audienceLyricsRecognizer.LJIIIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC644870PBa
    public final void LIZLLL() throws JSONException {
        Disposable disposable;
        ALogger.i("SpeechRecognitionAnchor", "stopRecognize");
        this.LJIL = false;
        LJIIZILJ();
        LJJIFFI(null, 0L, 0);
        Disposable disposable2 = this.LJIIJJI;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJIIJJI) != null) {
            disposable.dispose();
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 10;
        this.LJIIJJI = C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(intRef, this, 12), 40));
        LJIJJ();
        ((LinkedHashMap) this.LJJI).clear();
    }

    public final void LJIIZILJ() {
        ImageView aiTagView;
        TextView aiTipsTextView;
        C0PYT c0pytLIZIZ;
        Disposable disposable;
        ALogger.i("SpeechRecognitionAnchor", "anchor hideLyrics");
        Disposable disposable2 = this.LJIIJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJIIJ) != null) {
            disposable.dispose();
        }
        C0PYR c0pyr = this.LJIIL;
        if (c0pyr != null && (c0pytLIZIZ = c0pyr.LIZIZ()) != null) {
            c0pytLIZIZ.reset();
        }
        InterfaceC670430QBi interfaceC670430QBi = this.LJIILLIIL;
        if (interfaceC670430QBi != null) {
            interfaceC670430QBi.LIZ();
        }
        this.LJJ = false;
        C08KX c08kx = this.LIZ;
        if (c08kx != null && (aiTipsTextView = c08kx.getAiTipsTextView()) != null) {
            aiTipsTextView.setVisibility(8);
        }
        C08KX c08kx2 = this.LIZ;
        if (c08kx2 != null && (aiTagView = c08kx2.getAiTagView()) != null) {
            aiTagView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC644870PBa
    public void destroyEngine() {
        Disposable disposable;
        Disposable disposable2;
        Disposable disposable3;
        ALogger.i("SpeechRecognitionAnchor", "destroyEngine");
        ((LinkedHashMap) this.LJJI).clear();
        LJIIZILJ();
        LJJIFFI(null, 0L, 0);
        AudienceLyricsRecognizer audienceLyricsRecognizer = this.LJJIFFI;
        if (audienceLyricsRecognizer != null) {
            audienceLyricsRecognizer.LIZ();
        }
        this.LIZIZ = false;
        this.LIZ = null;
        SpeechEngine speechEngine = this.LJ;
        if (speechEngine != null) {
            speechEngine.destroyEngine();
        }
        this.LJFF = -1L;
        this.LJ = null;
        SpeechEngine speechEngine2 = this.LJI;
        if (speechEngine2 != null) {
            speechEngine2.destroyEngine();
        }
        this.LJII = -1L;
        this.LJI = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJIIIIZZ.clear();
        Disposable disposable4 = this.LJIIJ;
        if (disposable4 != null && !disposable4.isDisposed() && (disposable3 = this.LJIIJ) != null) {
            disposable3.dispose();
        }
        Disposable disposable5 = this.LJIIIZ;
        if (disposable5 != null && !disposable5.isDisposed() && (disposable2 = this.LJIIIZ) != null) {
            disposable2.dispose();
        }
        Disposable disposable6 = this.LJIIJJI;
        if (disposable6 != null && !disposable6.isDisposed() && (disposable = this.LJIIJJI) != null) {
            disposable.dispose();
        }
        this.LJIILLIIL = null;
    }

    @Override // X.InterfaceC644870PBa
    public final void initEngine() {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            SpeechEngine speechEngineGenerator = SpeechEngineGenerator.getInstance();
            Integer numValueOf4 = null;
            if (speechEngineGenerator != null) {
                this.LJ = speechEngineGenerator;
                this.LJFF = speechEngineGenerator.createEngine();
                SpeechEngine speechEngine = this.LJ;
                if (speechEngine != null) {
                    speechEngine.setOptionString("log_level", "TRACE");
                }
                SpeechEngine speechEngine2 = this.LJ;
                if (speechEngine2 != null) {
                    speechEngine2.setOptionString("debug_path", "");
                }
                SpeechEngine speechEngine3 = this.LJ;
                if (speechEngine3 != null) {
                    speechEngine3.setOptionString("engine_name", "afp");
                }
                SpeechEngine speechEngine4 = this.LJ;
                if (speechEngine4 != null) {
                    numValueOf2 = Integer.valueOf(speechEngine4.initEngine());
                    if (numValueOf2 != null && numValueOf2.intValue() == 0) {
                        SpeechEngine speechEngine5 = this.LJ;
                        if (speechEngine5 != null) {
                            numValueOf3 = Integer.valueOf(speechEngine5.resetEngine(this.LJFF));
                        } else {
                            numValueOf3 = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reset fp engine, ret = ");
                        sb.append(numValueOf3);
                        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
                    }
                } else {
                    numValueOf2 = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init fp engine error, ret = ");
                sb2.append(numValueOf2);
                ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb2));
            }
            SpeechEngine speechEngineGenerator2 = SpeechEngineGenerator.getInstance();
            if (speechEngineGenerator2 != null) {
                this.LJI = speechEngineGenerator2;
                this.LJII = speechEngineGenerator2.createEngine();
                SpeechEngine speechEngine6 = this.LJI;
                if (speechEngine6 != null) {
                    speechEngine6.setOptionString("log_level", "TRACE");
                }
                SpeechEngine speechEngine7 = this.LJI;
                if (speechEngine7 != null) {
                    speechEngine7.setOptionString("debug_path", "");
                }
                SpeechEngine speechEngine8 = this.LJI;
                if (speechEngine8 != null) {
                    speechEngine8.setOptionString("engine_name", "coversong");
                }
                SpeechEngine speechEngine9 = this.LJI;
                if (speechEngine9 != null) {
                    numValueOf = Integer.valueOf(speechEngine9.initEngine());
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        SpeechEngine speechEngine10 = this.LJI;
                        if (speechEngine10 != null) {
                            numValueOf4 = Integer.valueOf(speechEngine10.resetEngine(this.LJII));
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("reset cover engine, ret = ");
                        sb3.append(numValueOf4);
                        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb3));
                        return;
                    }
                } else {
                    numValueOf = null;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("init cover engine error, ret = ");
                sb4.append(numValueOf);
                ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb4));
            }
        }
    }

    public void LJJII(C1E4A recognitionResult) {
        Intrinsics.checkNotNullParameter(recognitionResult, "recognitionResult");
        this.LJIL = false;
    }

    @Override // X.InterfaceC644870PBa
    public final void onSei(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        AudienceLyricsRecognizer audienceLyricsRecognizer = this.LJJIFFI;
        if (audienceLyricsRecognizer != null) {
            audienceLyricsRecognizer.LIZIZ(sei);
        }
    }

    @Override // X.InterfaceC644870PBa
    public final void LJ(C644880PBb listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ALogger.i("SpeechRecognitionAnchor", "setRecognizeResultListener");
        this.LJIILLIIL = listener;
        AudienceLyricsRecognizer audienceLyricsRecognizer = this.LJJIFFI;
        if (audienceLyricsRecognizer != null) {
            audienceLyricsRecognizer.LIZIZ = listener;
        }
    }

    @Override // X.InterfaceC644870PBa
    public final void LJFF(ConstraintLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ALogger.i("SpeechRecognitionAnchor", "detachLyricsView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(parent, this.LIZ);
    }

    public void LJIIIZ(ByteBuffer byteBuffer) {
        SpeechEngine speechEngine = this.LJ;
        SpeechEngine speechEngine2 = this.LJI;
        if (speechEngine != null && speechEngine2 != null && byteBuffer != null) {
            if (this.LJIJ.length < LJIIJ()) {
                ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                byteBufferDuplicate.position(0);
                byte[] bArr = new byte[byteBuffer.capacity()];
                byteBufferDuplicate.get(bArr);
                this.LJIJ = ArraysKt___ArraysJvmKt.plus(this.LJIJ, bArr);
            }
            if (this.LJIJI && this.LJIJ.length >= LJIIJ()) {
                this.LJIJI = false;
                long jCurrentTimeMillis = System.currentTimeMillis();
                byte[] bArr2 = this.LJIJ;
                byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                LJIIL(jCurrentTimeMillis, speechEngine, false, bArrCopyOf);
            }
        }
    }

    public final void LJJI(C1E4A recognitionResult) {
        TextView aiTipsTextView;
        LyricsDisplayConfig lyricsDisplayConfigLJ;
        Disposable disposable;
        Disposable disposable2;
        Intrinsics.checkNotNullParameter(recognitionResult, "recognitionResult");
        if (!this.LJIL) {
            return;
        }
        Disposable disposable3 = this.LJIIJJI;
        if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = this.LJIIJJI) != null) {
            disposable2.dispose();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recognizeSuccess, songName: ");
        sb.append(recognitionResult.LJII);
        sb.append(", similarity: ");
        sb.append(recognitionResult.LJFF);
        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = (System.currentTimeMillis() - recognitionResult.LJI) + ((long) (recognitionResult.LIZLLL * 1000));
        int i = recognitionResult.LJ * 1000;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = jCurrentTimeMillis + KtvSettingHelper.LJIL().LJIIL();
        Disposable disposable4 = this.LJIIJ;
        if (disposable4 != null && !disposable4.isDisposed() && (disposable = this.LJIIJ) != null) {
            disposable.dispose();
        }
        this.LJIIJ = C1631590sS2.LIZIZ(0L, 55L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS1S0402100_49(longRef, 55L, this, new Ref.LongRef(), KtvSettingHelper.LJIL().LJIILIIL(), recognitionResult, i, 1), 40));
        String str = recognitionResult.LIZJ;
        String str2 = recognitionResult.LIZIZ;
        if (str2 == null) {
            str2 = "";
        }
        String strLIZJ = C648650PPo.LIZJ(str, str2);
        C0PYR c0pyr = this.LJIIL;
        if (c0pyr != null && (lyricsDisplayConfigLJ = c0pyr.LJ()) != null) {
            C652110PbC c652110PbCLIZ = C648650PPo.LIZ(recognitionResult.LIZJ, strLIZJ, lyricsDisplayConfigLJ);
            c652110PbCLIZ.LJII = recognitionResult.LJIIIIZZ;
            C0PYR c0pyr2 = this.LJIIL;
            if (c0pyr2 != null) {
                c0pyr2.LJIIL(c652110PbCLIZ);
            }
        }
        OrderSongTurnOnConfig orderSongTurnOnConfigLIZ = LiveInfraPluginProperties.INTERACTIVE_SONG_TURN_ON_CONFIG.LIZ();
        C08KX c08kx = this.LIZ;
        ImageView aiTagView = null;
        if (c08kx != null) {
            aiTipsTextView = c08kx.getAiTipsTextView();
        } else {
            aiTipsTextView = null;
        }
        C08KX c08kx2 = this.LIZ;
        if (c08kx2 != null) {
            aiTagView = c08kx2.getAiTagView();
        }
        if (Intrinsics.areEqual(orderSongTurnOnConfigLIZ.getShowGiftInfo(), Boolean.FALSE) && !this.LJIJJLI) {
            if (aiTipsTextView != null) {
                aiTipsTextView.setVisibility(0);
            }
            if (aiTagView != null) {
                aiTagView.setVisibility(8);
            }
        } else {
            if (aiTipsTextView != null) {
                aiTipsTextView.setVisibility(8);
            }
            if (aiTagView != null) {
                aiTagView.setVisibility(0);
            }
        }
        InterfaceC670430QBi interfaceC670430QBi = this.LJIILLIIL;
        if (interfaceC670430QBi != null) {
            interfaceC670430QBi.LIZIZ();
        }
        this.LJJ = true;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d6a);
        if (!PadConfigUtils.LIZJ()) {
            ToastUtil.centerToast(strLJJIII);
        }
        Intrinsics.checkNotNull(strLJJIII);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("toast", strLJJIII);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("song_recognition_result", jSONObject);
        Client client = this.LIZLLL;
        if (client != null) {
            client.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        LJIJ(recognitionResult.LIZ, recognitionResult.LIZIZ, true);
        LJJII(recognitionResult);
    }

    public boolean LJIIIIZZ(C1E4A oldResult, C1E4A newResult) {
        Intrinsics.checkNotNullParameter(oldResult, "oldResult");
        Intrinsics.checkNotNullParameter(newResult, "newResult");
        if (oldResult.LJFF >= newResult.LJFF && oldResult.LJ == newResult.LJ && Intrinsics.areEqual(oldResult.LIZIZ, newResult.LIZIZ)) {
            return false;
        }
        return true;
    }

    public void LJIILJJIL(byte[] audioByteArray, long j, boolean z) {
        Intrinsics.checkNotNullParameter(audioByteArray, "audioByteArray");
        C1E4A c1e4a = this.LJIILIIL;
        if (c1e4a != null) {
            Intrinsics.checkNotNull(c1e4a);
            LJJI(c1e4a);
        } else {
            LJIJ(1, null, false);
        }
    }

    public void LJIILL(byte[] resultByteArray, long j, boolean z) {
        Intrinsics.checkNotNullParameter(resultByteArray, "resultByteArray");
        C1E4A c1e4a = this.LJIILIIL;
        if (c1e4a != null) {
            Intrinsics.checkNotNull(c1e4a);
            LJJI(c1e4a);
        } else {
            LJIJ(1, null, false);
        }
    }

    public void LJIILLIIL(byte[] resultByteArray, long j, boolean z) {
        Intrinsics.checkNotNullParameter(resultByteArray, "resultByteArray");
        SpeechEngine speechEngine = this.LJI;
        if (speechEngine != null) {
            LJIIJJI(j, speechEngine, false, resultByteArray);
        }
    }

    @Override // X.InterfaceC644870PBa
    public final void LJI(Client client, InterfaceC639450Ovs interfaceC639450Ovs, C1E4B recognitionParams) {
        Intrinsics.checkNotNullParameter(recognitionParams, "recognitionParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRecognize, maxBufferSize: ");
        sb.append(LJIIJ());
        sb.append(", isRetry: ");
        sb.append(recognitionParams.LIZJ);
        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
        this.LJIL = true;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        if (!recognitionParams.LIZJ) {
            this.LJIILL = null;
        }
        this.LJIJ = new byte[0];
        this.LJIJI = true;
        this.LJIJJ = true;
        this.LIZJ = interfaceC639450Ovs;
        this.LIZLLL = client;
        ((LinkedHashMap) this.LJJI).clear();
        C0P0R c0p0r = new C0P0R() { // from class: X.1E4F
            @Override // X.C0P0R
            public final void LIZIZ() {
            }

            @Override // X.C0P0R
            public final void LIZJ(String str, ByteBuffer byteBuffer) {
            }

            @Override // X.C0P0R
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.C0P0R
            public final void LJ(int i, int i2, int i3, long j, ByteBuffer byteBuffer) {
            }

            @Override // X.C0P0R
            public final boolean LJFF() {
                return true;
            }

            @Override // X.C0P0R
            public final boolean LJI() {
                return false;
            }

            @Override // X.C0P0R
            public final void LIZ(ByteBuffer byteBuffer) {
                this.LIZ.LJIIIZ(byteBuffer);
            }
        };
        if (client != null) {
            client.LLJL(Client.AudioFrameCallbackType.AUDIO_FRAME_CALLBACK_MIXED, 8000, c0p0r);
        }
        if (!recognitionParams.LIZJ) {
            LJIJI();
        }
    }

    public boolean LJII(C1E4A recResult, long j, byte[] resultByteArray) {
        C1E4A c1e4a;
        Intrinsics.checkNotNullParameter(recResult, "recResult");
        Intrinsics.checkNotNullParameter(resultByteArray, "resultByteArray");
        C1E4A c1e4a2 = this.LJIILL;
        if (c1e4a2 != null) {
            Intrinsics.checkNotNull(c1e4a2);
            if (LJIIIIZZ(c1e4a2, recResult)) {
                LJJI(recResult);
            }
            return true;
        }
        int iLJIIJJI = KtvSettingHelper.LJIL().LJIIJJI();
        int i = recResult.LIZ;
        if (i == 0) {
            if (recResult.LJFF < iLJIIJJI) {
                this.LJIILIIL = recResult;
                SpeechEngine speechEngine = this.LJI;
                if (speechEngine != null) {
                    LJIIJJI(j, speechEngine, false, resultByteArray);
                }
                return true;
            }
        } else if (i == 1 && (c1e4a = this.LJIILIIL) != null) {
            int i2 = recResult.LJFF;
            Intrinsics.checkNotNull(c1e4a);
            if (i2 < c1e4a.LJFF) {
                C1E4A c1e4a3 = this.LJIILIIL;
                Intrinsics.checkNotNull(c1e4a3);
                LJJI(c1e4a3);
                return true;
            }
        }
        LJJI(recResult);
        return true;
    }

    public final void LJIJ(int i, String str, boolean z) {
        String str2;
        String str3;
        HashMap map = new HashMap();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "2";
        }
        map.put("is_recognition_success", str2);
        if (i == 0) {
            str3 = "fp";
        } else {
            str3 = "cover";
        }
        map.put("recognition_type", str3);
        if (z && str != null && str.length() != 0) {
            map.put("recognition_song_id", str);
        }
        map.putAll(this.LJJI);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ai_lyric_recognition", map, IRoom.class);
    }

    public final void LJJIFFI(C1E4A c1e4a, long j, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (c1e4a != null) {
            jSONObject.put("lyrics_url", c1e4a.LIZJ);
            jSONObject.put("song_id", c1e4a.LIZIZ);
            jSONObject.put("play_time", j);
            jSONObject.put("duration", c1e4a.LJ);
            jSONObject.put("song_title", c1e4a.LJII);
            jSONObject.put("lyric_type", c1e4a.LJIIIIZZ);
        }
        jSONObject.put("state", i);
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZJ;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.addSeiField("music_recognition_result", jSONObject, 1, false, false);
        }
    }

    @Override // X.InterfaceC644870PBa
    public final void LIZIZ(Context context, ConstraintLayout parent, boolean z) {
        Disposable disposable;
        ViewPainter lyricsView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attachLyricsView, lyricsContainerView=");
        sb.append(this.LIZ);
        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
        C08KX c08kx = this.LIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (c08kx != null) {
            ViewParent parent2 = c08kx.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZ);
            }
            parent.addView(this.LIZ);
            return;
        }
        this.LJIJJLI = z;
        this.LIZ = new C08KX(context, null, 0);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
        parent.addView(this.LIZ);
        layoutParams.topToTop = 0;
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = 0;
        layoutParams.bottomToBottom = 0;
        C08KX c08kx2 = this.LIZ;
        if (c08kx2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08kx2, layoutParams);
        }
        C08KX c08kx3 = this.LIZ;
        if (c08kx3 != null && (lyricsView = c08kx3.getLyricsView()) != null) {
            boolean zAreEqual = Intrinsics.areEqual(LiveInfraPluginProperties.INTERACTIVE_SONG_TURN_ON_CONFIG.LIZ().getShowGiftInfo(), Boolean.TRUE);
            lyricsView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = lyricsView.getLayoutParams();
            if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            }
            if (zAreEqual || z) {
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(4);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lyricsView, marginLayoutParams);
            }
            LyricsDisplayConfig lyricsDisplayConfig = new LyricsDisplayConfig();
            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(14);
            lyricsDisplayConfig.LIZ();
            lyricsDisplayConfig.LJIIIZ = Float.valueOf(0.0f);
            float f = iLJIIJ;
            lyricsDisplayConfig.LJIIJJI.setTextSize(f);
            lyricsDisplayConfig.LJIIJ.setTextSize(f);
            lyricsDisplayConfig.LJI = 1;
            lyricsDisplayConfig.LJ(Paint.Align.LEFT, 1);
            Paint.FontMetrics fontMetrics = lyricsDisplayConfig.LJIIJJI.getFontMetrics();
            Intrinsics.checkNotNullExpressionValue(fontMetrics, "getFontMetrics(...)");
            float fLJIIJ = (UtilityKotlinExtentionsKt.LJIIJ(18) + iLJIIJ) / 2.0f;
            lyricsDisplayConfig.LJIILLIIL = new LinearGradient(0.0f, fLJIIJ + fontMetrics.ascent, 0.0f, fLJIIJ + fontMetrics.descent, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFE267"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFF994F"), Shader.TileMode.CLAMP);
            C649740PTt c649740PTt = new C649740PTt();
            c649740PTt.LIZ = lyricsDisplayConfig;
            c649740PTt.LIZIZ = lyricsView;
            this.LJIIL = c649740PTt.LIZ(context);
        }
        if (!C270760AcZ.LJIIIIZZ()) {
            this.LJJIFFI = new AudienceLyricsRecognizer(this.LJIIL, this.LJIILLIIL, this.LIZ, z);
            Disposable disposable2 = this.LJIIIZ;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJIIIZ) != null) {
                disposable.dispose();
            }
            this.LJIIIZ = RxBus.LIZJ().LIZIZ(C04O3.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS899S0100000_15(this, 98), 40));
        }
    }

    public void LJIJJLI(List<C2577209wd> list, long j, byte[] resultByteArray, boolean z) {
        boolean zLJJ;
        Intrinsics.checkNotNullParameter(resultByteArray, "resultByteArray");
        if (list != null) {
            zLJJ = LJJ(list, j, 1, resultByteArray);
            if (zLJJ) {
                return;
            }
        } else {
            zLJJ = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover response is null, invoke getSongInfoByCover, checkSuccess: ");
        sb.append(zLJJ);
        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
        C1E4A c1e4a = this.LJIILIIL;
        if (c1e4a != null) {
            Intrinsics.checkNotNull(c1e4a);
            LJJI(c1e4a);
        } else {
            LJIJ(1, null, false);
        }
    }

    public void LJIL(List<C2577209wd> list, long j, byte[] resultByteArray, boolean z) {
        boolean zLJJ;
        Intrinsics.checkNotNullParameter(resultByteArray, "resultByteArray");
        if (list != null) {
            zLJJ = LJJ(list, j, 0, resultByteArray);
            if (zLJJ) {
                return;
            }
        } else {
            zLJJ = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fp response is null, invoke getSongInfoByCover, checkSuccess: ");
        sb.append(zLJJ);
        sb.append(", isVerity: ");
        sb.append(z);
        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
        SpeechEngine speechEngine = this.LJI;
        if (speechEngine != null) {
            LJIIJJI(j, speechEngine, false, resultByteArray);
        }
    }

    public final void LJIIJJI(long j, SpeechEngine engine, boolean z, byte[] resultByteArray) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(resultByteArray, "resultByteArray");
        if (!this.LJIL) {
            return;
        }
        engine.resetEngine();
        engine.processAudio(resultByteArray, resultByteArray.length, true);
        JSONObject jSONObject = new JSONObject(engine.fetchResult(1301));
        int iOptInt = jSONObject.optInt("err_code");
        if (iOptInt < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSongInfoByCover fetchResult error, code: ");
            sb.append(iOptInt);
            ALogger.e("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
            this.LJJI.put("cover_extract", "0");
            LJIILL(resultByteArray, j, z);
            return;
        }
        this.LJJI.put("cover_extract", ProfileManager.VERSION);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        if (jSONArrayOptJSONArray == null) {
            ALogger.e("SpeechRecognitionAnchor", "getSongInfoByCover featureList is null");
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
        sb3.append(", resultByteArray size=");
        sb3.append(resultByteArray.length);
        sb3.append(", isVerity: ");
        sb3.append(z);
        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb3));
        CompositeDisposable compositeDisposable = this.LJIIIIZZ;
        Observable<C12M5<SearchFingerprintResponse>> observableSearchFingerprint = ((KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class)).searchFingerprint(strRelease, 2L, 0L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableSearchFingerprint.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS6S0210100_49(this, j, resultByteArray, z, 4), 40), new AConsumerS136S0100000_49((Function1) new ALambdaS6S0210100_49(this, j, resultByteArray, z, 5), 40)));
    }

    public final void LJIIL(long j, SpeechEngine engine, boolean z, byte[] resultByteArray) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(resultByteArray, "resultByteArray");
        if (!this.LJIL) {
            return;
        }
        engine.resetEngine();
        engine.processAudio(resultByteArray, resultByteArray.length, true);
        JSONObject jSONObject = new JSONObject(engine.fetchResult(1201));
        int iOptInt = jSONObject.optInt("err_code");
        if (iOptInt < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSongInfoByFp fetchResult error, code: ");
            sb.append(iOptInt);
            ALogger.e("SpeechRecognitionAnchor", StringBuilderCache.release(sb));
            this.LJJI.put("fp_extract", "0");
            LJIILLIIL(resultByteArray, j, z);
            return;
        }
        this.LJJI.put("fp_extract", ProfileManager.VERSION);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        if (jSONArrayOptJSONArray == null) {
            ALogger.e("SpeechRecognitionAnchor", "getSongInfoByFp featureList is null");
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
        sb3.append("fp resultCode = ");
        sb3.append(iOptInt);
        sb3.append(", musicFeature len: ");
        sb3.append(strRelease.length());
        sb3.append(", resultByteArray size=");
        sb3.append(resultByteArray.length);
        sb3.append(", isVerity: ");
        sb3.append(z);
        ALogger.i("SpeechRecognitionAnchor", StringBuilderCache.release(sb3));
        CompositeDisposable compositeDisposable = this.LJIIIIZZ;
        Observable<C12M5<SearchFingerprintResponse>> observableSearchFingerprint = ((KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class)).searchFingerprint(strRelease, 1L, 0L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableSearchFingerprint.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS6S0210100_49(z, this, j, resultByteArray, 6), 40), new AConsumerS136S0100000_49((Function1) new ALambdaS6S0210100_49(this, j, resultByteArray, z, 7), 40)));
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x013b A[PHI: r8
      0x013b: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:16:0x0055, B:14:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJ(java.util.List<X.C2577209wd> r29, long r30, int r32, byte[] r33) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.speech.SpeechRecognizer.LJJ(java.util.List, long, int, byte[]):boolean");
    }
}
