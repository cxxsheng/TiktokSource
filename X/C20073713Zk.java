package X;

import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import com.ss.android.ugc.aweme.player.ab.PlayerTypeAbConfig;
import com.ss.android.ugc.aweme.player.framework.DataSource;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.IVideoBusiness;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.PrepareConfig;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.video.model.PlayActionType;
import com.ss.android.ugc.aweme.video.model.PlayConfig;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootDisablePlayerRecreateV2Exp;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootPlayResumeNeverPrepareExp;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootPlayerCallbackPriorExperiment;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.SimBUConfig;
import com.ss.android.ugc.playerkit.exp.model.SimBUContainerConfig;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.trace.TraceDumpManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IALog;
import com.ss.ugc.aweme.BitrateAudioStruct;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20073713Zk implements IPlayerManager {
    public static boolean LJFF = true;
    public static final C788030Uow LJI = new LruCache<String, C20097513da>() { // from class: X.0Uow
        @Override // android.util.LruCache
        public final /* bridge */ /* synthetic */ int sizeOf(String str, C20097513da c20097513da) {
            return 1;
        }
    };
    public final ISimPlayer LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;
    public final C20074013Zn LIZLLL;
    public IPlayerManager.PlayHost LJ;

    public final /* synthetic */ String LJIJJLI(Video video, boolean z, String str, boolean z2) {
        return C20073813Zl.LIZ(this, video, z, str, false, "", z2, -1, -1);
    }

    public final /* synthetic */ String LJJ(Video video, boolean z, String str) {
        return C20073813Zl.LIZIZ(this, video, z, str);
    }

    public final /* synthetic */ String LJJI(Video video, int i, String str, String str2, boolean z) {
        return C20073813Zl.LIZLLL(this, video, i, str, str2, z);
    }

    public final /* synthetic */ String LJJIII(Video video, int i) {
        return C20073813Zl.LJ(this, video, i);
    }

    public final /* synthetic */ String LJJIIJ(Video video, OnUIPlayListener onUIPlayListener, int i, String str) {
        return C20073813Zl.LJIIIIZZ(this, video, onUIPlayListener, i, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJLLI(Video video, OnUIPlayListener onUIPlayListener, int i, String str, String str2) {
        return C20073813Zl.LJFF(this, video, onUIPlayListener, i, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJLLJ(Video video, OnUIPlayListener onUIPlayListener, int i, String str, boolean z, String str2, boolean z2, boolean z3, int i2, int i3) {
        return C20073813Zl.LJII(this, video, onUIPlayListener, i, str, z, str2, z2, z3, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJLZ(Video video, OnUIPlayListener onUIPlayListener, int i, String str, String str2, boolean z) {
        return C20073813Zl.LJI(this, video, onUIPlayListener, i, str, str2, z);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJZI(Video video, int i, boolean z, String str, String str2, boolean z2) {
        return C20073813Zl.LIZJ(this, video, i, z, str, str2, z2);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void init() {
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean isPrepared() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final IPlayerManager.PlayHost LJZ() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final ISimPlayer LLIIJLIL() {
        return this.LIZ;
    }

    public C20073713Zk() {
        this("default");
    }

    public static boolean LJII() {
        return C687002fR.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIIIZ() {
        LJIJI(false);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJJI() {
        this.LIZ.reset();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJJL() {
        this.LIZLLL.LIZ(true);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LL() {
        this.LIZLLL.LIZ(false);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final OnUIPlayListener getOnUIPlayListener() {
        return this.LIZ.getOnUIPlayListener();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final IResolution[] LIZ() {
        return this.LIZ.getVideoInfoProvider().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final float LIZJ() {
        return this.LIZ.getVideoInfoProvider().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean LIZLLL() {
        return this.LIZ.getVideoInfoProvider().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJFF() {
        this.LIZ.getConfigSetter().mute();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIIL() {
        return this.LIZ.getVideoInfoProvider().LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIILL() {
        return this.LIZ.getVideoInfoProvider().LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIILLIIL() {
        return this.LIZ.getVideoInfoProvider().LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIIZILJ() {
        return this.LIZ.getVideoInfoProvider().LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIJJ() {
        this.LIZ.getVideoInfoProvider().LJFF();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final SimVideoUrlModel LJJII() {
        return ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJLJ() {
        this.LIZ.getConfigSetter().unmute();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LLFII() {
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            iSimPlayer.configGaussianParams(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final float getBitrate() {
        return this.LIZ.getVideoInfoProvider().getBitrate();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider, X.InterfaceC1690710tzO
    public final long getCurrentPosition() {
        return this.LIZ.getVideoInfoProvider().getCurrentPosition();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final IResolution getCurrentResolution() {
        return this.LIZ.getVideoInfoProvider().getCurrentResolution();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final long getDuration() {
        return this.LIZ.getVideoInfoProvider().getDuration();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final PlayerConfig.Type getPlayerType() {
        return ISimPlayerService.CC.get().getPlayerType();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int getVideoHeight() {
        return this.LIZ.getVideoInfoProvider().getHeight();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final IPlayer.VideoInfo getVideoInfo() {
        return this.LIZ.getVideoInfoProvider().getVideoInfo();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int getVideoWidth() {
        return this.LIZ.getVideoInfoProvider().getWidth();
    }

    @Override // X.InterfaceC1690710tzO
    public final long getWatchedDuration() {
        return this.LIZ.getVideoInfoProvider().getWatchedDuration();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean isMute() {
        return this.LIZ.getVideoInfoProvider().isMute();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean isPlaying() {
        return this.LIZ.getPlayState().isPlaying();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void release() {
        this.LIZ.reset();
        this.LIZ.release();
        this.LIZLLL.LIZ = 1;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void startSamplePlayProgress() {
        this.LIZ.getVideoInfoProvider().startSamplePlayProgress();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void stopSamplePlayProgress() {
        this.LIZ.getVideoInfoProvider().stopSamplePlayProgress();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIILJJIL() {
        return ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.mPlayer.LJIILJJIL();
    }

    public final void LJIJ() {
        long currentPosition = getCurrentPosition();
        SimVideoUrlModel simVideoUrlModel = ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LIZLLL;
        if (!this.LIZIZ && simVideoUrlModel != null && !TextUtils.isEmpty(simVideoUrlModel.getSourceId()) && currentPosition >= 0) {
            C788030Uow c788030Uow = LJI;
            C20097513da c20097513da = c788030Uow.get(simVideoUrlModel.getSourceId());
            if (c20097513da == null) {
                c20097513da = new C20097513da();
            }
            c20097513da.LIZ = currentPosition;
            LJIILJJIL();
            c788030Uow.put(simVideoUrlModel.getSourceId(), c20097513da);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void resumePlay() {
        String sourceId;
        if (C682602ej.LIZ("resumePlay")) {
            return;
        }
        if (LJII()) {
            IALog iALogLIZ = C20059413Tx.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resumePlay aid:");
            if (((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LIZLLL != null) {
                sourceId = ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LIZLLL.getSourceId();
            } else {
                sourceId = "null";
            }
            sb.append(sourceId);
            sb.append(Log.getStackTraceString(new Throwable()));
            iALogLIZ.e("PlayerManagerImplA", StringBuilderCache.release(sb));
        }
        this.LIZ.resume();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void stopPlay() {
        String sourceId;
        if (LJII()) {
            IALog iALogLIZ = C20059413Tx.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopPlay aid:");
            if (((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LIZLLL != null) {
                sourceId = ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LIZLLL.getSourceId();
            } else {
                sourceId = "null";
            }
            sb.append(sourceId);
            iALogLIZ.e("PlayerManagerImplA", StringBuilderCache.release(sb));
        }
        LJIJ();
        this.LIZ.stop();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJL(IPlayerManager.PlayHost playHost) {
        this.LJ = playHost;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIIJ(Surface surface) {
        this.LIZ.setSurface(surface, true);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LLFFF(Aweme aweme) {
        this.LIZLLL.LIZIZ(aweme, false);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void setSpeed(float f) {
        this.LIZ.setSpeed(f);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void setSurface(Surface surface) {
        this.LIZ.setSurface(surface);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void simSeek(float f) {
        this.LIZ.simSeek(f);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LIZIZ(int i) {
        this.LIZ.getVideoInfoProvider().LIZIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final Observable<C1399070mP0> LJ(float f) {
        return Observable.fromCallable(this.LIZ.getVideoInfoProvider().LJ(f));
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLLL(C13VN c13vn) {
        this.LIZ.getConfigSetter().setSdkReporterListener(c13vn);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void configResolution(IResolution iResolution) {
        this.LIZ.getConfigSetter().configResolution(iResolution);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        ISimPlayer iSimPlayer = this.LIZ;
        if (iSimPlayer != null) {
            return (T) iSimPlayer.execCommand(playerCommand);
        }
        return (T) playerCommand.LIZ();
    }

    public C20073713Zk(ISimPlayer iSimPlayer) {
        this.LIZ = iSimPlayer;
        PlayerLog.LIZ = LJII();
        this.LIZLLL = new C20074013Zn(this, ((C1312000k8Z) iSimPlayer.getLegacy()).LIZ.mPlayer);
    }

    @Override // X.InterfaceC773690UGm
    public final String LJI(String str) {
        IPlayer.VideoMediaMeta videoMediaMetaLJFF;
        ISimplifyPlayer iSimplifyPlayer = ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.mPlayer;
        if (iSimplifyPlayer == null || (videoMediaMetaLJFF = iSimplifyPlayer.LJFF()) == null) {
            videoMediaMetaLJFF = null;
        }
        return C1665790tLC.LIZIZ(videoMediaMetaLJFF, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final boolean LJIL(OnUIPlayListener onUIPlayListener) {
        return ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.mPlayer.LJIL(onUIPlayListener);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LLFF(Aweme aweme) {
        if (TraceDumpManager.LIZ && aweme != null) {
            TraceDumpManager.LJII(1, aweme.getAid());
        }
        this.LIZLLL.LIZIZ(aweme, true);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void setOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        OnUIPlayListener onUIPlayListener2 = this.LIZ.getOnUIPlayListener();
        if (onUIPlayListener2 instanceof InterfaceC20089613cJ) {
            InterfaceC20089613cJ interfaceC20089613cJ = (InterfaceC20089613cJ) onUIPlayListener2;
            if (!interfaceC20089613cJ.Oa()) {
                interfaceC20089613cJ.OT(onUIPlayListener);
                return;
            }
        }
        this.LIZ.setOnUIPlayListener(onUIPlayListener);
    }

    public C20073713Zk(String str) {
        this(false, false, str);
        this.LIZ.setEnableTextureRender(!Config.getInstance().isUseSurfaceControl());
    }

    public final boolean LJJIIJZLJL(Video video) {
        IPlayerManager.PlayHost playHost;
        if (video == null || video.getPlayAddr() == null) {
            return false;
        }
        String sourceId = video.getPlayAddr().getSourceId();
        if (TextUtils.isEmpty(sourceId) || (playHost = this.LJ) == null || !playHost.LLLLIILLL(sourceId)) {
            return false;
        }
        return true;
    }

    public final void LJIJI(boolean z) {
        String sourceId;
        if (LJII()) {
            IALog iALogLIZ = C20059413Tx.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryPausePlay aid:");
            if (((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LIZLLL != null) {
                sourceId = ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LIZLLL.getSourceId();
            } else {
                sourceId = "null";
            }
            sb.append(sourceId);
            sb.append(Log.getStackTraceString(new Throwable()));
            iALogLIZ.e("PlayerManagerImplA", StringBuilderCache.release(sb));
        }
        this.LIZ.pause();
        LJIJ();
        this.LIZJ = z;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLJLLL(PlayRequest playRequest) {
        SimVideo simVideo;
        PlayRequest playRequestLIZ;
        if (playRequest != null && (simVideo = playRequest.LIZJ) != null) {
            Object obj = simVideo.origin;
            if (obj instanceof Video) {
                C20065313We.LIZ(playRequest.LJJLIIIJLJLI, ((Video) obj).getOwnerAweme(), "TRI-PR");
            }
            if (C00EY.LIZ.booleanValue()) {
                playRequestLIZ = C13ZU.LIZ(((C20080713as) new DataSource(C20079813aj.LIZ(C20055313Si.LIZIZ(playRequest.LIZJ), C13ZU.LIZIZ(playRequest))).getDataProvider()).LIZ(), null);
            } else {
                playRequestLIZ = playRequest;
            }
            SimRadar.keyScan("PlayerManager", "tryPlayWithInitialStart-PlayRequest", playRequest.LIZJ.getSourceId());
            this.LIZ.prepare(playRequestLIZ);
            return "tryPlayWithInitialStart pr";
        }
        SimRadar.keyScan("PlayerManager", "tryPlayWithInitialStart", "Start-10");
        return "160";
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void seek(float f) {
        String sourceId;
        if (LJII()) {
            IALog iALogLIZ = C20059413Tx.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seek aid:");
            if (((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LIZLLL != null) {
                sourceId = ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LIZLLL.getSourceId();
            } else {
                sourceId = "null";
            }
            sb.append(sourceId);
            sb.append(", progress:");
            sb.append(f);
            iALogLIZ.e("PlayerManagerImplA", StringBuilderCache.release(sb));
        }
        LJIJJ();
        this.LIZ.seek(f);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLLILLLL(PlayRequest playRequest) {
        PlayRequest playRequestLIZ;
        if (playRequest != null && playRequest.LIZJ != null) {
            if (LJII()) {
                IALog iALogLIZ = C20059413Tx.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryPrepareNext aid:");
                sb.append(C13NU.LIZIZ(playRequest.LIZJ));
                iALogLIZ.e("PlayerManagerImplA", StringBuilderCache.release(sb));
            }
            String sourceId = null;
            playRequest.LJJIII = null;
            if (C00EY.LIZ.booleanValue()) {
                playRequestLIZ = C13ZU.LIZ(((C20080713as) new DataSource(C20079813aj.LIZ(C20055313Si.LIZIZ(playRequest.LIZJ), C13ZU.LIZIZ(playRequest))).getDataProvider()).LIZ(), null);
            } else {
                playRequestLIZ = playRequest;
            }
            PlayerJatoHelper.onPreRender();
            Bundle bundleLIZ = C13Z2.LIZ(playRequest.LIZJ.getMeta());
            playRequestLIZ.LJJLI = bundleLIZ;
            if (bundleLIZ.getInt("use_effect", 0) == 1) {
                playRequestLIZ.LJIIZILJ = "nake_3d";
                if (LJII()) {
                    if (playRequest.LIZJ.getPlayAddr() != null) {
                        sourceId = playRequest.LIZJ.getPlayAddr().getSourceId();
                    }
                    IALog iALogLIZ2 = C20059413Tx.LIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("tryPrepareNext_PlayRequest aid: ");
                    sb2.append(sourceId);
                    sb2.append(" setAutoStereoscopyParams = true");
                    iALogLIZ2.e("PlayerManagerImplA", StringBuilderCache.release(sb2));
                }
            }
            this.LIZ.prepareNext(playRequestLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLJJLL(C20077613aN c20077613aN) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        PlayActionType playActionType;
        String sourceId;
        Video video = c20077613aN.LIZ;
        if (LJII()) {
            IALog iALogLIZ = C20059413Tx.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryPlay aid:");
            sb.append(C13NU.LIZIZ(C20055213Sh.LJIIIZ(video)));
            iALogLIZ.e("PlayerManagerImplA", StringBuilderCache.release(sb));
        }
        String sourceId2 = null;
        if (video == null) {
            SimRadar.keyScan("PlayerManager", "tryPlay-PlayDataWrapper", "Video-Null");
            return null;
        }
        if (video.getPlayAddr() != null) {
            sourceId2 = video.getPlayAddr().getSourceId();
        }
        SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(video);
        if (simVideoLJIIIZ != null && !C1256520ih5.LIZLLL && PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_FLAG_ENABLE()) {
            simVideoLJIIIZ.setColdBoot(true);
        }
        SimRadar.keyScan("PlayerManager", "tryPlay-PlayDataWrapper", simVideoLJIIIZ.getSourceId());
        int i = c20077613aN.LIZJ;
        int i2 = c20077613aN.LJI;
        int i3 = c20077613aN.LJII;
        PlayConfig playConfig = c20077613aN.LIZLLL;
        boolean z5 = playConfig.LIZ;
        boolean z6 = playConfig.LIZJ;
        boolean z7 = playConfig.LIZIZ;
        boolean z8 = playConfig.LJIIL;
        boolean z9 = c20077613aN.LJFF;
        boolean z10 = playConfig.LJIILL;
        IResolution resolution = c20077613aN.LIZIZ.getResolution();
        PrepareConfig normalConfig = PrepareConfig.getNormalConfig();
        PlayConfig playConfig2 = c20077613aN.LIZLLL;
        boolean z11 = playConfig2.LIZLLL;
        boolean z12 = playConfig2.LJ;
        String str = playConfig2.LJFF;
        normalConfig.setLoop(z11);
        normalConfig.setUseSuperResolution(z12);
        normalConfig.setTag(str);
        C20083213bH.LIZ(video);
        C20083213bH.LIZIZ = new WeakReference<>(this);
        boolean zLIZ = C1256520ih5.LIZ(sourceId2);
        boolean zLIZ2 = C1293820jfF.LIZ(sourceId2);
        C20073313Zg c20073313Zg = new C20073313Zg();
        PlayRequest playRequest = c20073313Zg.LIZ;
        playRequest.LIZJ = simVideoLJIIIZ;
        playRequest.setInitialStartTimeMs(i);
        PlayRequest playRequest2 = c20073313Zg.LIZ;
        playRequest2.LJIJI = z6;
        playRequest2.LJIIIZ = z7;
        c20073313Zg.LIZJ(c20077613aN.LIZLLL.LJIILIIL);
        PlayRequest playRequest3 = c20073313Zg.LIZ;
        playRequest3.LJ = resolution;
        playRequest3.LJIJJ = normalConfig;
        c20073313Zg.LIZ.setNeedCookie(video.isNeedSetCookie());
        PlayRequest playRequest4 = c20073313Zg.LIZ;
        playRequest4.LJIJ = z5;
        playRequest4.LJJIII = null;
        boolean zIsForceUseSoftwareDecode = video.isForceUseSoftwareDecode();
        PlayRequest playRequest5 = c20073313Zg.LIZ;
        playRequest5.LJIIIIZZ = zIsForceUseSoftwareDecode;
        PlayConfig playConfig3 = c20077613aN.LIZLLL;
        playRequest5.LJJIIJ = playConfig3.LJII;
        playRequest5.LJJIIJZLJL = playConfig3.LJIIIIZZ;
        playRequest5.LJJIIZ = playConfig3.LJIIIZ;
        playRequest5.LJJIIZI = playConfig3.LJIILJJIL;
        playRequest5.LJJIJ = playConfig3.LJIIJ;
        playRequest5.LJJIJIIJI = playConfig3.LJIIJJI;
        if (zLIZ2 || (zLIZ && ColdBootPlayerCallbackPriorExperiment.LIZ())) {
            z = true;
        } else {
            z = false;
        }
        PlayRequest playRequest6 = c20073313Zg.LIZ;
        playRequest6.LJJIJIL = z;
        if (zLIZ && C223000mn.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        playRequest6.LJJIJLIJ = z2;
        if (zLIZ && ColdBootPlayResumeNeverPrepareExp.LIZ()) {
            z3 = true;
        } else {
            z3 = false;
        }
        c20073313Zg.LIZ.LJJJI = z3;
        if (zLIZ && ColdBootDisablePlayerRecreateV2Exp.LIZ()) {
            z4 = true;
        } else {
            z4 = false;
        }
        PlayRequest playRequest7 = c20073313Zg.LIZ;
        playRequest7.LJJIL = z4;
        playRequest7.LJIILJJIL = z12;
        playRequest7.LJJJJJ = c20077613aN.LJ;
        playRequest7.setRequireSurface(z9);
        PlayRequest playRequest8 = c20073313Zg.LIZ;
        playRequest8.LJIIJJI = i2;
        playRequest8.LJIIL = i3;
        playRequest8.LJJJJL = z8;
        if (c20077613aN.LJIIJ) {
            playActionType = PlayActionType.DOWN;
        } else {
            playActionType = PlayActionType.UP;
        }
        c20073313Zg.LIZIZ(playActionType.name());
        c20073313Zg.LJ(c20077613aN.LIZLLL.LJI);
        c20073313Zg.LJFF(c20077613aN.LIZLLL.LJFF);
        PlayRequest playRequest9 = c20073313Zg.LIZ;
        playRequest9.LJJJJLL = z10;
        playRequest9.LJJJJI = c20077613aN.LJIIIIZZ;
        playRequest9.LJJJJIZL = c20077613aN.LJIIIZ;
        playRequest9.LJJJ = c20077613aN.LJIIJJI;
        playRequest9.LJJJLZIJ = c20077613aN.LJIIL;
        playRequest9.LJJL = c20077613aN.LJIILIIL;
        boolean zLJJIIJZLJL = LJJIIJZLJL(video);
        PlayRequest playRequest10 = c20073313Zg.LIZ;
        playRequest10.LJJLIIIIJ = zLJJIIJZLJL;
        PlayConfig playConfig4 = c20077613aN.LIZLLL;
        playRequest10.LJJJZ = playConfig4.LJIILLIIL;
        playRequest10.LJFF = playConfig4.LJIJ;
        c20073313Zg.LIZLLL(playConfig4.LJIIZILJ);
        Bundle bundleLIZ = C13Z2.LIZ(video.getMeta());
        c20073313Zg.LIZ.LJJLI = bundleLIZ;
        if (bundleLIZ.getInt("use_effect", 0) == 1) {
            c20073313Zg.LJ("nake_3d");
            if (LJII()) {
                IALog iALogLIZ2 = C20059413Tx.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryPlay_PlayDataWrapper aid: ");
                sb2.append(sourceId2);
                sb2.append(" setAutoStereoscopyParams true");
                iALogLIZ2.e("PlayerManagerImplA", StringBuilderCache.release(sb2));
            }
        }
        PlayRequest playRequestLIZ = c20073313Zg.LIZ();
        if (C00EY.LIZ.booleanValue()) {
            playRequestLIZ = C13ZU.LIZ(((C20080713as) new DataSource(C20079813aj.LIZ(video, C13ZU.LIZIZ(playRequestLIZ))).getDataProvider()).LIZ(), null);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("PlayerManagerImplA tryPlay ");
        sb3.append(SystemClock.elapsedRealtime());
        sb3.append(" sourceId ");
        if (video.getPlayAddr() != null) {
            sourceId = video.getPlayAddr().getSourceId();
        } else {
            sourceId = "null";
        }
        sb3.append(sourceId);
        StringBuilderCache.release(sb3);
        PlayerJatoHelper.onPlay();
        this.LIZ.prepare(playRequestLIZ);
        return "";
    }

    public final String LJJIFFI(Video video, int i) {
        return LJJIII(video, i);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLL(Video video, int i) {
        return LJJIFFI(video, i);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLFZ(Video video, C20167713ou c20167713ou) {
        return LLD(video, c20167713ou, 0, "player_manager");
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLII(Video video, boolean z) {
        return LLI(video, z, "player_manager");
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIIJJI(float f, float f2) {
        this.LIZ.getConfigSetter().setVolume(f, f2);
    }

    public static boolean LJIILIIL(Video video, Bundle bundle) {
        VideoUrlModel playAddr;
        InterfaceC870340XyP interfaceC870340XyP = C20083413bJ.LIZ;
        if (interfaceC870340XyP == null || video == null || (playAddr = video.getPlayAddr()) == null) {
            return false;
        }
        if (interfaceC870340XyP.LIZIZ(playAddr.getSourceId())) {
            if (bundle != null) {
                return false;
            }
        } else if (bundle == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIIZZ(com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r10, com.ss.android.ugc.aweme.feed.model.VideoUrlModel r11) {
        /*
            java.lang.String r4 = "PlayerManager"
            r3 = 0
            if (r11 != 0) goto Ld
            java.lang.String r1 = "checkResumePlay-1: urlModel is null"
            java.lang.Object[] r0 = new java.lang.Object[r3]
            com.ss.android.ugc.playerkit.radar.SimRadar.keyScan(r4, r1, r0)
            return r3
        Ld:
            X.0k5T r0 = r10.getLegacy()
            X.0k8Z r0 = (X.C1312000k8Z) r0
            com.ss.android.ugc.aweme.video.simplayer.SimPlayer r0 = r0.LIZ
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r6 = r0.LIZLLL
            if (r6 != 0) goto L1a
            return r3
        L1a:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.video.experiment.EnableAkCheckForResume.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = 1
            if (r0 == 0) goto Ld7
            java.lang.String r0 = r11.getaK()
            if (r0 == 0) goto Ld7
            java.lang.String r0 = r6.getaK()
            if (r0 == 0) goto Ld4
            java.lang.String r1 = r11.getaK()
            java.lang.String r0 = r6.getaK()
            boolean r9 = android.text.TextUtils.equals(r1, r0)
        L41:
            X.0tiD r0 = com.ss.android.ugc.aweme.exp.PlayletPlayFailedRefreshSettings.LIZ()
            boolean r0 = r0.LJI()
            if (r0 == 0) goto Ld2
            X.0tfW r8 = X.C1678390tfW.LIZIZ
            java.lang.String r7 = r11.getSourceId()
            long r0 = r6.getCdnUrlExpired()
            java.lang.String r2 = "ImplA_checkResumePlay"
            boolean r0 = r8.LIZ(r0, r7, r2)
            if (r0 != 0) goto Ld2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getOwnerAweme()
            boolean r0 = r8.LIZIZ(r0, r2)
            if (r0 == 0) goto Ld2
            r7 = 1
        L68:
            java.lang.String r1 = r11.getUri()
            java.lang.String r0 = r6.getUri()
            boolean r2 = android.text.TextUtils.equals(r1, r0)
            java.lang.String r1 = r11.getRatio()
            java.lang.String r0 = r6.getRatio()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto Ld0
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isDisableResumeRatioCheck()
            if (r0 != 0) goto Ld0
            r0 = 0
        L89:
            if (r2 == 0) goto Lda
            if (r0 == 0) goto Lda
            if (r9 == 0) goto Lda
            if (r7 != 0) goto Lda
            java.lang.String r0 = r11.getDashVideoId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lcb
            java.lang.String r2 = r11.getDashVideoId()
        L9f:
            java.lang.String r0 = r11.getSourceId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lda
            X.0k5T r0 = r10.getLegacy()
            X.0k8Z r0 = (X.C1312000k8Z) r0
            com.ss.android.ugc.aweme.video.simplayer.SimPlayer r0 = r0.LIZ
            com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer r1 = r0.mPlayer
            java.lang.String r0 = r11.getSourceId()
            boolean r0 = r1.LJJIIJ(r0, r2)
            if (r0 == 0) goto Lda
            java.lang.String r2 = r11.getSourceId()
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r0 = "checkResumePlay-3: isSameVideo, just return."
            r1[r3] = r0
            com.ss.android.ugc.playerkit.radar.SimRadar.keyScan(r4, r2, r1)
            return r5
        Lcb:
            java.lang.String r2 = r11.getBitRatedRatioUri()
            goto L9f
        Ld0:
            r0 = 1
            goto L89
        Ld2:
            r7 = 0
            goto L68
        Ld4:
            r9 = 0
            goto L41
        Ld7:
            r9 = 1
            goto L41
        Lda:
            r0 = 3
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.String r0 = r11.getSourceId()
            r2[r3] = r0
            java.lang.String r0 = r11.toString()
            r2[r5] = r0
            r1 = 2
            java.lang.String r0 = r6.toString()
            r2[r1] = r0
            java.lang.String r0 = "checkResumePlay-2"
            com.ss.android.ugc.playerkit.radar.SimRadar.keyScan(r4, r0, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20073713Zk.LJIIIIZZ(com.ss.android.ugc.aweme.video.simplayer.ISimPlayer, com.ss.android.ugc.aweme.feed.model.VideoUrlModel):boolean");
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJZL(C13ZS c13zs, Aweme aweme) {
        String sourceId;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        PlayActionType playActionType;
        String sourceId2;
        String sourceId3;
        SimRadar.keyScan("PlayerManager", "tryPlay_PlayBusinessWrapper_Aweme", new Object[0]);
        Video video = aweme.getVideo();
        if (LJII()) {
            IALog iALogLIZ = C20059413Tx.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryPlay aid:");
            sb.append(c13zs.LIZ.getSourceId());
            if (StringBuilderCache.release(sb) == null) {
                sourceId3 = "nullid";
            } else {
                sourceId3 = c13zs.LIZ.getSourceId();
            }
            iALogLIZ.e("PlayerManagerImplA", sourceId3);
        }
        if (video == null) {
            SimRadar.keyScan("PlayerManager", "tryPlay", "Video-Null");
            return null;
        }
        PrepareConfig normalConfig = PrepareConfig.getNormalConfig();
        C13ZV c13zv = c13zs.LIZIZ;
        boolean z5 = c13zv.LJIILJJIL;
        boolean z6 = c13zv.LJIILL;
        String str = c13zv.LJIILLIIL;
        normalConfig.setLoop(z5);
        normalConfig.setUseSuperResolution(z6);
        normalConfig.setTag(str);
        C20083213bH.LIZ(video);
        C20083213bH.LIZIZ = new WeakReference<>(this);
        if (video.getPlayAddr() != null) {
            sourceId = video.getPlayAddr().getSourceId();
        } else {
            sourceId = null;
        }
        boolean zLIZ = C1256520ih5.LIZ(sourceId);
        boolean zLIZ2 = C1293820jfF.LIZ(sourceId);
        C13ZV c13zv2 = c13zs.LIZIZ;
        if (!C1256520ih5.LIZLLL && PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_FLAG_ENABLE()) {
            c13zv2.LJJII = true;
        }
        c13zv2.LJJIII = normalConfig;
        video.isNeedSetCookie();
        c13zv2.LJJIIJ = null;
        c13zv2.LJJIIJZLJL = video.isForceUseSoftwareDecode();
        if (zLIZ2 || (zLIZ && ColdBootPlayerCallbackPriorExperiment.LIZ())) {
            z = true;
        } else {
            z = false;
        }
        c13zv2.LJJIIZ = z;
        if (zLIZ && C223000mn.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        c13zv2.LJJIIZI = z2;
        if (zLIZ && ColdBootPlayResumeNeverPrepareExp.LIZ()) {
            z3 = true;
        } else {
            z3 = false;
        }
        c13zv2.LJJIJ = z3;
        if (zLIZ && ColdBootDisablePlayerRecreateV2Exp.LIZ()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c13zv2.LJJIJIIJI = z4;
        if (c13zv2.LJII) {
            playActionType = PlayActionType.DOWN;
        } else {
            playActionType = PlayActionType.UP;
        }
        String strName = playActionType.name();
        Intrinsics.checkNotNullParameter(strName, "<set-?>");
        c13zv2.LJJIJIIJIL = strName;
        c13zv2.LJJIJIL = LJJIIJZLJL(video);
        Bundle bundleLIZ = C13Z2.LIZ(video.getMeta());
        c13zv2.LJJIJL = bundleLIZ;
        if (bundleLIZ.getInt("use_effect", 0) == 1) {
            c13zv2.LJIIZILJ = "nake_3d";
            if (LJII()) {
                IALog iALogLIZ2 = C20059413Tx.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryPlay_PlayBusinessWrapper_Aweme aid: ");
                sb2.append(sourceId);
                sb2.append(" setAutoStereoscopyParams true");
                iALogLIZ2.e("PlayerManagerImplA", StringBuilderCache.release(sb2));
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("PlayerManagerImplA tryPlay ");
        sb3.append(SystemClock.elapsedRealtime());
        sb3.append(" sourceId ");
        if (video.getPlayAddr() != null) {
            sourceId2 = video.getPlayAddr().getSourceId();
        } else {
            sourceId2 = "null";
        }
        sb3.append(sourceId2);
        StringBuilderCache.release(sb3);
        PlayerJatoHelper.onPlay();
        this.LIZ.prepare(c13zs);
        return "";
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLLLL(Video video, OnUIPlayListener onUIPlayListener, String str) {
        return LLD(video, onUIPlayListener, 0, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLI(Video video, boolean z, String str) {
        return LJJ(video, z, str);
    }

    public C20073713Zk(boolean z, boolean z2, String str) {
        boolean z3;
        C20089413cH c20089413cHLIZ;
        CrashlyticsWrapper.log("wbp-test-simkit-refactor", "IPlayerManager constructor: PlayerManagerImplA");
        this.LIZIZ = z2;
        PlayerLog.LIZ = LJII();
        PlayerTypeAbConfig playerTypeAbConfig = C20058113Tk.LIZ;
        boolean z4 = true;
        if (ABManager.getInstance().getIntValue(true, "player_v3_up_enable", 31744, 0) == 1 && (!C20058113Tk.LJI() || C20058113Tk.LJII())) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ABManager.getInstance().getIntValue(true, "player_v3_up_force_enable", 31744, 0) == 1 || (C20058113Tk.LJIIIIZZ() && C20058113Tk.LJII())) {
            z3 = true;
        }
        if (C687002fR.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayerManager con useV3:");
            sb.append(z3);
            C13UI.LIZJ("PlayerManagerImplA", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enabled:");
            PlayerHelper.LIZ.getClass();
            sb2.append(PlayerHelper.LIZJ());
            C13UI.LIZJ("pre_render", StringBuilderCache.release(sb2));
        }
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        SimBUContainerConfig sim_player_bu_container = playerSettingCenter.getSIM_PLAYER_BU_CONTAINER();
        if (C1FRX.LIZ() && Build.VERSION.SDK_INT >= 29) {
            sim_player_bu_container = new SimBUContainerConfig();
            sim_player_bu_container.setEnable(true);
            SimBUConfig simBUConfig = new SimBUConfig();
            simBUConfig.setPsmv3(true);
            simBUConfig.setRecyclerType(1);
            sim_player_bu_container.setDefault(simBUConfig);
        }
        if (sim_player_bu_container.getEnable()) {
            if (sim_player_bu_container.getMainFeed() != null && "mainFeed".equals(str)) {
                SimBUConfig config = sim_player_bu_container.getMainFeed();
                Intrinsics.checkNotNullParameter(config, "config");
                c20089413cHLIZ = new C20089413cH("mainFeed", config);
            } else {
                c20089413cHLIZ = C20086313bm.LIZ(sim_player_bu_container.getDefault());
            }
            ISimPlayer iSimPlayerCreateSimPlayerFromBuilderV2 = ISimPlayerService.CC.get().createSimPlayerFromBuilderV2(c20089413cHLIZ);
            this.LIZ = iSimPlayerCreateSimPlayerFromBuilderV2;
            iSimPlayerCreateSimPlayerFromBuilderV2.getConfigSetter().setSdkReporterInfoFetcher(new C13SG());
        } else if (z3) {
            ISimPlayerService iSimPlayerService = ISimPlayerService.CC.get();
            if (z2 && !playerSettingCenter.getOpenSrForAllScene()) {
                z4 = false;
            }
            ISimPlayer iSimPlayerCreateSimPlayerFromBuilder = iSimPlayerService.createSimPlayerFromBuilder(z, z4);
            this.LIZ = iSimPlayerCreateSimPlayerFromBuilder;
            iSimPlayerCreateSimPlayerFromBuilder.getConfigSetter().setSdkReporterInfoFetcher(new C13SG());
        } else {
            ISimPlayer iSimPlayerCreateSimPlayer = ISimPlayerService.CC.get().createSimPlayer();
            this.LIZ = iSimPlayerCreateSimPlayer;
            iSimPlayerCreateSimPlayer.getConfigSetter().setSdkReporterInfoFetcher(new C13SG());
        }
        this.LIZLLL = new C20074013Zn(this, ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.mPlayer);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLD(Video video, OnUIPlayListener onUIPlayListener, int i, String str) {
        return LJJIIJ(video, onUIPlayListener, i, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLIFFJFJJ(Video video, boolean z, String str, boolean z2) {
        return LJIJJLI(video, z, str, z2);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLF(Video video, OnUIPlayListener onUIPlayListener, int i, String str, boolean z, String str2, boolean z2, boolean z3, int i2, int i3) {
        String sourceId;
        String sourceId2;
        String sourceId3;
        C20097513da c20097513da;
        if (video == null || video.getPlayAddr() == null) {
            sourceId = "";
        } else {
            sourceId = video.getPlayAddr().getSourceId();
        }
        if (C682602ej.LIZ("tryResumePlay")) {
            SimRadar.keyScan("PlayerManager", "tryResumePlay", "Resume-1");
            return "101";
        }
        if (LJII()) {
            try {
                IALog iALogLIZ = C20059413Tx.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryResumePlay aid:");
                sb.append(C13NU.LIZIZ(C20055213Sh.LJIIIZ(video)));
                sb.append(Log.getStackTraceString(new Throwable()));
                iALogLIZ.e("PlayerManagerImplA", StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pla64", "trres3pl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (z3) {
            if (onUIPlayListener == null) {
                SimRadar.keyScan("PlayerManager", "tryResumePlay", "Resume-2");
                return "102";
            }
            if (!((C1312000k8Z) this.LIZ.getLegacy()).LIZ.mPlayer.LJIL(onUIPlayListener)) {
                SimRadar.keyScan("PlayerManager", "tryResumePlay", "Resume-3");
                return "103";
            }
        }
        if (video == null) {
            SimRadar.keyScan("PlayerManager", "tryResumePlay", "Resume-4");
            return "104";
        }
        VideoUrlModel playAddrH265 = video.getPlayAddrH265();
        VideoUrlModel playAddrH264 = video.getPlayAddrH264();
        if (playAddrH265 == null && playAddrH264 == null && ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LJFF == null) {
            SimRadar.keyScan("PlayerManager", "tryResumePlay", "Resume-5");
            return "105";
        }
        if (i > 0) {
            SimRadar.keyScan("PlayerManager", "tryResumePlay-6", sourceId);
            LJJI(video, i, str, str2, z2);
            return "106";
        }
        boolean zLJIILIIL = LJIILIIL(video, null);
        ISimPlayer iSimPlayer = this.LIZ;
        DashPlayInfo dashPlayInfo = ((C1312000k8Z) iSimPlayer.getLegacy()).LIZ.LJFF;
        if (dashPlayInfo != null && !TextUtils.isEmpty(dashPlayInfo.LJ)) {
            ISimplifyPlayer iSimplifyPlayer = ((C1312000k8Z) iSimPlayer.getLegacy()).LIZ.mPlayer;
            String str3 = dashPlayInfo.LJ;
            if (iSimplifyPlayer.LJJIIJ(str3, str3) && !zLJIILIIL) {
                SimRadar.keyScan("PlayerManager", "tryResumePlay-7", sourceId);
                ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.mPlayer.resume(((C1312000k8Z) this.LIZ.getLegacy()).LIZ.LJFF.LJ);
                return "107";
            }
        }
        if ((LJIIIIZZ(this.LIZ, playAddrH265) || LJIIIIZZ(this.LIZ, playAddrH264)) && !zLJIILIIL) {
            SimRadar.keyScan("PlayerManager", "tryResumePlay-8", sourceId);
            ISimplifyPlayer iSimplifyPlayer2 = ((C1312000k8Z) this.LIZ.getLegacy()).LIZ.mPlayer;
            if (playAddrH265 != null) {
                sourceId2 = playAddrH265.getSourceId();
            } else {
                sourceId2 = playAddrH264.getSourceId();
            }
            iSimplifyPlayer2.resume(sourceId2);
            return "108";
        }
        SimRadar.keyScan("PlayerManager", "tryResumePlay-final", sourceId);
        if (this.LIZJ) {
            this.LIZJ = false;
            EnsureManager.ensureNotReachHere("PlayerManagerImplA, RestoreFormCheckPointOnResume");
            if (playAddrH265 != null) {
                sourceId3 = playAddrH265.getSourceId();
            } else {
                sourceId3 = playAddrH264.getSourceId();
            }
            if (TextUtils.isEmpty(sourceId3) || (c20097513da = LJI.get(sourceId3)) == null) {
                c20097513da = new C20097513da();
            }
            LJLLLLLL(video, true, (int) c20097513da.LIZ, false, str, z, str2, z2, -1, -1);
            return "";
        }
        C20073813Zl.LIZ(this, video, true, str, z, str2, z2, i2, i3);
        return "";
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLLLLLL(Video video, boolean z, int i, boolean z2, String str, boolean z3, String str2, boolean z4, int i2, int i3) {
        String sourceId;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        PlayActionType playActionType;
        String sourceId2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        PlayActionType playActionType2;
        boolean z15;
        if (PlayerSettingCenter.getUsePlayBusinessDataStruct() && PlayerSettingCenter.getPlaybusinessSwitchforInitialStart()) {
            if (video == null) {
                SimRadar.keyScan("PlayerManager", "tryPlayWithInitialStart2", "try play with null video");
                return null;
            }
            if (LJII()) {
                IALog iALogLIZ = C20059413Tx.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryPlayWithInitialStart aid:");
                sb.append(C13NU.LIZIZ(C20055213Sh.LJIIIZ(video)));
                iALogLIZ.e("PlayerManagerImplA", StringBuilderCache.release(sb));
            }
            C20083213bH.LIZ(video);
            C20083213bH.LIZIZ = new WeakReference<>(this);
            if (video.getPlayAddr() != null) {
                sourceId2 = video.getPlayAddr().getSourceId();
            } else {
                sourceId2 = null;
            }
            SimRadar.keyScan("PlayerManager", "tryPlayWithInitialStart2", sourceId2);
            boolean zLIZ = C1256520ih5.LIZ(sourceId2);
            boolean zLIZ2 = C1293820jfF.LIZ(sourceId2);
            C13ZV c13zv = new C13ZV();
            c13zv.LJIIL = z;
            if (this.LIZLLL.LIZ == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            c13zv.LJJJJI = z10;
            c13zv.LIZIZ = i;
            c13zv.LIZLLL = i2;
            c13zv.LJ = i3;
            c13zv.LJJIIJ = null;
            c13zv.LJJJJIZL = video.isNeedSetCookie();
            c13zv.LJIIJJI = z2;
            c13zv.LJJIIJZLJL = video.isForceUseSoftwareDecode();
            if (zLIZ2 || (zLIZ && ColdBootPlayerCallbackPriorExperiment.LIZ())) {
                z11 = true;
            } else {
                z11 = false;
            }
            c13zv.LJJIIZ = z11;
            if (zLIZ && C223000mn.LIZ) {
                z12 = true;
            } else {
                z12 = false;
            }
            c13zv.LJJIIZI = z12;
            if (zLIZ && ColdBootPlayResumeNeverPrepareExp.LIZ()) {
                z13 = true;
            } else {
                z13 = false;
            }
            c13zv.LJJIJ = z13;
            if (zLIZ && ColdBootDisablePlayerRecreateV2Exp.LIZ()) {
                z14 = true;
            } else {
                z14 = false;
            }
            c13zv.LJJIJIIJI = z14;
            c13zv.LJIILIIL = true;
            c13zv.LJIILLIIL = str2;
            c13zv.LJIIZILJ = str;
            if (LJFF) {
                playActionType2 = PlayActionType.COLD_START;
            } else {
                playActionType2 = PlayActionType.CLICK;
            }
            String strName = playActionType2.name();
            Intrinsics.checkNotNullParameter(strName, "<set-?>");
            c13zv.LJJIJIIJIL = strName;
            c13zv.LJIILL = z4;
            c13zv.LJIIIIZZ = false;
            c13zv.LJIIIZ = false;
            c13zv.LJIIJ = null;
            c13zv.LJJI = C20065313We.LIZ(null, video.getOwnerAweme(), "TRI-Video-2");
            c13zv.LJJIJIL = LJJIIJZLJL(video);
            Bundle bundleLIZ = C13Z2.LIZ(video.getMeta());
            c13zv.LJJIJL = bundleLIZ;
            if (bundleLIZ.getInt("use_effect", 0) == 1) {
                c13zv.LJIIZILJ = "nake_3d";
                if (LJII()) {
                    IALog iALogLIZ2 = C20059413Tx.LIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("tryPlayWithInitialStart2 aid: ");
                    sb2.append(sourceId2);
                    sb2.append(" setAutoStereoscopyParams true");
                    iALogLIZ2.e("PlayerManagerImplA", StringBuilderCache.release(sb2));
                }
            }
            IPlayerManager.PlayHost playHost = this.LJ;
            if (playHost != null) {
                c13zv.LJJ = playHost.LLLLIL();
            }
            final Aweme ownerAweme = video.getOwnerAweme();
            if (ownerAweme == null) {
                ownerAweme = new Aweme();
            }
            ownerAweme.setVideo(video);
            C13ZS c13zs = new C13ZS(new IVideoBusiness() { // from class: X.13Sq
                @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoBusiness
                public final String getSourceId() {
                    return ownerAweme.getSourceId();
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoBusiness
                public final InterfaceC20078013aR getPlayVideo() {
                    final Video video2 = ownerAweme.getVideo();
                    if (video2 == null) {
                        return null;
                    }
                    return new InterfaceC20078013aR() { // from class: X.13Sm
                        @Override // X.InterfaceC20078013aR
                        public final List<JsonElement> LIZ() {
                            return video2.getVideoThumbs();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final String LIZIZ() {
                            return video2.getVideoModelStrDirectly();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final String LIZJ() {
                            return video2.getVideoIdPToken();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final boolean LIZLLL() {
                            return video2.hasDashBitrate();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final String LJ() {
                            return video2.getVideoIdApiHost();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final boolean LJFF() {
                            return video2.enableIntertrustDrm();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final String LJI() {
                            return video2.getVideoIdAuth();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final int LJII() {
                            return video2.getVideoPlayVersion();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final boolean LJIIIIZZ() {
                            return video2.hasValidDash();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final int getDuration() {
                            return video2.getDuration();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final String getFormat() {
                            return video2.getFormat();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final int getHeight() {
                            return video2.getHeight();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final String getMeta() {
                            return video2.getMeta();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final String getRatio() {
                            return video2.getRatio();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final String getVideoId() {
                            return video2.getVideoId();
                        }

                        @Override // X.InterfaceC20078013aR
                        public final int getWidth() {
                            return video2.getWidth();
                        }
                    };
                }
            }, c13zv);
            SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(video.getPlayAddr());
            SimVideoUrlModel simVideoUrlModelLJIIJJI2 = C20055213Sh.LJIIJJI(video.getH264PlayAddr());
            SimVideoUrlModel simVideoUrlModelLJIIJJI3 = C20055213Sh.LJIIJJI(video.getPlayAddrH265());
            if (simVideoUrlModelLJIIJJI != null) {
                simVideoUrlModelLJIIJJI.setMeta(video.getMeta());
                if (simVideoUrlModelLJIIJJI.getSourceId() != null) {
                    c13zs.LJI(simVideoUrlModelLJIIJJI.getSourceId());
                }
                if (video.longVideoRealDuration > 0) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                simVideoUrlModelLJIIJJI.setCopyRightLongVideo(z15);
            }
            if (simVideoUrlModelLJIIJJI3 != null) {
                simVideoUrlModelLJIIJJI3.setMeta(video.getMeta());
                if (simVideoUrlModelLJIIJJI3.getSourceId() != null) {
                    c13zs.LJI(simVideoUrlModelLJIIJJI3.getSourceId());
                }
            }
            if (simVideoUrlModelLJIIJJI2 != null) {
                simVideoUrlModelLJIIJJI2.setMeta(video.getMeta());
                if (simVideoUrlModelLJIIJJI2.getSourceId() != null) {
                    c13zs.LJI(simVideoUrlModelLJIIJJI2.getSourceId());
                }
            }
            c13zs.LJI = simVideoUrlModelLJIIJJI;
            c13zs.LJII = simVideoUrlModelLJIIJJI2;
            c13zs.LJIIIIZZ = simVideoUrlModelLJIIJJI3;
            ArrayList arrayList = new ArrayList();
            if (video.getRawBitRate() != null) {
                Iterator it = new ArrayList(video.getRawBitRate()).iterator();
                while (it.hasNext()) {
                    arrayList.add(C20055213Sh.LJFF((BitRate) it.next()));
                }
            }
            c13zs.LIZLLL = arrayList;
            ArrayList arrayList2 = new ArrayList();
            List<BitrateAudioStruct> list = video.bitRateAudio;
            if (list != null) {
                Iterator it2 = new ArrayList(list).iterator();
                while (it2.hasNext()) {
                    arrayList2.add(C20055213Sh.LJ((BitrateAudioStruct) it2.next()));
                }
            }
            c13zs.LJ = arrayList2;
            c13zs.LIZJ = C20055213Sh.LJI(video.getDashVideoInfo(), arrayList, arrayList2);
            c13zs.LJFF = null;
            LJFF = false;
            this.LIZ.prepare(c13zs);
            return "";
        }
        if (video == null) {
            SimRadar.keyScan("PlayerManager", "tryPlayWithInitialStart", "try play with null video");
            return null;
        }
        if (LJII()) {
            IALog iALogLIZ3 = C20059413Tx.LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryPlayWithInitialStart aid:");
            sb3.append(C13NU.LIZIZ(C20055213Sh.LJIIIZ(video)));
            iALogLIZ3.e("PlayerManagerImplA", StringBuilderCache.release(sb3));
        }
        C20083213bH.LIZ(video);
        C20083213bH.LIZIZ = new WeakReference<>(this);
        if (video.getPlayAddr() != null) {
            sourceId = video.getPlayAddr().getSourceId();
        } else {
            sourceId = null;
        }
        SimRadar.keyScan("PlayerManager", "tryPlayWithInitialStart", sourceId, str);
        boolean zLIZ3 = C1256520ih5.LIZ(sourceId);
        boolean zLIZ4 = C1293820jfF.LIZ(sourceId);
        C20073313Zg c20073313Zg = new C20073313Zg();
        SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(video);
        if (simVideoLJIIIZ != null && !C1256520ih5.LIZLLL && PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_FLAG_ENABLE()) {
            simVideoLJIIIZ.setColdBoot(true);
        }
        PlayRequest playRequest = c20073313Zg.LIZ;
        playRequest.LIZJ = simVideoLJIIIZ;
        playRequest.LJIIIZ = z;
        if (this.LIZLLL.LIZ == 2) {
            z5 = true;
        } else {
            z5 = false;
        }
        playRequest.LJJI = z5;
        playRequest.setInitialStartTimeMs(i);
        PlayRequest playRequest2 = c20073313Zg.LIZ;
        playRequest2.LJIIJJI = i2;
        playRequest2.LJIIL = i3;
        playRequest2.LJJIII = null;
        c20073313Zg.LIZ.setNeedCookie(video.isNeedSetCookie());
        c20073313Zg.LIZ.LJIJ = z2;
        c20073313Zg.LIZ.LJIIIIZZ = video.isForceUseSoftwareDecode();
        if (zLIZ4 || (zLIZ3 && ColdBootPlayerCallbackPriorExperiment.LIZ())) {
            z6 = true;
        } else {
            z6 = false;
        }
        PlayRequest playRequest3 = c20073313Zg.LIZ;
        playRequest3.LJJIJIL = z6;
        if (zLIZ3 && C223000mn.LIZ) {
            z7 = true;
        } else {
            z7 = false;
        }
        playRequest3.LJJIJLIJ = z7;
        if (zLIZ3 && ColdBootPlayResumeNeverPrepareExp.LIZ()) {
            z8 = true;
        } else {
            z8 = false;
        }
        c20073313Zg.LIZ.LJJJI = z8;
        if (zLIZ3 && ColdBootDisablePlayerRecreateV2Exp.LIZ()) {
            z9 = true;
        } else {
            z9 = false;
        }
        PlayRequest playRequest4 = c20073313Zg.LIZ;
        playRequest4.LJJIL = z9;
        playRequest4.LJIJI = true;
        c20073313Zg.LJFF(str2);
        c20073313Zg.LJ(str);
        c20073313Zg.LIZ.LJJJJJ = z3;
        if (LJFF) {
            playActionType = PlayActionType.COLD_START;
        } else {
            playActionType = PlayActionType.CLICK;
        }
        c20073313Zg.LIZIZ(playActionType.name());
        PlayRequest playRequest5 = c20073313Zg.LIZ;
        playRequest5.LJIILJJIL = z4;
        playRequest5.LJJJ = false;
        playRequest5.LJJJLZIJ = false;
        playRequest5.LJJL = null;
        c20073313Zg.LIZLLL(C20065313We.LIZ(null, video.getOwnerAweme(), "TRI-Video"));
        boolean zLJJIIJZLJL = LJJIIJZLJL(video);
        PlayRequest playRequest6 = c20073313Zg.LIZ;
        playRequest6.LJJLIIIIJ = zLJJIIJZLJL;
        playRequest6.LJFF = null;
        Bundle bundleLIZ2 = C13Z2.LIZ(video.getMeta());
        c20073313Zg.LIZ.LJJLI = bundleLIZ2;
        if (bundleLIZ2.getInt("use_effect", 0) == 1) {
            c20073313Zg.LJ("nake_3d");
            if (LJII()) {
                IALog iALogLIZ4 = C20059413Tx.LIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("tryPlayWithInitialStart aid: ");
                sb4.append(sourceId);
                sb4.append(" setAutoStereoscopyParams true");
                iALogLIZ4.e("PlayerManagerImplA", StringBuilderCache.release(sb4));
            }
        }
        IPlayerManager.PlayHost playHost2 = this.LJ;
        if (playHost2 != null) {
            c20073313Zg.LIZ.LJJIIZI = playHost2.LLLLIL();
        }
        PlayRequest playRequestLIZ = c20073313Zg.LIZ();
        if (C00EY.LIZ.booleanValue()) {
            playRequestLIZ = C13ZU.LIZ(((C20080713as) new DataSource(C20079813aj.LIZ(video, C13ZU.LIZIZ(playRequestLIZ))).getDataProvider()).LIZ(), null);
        }
        LJFF = false;
        this.LIZ.prepare(playRequestLIZ);
        return "";
    }
}
