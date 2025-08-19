package X;

import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.meta.VidToken;
import com.ss.android.ugc.playerkit.radar.PlayFailed;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.13Se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20054913Se extends C20049813Qf {
    public InterfaceC20055013Sf c;
    public String d;
    public Map<String, Object> e;
    public String f;

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIIIIZZ() {
        return LJFF();
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIIJ() {
        return LJFF();
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJJJJJ() {
        return LJFF();
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJJJJLL() {
        Map<String, String> mapLJFF = LJFF();
        ((HashMap) mapLJFF).remove("vr_projection_model_type");
        return mapLJFF;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        final C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        player.LIZ(new VideoEngineCallback() { // from class: X.13Xg
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ String getEncryptedLocalTime() {
                return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
                VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onAVBadInterlaced(Map map) {
                VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferEnd(int i) {
                VideoEngineCallback.CC.$default$onBufferEnd(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferStart(int i, int i2, int i3) {
                VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCompletion(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onCompletion(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
                VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameDraw(int i, Map map) {
                VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onInfoIdChanged(int i) {
                VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onPlaybackStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepared(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRenderStart(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRenderStart(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onSARChanged(int i, int i2) {
                VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
                VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
                VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
            }

            public final boolean LIZIZ() {
                boolean z;
                String strLIZIZ = C20049913Qg.LIZIZ("header_url", this.b.e);
                DashPlayInfo dashPlayInfo = (DashPlayInfo) C20049913Qg.LIZ("header_dashinfo", this.b.e);
                boolean z2 = !TextUtils.isEmpty(strLIZIZ);
                if (dashPlayInfo != null && !TextUtils.isEmpty(dashPlayInfo.LJ)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z2 && z && PlayerSettingCenter.isEnableVidAutoRetry().booleanValue()) {
                    return true;
                }
                return false;
            }

            public final void LIZLLL() {
                C20054913Se c20054913Se = this.b;
                SimRadar.keyScan(c20054913Se.b, "EngineDataSourceHelper: replayWhenVidFailed", c20054913Se.c, player, c20054913Se.d);
                DashPlayInfo dashPlayInfo = (DashPlayInfo) C20049913Qg.LIZ("header_dashinfo", this.b.e);
                if (dashPlayInfo != null) {
                    dashPlayInfo.LJ = null;
                }
                String strLIZIZ = C20049913Qg.LIZIZ("header_url", this.b.e);
                try {
                    C20054913Se c20054913Se2 = this.b;
                    ((C20066913Wu) c20054913Se2.b).LJJLJLI(null, strLIZIZ, c20054913Se2.e);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.uti.EngineDataSourceHelper$1", "replayWhenVidFailed", "java/lang/Exception", ProfileManager.VERSION);
                    C20054913Se c20054913Se3 = this.b;
                    SimRadar.keyScan(c20054913Se3.b, "EngineDataSourceHelper: replayWhenVidFailed - Error", c20054913Se3.c, player, c20054913Se3.d);
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onError(Error error) {
                C20054913Se c20054913Se = this.b;
                SimRadar.keyScan(c20054913Se.b, "EngineDataSourceHelper: onError", c20054913Se.c, player, c20054913Se.d, error);
                if (LIZIZ()) {
                    LIZLLL();
                    return;
                }
                SimRadar.errorScan(this.b.b, "EngineDataSourceHelper: onError", new PlayFailed(error.toString()), new Object[0]);
                SimRadar.analyzer().getClass();
                C13XM.LIZIZ("PF-Error1");
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError() called with: error = [");
                    sb.append(error);
                    sb.append("]");
                    PlayerLog.LIZIZ("EngineDataSourceHelper", StringBuilderCache.release(sb));
                }
                this.b.b.LJJJ().LJIIIIZZ(error.code, error.internalCode, error, error.parameters);
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onVideoStatusException(int r9) {
                /*
                    r8 = this;
                    X.13Se r2 = r8.b
                    X.13Qd r4 = r2.b
                    r0 = 5
                    java.lang.Object[] r3 = new java.lang.Object[r0]
                    X.13Sf r0 = r2.c
                    r6 = 0
                    r3[r6] = r0
                    r1 = 1
                    X.13XJ r0 = r2
                    r3[r1] = r0
                    r1 = 2
                    java.lang.String r0 = r2.d
                    r3[r1] = r0
                    r2 = 3
                    java.lang.String r0 = "status"
                    r3[r2] = r0
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
                    r1 = 4
                    r3[r1] = r0
                    java.lang.String r7 = "EngineDataSourceHelper: onVideoStatusException"
                    com.ss.android.ugc.playerkit.radar.SimRadar.keyScan(r4, r7, r3)
                    boolean r0 = r8.LIZIZ()
                    if (r0 == 0) goto L31
                    r8.LIZLLL()
                    return
                L31:
                    r5 = 0
                    if (r9 == r2) goto L88
                    if (r9 == r1) goto L88
                    r0 = 20
                    if (r9 == r0) goto L88
                    r0 = 30
                    if (r9 == r0) goto L88
                    r0 = 40
                    if (r9 == r0) goto L85
                    r0 = 1000(0x3e8, float:1.401E-42)
                    if (r9 == r0) goto L88
                    r0 = 1002(0x3ea, float:1.404E-42)
                    if (r9 == r0) goto L85
                    r4 = r5
                L4b:
                    X.13Se r0 = r8.b
                    X.13Qd r3 = r0.b
                    com.ss.android.ugc.playerkit.radar.PlayFailed r2 = new com.ss.android.ugc.playerkit.radar.PlayFailed
                    if (r4 != 0) goto L83
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = ""
                    r1.append(r0)
                    r1.append(r9)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                L63:
                    r2.<init>(r0)
                    java.lang.Object[] r0 = new java.lang.Object[r6]
                    com.ss.android.ugc.playerkit.radar.SimRadar.errorScan(r3, r7, r2, r0)
                    X.13XM r0 = com.ss.android.ugc.playerkit.radar.SimRadar.analyzer()
                    r0.getClass()
                    java.lang.String r0 = "PF-Error2"
                    X.C13XM.LIZIZ(r0)
                    X.13Se r0 = r8.b
                    X.13Qd r0 = r0.b
                    com.ss.android.ugc.aweme.player.sdk.api.IPlayer$IPlayerListener r0 = r0.LJJJ()
                    r0.LJIIIIZZ(r9, r6, r4, r5)
                    return
                L83:
                    r0 = r4
                    goto L63
                L85:
                    java.lang.String r4 = "Video deleted, play failed."
                    goto L4b
                L88:
                    java.lang.String r4 = "Transcoding, play failed."
                    goto L4b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20068113Xg.onVideoStatusException(int):void");
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                C20054913Se c20054913Se = this.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append("*");
                sb.append(i2);
                c20054913Se.f = StringBuilderCache.release(sb);
            }
        });
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIL() {
        Map<String, String> mapLJFF = LJFF();
        Map<String, Object> map = this.e;
        if (map != null) {
            ((HashMap) mapLJFF).put("video_cache_size", String.valueOf(C20044713Og.LIZ().LJFF(map.get("key").toString()).LIZIZ()));
        }
        return mapLJFF;
    }

    public final Map<String, String> LJFF() {
        MetaInfo metaInfo;
        HashMap map = new HashMap();
        map.put("vr_projection_model_type", "0");
        map.put("is_from_cache", "0");
        map.put("video_resolution", this.f);
        Map<String, Object> map2 = this.e;
        if (map2 != null && (metaInfo = (MetaInfo) C20049913Qg.LIZ("meta_info", map2)) != null) {
            map.put("strategy_tokens", metaInfo.getStrategyTokens());
            map.put("video_meta", metaInfo.getMetaStr());
            VidToken vidToken = metaInfo.getVidToken();
            if (vidToken == null) {
                map.put("is_video_id", "0");
            } else if (!vidToken.isValid()) {
                map.put("is_video_id", GeckoXAdapter.INVALID_BUCKET_ID);
            } else {
                map.put("is_video_id", "-2");
            }
        }
        InterfaceC20055013Sf interfaceC20055013Sf = this.c;
        if (interfaceC20055013Sf != null) {
            interfaceC20055013Sf.LIZJ(map);
        }
        return map;
    }

    public C20054913Se(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
        this.f = "";
    }

    @Override // X.C20049813Qf, X.InterfaceC20049713Qe
    public final boolean LIZLLL(PlayerCommand playerCommand) {
        if (playerCommand == C13ST.e) {
            return true;
        }
        return false;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJLIIIJILLIZJL(boolean z) {
        C13XJ player = this.b.getPlayer();
        if (player != null && z && this.c != null) {
            InterfaceC20049613Qd interfaceC20049613Qd = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EngineDataSourceHelper: onBeforeReset: lastDataSourceHelper: ");
            sb.append(this.c);
            sb.append("; mPlayer: ");
            sb.append(player);
            sb.append("; sourceID: ");
            sb.append(this.d);
            SimRadar.keyScan(interfaceC20049613Qd, StringBuilderCache.release(sb), new Object[0]);
            this.c.LIZ(player);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    @Override // X.C20049813Qf, X.InterfaceC20049713Qe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T execCommand(com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand<T> r4) {
        /*
            r3 = this;
            X.13ST r0 = X.C13ST.e
            if (r4 != r0) goto L42
            X.13Qd r0 = r3.b
            X.13XJ r2 = r0.getPlayer()
            java.util.Map<java.lang.String, java.lang.Object> r1 = r3.e
            if (r1 == 0) goto L40
            if (r2 == 0) goto L40
            java.lang.String r0 = "header_dashinfo"
            java.lang.Object r0 = X.C20049913Qg.LIZ(r0, r1)
            if (r0 == 0) goto L29
            com.ss.ttvideoengine.Resolution r0 = r2.getCurrentResolution()
            com.ss.android.ugc.aweme.player.sdk.model.IResolution r0 = X.C20263514Ak.LIZIZ(r0)
            int r0 = r0.getResolutionInt()
        L24:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L29:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r3.e
            java.lang.String r1 = "header_resolution"
            java.lang.Object r0 = X.C20049913Qg.LIZ(r1, r0)
            if (r0 == 0) goto L40
            java.util.Map<java.lang.String, java.lang.Object> r0 = r3.e
            java.lang.Object r0 = X.C20049913Qg.LIZ(r1, r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            goto L24
        L40:
            r0 = 0
            goto L24
        L42:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20054913Se.execCommand(com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand):java.lang.Object");
    }
}
