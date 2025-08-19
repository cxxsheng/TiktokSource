package X;

import O.O;
import Y.AObjectS737S0100000_12;
import Y.ARunnableS170S0200000_39;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import androidx.core.graphics.drawable.IconCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.ICloudGamePreCheckApi;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext;
import com.bytedance.android.gamecp.host_api.cloudgame.RtcConfigure;
import com.bytedance.android.gamecp.host_api.cloudgame.VideoRecord;
import com.bytedance.android.gamecp.host_api.cloudgame.VideoRecordRequest;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.XplayApiImpl$10;
import com.bytedance.cloudplay.common.api.IDebugDelegate;
import com.bytedance.cloudplay.common.model.CGFunctionConfig;
import com.bytedance.cloudplay.common.model.CloudGameState;
import com.bytedance.cloudplay.common.model.MediaTypeEnhancementConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGVideoCaptureProvider$videoCaptureListener$1;
import com.bytedance.gamecp.cloudgame_impl.xplaylistener.CGXPlayWrapperListener;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.mp4parser.iso23001.part7.TrackEncryptionBox;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGamePermissionDelegate;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependCallBack;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueStateListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IResolutionInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.ITransfer$SendListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.LLamaRecordQuality;
import com.ss.android.ugc.aweme.plugin.xground.player.api.SeparateBizInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecordListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayManagerInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplaySceneConfig;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayStartParams;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayViewInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.auth.AuthSource;
import com.ss.android.ugc.aweme.plugin.xground.player.api.auth.realname.RealNameConfig;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.audio.CGAudioCaptureListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.location.CloudGameLocation;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.location.CloudGameLocationListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaDownloadListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaUploadListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGUploadStatusListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.permission.CGPermissionListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.video.CGVideoCaptureConfig;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.video.CGVideoCaptureListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.video.IVideoCaptureCallback;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl;
import io.reactivex.functions.BiConsumer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12Cp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19759612Cp implements IXPlayApiForLive {
    public volatile XplayViewInterface LIZ;
    public volatile CloudGameBizInterface LIZIZ;
    public volatile XplayManagerInterface LIZJ;
    public boolean LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public IXPlayApiForLive.PlayerListener LJI;
    public volatile ARunnableS170S0200000_39 LJII;
    public boolean LJIIIIZZ;
    public final C19759112Ck LJIIIZ = new C19759112Ck(this);

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final ResolutionInfoContext getResolutionInfoContext() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean waitingFirstFrame() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final ICloudGamePreCheckApi getCloudGamePreCheckApi() {
        return new ICloudGamePreCheckApi() { // from class: X.12DC
            @Override // com.bytedance.android.gamecp.host_api.cloudgame.ICloudGamePreCheckApi
            public final void getAgreementUrl(String gameId, Function6<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, Unit> callback) {
                Intrinsics.checkNotNullParameter(gameId, "gameId");
                Intrinsics.checkNotNullParameter(callback, "callback");
                XGroundPlayerDependImpl.LJ().getAgreementUrl(gameId, callback);
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.ICloudGamePreCheckApi
            public final void isActionFinished(String gameId, int i, Function3<? super Integer, ? super String, ? super Boolean, Unit> actionCallback) {
                Intrinsics.checkNotNullParameter(gameId, "gameId");
                Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
                XGroundPlayerDependImpl.LJ().isActionFinished(gameId, i, actionCallback);
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.ICloudGamePreCheckApi
            public final void uploadAction(String gameId, int i, Function2<? super Integer, ? super String, Unit> actionCallback) {
                Intrinsics.checkNotNullParameter(gameId, "gameId");
                Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
                XGroundPlayerDependImpl.LJ().uploadAction(gameId, i, actionCallback);
            }
        };
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final IXPlayApiForLive.IResolutionInfo getCurrentResolutionInfo() {
        return this.LJIIIZ.getCurrentResolutionInfo();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final List<IXPlayApiForLive.IResolutionInfo> getSupportResolutionInfos() {
        return this.LJIIIZ.getSupportResolutionInfos();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean LJIIIIZZ() {
        if (C855730Xaq.LIZJ.LIZ(0, "key_switch_net_permission_r") != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final View getView() {
        if (this.LIZ != null) {
            return this.LIZ.getView();
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void hideKeyboard() {
        C1EWE.LIZIZ(4, "XplayApiImpl", "hideKeyboard");
        this.LIZ.hideKeyboard();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean isEnableAudio() {
        if (this.LIZ != null && this.LIZ.isEnableAudio()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean isPlaying() {
        if (this.LIZ == null) {
            return false;
        }
        return this.LIZ.isPlaying();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean isPluginInstalled() {
        return XGroundPlayerDependImpl.LJ().isPluginInstalled();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void play() {
        C1EWE.LIZIZ(4, "XplayApiImpl", "play");
        this.LIZ.play();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void stop() {
        C1EWE.LIZIZ(4, "XplayApiImpl", "stop");
        this.LIZ.stop();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void stopVideoCapture() {
        if (this.LIZIZ != null) {
            this.LIZIZ.stopVideoCapture();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final C19759212Cl LIZLLL() {
        IResolutionInfo currentResolutionInfo;
        if (this.LIZ == null || !this.LJIIIIZZ || (currentResolutionInfo = this.LIZ.getCurrentResolutionInfo()) == null) {
            return null;
        }
        return new C19759212Cl(currentResolutionInfo);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJFF() {
        C855730Xaq.LIZJ.LIZLLL(1, "key_switch_net_permission_r");
        Keva.getRepo("cloud_game_keva").storeBoolean("KEY_CLOUD_GAME_OPEN_CELLULAR_ENHANCDMENT", true);
        LJI();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJI() {
        if (this.LIZ != null) {
            MediaTypeEnhancementConfig mediaTypeEnhancementConfig = new MediaTypeEnhancementConfig();
            mediaTypeEnhancementConfig.setEnhanceVideo(true);
            mediaTypeEnhancementConfig.setEnhanceAudio(true);
            this.LIZ.setCellularEnhancement(mediaTypeEnhancementConfig);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final String LJIIIZ() {
        if (this.LIZ != null && this.LIZ.getCloudGameState() != null) {
            return this.LIZ.getCloudGameState().getCore();
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean LJIIZILJ() {
        if (this.LIZ != null && this.LIZ.getCloudGameState() != null && this.LIZ.getCloudGameState().isArchiveGame()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean hasInit() {
        boolean z;
        if (this.LIZ != null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasInit =");
        sb.append(z);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final IXPlayApiForLive.IQueueToken joinQueue() {
        final IQueueToken iQueueTokenJoinQueue;
        if (this.LIZ == null || (iQueueTokenJoinQueue = this.LIZ.joinQueue()) == null) {
            return null;
        }
        return new IXPlayApiForLive.IQueueToken() { // from class: X.12DQ
            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final Object LIZ() {
                return iQueueTokenJoinQueue.getOriginGameTokenObject();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final long getActualWaitingTime() {
                return iQueueTokenJoinQueue.getActualWaitingTime();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final long getExpireTime() {
                return iQueueTokenJoinQueue.getExpireTime();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final String getGameId() {
                return iQueueTokenJoinQueue.getGameId();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final long getQueueEstimatedWaitingTime() {
                return iQueueTokenJoinQueue.getQueueEstimatedWaitingTime();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final String getQueueId() {
                return iQueueTokenJoinQueue.getQueueId();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final int getRankTotal() {
                return iQueueTokenJoinQueue.getRankTotal();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final int getRanking() {
                return iQueueTokenJoinQueue.getRanking();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final String getStateInfo() {
                return iQueueTokenJoinQueue.getStateInfo();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final String getSubChannel() {
                return iQueueTokenJoinQueue.getSubChannel();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final int getSurpass() {
                return iQueueTokenJoinQueue.getSurpass();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final long getWaitTime() {
                return iQueueTokenJoinQueue.getWaitTime();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final boolean isLocalExpire() {
                return iQueueTokenJoinQueue.isLocalExpire();
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
            public final IXPlayApiForLive.IQueueState getState() {
                switch (C12C8.LIZ[iQueueTokenJoinQueue.getState().ordinal()]) {
                    case 1:
                        return IXPlayApiForLive.IQueueState.ERROR;
                    case 2:
                        return IXPlayApiForLive.IQueueState.READY;
                    case 3:
                        return IXPlayApiForLive.IQueueState.EXPIRE;
                    case 4:
                        return IXPlayApiForLive.IQueueState.DEQUEUE;
                    case 5:
                        return IXPlayApiForLive.IQueueState.INQUEUE;
                    case 6:
                        return IXPlayApiForLive.IQueueState.RANKING;
                    default:
                        return IXPlayApiForLive.IQueueState.DEFULT_ERROR;
                }
            }
        };
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void pausePlay() {
        C1EWE.LIZIZ(4, "XplayApiImpl", "pausePlay");
        if (this.LIZ != null) {
            this.LIZ.pausePlay();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void resumePlay() {
        C1EWE.LIZIZ(4, "XplayApiImpl", "resumePlay");
        if (this.LIZ != null) {
            this.LIZ.resumePlay();
        }
    }

    public final void LJIJJ() {
        try {
            try {
                if (this.LJ) {
                    this.LJ = false;
                    IXPlayApiForLive.PlayerListener playerListener = this.LJI;
                    if (playerListener != null) {
                        playerListener.onInitFail(-99, "init cancel");
                    }
                } else if (this.LJFF) {
                    this.LJFF = false;
                    IXPlayApiForLive.PlayerListener playerListener2 = this.LJI;
                    if (playerListener2 != null) {
                        playerListener2.onFirstFrameCancel(-103, "first frame cancel");
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.XplayApiImpl", "cancelLastLoadProcessIfNeed", "java/lang/Exception", ProfileManager.VERSION);
                C1EWE.LIZ("XplayApiImpl", e);
            }
        } finally {
            this.LJI = null;
        }
    }

    public final List<IXPlayApiForLive.IResolutionInfo> LJJIFFI() {
        List<IResolutionInfo> supportResolutionInfos;
        if (this.LIZ == null || (supportResolutionInfos = this.LIZ.getSupportResolutionInfos()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(supportResolutionInfos.size());
        for (IResolutionInfo iResolutionInfo : supportResolutionInfos) {
            if (iResolutionInfo != null) {
                arrayList.add(new C19759212Cl(iResolutionInfo));
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean checkPluginReady() {
        boolean z = false;
        if (OldPluginService.createIPluginServicebyMonsterPlugin(false).getInstalledVersion("com.ss.android.ugc.aweme.plugin.xground.player") >= 25100000) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkPluginReady result ");
        sb.append(z);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final IXPlayApiForLive.CloudGameState getCloudGameState() {
        String podDc;
        String podId;
        String planId;
        String podDeviceModel;
        IXPlayApiForLive.CloudGameState cloudGameState = null;
        if (this.LIZ == null) {
            return null;
        }
        CloudGameState cloudGameState2 = this.LIZ.getCloudGameState();
        if (cloudGameState2 != null) {
            String initLogId = cloudGameState2.getInitLogId();
            String codecType = cloudGameState2.getCodecType();
            String core = cloudGameState2.getCore();
            String roomId = cloudGameState2.getRoomId();
            String businessParams = cloudGameState2.getBusinessParams();
            String productId = "unknown";
            if (cloudGameState2.getPodDc() == null) {
                podDc = "unknown";
            } else {
                podDc = cloudGameState2.getPodDc();
            }
            if (cloudGameState2.getPodId() == null) {
                podId = "unknown";
            } else {
                podId = cloudGameState2.getPodId();
            }
            if (cloudGameState2.getPlanId() == null) {
                planId = "unknown";
            } else {
                planId = cloudGameState2.getPlanId();
            }
            if (cloudGameState2.getProductId() != null) {
                productId = cloudGameState2.getProductId();
            }
            int supplierSdkType = cloudGameState2.getSupplierSdkType();
            boolean needClientLaunchAuth = cloudGameState2.getNeedClientLaunchAuth();
            String podGpuInfo = "";
            if (cloudGameState2.getPodDeviceModel() == null) {
                podDeviceModel = "";
            } else {
                podDeviceModel = cloudGameState2.getPodDeviceModel();
            }
            if (cloudGameState2.getPodGpuInfo() != null) {
                podGpuInfo = cloudGameState2.getPodGpuInfo();
            }
            cloudGameState = new IXPlayApiForLive.CloudGameState(initLogId, codecType, supplierSdkType, core, roomId, businessParams, needClientLaunchAuth, podDc, podId, planId, productId, podDeviceModel, podGpuInfo);
        }
        return cloudGameState;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final Map<String, String> getXplayCommonParams() {
        HashMap map = new HashMap(2);
        try {
            map.put("logId", this.LIZ.getCloudGameState().getInitLogId());
            map.put("rtcRoomId", this.LIZ.getCloudGameState().getRoomId());
            map.put("rtc_room_id", this.LIZ.getCloudGameState().getRoomId());
            map.put("core", this.LIZ.getCloudGameState().getCore());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.XplayApiImpl", "getXplayCommonParams", "java/lang/Exception", ProfileManager.VERSION);
            C1EWE.LIZLLL("XplayApiImpl", "getXplayCommonParams error", e);
        }
        C1EWE.LIZIZ(4, "XplayApiImpl", "commonParam " + map);
        return map;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void switchResolution(IXPlayApiForLive.IResolutionInfo iResolutionInfo) {
        this.LJIIIZ.switchResolutionInfo(iResolutionInfo, true);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJ(final C123F c123f) {
        if (this.LIZIZ != null) {
            this.LIZIZ.setMediaUploadListener(new CGMediaUploadListener() { // from class: X.123J
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaUploadListener
                public final void onUploadAlbumImage() {
                    c123f.onUploadAlbumImage();
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJII(final C197343122w c197343122w) {
        if (this.LIZIZ != null) {
            this.LIZIZ.setLocationListener(new CloudGameLocationListener() { // from class: X.1235
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v0, types: [X.0axY] */
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.location.CloudGameLocationListener
                public final void onRequestCurrentLocation(final Function4<? super Integer, ? super CloudGameLocation, ? super String, ? super String, Unit> function4) {
                    c197343122w.LIZ(new Function4() { // from class: X.0axY
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            Function4 function42 = function4;
                            C959200axX c959200axX = (C959200axX) obj2;
                            if (c959200axX != null) {
                                function42.invoke(obj, new CloudGameLocation(c959200axX.LIZ, c959200axX.LIZIZ, c959200axX.LIZJ, c959200axX.LIZLLL), obj3, obj4);
                                return null;
                            }
                            function42.invoke(obj, null, obj3, obj4);
                            return null;
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJIIJJI(final C122M c122m) {
        if (this.LIZIZ != null) {
            this.LIZIZ.setAudioCaptureListener(new CGAudioCaptureListener() { // from class: X.122P
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.audio.CGAudioCaptureListener
                public final void onAudioCaptureStateChanged(boolean z) {
                    C122O c122o = c122m;
                    if (c122o != null) {
                        c122o.onAudioCaptureStateChanged(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJIILIIL(AnonymousClass1247 anonymousClass1247) {
        if (this.LIZIZ != null) {
            this.LIZIZ.setBusinessListener(new C12CB(this, anonymousClass1247));
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJIILJJIL(final C197328122h c197328122h) {
        if (this.LIZIZ != null) {
            this.LIZIZ.addPermissionListener(new CGPermissionListener() { // from class: X.0PKZ
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.permission.CGPermissionListener
                public final void requestPermissionList(List<String> list, Function1<? super List<Integer>, Unit> function1) {
                    C0PKY c0pky = c197328122h;
                    if (c0pky != null) {
                        c0pky.requestPermissionList(list, function1);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJIJ(final AnonymousClass1232 anonymousClass1232) {
        if (this.LIZIZ != null) {
            this.LIZIZ.setMediaDownloadListener(new CGMediaDownloadListener() { // from class: X.12D9
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaDownloadListener
                public final void onSaveImageWithUrl(String str) {
                    anonymousClass1232.onSaveImageWithUrl(str);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaDownloadListener
                public final void onSaveVideoWithUrl(String str) {
                    anonymousClass1232.onSaveVideoWithUrl(str);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaDownloadListener
                public final void onRemoteUploadFileStatus(int i, int i2, int i3) {
                    anonymousClass1232.LIZ();
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void attachContext(Context context) {
        if (this.LIZ != null) {
            this.LIZ.attachContext(context);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void auth(final Function3<? super Integer, ? super String, ? super Map<String, String>, Unit> function3) {
        this.LIZIZ.auth(new DependCallBack() { // from class: X.12CD
            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.DependCallBack
            public final void onResult(int i, String str, Map map) {
                C19759612Cp c19759612Cp = this.LIZ;
                Function3 function32 = function3;
                c19759612Cp.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("auth code == ");
                sb.append(i);
                sb.append(" msg = ");
                sb.append(str);
                C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
                function32.invoke(Integer.valueOf(i), str, map);
            }
        });
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void enableAudio(boolean z) {
        if (this.LIZ != null) {
            this.LIZ.enableAudio(z);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void enableAudioCapture(boolean z) {
        C1EWE.LIZIZ(4, "XplayApiImpl", "enableRecordAudio");
        this.LIZ.enableAudioCapture(z);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void isCollected(IXPlayApiForLive.DependCallBack dependCallBack) {
        if (this.LIZIZ != null) {
            this.LIZIZ.isCollected(new C968140bBx(dependCallBack));
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void setPermissionDelegate(final IXPlayApiForLive.CloudGamePermissionDelegate cloudGamePermissionDelegate) {
        if (this.LIZIZ != null) {
            this.LIZIZ.setPermissionDelegate(new CloudGamePermissionDelegate() { // from class: X.12Cu
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGamePermissionDelegate
                public final void onRequestCameraPermission(int i, Function1<? super Boolean, Unit> function1) {
                    cloudGamePermissionDelegate.onRequestCameraPermission(i, function1);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGamePermissionDelegate
                public final void onRequestReadPermission(int i, Function1<? super Boolean, Unit> function1) {
                    cloudGamePermissionDelegate.onRequestReadPermission(i, function1);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGamePermissionDelegate
                public final void onRequestWritePermission(int i, Function1<? super Boolean, Unit> function1) {
                    cloudGamePermissionDelegate.onRequestWritePermission(i, function1);
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void stopVideoRecord(VideoRecord videoRecord) {
        if (this.LIZIZ != null) {
            this.LIZIZ.stopVideoRecord(LJJ(videoRecord));
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LIZJ(final CGVideoCaptureProvider$videoCaptureListener$1 cGVideoCaptureProvider$videoCaptureListener$1) {
        CGVideoCaptureListener cGVideoCaptureListener;
        if (this.LIZIZ != null) {
            CloudGameBizInterface cloudGameBizInterface = this.LIZIZ;
            if (cGVideoCaptureProvider$videoCaptureListener$1 == null) {
                cGVideoCaptureListener = null;
            } else {
                cGVideoCaptureListener = new CGVideoCaptureListener() { // from class: X.122z
                    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.video.CGVideoCaptureListener
                    public final void onEnableVideoCapture(boolean z, int i, int i2, int i3) {
                        cGVideoCaptureProvider$videoCaptureListener$1.onEnableVideoCapture(z, i, i2, i3);
                    }
                };
            }
            cloudGameBizInterface.setVideoCaptureListener(cGVideoCaptureListener);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJIIJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInStreamDebugMode, value=");
        sb.append(z);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        this.LIZLLL = z;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void exitQueue(IXPlayApiForLive.IQueueToken iQueueToken) {
        C127E c127e;
        if (this.LIZ != null) {
            XplayViewInterface xplayViewInterface = this.LIZ;
            if (iQueueToken == null) {
                c127e = null;
            } else {
                c127e = new C127E(iQueueToken);
            }
            xplayViewInterface.quitQueue(c127e);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void initCore(IXPlayApiForLive.PlayerListener playerListener) {
        XplayApiImpl$10 xplayApiImpl$10;
        C1EWE.LIZIZ(4, "XplayApiImpl", "reset player listener");
        this.LJI = playerListener;
        if (this.LIZ != null) {
            XplayViewInterface xplayViewInterface = this.LIZ;
            if (playerListener == null) {
                xplayApiImpl$10 = null;
            } else {
                xplayApiImpl$10 = new XplayApiImpl$10(this, playerListener);
            }
            xplayViewInterface.initCore(xplayApiImpl$10);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean isVideoRecording(VideoRecord videoRecord) {
        if (this.LIZIZ != null) {
            return this.LIZIZ.isVideoRecording(LJJ(videoRecord));
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void pureDetect(BiConsumer<Integer, Integer> biConsumer) {
        if (this.LIZ == null) {
            return;
        }
        this.LIZ.pureDetect(new AObjectS737S0100000_12(biConsumer, 0));
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void setPureDetectCallback(BiConsumer<Integer, Integer> biConsumer) {
        if (this.LIZ == null) {
            return;
        }
        this.LIZ.setPureDetectCallback(new AObjectS737S0100000_12(biConsumer, 1));
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void setQueueStateListener(final IXPlayApiForLive.IQueueStateListener iQueueStateListener) {
        C1EWE.LIZIZ(4, "XplayApiImpl", "setQueueStateListener");
        if (this.LIZ == null) {
            C1EWE.LIZIZ(4, "XplayApiImpl", "setQueueStateListener instance == null");
        } else {
            this.LIZ.setQueueStateListener(new IQueueStateListener() { // from class: X.12CI
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueStateListener
                public final void onStateChange(final IQueueToken iQueueToken) {
                    C19759612Cp c19759612Cp = this.LIZ;
                    IXPlayApiForLive.IQueueStateListener iQueueStateListener2 = iQueueStateListener;
                    c19759612Cp.getClass();
                    if (iQueueToken == null) {
                        iQueueStateListener2.onStateChange(null);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("QueueStateChange");
                    sb.append(iQueueToken);
                    C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
                    iQueueStateListener2.onStateChange(new IXPlayApiForLive.IQueueToken() { // from class: X.12DP
                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final Object LIZ() {
                            return iQueueToken.getOriginGameTokenObject();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final long getActualWaitingTime() {
                            return iQueueToken.getActualWaitingTime();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final long getExpireTime() {
                            return iQueueToken.getExpireTime();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final String getGameId() {
                            return iQueueToken.getGameId();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final long getQueueEstimatedWaitingTime() {
                            return iQueueToken.getQueueEstimatedWaitingTime();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final String getQueueId() {
                            return iQueueToken.getQueueId();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final int getRankTotal() {
                            return iQueueToken.getRankTotal();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final int getRanking() {
                            return iQueueToken.getRanking();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final String getStateInfo() {
                            return iQueueToken.getStateInfo();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final String getSubChannel() {
                            return iQueueToken.getSubChannel();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final int getSurpass() {
                            return iQueueToken.getSurpass();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final long getWaitTime() {
                            return iQueueToken.getWaitTime();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final boolean isLocalExpire() {
                            return iQueueToken.isLocalExpire();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IQueueToken
                        public final IXPlayApiForLive.IQueueState getState() {
                            switch (C12C8.LIZ[iQueueToken.getState().ordinal()]) {
                                case 1:
                                    return IXPlayApiForLive.IQueueState.ERROR;
                                case 2:
                                    return IXPlayApiForLive.IQueueState.READY;
                                case 3:
                                    return IXPlayApiForLive.IQueueState.EXPIRE;
                                case 4:
                                    return IXPlayApiForLive.IQueueState.DEQUEUE;
                                case 5:
                                    return IXPlayApiForLive.IQueueState.INQUEUE;
                                case 6:
                                    return IXPlayApiForLive.IQueueState.RANKING;
                                default:
                                    return IXPlayApiForLive.IQueueState.DEFULT_ERROR;
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void showShortcutGuideDialog(Context context) {
        SeparateBizInterface separateBizInterfaceCreateSeparateBusiness = XGroundPlayerService.Companion.get().createSeparateBusiness(context, null);
        if (separateBizInterfaceCreateSeparateBusiness != null) {
            separateBizInterfaceCreateSeparateBusiness.showShortcutGuideDialog();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void startVideoRecord(final VideoRecordRequest videoRecordRequest) {
        VideoRecordListener videoRecordListener;
        if (this.LIZIZ != null) {
            CloudGameBizInterface cloudGameBizInterface = this.LIZIZ;
            com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecordRequest videoRecordRequest2 = null;
            if (videoRecordRequest != null) {
                if (videoRecordRequest.LIZIZ != null) {
                    videoRecordListener = new VideoRecordListener() { // from class: X.12Ct
                        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecordListener
                        public final void onUploadProgress(float f) {
                        }

                        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecordListener
                        public final void onReachMaxRecordTime(com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecord videoRecord) {
                            com.bytedance.android.gamecp.host_api.cloudgame.VideoRecordListener videoRecordListener2 = videoRecordRequest.LIZIZ;
                            this.LIZIZ.getClass();
                            videoRecordListener2.onReachMaxRecordTime(C19759612Cp.LJIL(videoRecord));
                        }

                        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecordListener
                        public final void onComplete(int i, String str, com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecord videoRecord) {
                            com.bytedance.android.gamecp.host_api.cloudgame.VideoRecordListener videoRecordListener2 = videoRecordRequest.LIZIZ;
                            this.LIZIZ.getClass();
                            videoRecordListener2.onComplete(i, str, C19759612Cp.LJIL(videoRecord));
                        }

                        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecordListener
                        public final void onStart(int i, String str, com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecord videoRecord) {
                            com.bytedance.android.gamecp.host_api.cloudgame.VideoRecordListener videoRecordListener2 = videoRecordRequest.LIZIZ;
                            this.LIZIZ.getClass();
                            videoRecordListener2.onStart(i, str, C19759612Cp.LJIL(videoRecord));
                        }

                        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecordListener
                        public final void onStop(int i, String str, com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecord videoRecord) {
                            com.bytedance.android.gamecp.host_api.cloudgame.VideoRecordListener videoRecordListener2 = videoRecordRequest.LIZIZ;
                            this.LIZIZ.getClass();
                            videoRecordListener2.onStop(i, str, C19759612Cp.LJIL(videoRecord));
                        }
                    };
                } else {
                    videoRecordListener = null;
                }
                videoRecordRequest2 = new com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecordRequest(videoRecordRequest.LIZ, (LLamaRecordQuality) null, videoRecordListener);
            }
            cloudGameBizInterface.startVideoRecord(videoRecordRequest2);
        }
    }

    public static RealNameConfig LJIJJLI(IXPlayApiForLive.RealNameConfig realNameConfig) {
        RealNameConfig realNameConfig2 = new RealNameConfig();
        String str = realNameConfig.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        realNameConfig2.LIZ = str;
        String str2 = realNameConfig.LIZIZ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        realNameConfig2.LIZIZ = str2;
        String str3 = realNameConfig.LIZJ;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        realNameConfig2.LIZJ = str3;
        AuthSource authSource = AuthSource.INTERACTIVE_COMMAND;
        Intrinsics.checkNotNullParameter(authSource, "<set-?>");
        realNameConfig2.LIZLLL = authSource;
        return realNameConfig2;
    }

    public static VideoRecord LJIL(com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecord videoRecord) {
        if (videoRecord == null) {
            return null;
        }
        VideoRecord videoRecord2 = new VideoRecord(videoRecord.getRecordId());
        videoRecord2.LIZIZ = videoRecord.LIZIZ;
        videoRecord2.LIZJ = videoRecord.LIZJ;
        videoRecord2.LIZLLL = videoRecord.getStatus();
        videoRecord2.LJ = videoRecord.LJ;
        videoRecord2.LJFF = videoRecord.LJFF;
        return videoRecord2;
    }

    public static com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecord LJJ(VideoRecord videoRecord) {
        if (videoRecord == null) {
            return null;
        }
        com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecord videoRecord2 = new com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecord(videoRecord.getRecordId());
        videoRecord2.setStartRecordTime(videoRecord.getStartRecordTime());
        videoRecord2.setMaxSupportRecordTime(videoRecord.LIZJ);
        videoRecord2.setStatus(videoRecord.LIZLLL);
        videoRecord2.setTos(videoRecord.getTos());
        videoRecord2.setSize(videoRecord.getSize());
        return videoRecord2;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJIILLIIL(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("action", "return_douyin_auth_result");
            jSONObject2.put("data", jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            C1EWE.LIZIZ(4, "XplayApiImpl", O.C("sendCustomMsg2Middleware ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            if (this.LIZ != null) {
                this.LIZ.sendCustomMsg2Middleware(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.XplayApiImpl", "sendCustomMsg2Middleware", "java/lang/Throwable", ProfileManager.VERSION);
            C1EWE.LIZLLL("XplayApiImpl", "sendCustomMsg2Middleware fail", th);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean LJIJI(int i) {
        if (this.LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setMaxRate, maxKbps = ");
            sb.append(i);
            sb.append(", but inStreamDebug");
            C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("switchMaxRate = ");
        sb2.append(i);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb2));
        if (this.LIZ == null) {
            return false;
        }
        this.LIZ.sendStreamingParameter(0, 0, 0, i, 0);
        return true;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean setFps(int i) {
        if (this.LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setFps, fps = ");
            sb.append(i);
            sb.append(", but inStreamDebug");
            C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setFps ");
        sb2.append(i);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb2));
        if (i < 0 || this.LIZ == null) {
            return false;
        }
        this.LIZ.sendStreamingParameter(0, 0, i, 0, 0);
        return true;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void stop(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": stop release = ");
        sb.append(z);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        if (this.LIZ != null) {
            this.LIZ.stop(z);
        }
        if (z) {
            LJIJJ();
            if (this.LIZIZ != null) {
                this.LIZIZ.release();
                this.LIZIZ = null;
            }
            if (this.LIZJ != null) {
                this.LIZJ.release();
                this.LIZJ = null;
            } else {
                C1EWE.LIZIZ(4, "XplayApiImpl", "xPlayManager == null");
            }
            this.LIZ = null;
            this.LJII = null;
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void addMonitorCommonParams(String str, Object obj) {
        if (this.LIZIZ != null) {
            this.LIZIZ.addMonitorCommonParams(str, obj);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void collect(boolean z, IXPlayApiForLive.DependCallBack dependCallBack) {
        if (this.LIZIZ != null) {
            this.LIZIZ.collect(z, new C968140bBx(dependCallBack));
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void notifyContainerState(long j, boolean z) {
        if (this.LIZ != null) {
            this.LIZ.notifyContainerState(j, z);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void installPlugin(boolean z, final IXPlayApiForLive.IPluginInstallListener iPluginInstallListener) {
        InterfaceC789150Uqk interfaceC789150Uqk;
        XGroundPlayerDepend xGroundPlayerDependLJ = XGroundPlayerDependImpl.LJ();
        if (iPluginInstallListener == null) {
            interfaceC789150Uqk = null;
        } else {
            interfaceC789150Uqk = new InterfaceC789150Uqk() { // from class: X.12D4
                @Override // X.InterfaceC789150Uqk
                public final void onFailed(String str, boolean z2) {
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailedInMainThread(String str, boolean z2, int i) {
                    C789140Uqj.LIZ(this, str, z2, i);
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onSuccessInMainThread(String str, boolean z2) {
                    C789140Uqj.LIZIZ(this, str, z2);
                }

                @Override // X.InterfaceC789150Uqk
                public final void onSuccess(String str, boolean z2) {
                    iPluginInstallListener.onSuccess(str, z2);
                }

                @Override // X.InterfaceC789150Uqk
                public final void onFailed(String str, boolean z2, int i) {
                    iPluginInstallListener.onFailed(str, z2, i);
                }
            };
        }
        xGroundPlayerDependLJ.LIZ(z, interfaceC789150Uqk);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJIILL(C19759812Cr c19759812Cr, final C197340122t c197340122t) {
        IVideoCaptureCallback iVideoCaptureCallback;
        if (this.LIZIZ != null) {
            CloudGameBizInterface cloudGameBizInterface = this.LIZIZ;
            CGVideoCaptureConfig cGVideoCaptureConfig = new CGVideoCaptureConfig(c19759812Cr.LIZ, c19759812Cr.LIZIZ, c19759812Cr.LIZJ, c19759812Cr.LIZLLL, c19759812Cr.LJ, c19759812Cr.LJFF, c19759812Cr.LJI, c19759812Cr.LJII, c19759812Cr.LJIIIIZZ);
            if (c197340122t == null) {
                iVideoCaptureCallback = null;
            } else {
                iVideoCaptureCallback = new IVideoCaptureCallback() { // from class: X.12D5
                    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.video.IVideoCaptureCallback
                    public final void onCameraInitialized(Size size) {
                        c197340122t.onCameraInitialized(size);
                    }

                    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.video.IVideoCaptureCallback
                    public final void onError(int i, String str) {
                        c197340122t.onError(i, str);
                    }
                };
            }
            cloudGameBizInterface.startVideoCapture(cGVideoCaptureConfig, iVideoCaptureCallback);
        }
    }

    public final IXPlayApiForLive.IResolutionInfo LJJI(Comparator<IXPlayApiForLive.IResolutionInfo> comparator, Function2<IXPlayApiForLive.IResolutionInfo, IXPlayApiForLive.IResolutionInfo, Boolean> function2) {
        ArrayList arrayList = new ArrayList();
        List<IXPlayApiForLive.IResolutionInfo> listLJJIFFI = LJJIFFI();
        if (listLJJIFFI != null) {
            arrayList.addAll(listLJJIFFI);
        }
        C19759212Cl c19759212ClLIZLLL = LIZLLL();
        Collections.sort(arrayList, comparator);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IXPlayApiForLive.IResolutionInfo iResolutionInfo = (IXPlayApiForLive.IResolutionInfo) it.next();
            if (function2.invoke(iResolutionInfo, c19759212ClLIZLLL).booleanValue()) {
                return iResolutionInfo;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void initWithQueue(IXPlayApiForLive.IQueueToken iQueueToken, IXPlayApiForLive.PlayerListener playerListener) {
        C127E c127e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initWithQueue queueToken = ");
        sb.append(iQueueToken);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        this.LJI = playerListener;
        this.LJIIIIZZ = false;
        this.LJFF = false;
        if (this.LIZ != null) {
            XplayViewInterface xplayViewInterface = this.LIZ;
            XplayApiImpl$10 xplayApiImpl$10 = null;
            if (iQueueToken == null) {
                c127e = null;
            } else {
                c127e = new C127E(iQueueToken);
            }
            if (playerListener != null) {
                xplayApiImpl$10 = new XplayApiImpl$10(this, playerListener);
            }
            xplayViewInterface.initWithQueue(c127e, xplayApiImpl$10);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void preConnectInit(Context context, String str) {
        SeparateBizInterface separateBizInterfaceCreateSeparateBusiness = XGroundPlayerService.Companion.get().createSeparateBusiness(context, null);
        if (separateBizInterfaceCreateSeparateBusiness == null) {
            C1EWE.LIZIZ(6, "XplayApiImpl", "fail to get bizInterface when preConnectInit");
        } else {
            C1EWE.LIZIZ(4, "XplayApiImpl", "success to get bizInterface when preConnectInit");
            separateBizInterfaceCreateSeparateBusiness.preloadScene(new XplaySceneConfig(str));
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LIZ(int i, int i2) {
        if (!this.LIZLLL) {
            C1EWE.LIZIZ(4, "XplayApiImpl", "sendDebugStreamingParameter, but not inStreamDebug");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendDebugStreamingParameter, width = ");
        sb.append(0);
        sb.append(", height = ");
        sb.append(0);
        sb.append(", frameRate = ");
        sb.append(i);
        sb.append(", maxKbps = ");
        sb.append(i2);
        sb.append(", minKbps = ");
        sb.append(0);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        if (this.LIZ != null) {
            this.LIZ.sendStreamingParameter(0, 0, i, i2, 0);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void sendCustomMessage(final String str, final Function2<? super Boolean, ? super String, Unit> function2) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCustomMessage content ");
        sb.append(str);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        if (this.LIZ != null && this.LJIIIIZZ) {
            try {
                if (getCloudGameState().getCore().toLowerCase(Locale.ROOT).contains(TrackEncryptionBox.TYPE)) {
                    if (function2 != null) {
                        function2.invoke(Boolean.FALSE, "tenc not support send msg");
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.XplayApiImpl", "sendCustomMessage", "java/lang/Throwable", ProfileManager.VERSION);
                C1EWE.LIZLLL("XplayApiImpl", "tenc not support send msg", th);
            }
            this.LIZ.sendCustomMessage(str, new ITransfer$SendListener() { // from class: X.12Cs
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.ITransfer$SendListener
                public final void onSendResult(boolean z2, int i, String str2, String str3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sendCustomMessage content ");
                    sb2.append(str);
                    sb2.append("success = ");
                    sb2.append(z2);
                    sb2.append("seq = ");
                    sb2.append(str3);
                    C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb2));
                    Function2 function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.valueOf(z2), str3);
                    }
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendCustomMessage fail instance null? ");
        if (this.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append(" initSuccess ");
        sb2.append(this.LJIIIIZZ);
        C1EWE.LIZIZ(6, "XplayApiImpl", StringBuilderCache.release(sb2));
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, "");
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LIZIZ(Uri uri, int i, final C123D c123d) {
        if (this.LIZIZ != null) {
            this.LIZIZ.uploadMediaFile(uri, i, new CGUploadStatusListener() { // from class: X.12D6
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGUploadStatusListener
                public final void onStart() {
                    C12D7 c12d7 = c123d;
                    if (c12d7 != null) {
                        c12d7.onStart();
                    }
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGUploadStatusListener
                public final void onSucceed() {
                    C12D7 c12d7 = c123d;
                    if (c12d7 != null) {
                        c12d7.onSucceed();
                    }
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGUploadStatusListener
                public final void onFailed(String str) {
                    C12D7 c12d7 = c123d;
                    if (c12d7 != null) {
                        c12d7.onFailed(str);
                    }
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGUploadStatusListener
                public final void onProgress(long j, long j2, float f) {
                    C12D7 c12d7 = c123d;
                    if (c12d7 != null) {
                        c12d7.LIZ();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final boolean isShortcutExist(Context context, String str, String str2) {
        SeparateBizInterface separateBizInterfaceCreateSeparateBusiness = XGroundPlayerService.Companion.get().createSeparateBusiness(context, null);
        if (separateBizInterfaceCreateSeparateBusiness != null) {
            return separateBizInterfaceCreateSeparateBusiness.isShortcutExist(str, str2);
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void cloudGameRealName(final Context context, final IXPlayApiForLive.RealNameConfig realNameConfig, final IXPlayApiForLive.DependCallBack dependCallBack, final IXPlayApiForLive.BusinessListener businessListener) {
        if (context instanceof FragmentActivity) {
            if (isPluginInstalled()) {
                SeparateBizInterface separateBizInterfaceCreateSeparateBusiness = XGroundPlayerService.Companion.get().createSeparateBusiness(context, null);
                if (separateBizInterfaceCreateSeparateBusiness != null) {
                    separateBizInterfaceCreateSeparateBusiness.cloudGameRealName((FragmentActivity) context, LJIJJLI(realNameConfig), new C968150bBy(dependCallBack), new C12CE(businessListener));
                    return;
                }
                return;
            }
            installPlugin(false, new IXPlayApiForLive.IPluginInstallListener() { // from class: X.12Cq
                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IPluginInstallListener
                public final void onSuccess(String str, boolean z) {
                    C1EWE.LIZIZ(4, "XplayApiImpl", "cloudGameRealName install plugin success");
                    SeparateBizInterface separateBizInterfaceCreateSeparateBusiness2 = XGroundPlayerService.Companion.get().createSeparateBusiness(context, null);
                    if (separateBizInterfaceCreateSeparateBusiness2 != null) {
                        FragmentActivity fragmentActivity = (FragmentActivity) context;
                        C19759612Cp c19759612Cp = this.LJ;
                        IXPlayApiForLive.RealNameConfig realNameConfig2 = realNameConfig;
                        c19759612Cp.getClass();
                        RealNameConfig realNameConfigLJIJJLI = C19759612Cp.LJIJJLI(realNameConfig2);
                        C19759612Cp c19759612Cp2 = this.LJ;
                        IXPlayApiForLive.DependCallBack dependCallBack2 = dependCallBack;
                        c19759612Cp2.getClass();
                        C968150bBy c968150bBy = new C968150bBy(dependCallBack2);
                        C19759612Cp c19759612Cp3 = this.LJ;
                        IXPlayApiForLive.BusinessListener businessListener2 = businessListener;
                        c19759612Cp3.getClass();
                        separateBizInterfaceCreateSeparateBusiness2.cloudGameRealName(fragmentActivity, realNameConfigLJIJJLI, c968150bBy, new C12CE(businessListener2));
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IPluginInstallListener
                public final void onFailed(String str, boolean z, int i) {
                    C1EWE.LIZIZ(4, "XplayApiImpl", "cloudGameRealName install plugin failed");
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void updateShortcut(Context context, String str, String str2, IconCompat iconCompat, String str3, String str4, IXPlayApiForLive.DependCallBack dependCallBack) {
        SeparateBizInterface separateBizInterfaceCreateSeparateBusiness = XGroundPlayerService.Companion.get().createSeparateBusiness(context, null);
        if (separateBizInterfaceCreateSeparateBusiness != null) {
            separateBizInterfaceCreateSeparateBusiness.updateShortcut(str, str2, iconCompat, str3, str4, new C968140bBx(dependCallBack));
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void initCloudGameBusiness(FragmentActivity fragmentActivity, String str, String str2, int i, String str3, Map<String, String> map, IXPlayApiForLive.PlayerListener playerListener) {
        boolean zIsBoe;
        if (this.LIZIZ != null) {
            try {
                zIsBoe = HostProxy.getHostService().getHostContext().isBoe();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.XplayApiImpl", "initCloudGameBusiness", "java/lang/Throwable", ProfileManager.VERSION);
                C1EWE.LIZLLL("XplayApiImpl", "isBoe", th);
                zIsBoe = false;
            }
            C1EWE.LIZIZ(4, "XplayApiImpl", "isBoe " + zIsBoe);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("game_name", str);
            jsonObject.addProperty("enter_form", "live_shortvideo");
            jsonObject.addProperty("orientation", Integer.valueOf(i));
            jsonObject.addProperty("game_icon", str2);
            if (map != null) {
                if (map.containsKey("aweme_id")) {
                    jsonObject.addProperty("aweme_id", map.get("aweme_id"));
                }
                if (map.containsKey("aweme_author_id")) {
                    jsonObject.addProperty("aweme_author_id", map.get("aweme_author_id"));
                }
            }
            this.LIZIZ.init(fragmentActivity, new CloudGameInfo(str3, jsonObject.toString(), zIsBoe), new C12CB(this, playerListener));
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void addShortCut(Context context, String str, String str2, IconCompat iconCompat, String str3, String str4, boolean z, IXPlayApiForLive.DependCallBack dependCallBack) {
        SeparateBizInterface separateBizInterfaceCreateSeparateBusiness = XGroundPlayerService.Companion.get().createSeparateBusiness(context, null);
        if (separateBizInterfaceCreateSeparateBusiness != null) {
            separateBizInterfaceCreateSeparateBusiness.addShortCut(str, str2, iconCompat, str3, str4, z, new C968140bBx(dependCallBack));
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive
    public final void LJIIL(String str, String str2, String str3, String str4, int i, int i2, Map map, Map map2, Map map3, String str5, String str6, RtcConfigure rtcConfigure, Map map4, final AnonymousClass1266 anonymousClass1266, CGXPlayWrapperListener cGXPlayWrapperListener) {
        boolean zIsBoe;
        IDebugDelegate iDebugDelegate;
        XplayApiImpl$10 xplayApiImpl$10;
        C1EWE.LIZIZ(4, "XplayApiImpl", "initRequest gameId = " + str + " channel = " + str2 + "extra2Game = " + map + " displayWidth = " + i + " displayHeight = " + i2 + "rtcConfig = " + rtcConfigure.toString());
        LJIJJ();
        this.LJ = true;
        this.LJIIIIZZ = false;
        this.LJFF = false;
        this.LJI = cGXPlayWrapperListener;
        try {
            zIsBoe = HostProxy.getHostService().getHostContext().isBoe();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.XplayApiImpl", "initRequest", "java/lang/Throwable", ProfileManager.VERSION);
            C1EWE.LIZLLL("XplayApiImpl", "isBoe", th);
            zIsBoe = false;
        }
        C1EWE.LIZIZ(4, "XplayApiImpl", "isBoe " + zIsBoe);
        XGroundPlayerService.Companion companion = XGroundPlayerService.Companion;
        this.LIZJ = companion.get().createXplayManager();
        if (zIsBoe) {
            this.LIZJ.setBoeEvn(true);
        }
        this.LIZIZ = companion.get().createCloudGameBusiness(null);
        this.LIZ = companion.get().createXplayView(this.LIZIZ);
        companion.get().initialize(HostProxy.getHostService().getHostContext().getAppContext(), str3, str4);
        if (this.LIZ == null) {
            this.LJ = false;
            cGXPlayWrapperListener.onInitFail(-101, "load_play_item_error");
            return;
        }
        XplayViewInterface xplayViewInterface = this.LIZ;
        if (anonymousClass1266 == null) {
            iDebugDelegate = null;
        } else {
            iDebugDelegate = new IDebugDelegate() { // from class: X.0CXZ
                @Override // com.bytedance.cloudplay.common.api.IDebugDelegate
                public final Map<String, Object> getInitDebugInfo() {
                    return anonymousClass1266.getInitDebugInfo();
                }
            };
        }
        xplayViewInterface.setDebugDelegate(iDebugDelegate);
        this.LJII = new ARunnableS170S0200000_39(this, cGXPlayWrapperListener, 2);
        XplayStartParams xplayStartParams = new XplayStartParams();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        xplayStartParams.LIZ = str;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        xplayStartParams.LIZIZ = str2;
        xplayStartParams.LIZLLL = i2;
        xplayStartParams.LIZJ = i;
        Intrinsics.checkNotNullParameter(str5, "<set-?>");
        xplayStartParams.LJIIZILJ = str5;
        xplayStartParams.LJIIJJI = rtcConfigure.LIZLLL();
        xplayStartParams.LJIIL = rtcConfigure.LJFF();
        xplayStartParams.LJIILIIL = rtcConfigure.LJ();
        xplayStartParams.LJIILJJIL = rtcConfigure.LIZ();
        xplayStartParams.LIZJ(rtcConfigure.LIZIZ());
        xplayStartParams.LJFF(rtcConfigure.LIZJ());
        xplayStartParams.LJ();
        xplayStartParams.LJIJJ = map4;
        if (!TextUtils.isEmpty(str6)) {
            xplayStartParams.LIZ(str6);
        }
        if (map != null) {
            xplayStartParams.LJII = map;
        }
        if (map2 != null) {
            xplayStartParams.LJIIIIZZ = map2;
        }
        if (map3 != null) {
            xplayStartParams.LJIIIZ = map3;
        }
        CGFunctionConfig cGFunctionConfig = new CGFunctionConfig();
        cGFunctionConfig.setEnableMediaImageDownload(true);
        cGFunctionConfig.setEnableMediaImageUpload(true);
        xplayStartParams.LJIL = cGFunctionConfig;
        if (this.LIZ != null) {
            try {
                XplayViewInterface xplayViewInterface2 = this.LIZ;
                if (cGXPlayWrapperListener == null) {
                    xplayApiImpl$10 = null;
                } else {
                    xplayApiImpl$10 = new XplayApiImpl$10(this, cGXPlayWrapperListener);
                }
                xplayViewInterface2.initRequest(xplayStartParams, xplayApiImpl$10);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.XplayApiImpl", "initRequest", "java/lang/Exception", ProfileManager.VERSION);
                C1EWE.LIZLLL("XplayApiImpl", "realinit error", e);
                cGXPlayWrapperListener.onInitFail(-102, e.getMessage());
            }
        }
    }
}
