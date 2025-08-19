package com.bytedance.android.livesdk.ktvimpl.base;

import X.C0PDA;
import X.C0PDC;
import X.C0PQ6;
import X.C0PQ9;
import X.C0PQC;
import X.C0PQD;
import X.C0PQY;
import X.C0PRG;
import X.C0PWP;
import X.C1621630sBy;
import X.C268450AXg;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C311420C2n;
import X.C648540PPd;
import X.C648770PQa;
import X.C668970Q5s;
import X.C936650aNA;
import X.InterfaceC1162304Zu;
import X.InterfaceC1616790s4A;
import X.InterfaceC639450Ovs;
import X.InterfaceC649050PRc;
import X.InterfaceC650530PWu;
import X.InterfaceC651310PZu;
import Y.AConsumerS102S0100000_15;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.android.live.ktv.common.model.bean.SetBgmFunctionType;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdk.utils.MultiLinkSettingHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.utils.TEBundle;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvCoreController {
    public static final Map<Integer, String> LJIJJLI = MapsKt__MapsKt.mapOf(TuplesKt.to(-4, "FF_DECODE_STREAM_ERROR_FORMAT_INVALID"), TuplesKt.to(-5, "FF_DECODE_STREAM_ERROR_OPEN_FILE_FAILED"), TuplesKt.to(-6, "FF_DECODE_STREAM_ERROR_DECODE_ERROR"), TuplesKt.to(-7, "FF_DECODE_STREAM_ERROR_READ_PACKET_ERROR"));
    public InterfaceC639450Ovs LIZ;
    public final InterfaceC649050PRc LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public IAudioFilterManager LJFF;
    public final CompositeDisposable LJI;
    public final int LJII;
    public MusicPanel LJIIIIZZ;
    public final PublishSubject<C0PQ6> LJIIIZ;
    public Long LJIIJ;
    public Long LJIIJJI;
    public Long LJIIL;
    public final KtvContext LJIILIIL;
    public Disposable LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public SetBgmFunctionType LJIJ;
    public long LJIJI;
    public final KtvCoreController$bgmProgressListener$1 LJIJJ;

    public final void LJIIIZ() {
        this.LJI.clear();
    }

    public final void LIZ() {
        Disposable disposable = this.LJIILJJIL;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    public final Long LJFF() {
        if (this.LJIIIIZZ == null) {
            return null;
        }
        return this.LJIIJJI;
    }

    public final Long LJII() {
        if (this.LJIIIIZZ == null) {
            return 0L;
        }
        return this.LJIIL;
    }

    public final float LIZJ() {
        Long lLJFF = LJFF();
        if (lLJFF != null && lLJFF.longValue() > 0) {
            return LIZIZ() / lLJFF.longValue();
        }
        return 0.0f;
    }

    public final void LJIIL() {
        ALogger.i("KtvCoreController", "resetBGMMusic");
        IAudioFilterManager iAudioFilterManagerLIZLLL = LIZLLL();
        if (iAudioFilterManagerLIZLLL != null) {
            iAudioFilterManagerLIZLLL.setBGMMusic(null);
        }
    }

    public final void LJIL() {
        boolean z = !this.LJIILL;
        this.LJIILL = z;
        if (z) {
            IAudioFilterManager iAudioFilterManagerLIZLLL = LIZLLL();
            if (iAudioFilterManagerLIZLLL != null) {
                iAudioFilterManagerLIZLLL.pause();
                return;
            }
            return;
        }
        IAudioFilterManager iAudioFilterManagerLIZLLL2 = LIZLLL();
        if (iAudioFilterManagerLIZLLL2 == null) {
            return;
        }
        iAudioFilterManagerLIZLLL2.resume();
    }

    public static void LJIILIIL() {
        KtvContext.L1.getClass();
        if (C0PWP.LJI().gl1().getValue().booleanValue()) {
            C0PWP.LJI().gl1().setValue(Boolean.FALSE);
        }
    }

    public final long LIZIZ() {
        Long lLJ = LJ();
        Long lLJII = LJII();
        if (lLJ != null && lLJII != null) {
            Long lValueOf = Long.valueOf(lLJ.longValue() - lLJII.longValue());
            if (lValueOf != null) {
                return lValueOf.longValue();
            }
            return 0L;
        }
        return 0L;
    }

    public final IAudioFilterManager LIZLLL() {
        IAudioFilterManager audioFilterMgr;
        InterfaceC639450Ovs interfaceC639450OvsLJIIIIZZ;
        if (this.LJFF == null) {
            InterfaceC649050PRc interfaceC649050PRc = this.LIZIZ;
            if (interfaceC649050PRc == null || (interfaceC639450OvsLJIIIIZZ = interfaceC649050PRc.LJIIIIZZ(C270760AcZ.LJIIIIZZ())) == null || (audioFilterMgr = interfaceC639450OvsLJIIIIZZ.getAudioFilterMgr()) == null) {
                InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
                if (interfaceC639450Ovs != null) {
                    audioFilterMgr = interfaceC639450Ovs.getAudioFilterMgr();
                } else {
                    audioFilterMgr = null;
                }
            }
            this.LJFF = audioFilterMgr;
        }
        return this.LJFF;
    }

    public final void LJIIJJI() {
        LJIILIIL();
        if (this.LJIIIIZZ != null) {
            LJIJ(null);
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL != null) {
            interfaceC650530PWuLIZLLL.LJJJJI(false);
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL2 = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL2 != null) {
            interfaceC650530PWuLIZLLL2.LJJIIZI();
        }
        if (C668970Q5s.LJIIJ()) {
            LJIIL();
        }
        IAudioFilterManager iAudioFilterManagerLIZLLL = LIZLLL();
        if (iAudioFilterManagerLIZLLL != null) {
            iAudioFilterManagerLIZLLL.setBGMProgressListener(null);
        }
        IAudioFilterManager iAudioFilterManagerLIZLLL2 = LIZLLL();
        if (iAudioFilterManagerLIZLLL2 != null) {
            iAudioFilterManagerLIZLLL2.setEnable(false);
        }
        LIZ();
    }

    public final Long LJ() {
        if (this.LJIIIIZZ == null) {
            return null;
        }
        long jLongValue = 0;
        if (this.LJIJI == 0) {
            return this.LJIIJ;
        }
        if (this.LJIILL) {
            return this.LJIIJ;
        }
        if (MultiLinkSettingHelper.LIZ() && SystemClock.elapsedRealtime() - this.LJIJI > this.LJII + 20) {
            return this.LJIIJ;
        }
        Long l = this.LJIIJ;
        if (l != null) {
            jLongValue = l.longValue();
        }
        return Long.valueOf((jLongValue + SystemClock.elapsedRealtime()) - this.LJIJI);
    }

    public final void LJIJJ() {
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop");
        sb.append(", invoke class :");
        sb.append(KtvCoreController.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        this.LJIILL = true;
        IAudioFilterManager iAudioFilterManagerLIZLLL = LIZLLL();
        if (iAudioFilterManagerLIZLLL != null) {
            iAudioFilterManagerLIZLLL.pause();
        }
        LJIJ(null);
        LJIIL();
        IAudioFilterManager iAudioFilterManagerLIZLLL2 = LIZLLL();
        if (iAudioFilterManagerLIZLLL2 != null) {
            iAudioFilterManagerLIZLLL2.setBGMProgressListener(null);
        }
        IAudioFilterManager iAudioFilterManagerLIZLLL3 = LIZLLL();
        if (iAudioFilterManagerLIZLLL3 != null) {
            iAudioFilterManagerLIZLLL3.setEnable(false);
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL != null) {
            interfaceC650530PWuLIZLLL.LJIILL();
        }
        LIZ();
        if (((Boolean) KtvSettingHelper.LL.getValue()).booleanValue()) {
            LJIILIIL();
        }
    }

    public final void LJI(double[] scoreInfo) {
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        IAudioFilterManager iAudioFilterManagerLIZLLL = LIZLLL();
        if (iAudioFilterManagerLIZLLL != null) {
            iAudioFilterManagerLIZLLL.setTranspose((int) iAudioFilterManagerLIZLLL.getPitchShift());
            iAudioFilterManagerLIZLLL.getScoreInfo(scoreInfo);
        }
    }

    public final boolean LJIIIIZZ(long j) {
        long jLongValue;
        long jLongValue2 = 0;
        if (j >= 0) {
            Long lLJFF = LJFF();
            if (lLJFF != null) {
                jLongValue = lLJFF.longValue();
            } else {
                jLongValue = 0;
            }
            Long lLJII = LJII();
            if (lLJII != null) {
                jLongValue2 = lLJII.longValue();
            }
            if (j <= jLongValue + jLongValue2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIILJJIL(long j) {
        if (!LJIIIIZZ(j)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seekLyricPos: progress is invalid, progress: ");
            sb.append(j);
            sb.append(", durationMs: ");
            sb.append(LJFF());
            ALogger.i("KtvCoreController", StringBuilderCache.release(sb));
            if (KtvSettingHelper.LJIJJ()) {
                return;
            }
        }
        IAudioFilterManager iAudioFilterManagerLIZLLL = LIZLLL();
        if (iAudioFilterManagerLIZLLL != null) {
            iAudioFilterManagerLIZLLL.seekLyricPos(j);
        }
    }

    public final void LJIJ(MusicPanel musicPanel) {
        KtvMusic music;
        this.LJIIIIZZ = musicPanel;
        InterfaceC651310PZu interfaceC651310PZuLJ = KSongTuningPanelHelperKt.LJ();
        if (interfaceC651310PZuLJ != null) {
            interfaceC651310PZuLJ.LJI(this.LJIIIIZZ);
        }
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) ktvContextLJI.f6678t.LIZ(ktvContextLJI, KtvContext.P1[9]);
        if (musicPanel != null) {
            music = musicPanel.getMusic();
        } else {
            music = null;
        }
        interfaceC1162304Zu.setValue(music);
    }

    public final void LJIIZILJ(MusicPanel musicPanel) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBGMMusicWithMainResource ;; song_id == ");
        sb.append(musicPanel.getMusic().LJIILIIL());
        ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
        this.LIZLLL = true;
        if (KtvUtilsKt.LJIJ(musicPanel)) {
            IAudioFilterManager iAudioFilterManagerLIZLLL = LIZLLL();
            if (iAudioFilterManagerLIZLLL != null) {
                iAudioFilterManagerLIZLLL.setBGMMusic(C648540PPd.LIZJ(musicPanel));
            }
            z = true;
        } else {
            if (KtvUtilsKt.LJIILLIIL(musicPanel)) {
                IAudioFilterManager iAudioFilterManagerLIZLLL2 = LIZLLL();
                if (iAudioFilterManagerLIZLLL2 != null) {
                    iAudioFilterManagerLIZLLL2.setBGMMusic(C648540PPd.LIZIZ(musicPanel));
                }
            } else {
                C0PQD.LJIILJJIL(musicPanel);
                ALogger.i("ktv_music_resource_download_opt_tag", "music file path not exists ");
                if (((Boolean) C668970Q5s.LLFFF.getValue(null, C668970Q5s.LIZ[102])).booleanValue()) {
                    LJIJJLI("music_path_not_exist_source");
                }
            }
            z = false;
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL != null) {
            interfaceC650530PWuLIZLLL.LJJIJLIJ(z, true);
        }
    }

    public final void LJIJJLI(String source) {
        long jLJIILIIL;
        String strLJIJJ;
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.LJIILLIIL) {
            if (((Boolean) C668970Q5s.LLFZ.getValue(null, C668970Q5s.LIZ[104])).booleanValue() && this.LJIIZILJ) {
                LJIIL();
            }
            this.LJIIJ = null;
            this.LJIILLIIL = true;
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on stop bgm");
            sb.append(", invoke class :");
            sb.append(KtvCoreController.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            this.LJIIIZ.onNext(C0PQ9.LIZ);
            MusicPanel musicPanel = this.LJIIIIZZ;
            if (musicPanel != null) {
                C0PRG c0prg = C0PRG.LIZIZ;
                String funcType = this.LJIJ.name();
                c0prg.getClass();
                Intrinsics.checkNotNullParameter(funcType, "funcType");
                JSONObject jSONObject = new JSONObject();
                KtvMusic music = musicPanel.getMusic();
                if (music != null) {
                    jLJIILIIL = music.LJIILIIL();
                } else {
                    jLJIILIIL = 0;
                }
                JSONObject jSONObjectLJJ = C0PQC.LJJ(jLJIILIIL, jSONObject);
                KtvMusic music2 = musicPanel.getMusic();
                String str2 = "";
                if (music2 == null || (strLJIJJ = music2.LJIJJ()) == null) {
                    strLJIJJ = "";
                }
                JSONObject jSONObjectLJJI = C0PQC.LJJI(strLJIJJ, jSONObjectLJJ);
                List<String> listLJIILLIIL = musicPanel.getMusic().LJIILLIIL();
                if (listLJIILLIIL != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIILLIIL)) != null) {
                    str2 = str;
                }
                JSONObject jSONObjectLJIL = C0PQC.LJIL(str2, jSONObjectLJJI);
                BaseMonitor.LJIILJJIL(jSONObjectLJIL, "function_type", funcType);
                C0PRG.LJJIIZI(LinkMonitorData.BusinessPlayerStopCalled, jSONObjectLJIL);
            }
            if (Intrinsics.areEqual(source, "live_core_stop_music_callback_source")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("livecore stop");
                sb2.append(", invoke class :");
                sb2.append(KtvCoreController.class.getSimpleName());
                ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
                C0PQD.LIZLLL(this.LJIIIIZZ);
            }
            this.LJIIJ = 0L;
            LIZ();
            if (((Boolean) KtvSettingHelper.LL.getValue()).booleanValue()) {
                LJIILIIL();
            }
        }
    }

    public final void LJIIJ(Map<String, C0PDC> map) {
        Boolean boolValueOf;
        if (map.isEmpty()) {
            ALogger.i("ktv_music_resource_download_opt_tag", "setBGMMusicIfNeed ;; map is empty");
            return;
        }
        if (this.LIZJ) {
            ALogger.i("ktv_music_resource_download_opt_tag", "setBGMMusicIfNeed ;; hasSetBGMMusicWithAllResource");
            KtvContext.L1.getClass();
            C0PWP.LJI().yl1().setValue(new LinkedHashMap());
            return;
        }
        C0PDC c0pdc = map.get(com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LIZLLL(this.LJIIIIZZ));
        if (c0pdc != null && c0pdc.LIZ == DownloadResourceType.OTHER_RESOURCE && !c0pdc.LIZIZ) {
            if (this.LJIIIIZZ != null && LJ() != null) {
                MusicPanel musicPanel = this.LJIIIIZZ;
                Intrinsics.checkNotNull(musicPanel);
                if (KtvUtilsKt.LJJIIZI(musicPanel)) {
                    if (!this.LIZLLL) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setBGMMusicIfNeed ;; setBGMMusicWithMainResource ;; ");
                        sb.append(c0pdc);
                        ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
                        MusicPanel musicPanel2 = this.LJIIIIZZ;
                        Intrinsics.checkNotNull(musicPanel2);
                        LJIIZILJ(musicPanel2);
                    }
                    MusicPanel musicPanel3 = this.LJIIIIZZ;
                    Intrinsics.checkNotNull(musicPanel3);
                    if (KtvUtilsKt.LJIIZILJ(musicPanel3)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setBGMMusicIfNeed ;; setBGMMusicWithAllResource ;; ");
                        sb2.append(c0pdc);
                        ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb2));
                        KtvContext.L1.getClass();
                        C0PWP.LJI().yl1().setValue(new LinkedHashMap());
                        MusicPanel musicPanel4 = this.LJIIIIZZ;
                        Intrinsics.checkNotNull(musicPanel4);
                        Long lLJ = LJ();
                        Intrinsics.checkNotNull(lLJ);
                        LJIILLIIL(this.LJ, lLJ.longValue(), musicPanel4);
                        return;
                    }
                    return;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setBGMMusicIfNeed ;; curMusicPanel == ");
            sb3.append(this.LJIIIIZZ);
            sb3.append(" ;; curProgress== ");
            sb3.append(LJ());
            sb3.append(" ;; isSupportOriginSwitchWithPath == ");
            MusicPanel musicPanel5 = this.LJIIIIZZ;
            if (musicPanel5 != null) {
                boolValueOf = Boolean.valueOf(KtvUtilsKt.LJJIIZI(musicPanel5));
            } else {
                boolValueOf = null;
            }
            sb3.append(boolValueOf);
            sb3.append(" ;; ");
            sb3.append(c0pdc);
            ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb3));
        }
    }

    public final Integer LJIJI(String midiFilePath, String lyricFilesPath) {
        Intrinsics.checkNotNullParameter(midiFilePath, "midiFilePath");
        Intrinsics.checkNotNullParameter(lyricFilesPath, "lyricFilesPath");
        IAudioFilterManager iAudioFilterManagerLIZLLL = LIZLLL();
        if (iAudioFilterManagerLIZLLL != null) {
            return Integer.valueOf(iAudioFilterManagerLIZLLL.setScoringSources(midiFilePath, lyricFilesPath, 0.0d));
        }
        return null;
    }

    public KtvCoreController(InterfaceC639450Ovs interfaceC639450Ovs, InterfaceC649050PRc interfaceC649050PRc) {
        int iIntValue;
        this.LIZ = interfaceC639450Ovs;
        this.LIZIZ = interfaceC649050PRc;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJI = compositeDisposable;
        float score = DeviceScoreHelper.getScore(true);
        if (score > 0.0f && score < ((Number) C668970Q5s.LLLLZIL.getValue(null, C668970Q5s.LIZ[207])).floatValue()) {
            iIntValue = ((Number) KtvSettingHelper.LJLLLL.getValue()).intValue();
        } else {
            KtvContext.L1.getClass();
            if ((!C0PWP.LJIIIZ() || !C668970Q5s.LJJJJZ()) && !C0PWP.LJIIIIZZ()) {
                iIntValue = ((Number) KtvSettingHelper.LJLLLL.getValue()).intValue();
            } else {
                iIntValue = ((Number) KtvSettingHelper.LJLLL.getValue()).intValue();
            }
        }
        this.LJII = iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init ktv core controller");
        sb.append(", invoke class :");
        sb.append(KtvCoreController.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb));
        if (LIZLLL() == null) {
            LinkMonitorData linkMonitorData = LinkMonitorData.BusinessAudioFilterManagerNull;
            C0PRG c0prg = C0PRG.LIZIZ;
            C0PRG.LJJIIZI(linkMonitorData, new JSONObject());
        }
        KtvContext.L1.getClass();
        LJIIJ(C0PWP.LJI().yl1().getValue());
        Disposable disposableSubscribe = C0PWP.LJI().yl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 409), 182));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        PublishSubject<C0PQ6> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIIIZ = publishSubjectCreate;
        this.LJIILIIL = C0PWP.LJI();
        this.LJIILL = true;
        this.LJIJ = SetBgmFunctionType.KSONG;
        this.LJIJJ = new KtvCoreController$bgmProgressListener$1(this);
    }

    public final void LJIILLIIL(int i, long j, MusicPanel musicPanel) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBGMMusicWithAllResource ;; song_id == ");
        sb.append(musicPanel.getMusic().LJIILIIL());
        sb.append(" startTime ");
        sb.append(j);
        ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
        this.LIZJ = true;
        long musicId = musicPanel.getMusicId();
        int i2 = C0PDA.LIZ[musicPanel.getTrack().ordinal()];
        boolean z = false;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        if (((Boolean) C668970Q5s.LLFFF.getValue(null, C668970Q5s.LIZ[102])).booleanValue()) {
                            LJIJJLI("music_path_not_exist_source");
                        } else {
                            LJIJJ();
                        }
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119e40));
                        C0PRG.LJJIIZ(LinkMonitorData.BusinessSetBgmFailed, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "both of origin and accompaniment are empty")));
                        C0PQD.LJIILL(musicPanel, "both of origin and accompaniment are empty");
                        ALogger.i("KtvCoreController", "both of origin and accompaniment are empty.");
                        C0PRG.LJJJJIZL(C0PRG.LIZIZ, musicId, "error");
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    IAudioFilterManager iAudioFilterManagerLIZLLL = LIZLLL();
                    if (iAudioFilterManagerLIZLLL != null) {
                        iAudioFilterManagerLIZLLL.setBGMMusic(C648540PPd.LIZIZ(musicPanel), null, j);
                    }
                    C0PRG.LJJJJIZL(C0PRG.LIZIZ, musicId, "set_bgm");
                }
            } else {
                IAudioFilterManager iAudioFilterManagerLIZLLL2 = LIZLLL();
                if (iAudioFilterManagerLIZLLL2 != null) {
                    iAudioFilterManagerLIZLLL2.setBGMMusic(C648540PPd.LIZJ(musicPanel), null, j);
                }
                C0PRG.LJJJJIZL(C0PRG.LIZIZ, musicId, "set_bgm");
                z = true;
            }
        } else {
            IAudioFilterManager iAudioFilterManagerLIZLLL3 = LIZLLL();
            if (iAudioFilterManagerLIZLLL3 != null) {
                iAudioFilterManagerLIZLLL3.setBGMMusic(C648540PPd.LIZIZ(musicPanel), C648540PPd.LIZJ(musicPanel), j);
            }
            if (i != 0 && i == 1) {
                z = true;
            }
            C0PRG.LJJJJIZL(C0PRG.LIZIZ, musicId, "set_bgm");
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL != null) {
            interfaceC650530PWuLIZLLL.LJJIJLIJ(z, true);
        }
    }

    public final void LJIILL(MusicPanel panel, SetBgmFunctionType functionType, int i, long j, Long l, boolean z) throws JSONException {
        long jLongValue;
        boolean z2;
        long jLJIILIIL;
        String strLJIJJ;
        String str;
        String str2;
        boolean z3;
        long jLongValue2;
        Long lValueOf;
        TEBundle streamInfo;
        IAudioFilterManager iAudioFilterManagerLIZLLL;
        float fLIZJ;
        IInteractiveSongUserInfo topUserFlex;
        C0PQY c0pqy;
        String str3;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        if (j == 0) {
            KtvMusic.Companion companion = KtvMusic.I;
            KtvMusic music = panel.getMusic();
            companion.getClass();
            j = KtvMusic.Companion.LIZJ(music);
        }
        if (l == null) {
            KtvMusic.Companion companion2 = KtvMusic.I;
            KtvMusic music2 = panel.getMusic();
            companion2.getClass();
            jLongValue = KtvMusic.Companion.LIZIZ(music2);
        } else {
            jLongValue = l.longValue();
        }
        Pair pair = new Pair(Long.valueOf(j), Long.valueOf(jLongValue));
        long jLongValue3 = ((Number) pair.getFirst()).longValue();
        long jLongValue4 = ((Number) pair.getSecond()).longValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBGMMusic ;; track_name == ");
        sb.append(panel.getTrack().name());
        sb.append(" kSongTuningCore == null :");
        if (KSongTuningPanelHelperKt.LIZLLL() == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvCoreController");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvCoreController.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        IAudioFilterManager iAudioFilterManagerLIZLLL2 = LIZLLL();
        if (iAudioFilterManagerLIZLLL2 != null) {
            iAudioFilterManagerLIZLLL2.setBGMProgressListener(this.LJIJJ);
        }
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        ((InterfaceC1616790s4A) ktvContextLJI.Q.LIZ(ktvContextLJI, KtvContext.P1[30])).LIZ(new Object());
        C0PWP.LJI().gl1().setValue(Boolean.TRUE);
        C0PRG c0prg = C0PRG.LIZIZ;
        String funcType = functionType.name();
        c0prg.getClass();
        Intrinsics.checkNotNullParameter(funcType, "funcType");
        JSONObject jSONObject = new JSONObject();
        KtvMusic music3 = panel.getMusic();
        if (music3 != null) {
            jLJIILIIL = music3.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        JSONObject jSONObjectLJJ = C0PQC.LJJ(jLJIILIIL, jSONObject);
        KtvMusic music4 = panel.getMusic();
        String str4 = "";
        if (music4 == null || (strLJIJJ = music4.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        JSONObject jSONObjectLJJI = C0PQC.LJJI(strLJIJJ, jSONObjectLJJ);
        List<String> listLJIILLIIL = panel.getMusic().LJIILLIIL();
        if (listLJIILLIIL == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIILLIIL)) == null) {
            str = "";
        }
        JSONObject jSONObjectLJIL = C0PQC.LJIL(str, jSONObjectLJJI);
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "full_track_local_path", panel.getFullTrackLocalPath());
        C268450AXg c268450AXgLJIIL = panel.getMusic().LJIIL();
        if (c268450AXgLJIIL == null || (str2 = c268450AXgLJIIL.LIZ) == null) {
            str2 = "";
        }
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "full_track_url", str2);
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "accompaniment_track_local_path", panel.getAccompanimentTrackLocalPath());
        C268450AXg c268450AXgLJIIIZ = panel.getMusic().LJIIIZ();
        if (c268450AXgLJIIIZ != null && (str3 = c268450AXgLJIIIZ.LIZ) != null) {
            str4 = str3;
        }
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "accompaniment_track_url", str4);
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "lyrics_local_path", panel.getLrcLocalPath());
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "midi_local_path", panel.getMidiLocalPath());
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "midi_url", panel.getMusic().LJIJJLI());
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "function_type", funcType);
        C0PRG.LJJIIZI(LinkMonitorData.BusinessPlayMusicSetBgmMusic, jSONObjectLJIL);
        String funcType2 = functionType.name();
        if (LIZLLL() == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(funcType2, "funcType");
        JSONObject jSONObject2 = new JSONObject();
        C0PQD.LIZIZ(panel, jSONObject2);
        jSONObject2.put("track", panel.getTrack());
        jSONObject2.put("track_mode", i);
        jSONObject2.put("function_type", funcType2);
        jSONObject2.put("AudioFilterIsNull", z3);
        String nickNameFlex = null;
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "setBgmMusic", 0, null, jSONObject2, 88);
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL != null) {
            interfaceC650530PWuLIZLLL.LJJIL();
        }
        this.LJIJI = 0L;
        if (z) {
            IAudioFilterManager iAudioFilterManagerLIZLLL3 = LIZLLL();
            if (iAudioFilterManagerLIZLLL3 != null) {
                iAudioFilterManagerLIZLLL3.setMixerEnable(false);
            }
        } else {
            IAudioFilterManager iAudioFilterManagerLIZLLL4 = LIZLLL();
            if (iAudioFilterManagerLIZLLL4 != null) {
                iAudioFilterManagerLIZLLL4.setMixerEnable(true);
            }
        }
        LJIJ(panel);
        this.LJ = i;
        this.LJIILLIIL = false;
        this.LJIIZILJ = false;
        this.LJIJ = functionType;
        this.LJIIL = Long.valueOf(jLongValue3);
        InterfaceC650530PWu interfaceC650530PWuLIZLLL2 = KSongTuningPanelHelperKt.LIZLLL();
        Long lValueOf2 = null;
        if ((interfaceC650530PWuLIZLLL2 instanceof C0PQY) && (c0pqy = (C0PQY) interfaceC650530PWuLIZLLL2) != null) {
            c0pqy.LIZIZ(System.currentTimeMillis());
        }
        this.LJIIJ = Long.valueOf(jLongValue3);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("setBGMMusic,track:");
        sb3.append(panel.getTrack());
        String strRelease2 = StringBuilderCache.release(sb3);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(MiPushMessage.KEY_EXTRA, strRelease2);
        jSONObject3.put("fullTrackLocalPath", panel.getFullTrackLocalPath());
        jSONObject3.put("accompanimentTrackLocalPath", panel.getAccompanimentTrackLocalPath());
        jSONObject3.put("lrcLocalPath", panel.getLrcLocalPath());
        jSONObject3.put("midiLocalPath", panel.getMidiLocalPath());
        jSONObject3.put("state", panel.getState());
        jSONObject3.put("mId", panel.getMusic().LJIILIIL());
        jSONObject3.put("mTitle", panel.getMusic().LJIJJ());
        OrderInfo orderInfoLJJ = panel.getMusic().LJJ();
        if (orderInfoLJJ != null && (topUserFlex = orderInfoLJJ.getTopUserFlex()) != null) {
            nickNameFlex = topUserFlex.getNickNameFlex();
        }
        jSONObject3.put("to_nickName", nickNameFlex);
        jSONObject3.put("source", panel.getSource());
        ALogger.i(C269880Ab9.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        InterfaceC650530PWu interfaceC650530PWuLIZLLL3 = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL3 != null) {
            interfaceC650530PWuLIZLLL3.LJJIIZI();
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL4 = KSongTuningPanelHelperKt.LIZLLL();
        float fLJJJJ = 0.0f;
        if (interfaceC650530PWuLIZLLL4 != null) {
            InterfaceC650530PWu interfaceC650530PWuLIZLLL5 = KSongTuningPanelHelperKt.LIZLLL();
            if (interfaceC650530PWuLIZLLL5 != null) {
                fLIZJ = interfaceC650530PWuLIZLLL5.LIZJ();
            } else {
                fLIZJ = 0.0f;
            }
            interfaceC650530PWuLIZLLL4.LJJIJIIJIL(fLIZJ, false, true);
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL6 = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL6 != null) {
            InterfaceC650530PWu interfaceC650530PWuLIZLLL7 = KSongTuningPanelHelperKt.LIZLLL();
            if (interfaceC650530PWuLIZLLL7 != null) {
                fLJJJJ = interfaceC650530PWuLIZLLL7.LJJJJ();
            }
            interfaceC650530PWuLIZLLL6.LJJJJL(fLJJJJ);
        }
        C311420C2n.c.getClass();
        if (C648770PQa.LJI() && (iAudioFilterManagerLIZLLL = LIZLLL()) != null) {
            iAudioFilterManagerLIZLLL.enableKtvAccurateProgress(true);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("setBGMMusic trackMode ");
        sb4.append(LIZLLL());
        sb4.append(" ;; ");
        sb4.append(this.LIZ);
        String strRelease3 = StringBuilderCache.release(sb4);
        String strLIZIZ2 = C269880Ab9.LIZIZ();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("KtvCoreController");
        sb5.append(" :");
        sb5.append(strRelease3);
        sb5.append(", invoke class :");
        sb5.append(KtvCoreController.class.getSimpleName());
        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb5));
        LJIIL();
        this.LIZJ = false;
        this.LIZLLL = false;
        LJIIZILJ(panel);
        if (KtvUtilsKt.LJIIZILJ(panel)) {
            LJIILLIIL(i, jLongValue3, panel);
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL8 = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL8 != null) {
            interfaceC650530PWuLIZLLL8.LJJJJJL();
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL9 = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL9 != null) {
            interfaceC650530PWuLIZLLL9.LIZ();
        }
        if (this.LJIILL) {
            LJIL();
        }
        Long lValueOf3 = Long.valueOf(jLongValue4 * 1000);
        long jLJIIJJI = panel.getMusic().LJIIJJI() * 1000;
        IAudioFilterManager iAudioFilterManagerLIZLLL5 = LIZLLL();
        if (iAudioFilterManagerLIZLLL5 != null && (streamInfo = iAudioFilterManagerLIZLLL5.getStreamInfo()) != null) {
            lValueOf2 = Long.valueOf(streamInfo.getLong("receiver_total_duration"));
        }
        if (lValueOf3 != null) {
            jLongValue2 = lValueOf3.longValue();
        } else {
            jLongValue2 = jLJIIJJI;
        }
        if (lValueOf2 != null && lValueOf2.longValue() > 0) {
            lValueOf = Long.valueOf(Math.min(lValueOf2.longValue(), jLongValue2));
        } else {
            lValueOf = Long.valueOf(jLongValue2);
        }
        this.LJIIJJI = lValueOf;
        if (lValueOf2 != null && Math.abs(lValueOf2.longValue() - jLongValue2) > 1000) {
            C0PRG.LJJIIZ(LinkMonitorData.BusinessDurationHugeGap, MapsKt__MapsKt.mapOf(TuplesKt.to("server", String.valueOf(jLJIIJJI)), TuplesKt.to("live_core", lValueOf2.toString())));
        }
    }
}
