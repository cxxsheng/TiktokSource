package X;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.simkit.api.ISimReporterListener;
import com.ss.android.ugc.aweme.simkit.impl.player.OnUIPlayListenerImpl;
import com.ss.android.ugc.aweme.simkit.impl.reporter.SdkSimReporterListener;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13aV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20078413aV implements InterfaceC1662260tFV {
    public ISimPlayer LIZ;
    public C20102813eR LIZIZ;
    public IPlayListener LIZJ;
    public OnUIPlayListenerImpl LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1662260tFV
    @Deprecated(message = "")
    public final ISimPlayer LLIIJLIL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1662260tFV
    public final void resume() {
        C20102813eR c20102813eR = this.LIZIZ;
        if (c20102813eR != null) {
            c20102813eR.resume();
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final InterfaceC1664750tJW getConfigSetter() {
        ISimPlayer.IConfigSetter configSetter;
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            configSetter = iSimPlayer.getConfigSetter();
        } else {
            configSetter = null;
        }
        return new C1690700tzN(configSetter);
    }

    @Override // X.InterfaceC1662260tFV
    public final InterfaceC1343810kxs getPlayState() {
        ISimPlayer.IPlayState playState;
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            playState = iSimPlayer.getPlayState();
        } else {
            playState = null;
        }
        return new C1324550kSo(playState);
    }

    @Override // X.InterfaceC1662260tFV
    public final InterfaceC20180213qv getVideoInfoProvider() {
        final ISimPlayer.IVideoInfoProvider videoInfoProvider;
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            videoInfoProvider = iSimPlayer.getVideoInfoProvider();
        } else {
            videoInfoProvider = null;
        }
        return new InterfaceC20180213qv(videoInfoProvider) { // from class: X.0txz
            public final ISimPlayer.IVideoInfoProvider LIZ;

            @Override // X.InterfaceC20180213qv
            public final void LJFF() {
                ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.LIZ;
                if (iVideoInfoProvider == null) {
                    return;
                }
                iVideoInfoProvider.LJFF();
            }

            @Override // X.InterfaceC20180213qv
            public final long getCurrentPosition() {
                ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.LIZ;
                if (iVideoInfoProvider == null) {
                    return 0L;
                }
                return iVideoInfoProvider.getCurrentPosition();
            }

            @Override // X.InterfaceC20180213qv
            public final IResolution getCurrentResolution() {
                ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.LIZ;
                if (iVideoInfoProvider == null) {
                    return null;
                }
                return iVideoInfoProvider.getCurrentResolution();
            }

            @Override // X.InterfaceC20180213qv
            public final long getDuration() {
                ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.LIZ;
                if (iVideoInfoProvider == null) {
                    return 0L;
                }
                return iVideoInfoProvider.getDuration();
            }

            @Override // X.InterfaceC20180213qv
            public final IPlayer.VideoInfo getVideoInfo() {
                ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.LIZ;
                if (iVideoInfoProvider == null) {
                    return null;
                }
                return iVideoInfoProvider.getVideoInfo();
            }

            @Override // X.InterfaceC20180213qv
            public final int getWatchedDuration() {
                ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.LIZ;
                if (iVideoInfoProvider == null) {
                    return 0;
                }
                return iVideoInfoProvider.getWatchedDuration();
            }

            {
                this.LIZ = videoInfoProvider;
            }

            @Override // X.InterfaceC20180213qv
            public final Bitmap LJIIJ(float f) {
                ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.LIZ;
                if (iVideoInfoProvider == null) {
                    return null;
                }
                return iVideoInfoProvider.LJIIJ(f);
            }
        };
    }

    @Override // X.InterfaceC1662260tFV
    public final void pause() {
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            iSimPlayer.pause();
        }
        C20102813eR c20102813eR = this.LIZIZ;
        if (c20102813eR != null) {
            c20102813eR.pause();
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void stop() {
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            iSimPlayer.stop();
        }
        C20102813eR c20102813eR = this.LIZIZ;
        if (c20102813eR != null) {
            c20102813eR.stop();
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final boolean LJII() {
        ISimPlayer iSimPlayer;
        if (!this.LJ && ((iSimPlayer = this.LIZ) == null || !iSimPlayer.hasReleased())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1662260tFV
    public final void release() {
        OnUIPlayListenerImpl onUIPlayListenerImpl;
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            iSimPlayer.setOnUIPlayListener(null);
        }
        if (PlayerSettingCenter.getClearListenerWhenPlayerImplRelease() && (onUIPlayListenerImpl = this.LIZLLL) != null) {
            ((CopyOnWriteArrayList) onUIPlayListenerImpl.d).clear();
        }
        this.LIZLLL = null;
        ISimPlayer iSimPlayer2 = this.LIZ;
        if (iSimPlayer2 != null) {
            iSimPlayer2.release();
        }
        C20102813eR c20102813eR = this.LIZIZ;
        if (c20102813eR != null) {
            c20102813eR.release();
        }
        this.LIZIZ = null;
        this.LIZ = null;
        this.LJ = true;
    }

    @Override // X.InterfaceC1662260tFV
    public final void seek(float f) {
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            iSimPlayer.seek(f);
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void setLoop(boolean z) {
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            iSimPlayer.setLoop(z);
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void setRadioModeEnable(boolean z) {
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            iSimPlayer.setRadioModeEnable(z);
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void setSpeed(float f) {
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            iSimPlayer.setSpeed(f);
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void LIZIZ(InterfaceC20091213cZ host) {
        Intrinsics.checkNotNullParameter(host, "host");
        C20102813eR c20102813eR = this.LIZIZ;
        if (c20102813eR != null) {
            c20102813eR.LIZIZ(host);
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void LJ(InterfaceC20091213cZ host) {
        Intrinsics.checkNotNullParameter(host, "host");
        C20102813eR c20102813eR = this.LIZIZ;
        if (c20102813eR != null) {
            c20102813eR.LJ(host);
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void LJIIIZ(IPlayListener iPlayListener) {
        this.LIZJ = iPlayListener;
        OnUIPlayListenerImpl onUIPlayListenerImpl = this.LIZLLL;
        if (onUIPlayListenerImpl != null) {
            onUIPlayListenerImpl.c = iPlayListener;
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void LJIIJ(InterfaceC20076613aD playerRequest) {
        Intrinsics.checkNotNullParameter(playerRequest, "playerRequest");
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            iSimPlayer.prepareNext(C13ZU.LIZ(playerRequest, null));
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void stop(String sourceId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            iSimPlayer.stop();
        }
        C20102813eR c20102813eR = this.LIZIZ;
        if (c20102813eR != null) {
            c20102813eR.stop();
        }
        OnUIPlayListenerImpl onUIPlayListenerImpl = this.LIZLLL;
        if (onUIPlayListenerImpl != null) {
            onUIPlayListenerImpl.i = false;
            onUIPlayListenerImpl.j = sourceId;
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void LIZLLL(InterfaceC20091213cZ host) {
        String simpleName;
        Intrinsics.checkNotNullParameter(host, "host");
        Object[] objArr = new Object[2];
        FrameLayout playViewContainer = host.getPlayViewContainer();
        if (playViewContainer != null) {
            simpleName = playViewContainer.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        objArr[0] = simpleName;
        objArr[1] = host.getSurface();
        SimRadar.keyScan("PlayerImpl", "attach", objArr);
        C20102813eR c20102813eR = this.LIZIZ;
        if (c20102813eR != null) {
            c20102813eR.LIZLLL(host);
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void LJFF(List<? extends InterfaceC20076613aD> playList) {
        Intrinsics.checkNotNullParameter(playList, "playList");
        SimRadar.keyScan("PlayerImpl", "appendPlayList", "size", Integer.valueOf(playList.size()));
        C20102813eR c20102813eR = this.LIZIZ;
        if (c20102813eR != null) {
            c20102813eR.LJFF(playList);
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void LIZ(InterfaceC20076613aD playRequest) {
        Intrinsics.checkNotNullParameter(playRequest, "playRequest");
        SimRadar.keyScan("PlayerImpl", "play", playRequest.LIZIZ(), playRequest.getKey());
        if (this.LIZLLL != null) {
            String key = playRequest.getKey();
            HashMap<String, Object> mapLJFF = playRequest.LJFF();
            if (key != null && mapLJFF != null && !mapLJFF.isEmpty()) {
                OnUIPlayListenerImpl.l.put(key, mapLJFF);
            }
        }
        C20102813eR c20102813eR = this.LIZIZ;
        if (c20102813eR != null) {
            c20102813eR.LIZ(playRequest);
        }
        C13ZW c13zwLJ = playRequest.LJ();
        if (c13zwLJ != null && c13zwLJ.LJJIJL) {
            ((C1690700tzN) getConfigSetter()).mute();
        }
    }

    @Override // X.InterfaceC1662260tFV
    public final void LJIIIIZZ(final C1661930tEy c1661930tEy) {
        ISimPlayer.IConfigSetter configSetter;
        ISimPlayer.IConfigSetter configSetter2;
        if (PlayerSettingCenter.isFixPlayerReportTwice().booleanValue()) {
            OnUIPlayListenerImpl onUIPlayListenerImpl = this.LIZLLL;
            if (onUIPlayListenerImpl != null) {
                onUIPlayListenerImpl.e = new ISimReporterListener(c1661930tEy) { // from class: X.13ax
                    public final SdkSimReporterListener LIZ = new SdkSimReporterListener();
                    public final ISimReporterListener LIZIZ;

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ boolean canUseSimReport() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportPlayFailed(int i, String str) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportPlayResponse(String str) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportPlayStop(String str) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportPreparePlay(String str) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportRenderFirstFrame(String str) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportVideoBuffering(String str, boolean z) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final boolean canUseSimReportVideoPlayBuffering() {
                        if (this.LIZ.LIZ()) {
                            return false;
                        }
                        return this.LIZIZ.canUseSimReportVideoPlayBuffering();
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final boolean canUseSimReportVideoPlayEnd() {
                        if (this.LIZ.LIZ()) {
                            return false;
                        }
                        return this.LIZIZ.canUseSimReportVideoPlayEnd();
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final boolean canUseSimReportVideoPlayFailed() {
                        if (this.LIZ.LIZ()) {
                            return false;
                        }
                        return this.LIZIZ.canUseSimReportVideoPlayFailed();
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final boolean canUseSimReportVideoPlayQuality() {
                        if (this.LIZ.LIZ()) {
                            return false;
                        }
                        return this.LIZIZ.canUseSimReportVideoPlayQuality();
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final boolean canUseSimReportVideoPlayRequest() {
                        if (this.LIZ.LIZ()) {
                            return false;
                        }
                        return this.LIZIZ.canUseSimReportVideoPlayRequest();
                    }

                    {
                        this.LIZIZ = c1661930tEy;
                    }
                };
            }
            if (C01VX.LIZ().getConfig().getSimPlayerConfig().perfEventEnabled() || C01VX.LIZ().getConfig().getSimPlayerConfig().perfEventEnabledInPlayRequest()) {
                ISimPlayer iSimPlayer = this.LIZ;
                if (iSimPlayer != null && (configSetter2 = iSimPlayer.getConfigSetter()) != null) {
                    configSetter2.setSdkReporterInfoFetcher(new C13SF());
                }
                ISimPlayer iSimPlayer2 = this.LIZ;
                if (iSimPlayer2 != null && (configSetter = iSimPlayer2.getConfigSetter()) != null) {
                    configSetter.setSdkReporterListener(new SdkSimReporterListener(c1661930tEy) { // from class: X.13aU
                        public final ISimReporterListener c;

                        {
                            this.c = c1661930tEy;
                        }

                        @Override // com.ss.android.ugc.aweme.simkit.impl.reporter.SdkSimReporterListener, X.InterfaceC1689710txm
                        public final HashMap<String, Object> onReportPlayResponse(String str) {
                            HashMap<String, Object> map = new HashMap<>();
                            HashMap<String, Object> mapOnReportPlayResponse = this.c.onReportPlayResponse(str);
                            if (mapOnReportPlayResponse != null) {
                                map.putAll(mapOnReportPlayResponse);
                            }
                            return map;
                        }

                        @Override // com.ss.android.ugc.aweme.simkit.impl.reporter.SdkSimReporterListener, X.InterfaceC1689710txm
                        public final HashMap<String, Object> onReportPreparePlay(String str) {
                            HashMap<String, Object> map = new HashMap<>();
                            HashMap<String, Object> mapOnReportPreparePlay = this.c.onReportPreparePlay(str);
                            if (mapOnReportPreparePlay != null) {
                                map.putAll(mapOnReportPreparePlay);
                            }
                            return map;
                        }

                        @Override // com.ss.android.ugc.aweme.simkit.impl.reporter.SdkSimReporterListener, X.InterfaceC1689710txm
                        public final HashMap<String, Object> LJJIJIIJIL(String str, JSONObject jSONObject) {
                            HashMap<String, Object> map = new HashMap<>();
                            HashMap<String, Object> mapOnReportPlayStop = this.c.onReportPlayStop(str);
                            if (mapOnReportPlayStop != null) {
                                map.putAll(mapOnReportPlayStop);
                            }
                            return map;
                        }

                        @Override // com.ss.android.ugc.aweme.simkit.impl.reporter.SdkSimReporterListener, X.InterfaceC1689710txm
                        public final HashMap<String, Object> LJJJI(String str, boolean z) {
                            HashMap<String, Object> map = new HashMap<>();
                            HashMap<String, Object> mapOnReportRenderFirstFrame = this.c.onReportRenderFirstFrame(str);
                            if (mapOnReportRenderFirstFrame != null) {
                                map.putAll(mapOnReportRenderFirstFrame);
                            }
                            return map;
                        }

                        @Override // com.ss.android.ugc.aweme.simkit.impl.reporter.SdkSimReporterListener, X.InterfaceC1689710txm
                        public final HashMap onReportPlayFailed(int i, String str) {
                            HashMap map = new HashMap();
                            HashMap mapOnReportPlayFailed = this.c.onReportPlayFailed(i, str);
                            if (mapOnReportPlayFailed != null) {
                                map.putAll(mapOnReportPlayFailed);
                            }
                            return map;
                        }

                        @Override // com.ss.android.ugc.aweme.simkit.impl.reporter.SdkSimReporterListener, X.InterfaceC1689710txm
                        public final HashMap<String, Object> onReportVideoBuffering(String str, boolean z) {
                            HashMap<String, Object> map = new HashMap<>();
                            HashMap<String, Object> mapOnReportVideoBuffering = this.c.onReportVideoBuffering(str, z);
                            if (mapOnReportVideoBuffering != null) {
                                map.putAll(mapOnReportVideoBuffering);
                            }
                            return map;
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        OnUIPlayListenerImpl onUIPlayListenerImpl2 = this.LIZLLL;
        if (onUIPlayListenerImpl2 == null) {
            return;
        }
        onUIPlayListenerImpl2.e = c1661930tEy;
    }

    public C20078413aV(C1675980tbd playerParams) {
        ISimPlayer.IConfigSetter configSetter;
        ISimPlayer.IConfigSetter configSetter2;
        Intrinsics.checkNotNullParameter(playerParams, "playerParams");
        ISimPlayerService iSimPlayerService = ISimPlayerService.Companion.get();
        playerParams.getClass();
        this.LIZ = iSimPlayerService.createSimPlayerFromBuilder(false, playerParams.LIZ);
        OnUIPlayListenerImpl onUIPlayListenerImpl = new OnUIPlayListenerImpl(this.LIZJ, this.LIZ, this);
        this.LIZLLL = onUIPlayListenerImpl;
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            iSimPlayer.setOnUIPlayListener(onUIPlayListenerImpl);
        }
        ISimPlayer iSimPlayer2 = this.LIZ;
        if (iSimPlayer2 != null) {
            iSimPlayer2.setMonitor(C20059413Tx.LJII());
        }
        if (C01VX.LIZ().getConfig().getSimPlayerConfig().perfEventEnabled() || C01VX.LIZ().getConfig().getSimPlayerConfig().perfEventEnabledInPlayRequest()) {
            ISimPlayer iSimPlayer3 = this.LIZ;
            if (iSimPlayer3 != null && (configSetter2 = iSimPlayer3.getConfigSetter()) != null) {
                configSetter2.setSdkReporterInfoFetcher(new C13SF());
            }
            ISimPlayer iSimPlayer4 = this.LIZ;
            if (iSimPlayer4 != null && (configSetter = iSimPlayer4.getConfigSetter()) != null) {
                configSetter.setSdkReporterListener(new SdkSimReporterListener());
            }
        }
        this.LIZIZ = new C20102813eR(playerParams, this.LIZ, this.LIZLLL);
    }

    @Override // X.InterfaceC1662260tFV
    public final void LJI(String sceneID, List<? extends InterfaceC20076613aD> playList) {
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(playList, "playList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayList: ");
        sb.append(playList.size());
        StringBuilderCache.release(sb);
        SimRadar.keyScan("PlayerImpl", "setPlayList", "sceneID", sceneID, "size", Integer.valueOf(playList.size()));
        C20102813eR c20102813eR = this.LIZIZ;
        if (c20102813eR != null) {
            c20102813eR.LJI(sceneID, playList);
        }
    }
}
