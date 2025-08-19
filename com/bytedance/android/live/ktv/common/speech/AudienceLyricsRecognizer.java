package com.bytedance.android.live.ktv.common.speech;

import X.C08KX;
import X.C0PYR;
import X.C0PYT;
import X.C1631590sS2;
import X.C648650PPo;
import X.C652110PbC;
import X.InterfaceC670430QBi;
import Y.AConsumerS102S0100000_15;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdk.chatroom.model.OrderSongTurnOnConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS4S0201100_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AudienceLyricsRecognizer {
    public final C0PYR LIZ;
    public InterfaceC670430QBi LIZIZ;
    public final C08KX LIZJ;
    public final boolean LIZLLL;
    public Disposable LJ;
    public String LJFF;
    public String LJI;
    public long LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(63));

    public final void LIZ() {
        ImageView aiTagView;
        TextView aiTipsTextView;
        C0PYT c0pytLIZIZ;
        Disposable disposable;
        ALogger.i("SpeechRecognitionGuest", "hide lyric");
        Disposable disposable2 = this.LJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJ) != null) {
            disposable.dispose();
        }
        C0PYR c0pyr = this.LIZ;
        if (c0pyr != null && (c0pytLIZIZ = c0pyr.LIZIZ()) != null) {
            c0pytLIZIZ.reset();
        }
        InterfaceC670430QBi interfaceC670430QBi = this.LIZIZ;
        if (interfaceC670430QBi != null) {
            interfaceC670430QBi.LIZ();
        }
        C08KX c08kx = this.LIZJ;
        if (c08kx != null && (aiTipsTextView = c08kx.getAiTipsTextView()) != null) {
            aiTipsTextView.setVisibility(8);
        }
        C08KX c08kx2 = this.LIZJ;
        if (c08kx2 != null && (aiTagView = c08kx2.getAiTagView()) != null) {
            aiTagView.setVisibility(8);
        }
        this.LJIIIZ = false;
        this.LJFF = null;
        this.LJI = null;
    }

    public final void LIZJ() {
        TextView aiTipsTextView;
        OrderSongTurnOnConfig orderSongTurnOnConfigLIZ = LiveInfraPluginProperties.INTERACTIVE_SONG_TURN_ON_CONFIG.LIZ();
        C08KX c08kx = this.LIZJ;
        ImageView aiTagView = null;
        if (c08kx != null) {
            aiTipsTextView = c08kx.getAiTipsTextView();
        } else {
            aiTipsTextView = null;
        }
        C08KX c08kx2 = this.LIZJ;
        if (c08kx2 != null) {
            aiTagView = c08kx2.getAiTagView();
        }
        if (Intrinsics.areEqual(orderSongTurnOnConfigLIZ.getShowGiftInfo(), Boolean.FALSE) && !this.LIZLLL) {
            if (aiTipsTextView != null) {
                aiTipsTextView.setVisibility(0);
            }
            if (aiTagView != null) {
                aiTagView.setVisibility(8);
                return;
            }
            return;
        }
        if (aiTipsTextView != null) {
            aiTipsTextView.setVisibility(8);
        }
        if (aiTagView == null) {
            return;
        }
        aiTagView.setVisibility(0);
    }

    public final void LIZIZ(String sei) {
        LyricsDisplayConfig lyricsDisplayConfigLJ;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!((Boolean) this.LJIIJ.getValue()).booleanValue()) {
            return;
        }
        try {
            JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei);
            if (rawSeiJsonObject.has("music_recognition_result")) {
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(rawSeiJsonObject, "music_recognition_result");
                String strOptString = jSONObject.optString("lyrics_url");
                String strOptString2 = jSONObject.optString("song_id");
                long jOptLong = jSONObject.optLong("play_time");
                int iOptInt = jSONObject.optInt("duration");
                int iOptInt2 = jSONObject.optInt("lyric_type", 3);
                int iOptInt3 = jSONObject.optInt("state");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playTime: ");
                sb.append(jOptLong);
                sb.append(", songProgress: ");
                sb.append(this.LJII);
                sb.append(", diff: ");
                sb.append(jOptLong - this.LJII);
                sb.append(", isLyricsShow: ");
                sb.append(this.LJIIIZ);
                sb.append(", state: ");
                sb.append(iOptInt3);
                ALogger.i("SpeechRecognitionGuest", StringBuilderCache.release(sb));
                if (this.LJIIIZ && iOptInt3 == 0) {
                    InterfaceC670430QBi interfaceC670430QBi = this.LIZIZ;
                    if (interfaceC670430QBi != null) {
                        interfaceC670430QBi.LIZ();
                    }
                    LIZ();
                    return;
                }
                Intrinsics.checkNotNull(strOptString2);
                if (strOptString2.length() > 0) {
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0 && (!Intrinsics.areEqual(this.LJFF, strOptString2) || !Intrinsics.areEqual(this.LJI, strOptString))) {
                        this.LJFF = strOptString2;
                        this.LJI = strOptString;
                        LIZLLL(iOptInt * 1000, jOptLong);
                        C0PYR c0pyr = this.LIZ;
                        if (c0pyr != null && (lyricsDisplayConfigLJ = c0pyr.LJ()) != null) {
                            C652110PbC c652110PbCLIZ = C648650PPo.LIZ(strOptString, C648650PPo.LIZJ(strOptString, strOptString2), lyricsDisplayConfigLJ);
                            c652110PbCLIZ.LJII = iOptInt2;
                            C0PYR c0pyr2 = this.LIZ;
                            if (c0pyr2 != null) {
                                c0pyr2.LJIIL(c652110PbCLIZ);
                            }
                        }
                        LIZJ();
                        InterfaceC670430QBi interfaceC670430QBi2 = this.LIZIZ;
                        if (interfaceC670430QBi2 != null) {
                            interfaceC670430QBi2.LIZIZ();
                        }
                        this.LJIIIZ = true;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("show lyrics, recognizeResultListener: ");
                        sb2.append(this.LIZIZ);
                        ALogger.i("SpeechRecognitionGuest", StringBuilderCache.release(sb2));
                        return;
                    }
                }
                if (this.LJIIIZ && (Math.abs(jOptLong - this.LJII) > 1800 || jOptLong - this.LJII > 600)) {
                    int i = this.LJIIIIZZ + 1;
                    this.LJIIIIZZ = i;
                    if (i > 2) {
                        LIZLLL(iOptInt * 1000, jOptLong);
                        this.LJIIIIZZ = 0;
                        return;
                    }
                    return;
                }
                if (this.LJIIIZ && Math.abs(jOptLong - this.LJII) < 1800) {
                    this.LJIIIIZZ = 0;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.kt.com.spe1.aud55", "osei", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sei handle exception: ");
            sb3.append(th.getMessage());
            ALogger.i("SpeechRecognitionGuest", StringBuilderCache.release(sb3));
        }
    }

    public final void LIZLLL(int i, long j) {
        Disposable disposable;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = j;
        Disposable disposable2 = this.LJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJ) != null) {
            disposable.dispose();
        }
        this.LJ = C1631590sS2.LIZIZ(0L, 55L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS4S0201100_15(longRef, 55L, this, i, 1), 59));
    }

    public AudienceLyricsRecognizer(C0PYR c0pyr, InterfaceC670430QBi interfaceC670430QBi, C08KX c08kx, boolean z) {
        this.LIZ = c0pyr;
        this.LIZIZ = interfaceC670430QBi;
        this.LIZJ = c08kx;
        this.LIZLLL = z;
    }
}
