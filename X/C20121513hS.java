package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.view.Surface;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.simkit.model.builder.DashItemBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.MediaType;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13hS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20121513hS implements InterfaceC1674860tZp {
    public final InterfaceC1674890tZs LIZ;
    public final Aweme LIZIZ;
    public final ViewGroup LIZJ;
    public final int LIZLLL;
    public final ISimPlayer LJ;
    public final VideoSurfaceHolderImpl LJFF;
    public final C1678050tey LJI;
    public final ArrayList<InterfaceC1678060tez> LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    @Override // X.InterfaceC1674860tZp
    public final String getScaleType() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1674860tZp
    public final long getCurrentPosition() {
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        ISimPlayer iSimPlayer = this.LJ;
        if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
            return videoInfoProvider.getCurrentPosition();
        }
        return 0L;
    }

    @Override // X.InterfaceC1674860tZp
    public final void pause() {
        ISimPlayer iSimPlayer = this.LJ;
        if (iSimPlayer != null) {
            ISimPlayer.IPlayState playState = iSimPlayer.getPlayState();
            if (playState != null && playState.getState() == 5) {
                return;
            }
            iSimPlayer.pause();
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void stop() {
        ISimPlayer iSimPlayer = this.LJ;
        if (iSimPlayer != null) {
            ISimPlayer.IPlayState playState = iSimPlayer.getPlayState();
            if (playState != null && playState.getState() == 6) {
                return;
            }
            iSimPlayer.stop();
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void LIZJ() {
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        this.LJIIIZ = true;
        play();
        InterfaceC1674890tZs interfaceC1674890tZs = this.LIZ;
        boolean z = false;
        if (interfaceC1674890tZs != null && interfaceC1674890tZs.LIZJ()) {
            return;
        }
        ISimPlayer iSimPlayer = this.LJ;
        if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null && videoInfoProvider.isMute()) {
            z = true;
        }
        this.LJIIJ = z;
        setMute(true);
    }

    @Override // X.InterfaceC1674860tZp
    public final void release() {
        VideoItemParams videoItemParams;
        ISimPlayer iSimPlayer = this.LJ;
        if (iSimPlayer != null) {
            ISimPlayer.IPlayState playState = iSimPlayer.getPlayState();
            if (playState != null && playState.getState() == 7) {
                return;
            }
            if (!C1671410tUG.LIZLLL(this.LIZIZ)) {
                C1674880tZr c1674880tZr = InterfaceC1674890tZs.LIZ;
                InterfaceC1674890tZs interfaceC1674890tZs = this.LIZ;
                if (interfaceC1674890tZs != null) {
                    videoItemParams = interfaceC1674890tZs.getVideoItemParams();
                } else {
                    videoItemParams = null;
                }
                long currentPosition = getCurrentPosition();
                c1674880tZr.getClass();
                if (videoItemParams != null) {
                    HostProxy.getHostService().getHostVideoPlayerService().LJLL(0, currentPosition, videoItemParams);
                }
            }
            iSimPlayer.release();
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void play() {
        Integer numValueOf;
        Surface surface;
        List<String> urlList;
        String urlKey;
        MediaType mediaType;
        DashVideoInfo dashVideoInfo;
        Surface surface2;
        SimVideoUrlModel simVideoUrlModel;
        VideoUrlModel playAddr;
        List<BitRate> bitRate;
        int i;
        VideoUrlModel playAddr2;
        VideoUrlModel playAddr3;
        ISimPlayer iSimPlayer = this.LJ;
        if (iSimPlayer != null) {
            ISimPlayer.IPlayState playState = iSimPlayer.getPlayState();
            String ratio = null;
            if (playState != null && (numValueOf = Integer.valueOf(playState.getState())) != null) {
                if (numValueOf.intValue() == 0) {
                    Aweme aweme = this.LIZIZ;
                    int i2 = this.LIZLLL;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    SimDataBuilder simDataBuilder = new SimDataBuilder();
                    simDataBuilder.setSourceID(aweme.getAid());
                    C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
                    Video video = aweme.getVideo();
                    if (video != null && (playAddr3 = video.getPlayAddr()) != null) {
                        urlList = playAddr3.getUrlList();
                    } else {
                        urlList = null;
                    }
                    c20121713hUCreatePlayItem.LIZLLL = urlList;
                    Video video2 = aweme.getVideo();
                    if (video2 != null && (playAddr2 = video2.getPlayAddr()) != null) {
                        urlKey = playAddr2.getUrlKey();
                    } else {
                        urlKey = null;
                    }
                    c20121713hUCreatePlayItem.LIZIZ = urlKey;
                    c20121713hUCreatePlayItem.LIZJ = 0;
                    PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
                    playerOptionsBuilderPlayerOptions.setLoop(true);
                    playerOptionsBuilderPlayerOptions.setStartTime(i2);
                    if (C1671410tUG.LIZLLL(aweme)) {
                        mediaType = MediaType.AUDIO;
                    } else {
                        mediaType = MediaType.VIDEO;
                    }
                    playerOptionsBuilderPlayerOptions.setMediaType(mediaType);
                    playerOptionsBuilderPlayerOptions.setMute(false);
                    SimDataBuilder upToBuilder = playerOptionsBuilderPlayerOptions.setUpToBuilder();
                    DashItemBuilder dashItemBuilderCreateDashItem = upToBuilder.createDashItem();
                    Video video3 = aweme.getVideo();
                    if (video3 != null) {
                        dashVideoInfo = video3.getDashVideoInfo();
                    } else {
                        dashVideoInfo = null;
                    }
                    dashItemBuilderCreateDashItem.setDashVideoInfo(C20055313Si.LIZ(dashVideoInfo));
                    dashItemBuilderCreateDashItem.setUpToBuilder();
                    Video video4 = aweme.getVideo();
                    if (video4 != null && (bitRate = video4.getBitRate()) != null) {
                        for (BitRate bitRate2 : bitRate) {
                            C20121713hU c20121713hUCreatePlayItem2 = upToBuilder.createPlayItem();
                            if (bitRate2.isBytevc1() == 1) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            c20121713hUCreatePlayItem2.LIZJ = i;
                            c20121713hUCreatePlayItem2.LJ = bitRate2.getSize();
                            c20121713hUCreatePlayItem2.LIZIZ = bitRate2.getUrlKey();
                            c20121713hUCreatePlayItem2.LIZLLL = bitRate2.urlList();
                            C20121913hW c20121913hW = new C20121913hW(c20121713hUCreatePlayItem2);
                            c20121913hW.LIZ = bitRate2.getBitRate();
                            c20121913hW.LIZIZ = bitRate2.getGearName();
                            c20121913hW.LIZJ = bitRate2.getQualityType();
                            c20121713hUCreatePlayItem2.LJFF = c20121913hW;
                            c20121713hUCreatePlayItem2.LIZ();
                        }
                    }
                    Intrinsics.checkNotNull(upToBuilder);
                    PlayRequest playRequestBuildPlayRequest = upToBuilder.toBuild().buildPlayRequest();
                    playRequestBuildPlayRequest.getClass();
                    playRequestBuildPlayRequest.LJIIZILJ = "gamecp-detail-header";
                    iSimPlayer.prepare(playRequestBuildPlayRequest);
                    InterfaceC1310080k5T legacy = iSimPlayer.getLegacy();
                    if (legacy != null && (simVideoUrlModel = ((C1312000k8Z) legacy).LIZ.LIZLLL) != null) {
                        Video video5 = this.LIZIZ.getVideo();
                        if (video5 != null && (playAddr = video5.getPlayAddr()) != null) {
                            ratio = playAddr.getRatio();
                        }
                        simVideoUrlModel.setRatio(ratio);
                    }
                    iSimPlayer.setOnUIPlayListener(this.LJI);
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.LJFF;
                    if (videoSurfaceHolderImpl != null && (surface2 = videoSurfaceHolderImpl.getSurface()) != null) {
                        iSimPlayer.setSurface(surface2);
                    }
                    ISimPlayer.IVideoInfoProvider videoInfoProvider = iSimPlayer.getVideoInfoProvider();
                    if (videoInfoProvider != null) {
                        videoInfoProvider.startSamplePlayProgress();
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() == 5) {
                    iSimPlayer.setOnUIPlayListener(this.LJI);
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.LJFF;
                    if (videoSurfaceHolderImpl2 != null && (surface = videoSurfaceHolderImpl2.getSurface()) != null) {
                        iSimPlayer.setSurface(surface);
                    }
                    ISimPlayer.IVideoInfoProvider videoInfoProvider2 = iSimPlayer.getVideoInfoProvider();
                    if (videoInfoProvider2 != null) {
                        videoInfoProvider2.startSamplePlayProgress();
                    }
                    iSimPlayer.resume();
                }
            }
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJIIIIZZ = type;
    }

    @Override // X.InterfaceC1674860tZp
    public final void seek(float f) {
        ISimPlayer iSimPlayer = this.LJ;
        if (iSimPlayer != null) {
            iSimPlayer.seek(f);
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void setLoop(boolean z) {
        ISimPlayer iSimPlayer = this.LJ;
        if (iSimPlayer != null) {
            iSimPlayer.setLoop(z);
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void LIZIZ(InterfaceC1678060tez listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII.add(listener);
    }

    @Override // X.InterfaceC1674860tZp
    public final void setMute(boolean z) {
        ISimPlayer.IConfigSetter configSetter;
        ISimPlayer iSimPlayer = this.LJ;
        if (iSimPlayer != null && (configSetter = iSimPlayer.getConfigSetter()) != null) {
            configSetter.mute();
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0tey] */
    public C20121513hS(InterfaceC1674890tZs interfaceC1674890tZs, Context context, Aweme aweme, ViewGroup playCardContainerView, int i) {
        Object systemService;
        AudioManager audioManager;
        ISimPlayer.IConfigSetter configSetter;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(playCardContainerView, "playCardContainerView");
        this.LIZ = interfaceC1674890tZs;
        this.LIZIZ = aweme;
        this.LIZJ = playCardContainerView;
        this.LIZLLL = i;
        this.LJII = new ArrayList<>();
        this.LJIIIIZZ = "fill";
        ISimPlayer iSimPlayerCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
        this.LJ = iSimPlayerCreatePlayer;
        Unit unit = null;
        if (context == null) {
            systemService = null;
        } else {
            try {
                systemService = context.getSystemService("audio");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.pla85.gam118", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null) {
            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
            if (iSimPlayerCreatePlayer != null && (configSetter = iSimPlayerCreatePlayer.getConfigSetter()) != null) {
                float f = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
                configSetter.setVolume(f, f);
                unit = Unit.INSTANCE;
            }
        }
        Result.m1866constructorimpl(unit);
        final VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(this.LIZJ, false);
        this.LJFF = videoSurfaceHolderImplLJIIJ;
        videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0tqJ
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i2, int i3) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i2, int i3) {
                ISimPlayer iSimPlayer = this.a.LJ;
                if (iSimPlayer != null) {
                    iSimPlayer.setSurface(videoSurfaceHolderImplLJIIJ.getSurface(), true);
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                onSurfaceAvailable(i2, i3);
            }
        });
        this.LJI = new OnUIPlayListener() { // from class: X.0tey
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i2) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i2, float f2) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i2, f2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f2) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str) {
                Iterator<InterfaceC1678060tez> it = this.a.LJII.iterator();
                while (it.hasNext()) {
                    InterfaceC1678060tez next = it.next();
                    if (next != null) {
                        next.onPlayPause(str);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str) {
                Iterator<InterfaceC1678060tez> it = this.a.LJII.iterator();
                while (it.hasNext()) {
                    InterfaceC1678060tez next = it.next();
                    if (next != null) {
                        next.onPlayPrepare(str);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str) {
                Iterator<InterfaceC1678060tez> it = this.a.LJII.iterator();
                while (it.hasNext()) {
                    InterfaceC1678060tez next = it.next();
                    if (next != null) {
                        next.onPlayStop(str);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                InterfaceC1674890tZs interfaceC1674890tZs2;
                C20121513hS c20121513hS = this.a;
                if (!c20121513hS.LJIIIZ || ((interfaceC1674890tZs2 = c20121513hS.LIZ) != null && interfaceC1674890tZs2.LIZJ())) {
                    Iterator<InterfaceC1678060tez> it = this.a.LJII.iterator();
                    while (it.hasNext()) {
                        InterfaceC1678060tez next = it.next();
                        if (next != null) {
                            next.onPlaying(str);
                        }
                    }
                    return;
                }
                c20121513hS.LJIIIZ = false;
                c20121513hS.pause();
                c20121513hS.setMute(c20121513hS.LJIIJ);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str, boolean z) {
                Iterator<InterfaceC1678060tez> it = this.a.LJII.iterator();
                while (it.hasNext()) {
                    InterfaceC1678060tez next = it.next();
                    if (next != null) {
                        next.onBuffering(str, z);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str, int i2) {
                Iterator<InterfaceC1678060tez> it = this.a.LJII.iterator();
                while (it.hasNext()) {
                    InterfaceC1678060tez next = it.next();
                    if (next != null) {
                        next.onPlayCompleted(str, i2);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                Iterator<InterfaceC1678060tez> it = this.a.LJII.iterator();
                while (it.hasNext()) {
                    InterfaceC1678060tez next = it.next();
                    if (next != null) {
                        next.onPlayProgressChange(str, j, j2);
                    }
                }
            }
        };
    }
}
