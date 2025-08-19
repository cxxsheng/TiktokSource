package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicInterval;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655440PgZ extends BaseOrderSongViewModel {
    public static final /* synthetic */ int T = 0;
    public boolean P;
    public TTVideoEngine Q;
    public MusicPanel R;
    public String S;

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel
    public final int al1() {
        return 1;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void initData() {
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel
    public final void ll1(int i) {
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final String ej() {
        return this.S;
    }

    @Override // X.InterfaceC655010Pfs
    public final ModeType n41() {
        return ModeType.MUSIC_EFFECT;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void U4() {
        TTVideoEngine tTVideoEngine = this.Q;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void A8() {
        this.P = true;
        TTVideoEngine tTVideoEngine = this.Q;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void Pe() {
        this.P = false;
        TTVideoEngine tTVideoEngine = this.Q;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void onDialogDismiss() {
        TTVideoEngine tTVideoEngine = this.Q;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
            tTVideoEngine.release();
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void Xj0() {
        ((ArrayList) this.w).clear();
        ((ArrayList) this.v).clear();
        this.R = null;
        TTVideoEngine tTVideoEngine = this.Q;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
        }
        TTVideoEngine tTVideoEngine2 = this.Q;
        if (tTVideoEngine2 != null) {
            tTVideoEngine2.release();
        }
        this.Q = null;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void Jw() {
        ArrayList arrayList;
        List<MusicPanel> listCD;
        super.Jw();
        if (this.P) {
            InterfaceC655600Pgp interfaceC655600Pgp = this.b;
            if (interfaceC655600Pgp != null && (listCD = interfaceC655600Pgp.cD()) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listCD, 10));
                for (MusicPanel musicPanel : listCD) {
                    MusicPanel musicPanel2 = this.R;
                    int i = 100;
                    if (musicPanel2 != null && musicPanel.getMusicId() == musicPanel2.getMusicId()) {
                        MusicPanel musicPanel3 = this.R;
                        if (musicPanel3 != null) {
                            i = musicPanel3.LJIIJ;
                        }
                        musicPanel.LJIIJ = i;
                    } else {
                        musicPanel.LJIIJ = 100;
                    }
                    arrayList.add(musicPanel);
                }
            } else {
                arrayList = null;
            }
            InterfaceC655600Pgp interfaceC655600Pgp2 = this.b;
            if (interfaceC655600Pgp2 != null) {
                interfaceC655600Pgp2.in(arrayList);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void BY(String requiredSongInfo) {
        Intrinsics.checkNotNullParameter(requiredSongInfo, "requiredSongInfo");
        this.S = requiredSongInfo;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel
    public final String cl1(int i) {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e6b);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void Vc(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        super.Vc(musicPanel);
        MusicPanel musicPanel2 = this.R;
        int i = 100;
        if (musicPanel2 != null && musicPanel.getMusicId() == musicPanel2.getMusicId()) {
            MusicPanel musicPanel3 = this.R;
            if (musicPanel3 != null) {
                i = musicPanel3.LJIIJ;
            }
            musicPanel.LJIIJ = i;
            return;
        }
        musicPanel.LJIIJ = 100;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel
    public final void nl1(MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        String songId = String.valueOf(panel.getMusic().getId());
        Intrinsics.checkNotNullParameter(songId, "songId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("song_id", songId);
        linkedHashMap.put("enter_from", "music_effect");
        KtvLoggerHelper.LJJII(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_interact_music_select_use_click", linkedHashMap, IRoom.class);
        long id = panel.getMusic().getId();
        String extraJson = panel.getMusic().getExtraJson();
        String str = "";
        if (extraJson == null) {
            extraJson = "";
        }
        String fullTrackLocalPath = panel.getFullTrackLocalPath();
        String accompanimentTrackLocalPath = panel.getAccompanimentTrackLocalPath();
        String midiLocalPath = panel.getMidiLocalPath();
        String lrcLocalPath = panel.getLrcLocalPath();
        int iLJIILL = panel.getMusic().LJIILL();
        String strLJIJ = panel.getMusic().LJIJ();
        if (strLJIJ != null) {
            str = strLJIJ;
        }
        RxBus.LIZJ().LIZ(new C655460Pgb(iLJIILL, id, extraJson, fullTrackLocalPath, accompanimentTrackLocalPath, midiLocalPath, lrcLocalPath, str));
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void jT(Context context, MusicPanel musicPanel) {
        KtvMusic music;
        String str;
        MusicPanel musicPanel2;
        KtvMusic music2;
        KtvMusic music3;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        if (this.Q == null) {
            TTVideoEngine tTVideoEngine = new TTVideoEngine(context, 0);
            tTVideoEngine.setIntOption(4, 2);
            tTVideoEngine.setIntOption(7, 0);
            tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
            tTVideoEngine.setIntOption(21, 1);
            tTVideoEngine.setIntOption(602, 300);
            tTVideoEngine.setIntOption(17, 0);
            tTVideoEngine.setRadioMode(true);
            tTVideoEngine.setVideoEngineCallback(new C0QYN() { // from class: X.0Ph0
                @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
                public final void onCompletion(TTVideoEngine tTVideoEngine2) {
                    ALogger.d("EffectMusicSelectViewModel", "onCompletion");
                }

                @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
                public final void onPrepare(TTVideoEngine tTVideoEngine2) {
                    ALogger.d("EffectMusicSelectViewModel", "onPrepare");
                }

                @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
                public final void onError(Error error) {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError:");
                    String str3 = null;
                    if (error != null) {
                        numValueOf = Integer.valueOf(error.code);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append('/');
                    if (error != null) {
                        str3 = error.description;
                    }
                    sb.append(str3);
                    ALogger.d("EffectMusicSelectViewModel", StringBuilderCache.release(sb));
                }

                @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
                public final void onPrepared(TTVideoEngine tTVideoEngine2) {
                    Integer numValueOf;
                    KtvMusic music4;
                    List<MusicInterval> listLJIIZILJ;
                    MusicInterval musicInterval;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPrepared: Duration:");
                    if (tTVideoEngine2 != null) {
                        numValueOf = Integer.valueOf(tTVideoEngine2.getDuration());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    ALogger.d("EffectMusicSelectViewModel", StringBuilderCache.release(sb));
                    MusicPanel musicPanel3 = this.a.R;
                    if (musicPanel3 != null && (music4 = musicPanel3.getMusic()) != null && (listLJIIZILJ = music4.LJIIZILJ()) != null && (musicInterval = (MusicInterval) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIZILJ)) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Climax Info -> startMs:");
                        sb2.append(musicInterval.getStartMs());
                        sb2.append(" durationMs:");
                        sb2.append(musicInterval.c);
                        ALogger.d("EffectMusicSelectViewModel", StringBuilderCache.release(sb2));
                        if (tTVideoEngine2 != null) {
                            tTVideoEngine2.seekTo((int) musicInterval.getStartMs(), null);
                        }
                    }
                }

                @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
                public final void onLoadStateChanged(TTVideoEngine tTVideoEngine2, int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadStateChanged loadState:");
                    sb.append(i);
                    sb.append(' ');
                    ALogger.d("EffectMusicSelectViewModel", StringBuilderCache.release(sb));
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
                @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onPlaybackStateChanged(com.ss.ttvideoengine.TTVideoEngine r3, int r4) {
                    /*
                        r2 = this;
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "onPlaybackStateChanged playbackState : "
                        r1.append(r0)
                        r1.append(r4)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "EffectMusicSelectViewModel"
                        com.bytedance.android.live.core.log.ALogger.d(r0, r1)
                        if (r4 == 0) goto L38
                        r0 = 2
                        if (r4 == r0) goto L2d
                        r0 = 3
                        if (r4 == r0) goto L38
                        X.0PgZ r0 = r2.a
                        com.bytedance.android.livesdk.message.model.MusicPanel r1 = r0.R
                        if (r1 == 0) goto L27
                        r0 = 200(0xc8, float:2.8E-43)
                        r1.LJIIJ = r0
                    L27:
                        X.0PgZ r0 = r2.a
                        r0.Jw()
                        return
                    L2d:
                        X.0PgZ r0 = r2.a
                        com.bytedance.android.livesdk.message.model.MusicPanel r1 = r0.R
                        if (r1 == 0) goto L27
                        r0 = 300(0x12c, float:4.2E-43)
                        r1.LJIIJ = r0
                        goto L27
                    L38:
                        X.0PgZ r0 = r2.a
                        com.bytedance.android.livesdk.message.model.MusicPanel r1 = r0.R
                        if (r1 == 0) goto L27
                        r0 = 100
                        r1.LJIIJ = r0
                        goto L27
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C655710Ph0.onPlaybackStateChanged(com.ss.ttvideoengine.TTVideoEngine, int):void");
                }

                @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
                public final void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine2, int i) {
                    KtvMusic music4;
                    List<MusicInterval> listLJIIZILJ;
                    MusicInterval musicInterval;
                    Integer numValueOf;
                    MusicPanel musicPanel3 = this.a.R;
                    if (musicPanel3 != null && (music4 = musicPanel3.getMusic()) != null && (listLJIIZILJ = music4.LJIIZILJ()) != null && (musicInterval = (MusicInterval) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIZILJ)) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onCurrentPlaybackTimeUpdate duration:");
                        if (tTVideoEngine2 != null) {
                            numValueOf = Integer.valueOf(tTVideoEngine2.getDuration());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" currentPlaybackTime:");
                        sb.append(i);
                        sb.append(" playLength from ");
                        sb.append(musicInterval.getStartMs());
                        sb.append(" to ");
                        sb.append(musicInterval.getStartMs() + musicInterval.c);
                        ALogger.d("EffectMusicSelectViewModel", StringBuilderCache.release(sb));
                        long j = i;
                        if (j >= musicInterval.getStartMs() + musicInterval.c) {
                            if (tTVideoEngine2 != null) {
                                tTVideoEngine2.stop();
                            }
                        } else {
                            if (j >= musicInterval.getStartMs() || tTVideoEngine2 == null) {
                                return;
                            }
                            tTVideoEngine2.seekTo((int) musicInterval.getStartMs(), null);
                        }
                    }
                }
            });
            this.Q = tTVideoEngine;
        }
        MusicPanel musicPanel3 = this.R;
        Long lValueOf = null;
        if (musicPanel3 == null) {
            MusicPanel musicPanelLIZ = MusicPanel.LIZ(musicPanel);
            this.R = musicPanelLIZ;
            musicPanelLIZ.LJIIJ = CameraPositionSearchWaitTime.DEFAULT;
            TTVideoEngine tTVideoEngine2 = this.Q;
            if (tTVideoEngine2 != null) {
                C268450AXg c268450AXgLJIIL = musicPanel.getMusic().LJIIL();
                if (c268450AXgLJIIL != null) {
                    str2 = c268450AXgLJIIL.LIZ;
                } else {
                    str2 = null;
                }
                tTVideoEngine2.setDirectURL(str2);
            }
            TTVideoEngine tTVideoEngine3 = this.Q;
            if (tTVideoEngine3 != null) {
                tTVideoEngine3.play();
            }
            MusicPanel musicPanel4 = this.R;
            if (musicPanel4 != null && (music3 = musicPanel4.getMusic()) != null) {
                lValueOf = Long.valueOf(music3.getId());
            }
            KtvLoggerHelper.LJJIL("trail", String.valueOf(lValueOf));
        } else if (musicPanel3.getMusicId() == musicPanel.getMusicId()) {
            TTVideoEngine tTVideoEngine4 = this.Q;
            if (tTVideoEngine4 != null && tTVideoEngine4.isStarted() && (musicPanel2 = this.R) != null && musicPanel2.LJIIJ == 200) {
                musicPanel2.LJIIJ = 300;
                TTVideoEngine tTVideoEngine5 = this.Q;
                if (tTVideoEngine5 != null) {
                    tTVideoEngine5.pause();
                }
                MusicPanel musicPanel5 = this.R;
                if (musicPanel5 != null && (music2 = musicPanel5.getMusic()) != null) {
                    lValueOf = Long.valueOf(music2.getId());
                }
                KtvLoggerHelper.LJJIL("pause", String.valueOf(lValueOf));
            } else {
                MusicPanel musicPanel6 = this.R;
                if (musicPanel6 != null) {
                    musicPanel6.LJIIJ = CameraPositionSearchWaitTime.DEFAULT;
                }
                TTVideoEngine tTVideoEngine6 = this.Q;
                if (tTVideoEngine6 != null) {
                    tTVideoEngine6.play();
                }
            }
        } else {
            MusicPanel musicPanel7 = this.R;
            if (musicPanel7 != null) {
                musicPanel7.LJIIJ = 100;
            }
            MusicPanel musicPanelLIZ2 = MusicPanel.LIZ(musicPanel);
            this.R = musicPanelLIZ2;
            musicPanelLIZ2.LJIIJ = CameraPositionSearchWaitTime.DEFAULT;
            TTVideoEngine tTVideoEngine7 = this.Q;
            if (tTVideoEngine7 != null) {
                tTVideoEngine7.stop();
            }
            TTVideoEngine tTVideoEngine8 = this.Q;
            if (tTVideoEngine8 != null) {
                C268450AXg c268450AXgLJIIL2 = musicPanel.getMusic().LJIIL();
                if (c268450AXgLJIIL2 != null) {
                    str = c268450AXgLJIIL2.LIZ;
                } else {
                    str = null;
                }
                tTVideoEngine8.setDirectURL(str);
            }
            TTVideoEngine tTVideoEngine9 = this.Q;
            if (tTVideoEngine9 != null) {
                tTVideoEngine9.play();
            }
            MusicPanel musicPanel8 = this.R;
            if (musicPanel8 != null && (music = musicPanel8.getMusic()) != null) {
                lValueOf = Long.valueOf(music.getId());
            }
            KtvLoggerHelper.LJJIL("trail", String.valueOf(lValueOf));
        }
        Jw();
    }

    public C655440PgZ(InterfaceC271390Ada interfaceC271390Ada, InterfaceC655600Pgp interfaceC655600Pgp, C0PS0 c0ps0) {
        super(interfaceC271390Ada, interfaceC655600Pgp, c0ps0);
        this.S = "";
    }
}
