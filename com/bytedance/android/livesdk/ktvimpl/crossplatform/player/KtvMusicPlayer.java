package com.bytedance.android.livesdk.ktvimpl.crossplatform.player;

import X.C0C07;
import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0PAM;
import X.C0PBJ;
import X.C0PD3;
import X.C0PD7;
import X.C0PD9;
import X.C0PDC;
import X.C0PQD;
import X.C0PRG;
import X.C0PWP;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C268450AXg;
import X.C269950AbG;
import X.C289910BHu;
import X.C645250PCm;
import X.C648540PPd;
import X.C668970Q5s;
import X.InterfaceC639450Ovs;
import X.InterfaceC645380PCz;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.android.live.ktv.common.model.bean.SetBgmFunctionType;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.utils.TEBundle;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS107S0201000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class KtvMusicPlayer implements C0PBJ {
    public final InterfaceC645380PCz LIZ;
    public final C0C8C LIZIZ;
    public final SetBgmFunctionType LIZJ;
    public MusicPanel LIZLLL;
    public final Long LJ;
    public long LJFF;
    public boolean LJI;
    public Disposable LJII;
    public final C0PD7 LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final CompositeDisposable LJIILIIL;
    public final KtvMusicPlayer$bgmProgressListener$1 LJIILJJIL;

    @Override // X.C0PBJ
    public final boolean LIZIZ() {
        return this.LJI;
    }

    @Override // X.C0PBJ
    public final void LIZLLL() {
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ != null) {
            iAudioFilterManagerLJIIIIZZ.setTuningParams("", "");
        }
    }

    @Override // X.C0PBJ
    public final void pause() {
        C0PAM.LIZ("KtvMusicPlayer", "pause");
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ != null) {
            iAudioFilterManagerLJIIIIZZ.pause();
        }
        UtilityKotlinExtentionsKt.LIZJ(this, AFLambdaS369S0000000_15.get$arr$(205));
    }

    public final IAudioFilterManager LJIIIIZZ() {
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        C0C8C c0c8c = this.LIZIZ;
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ()) != null) {
            return interfaceC639450OvsLJIIIZ.getAudioFilterMgr();
        }
        return null;
    }

    @Override // X.C0PBJ
    public final void release() {
        this.LIZLLL = null;
        this.LJIILIIL.clear();
        C0PAM.LIZ("KtvMusicPlayer", "resetMusic");
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ != null) {
            iAudioFilterManagerLJIIIIZZ.setBGMMusic(null);
        }
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ2 = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ2 != null) {
            iAudioFilterManagerLJIIIIZZ2.setBGMProgressListener(null);
        }
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ3 = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ3 != null) {
            iAudioFilterManagerLJIIIIZZ3.setEnable(false);
        }
        Disposable disposable = this.LJII;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        C0PD7 c0pd7 = this.LJIIIIZZ;
        IAudioFilterManager iAudioFilterManagerLIZ = c0pd7.LIZ();
        if (iAudioFilterManagerLIZ != null) {
            iAudioFilterManagerLIZ.setTuningParams("", "none");
        }
        c0pd7.LIZIZ.clear();
    }

    @Override // X.C0PBJ
    public final void resume() {
        C0PAM.LIZ("KtvMusicPlayer", "resume");
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ != null) {
            iAudioFilterManagerLJIIIIZZ.resume();
        }
        UtilityKotlinExtentionsKt.LIZJ(this, AFLambdaS369S0000000_15.get$arr$(206));
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ2 = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ2 != null) {
            long progressInMs = iAudioFilterManagerLJIIIIZZ2.getProgressInMs();
            if (progressInMs > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resume, progress: ");
                sb.append(progressInMs);
                ALogger.i("KtvMusicPlayer", StringBuilderCache.release(sb));
                C645250PCm.LIZIZ(progressInMs);
            }
        }
    }

    @Override // X.C0PBJ
    public final void LIZJ(double d) {
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ != null) {
            iAudioFilterManagerLJIIIIZZ.seekLyricPos(d);
        }
    }

    @Override // X.C0PBJ
    public final void LJFF(double[] scoreInfo) {
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ != null) {
            iAudioFilterManagerLJIIIIZZ.getScoreInfo(scoreInfo);
        }
    }

    @Override // X.C0PBJ
    public final void seek(long j) {
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ != null) {
            iAudioFilterManagerLJIIIIZZ.seek(j);
        }
    }

    public final void LJIIL(MusicPanel musicPanel) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBGMMusicWithMainResource ;; song_id == ");
        sb.append(musicPanel.getMusic().LJIILIIL());
        C0PAM.LIZ("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
        this.LJIIJ = true;
        if (KtvUtilsKt.LJIJ(musicPanel)) {
            IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
            if (iAudioFilterManagerLJIIIIZZ != null) {
                iAudioFilterManagerLJIIIIZZ.setBGMMusic(C648540PPd.LIZJ(musicPanel));
            }
            z = this.LJI;
        } else {
            if (KtvUtilsKt.LJIILLIIL(musicPanel)) {
                IAudioFilterManager iAudioFilterManagerLJIIIIZZ2 = LJIIIIZZ();
                if (iAudioFilterManagerLJIIIIZZ2 != null) {
                    iAudioFilterManagerLJIIIIZZ2.setBGMMusic(C648540PPd.LIZIZ(musicPanel));
                }
            } else {
                C0PQD.LJIILJJIL(musicPanel);
                C0PAM.LIZ("ktv_music_resource_download_opt_tag", "music file path not exists ");
                LJIILIIL("music_path_not_exist_source");
            }
            z = false;
        }
        LJI(z, false);
    }

    public final void LJIILIIL(String str) {
        if (!this.LJIIJJI) {
            if (this.LJIIL) {
                C0PAM.LIZ("KtvMusicPlayer", "resetMusic");
                IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
                if (iAudioFilterManagerLJIIIIZZ != null) {
                    iAudioFilterManagerLJIIIIZZ.setBGMMusic(null);
                }
            }
            this.LJIIJJI = true;
            C0PAM.LIZ("KtvMusicPlayer", "on stop bgm");
            if (Intrinsics.areEqual(str, "live_core_stop_music_callback_source")) {
                C0PAM.LIZ("KtvMusicPlayer", "livecore stop");
                C0PQD.LIZLLL(this.LIZLLL);
            }
            this.LJFF = 0L;
            Disposable disposable = this.LJII;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
        }
    }

    public final void LJIIJ(Map<String, C0PDC> map) {
        C0PDC c0pdc;
        if (map.isEmpty()) {
            C0PAM.LIZ("ktv_music_resource_download_opt_tag", "setBGMMusicIfNeed ;; map is empty");
            return;
        }
        if (this.LJIIIZ) {
            C0PAM.LIZ("ktv_music_resource_download_opt_tag", "setBGMMusicIfNeed ;; hasSetBGMMusicWithAllResource");
            this.LIZ.LJIILJJIL().setValue(new LinkedHashMap());
            return;
        }
        MusicPanel musicPanelLJIIL = this.LIZ.LJIIL();
        if (musicPanelLJIIL != null && (c0pdc = map.get(com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LIZLLL(musicPanelLJIIL))) != null && c0pdc.LIZ == DownloadResourceType.OTHER_RESOURCE && !c0pdc.LIZIZ) {
            if (KtvUtilsKt.LJJIIZI(musicPanelLJIIL)) {
                if (!this.LJIIJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setBGMMusicIfNeed ;; setBGMMusicWithMainResource ;; ");
                    sb.append(c0pdc);
                    C0PAM.LIZ("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
                    LJIIL(musicPanelLJIIL);
                }
                if (KtvUtilsKt.LJIIZILJ(musicPanelLJIIL)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setBGMMusicIfNeed ;; setBGMMusicWithAllResource ;; ");
                    sb2.append(c0pdc);
                    C0PAM.LIZ("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb2));
                    this.LIZ.LJIILJJIL().setValue(new LinkedHashMap());
                    LJIIJJI(musicPanelLJIIL, this.LJFF);
                    return;
                }
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setBGMMusicIfNeed ;; curMusicPanel == ");
            sb3.append(musicPanelLJIIL);
            sb3.append(" ;; curProgress== ");
            sb3.append(this.LJFF);
            sb3.append(" ;; isSupportOriginSwitchWithPath == ");
            sb3.append(KtvUtilsKt.LJJIIZI(musicPanelLJIIL));
            sb3.append(" ;; ");
            sb3.append(c0pdc);
            C0PAM.LIZ("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb3));
        }
    }

    @Override // X.C0PBJ
    public final void LIZ(C0PD3 params) throws JSONException {
        long jLIZIZ;
        long jLongValue;
        TEBundle streamInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        MusicPanel musicPanelLJIIL = this.LIZ.LJIIL();
        if (musicPanelLJIIL == null || !musicPanelLJIIL.getMusic().LJJIJIL(params.LIZ)) {
            return;
        }
        this.LIZLLL = musicPanelLJIIL;
        KtvMusic music = musicPanelLJIIL.getMusic();
        long jLIZJ = params.LIZLLL;
        Long l = params.LJ;
        if (jLIZJ == 0) {
            KtvMusic.I.getClass();
            jLIZJ = KtvMusic.Companion.LIZJ(music);
        }
        if (l != null) {
            jLIZIZ = l.longValue();
        } else {
            KtvMusic.I.getClass();
            jLIZIZ = KtvMusic.Companion.LIZIZ(music);
        }
        Pair pair = new Pair(Long.valueOf(jLIZJ), Long.valueOf(jLIZIZ));
        long jLongValue2 = ((Number) pair.getFirst()).longValue();
        long jLongValue3 = ((Number) pair.getSecond()).longValue();
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ != null) {
            this.LJIIJJI = false;
            this.LJIIL = false;
            iAudioFilterManagerLJIIIIZZ.setBGMProgressListener(this.LJIILJJIL);
            boolean z = params.LIZIZ;
            if (iAudioFilterManagerLJIIIIZZ.getAudioStrangeVoice().isEnable()) {
                iAudioFilterManagerLJIIIIZZ.getAudioStrangeVoice().setEnable(false);
            }
            if (!iAudioFilterManagerLJIIIIZZ.isEnable()) {
                iAudioFilterManagerLJIIIIZZ.setEnable(true);
                iAudioFilterManagerLJIIIIZZ.setLoopEnable(false);
            }
            iAudioFilterManagerLJIIIIZZ.setMixerEnable(z);
            iAudioFilterManagerLJIIIIZZ.setPitchShift(0.0d);
            iAudioFilterManagerLJIIIIZZ.enableKtvAccurateProgress(params.LIZJ);
            Long lValueOf = null;
            iAudioFilterManagerLJIIIIZZ.setBGMMusic(null);
            this.LJIIIZ = false;
            this.LJIIJ = false;
            LJIIL(musicPanelLJIIL);
            if (KtvUtilsKt.LJIIZILJ(musicPanelLJIIL)) {
                LJIIJJI(musicPanelLJIIL, jLongValue2);
            }
            LJIIIZ(iAudioFilterManagerLJIIIIZZ, music);
            Long lValueOf2 = Long.valueOf(jLongValue3 * 1000);
            long jLJIIJJI = music.LJIIJJI() * 1000;
            IAudioFilterManager iAudioFilterManagerLJIIIIZZ2 = LJIIIIZZ();
            if (iAudioFilterManagerLJIIIIZZ2 != null && (streamInfo = iAudioFilterManagerLJIIIIZZ2.getStreamInfo()) != null) {
                lValueOf = Long.valueOf(streamInfo.getLong("receiver_total_duration"));
            }
            if (lValueOf2 != null) {
                jLongValue = lValueOf2.longValue();
            } else {
                jLongValue = jLJIIJJI;
            }
            if (lValueOf != null) {
                if (lValueOf.longValue() > 0) {
                    Math.min(lValueOf.longValue(), jLongValue);
                }
                if (Math.abs(lValueOf.longValue() - jLongValue) > 1000) {
                    C0PRG.LJJIIZ(LinkMonitorData.BusinessDurationHugeGap, MapsKt__MapsKt.mapOf(TuplesKt.to("server", String.valueOf(jLJIIJJI)), TuplesKt.to("live_core", lValueOf.toString())));
                }
            }
            Disposable disposable = this.LJII;
            if (disposable != null) {
                Intrinsics.checkNotNull(disposable);
                if (!disposable.isDisposed()) {
                    return;
                }
            }
            Disposable disposable2 = this.LJII;
            if (disposable2 != null && !disposable2.isDisposed()) {
                disposable2.dispose();
            }
            this.LJII = C1631590sS2.LIZLLL(this.LJ.longValue(), TimeUnit.MILLISECONDS).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 503), 219));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4 A[PHI: r8
      0x00b4: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v12 java.lang.String) binds: [B:44:0x00b0, B:8:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b9 A[PHI: r5 r8
      0x00b9: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v11 java.lang.String) binds: [B:47:0x00b5, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x00b9: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v11 java.lang.String) binds: [B:47:0x00b5, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be A[PHI: r5 r8 r9
      0x00be: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v10 java.lang.String) binds: [B:50:0x00ba, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x00be: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v10 java.lang.String) binds: [B:50:0x00ba, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x00be: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v8 java.lang.String) binds: [B:50:0x00ba, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c3 A[PHI: r4 r5 r8 r9
      0x00c3: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v7 java.lang.String) binds: [B:53:0x00bf, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v9 java.lang.String) binds: [B:53:0x00bf, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r8v4 java.lang.String) = (r8v3 java.lang.String), (r8v9 java.lang.String) binds: [B:53:0x00bf, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v7 java.lang.String) binds: [B:53:0x00bf, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c7  */
    @Override // X.C0PBJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.google.gson.JsonObject r15) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.crossplatform.player.KtvMusicPlayer.LJII(com.google.gson.JsonObject):void");
    }

    @Override // X.C0PBJ
    public final Integer LJ(String midiPath, String lyricsPath) {
        Intrinsics.checkNotNullParameter(midiPath, "midiPath");
        Intrinsics.checkNotNullParameter(lyricsPath, "lyricsPath");
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ != null) {
            return Integer.valueOf(iAudioFilterManagerLJIIIIZZ.setScoringSources(midiPath, lyricsPath, 0.0d));
        }
        return null;
    }

    @Override // X.C0PBJ
    public final void LJI(boolean z, boolean z2) {
        KtvMusic music;
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ;
        int i;
        this.LJI = z;
        IAudioFilterManager iAudioFilterManagerLJIIIIZZ2 = LJIIIIZZ();
        if (iAudioFilterManagerLJIIIIZZ2 != null) {
            iAudioFilterManagerLJIIIIZZ2.setOriginEnable(z);
        }
        if (z2) {
            PluginProperty<Integer> pluginProperty = C0C07.LJIIIZ;
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            Integer numValueOf = Integer.valueOf(i);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
        }
        MusicPanel musicPanel = this.LIZLLL;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && (iAudioFilterManagerLJIIIIZZ = LJIIIIZZ()) != null) {
            LJIIIZ(iAudioFilterManagerLJIIIIZZ, music);
        }
    }

    public final void LJIIIZ(IAudioFilterManager iAudioFilterManager, KtvMusic ktvMusic) {
        C268450AXg c268450AXgLJIIIZ;
        if (C668970Q5s.LJIILLIIL().getEnableAutoTune()) {
            if (this.LJI) {
                c268450AXgLJIIIZ = ktvMusic.LJIIL();
            } else {
                c268450AXgLJIIIZ = ktvMusic.LJIIIZ();
            }
            if (c268450AXgLJIIIZ != null) {
                iAudioFilterManager.setVoiceTargetLufs(C668970Q5s.LJIILLIIL().getVoiceTarget());
                iAudioFilterManager.setVoiceAccompanyTargetLufs(C668970Q5s.LJIILLIIL().getMusicTarget());
                iAudioFilterManager.setVoiceAccompanySourceLufs((float) c268450AXgLJIIIZ.LIZLLL);
                iAudioFilterManager.setVoiceAccompanySourcePeak((float) c268450AXgLJIIIZ.LJ);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.bytedance.android.livesdk.ktvimpl.crossplatform.player.KtvMusicPlayer$bgmProgressListener$1] */
    public KtvMusicPlayer(InterfaceC645380PCz runContext, C0C8C c0c8c) {
        Intrinsics.checkNotNullParameter(runContext, "runContext");
        this.LIZ = runContext;
        this.LIZIZ = c0c8c;
        this.LIZJ = SetBgmFunctionType.MULTI_KTV;
        this.LJ = (Long) KtvSettingHelper.LJLJI.getValue();
        KtvContext.L1.getClass();
        this.LJI = com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LIZ(C269950AbG.LIZ(C0PWP.LJI()), true);
        this.LJIIIIZZ = new C0PD7(c0c8c);
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJIILIIL = compositeDisposable;
        this.LJIILJJIL = new AudioEffectProcessor.CallbackV2() { // from class: com.bytedance.android.livesdk.ktvimpl.crossplatform.player.KtvMusicPlayer$bgmProgressListener$1
            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor.Callback
            public final void onProgress(long j) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor.Callback
            public final void stop() {
                C0PAM.LIZ("KtvMusicPlayer", "stop");
                this.LIZ.LJIILIIL("live_core_stop_music_callback_source");
                UtilityKotlinExtentionsKt.LIZJ(this, AFLambdaS369S0000000_15.get$arr$(204));
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor.Callback
            public final void start() {
                C0PAM.LIZ("KtvMusicPlayer", "start");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(this.LIZ, 403));
                UtilityKotlinExtentionsKt.LIZJ(this, AFLambdaS369S0000000_15.get$arr$(203));
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor.CallbackV2
            public final void onError(int i, Exception exc) {
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS107S0201000_15(i, exc, this.LIZ, 2));
                UtilityKotlinExtentionsKt.LIZJ(this, AFLambdaS369S0000000_15.get$arr$(202));
            }
        };
        LJIIJ(runContext.LJIILJJIL().getValue());
        Disposable disposableSubscribe = runContext.LJIILJJIL().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 502), 219));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
    }

    public final void LJIIJJI(MusicPanel musicPanel, long j) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBGMMusicWithAllResource ;; song_id == ");
        sb.append(musicPanel.getMusic().LJIILIIL());
        sb.append(" startTime ");
        sb.append(j);
        C0PAM.LIZ("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
        boolean z = true;
        this.LJIIIZ = true;
        long musicId = musicPanel.getMusicId();
        int i = C0PD9.LIZ[musicPanel.getTrack().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        LJIILIIL("music_path_not_exist_source");
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119e40));
                        C0PRG.LJJIIZ(LinkMonitorData.BusinessSetBgmFailed, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "both of origin and accompaniment are empty")));
                        C0PQD.LJIILL(musicPanel, "both of origin and accompaniment are empty");
                        C0PAM.LIZ("KtvMusicPlayer", "both of origin and accompaniment are empty.");
                        C0PRG.LJJJJIZL(C0PRG.LIZIZ, musicId, "error");
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    IAudioFilterManager iAudioFilterManagerLJIIIIZZ = LJIIIIZZ();
                    if (iAudioFilterManagerLJIIIIZZ != null) {
                        iAudioFilterManagerLJIIIIZZ.setBGMMusic(C648540PPd.LIZIZ(musicPanel), null, j);
                    }
                    C0PRG.LJJJJIZL(C0PRG.LIZIZ, musicId, "set_bgm");
                }
                z = false;
            } else {
                IAudioFilterManager iAudioFilterManagerLJIIIIZZ2 = LJIIIIZZ();
                if (iAudioFilterManagerLJIIIIZZ2 != null) {
                    iAudioFilterManagerLJIIIIZZ2.setBGMMusic(C648540PPd.LIZJ(musicPanel), null, j);
                }
                C0PRG.LJJJJIZL(C0PRG.LIZIZ, musicId, "set_bgm");
            }
        } else {
            IAudioFilterManager iAudioFilterManagerLJIIIIZZ3 = LJIIIIZZ();
            if (iAudioFilterManagerLJIIIIZZ3 != null) {
                iAudioFilterManagerLJIIIIZZ3.setBGMMusic(C648540PPd.LIZIZ(musicPanel), C648540PPd.LIZJ(musicPanel), j);
            }
            z = this.LJI;
            C0PRG.LJJJJIZL(C0PRG.LIZIZ, musicId, "set_bgm");
        }
        LJI(z, false);
    }
}
