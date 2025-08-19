package com.byted.cast.vcast;

import android.content.Context;
import android.media.projection.MediaProjection;
import android.net.Uri;
import android.view.Surface;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.api.IConnectListener;
import com.byted.cast.common.api.IGetDeviceInfoListener;
import com.byted.cast.common.api.ILibraryLoader;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.common.api.IPlayerListener;
import com.byted.cast.common.api.IRegisterResultListener;
import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.api.IServerListener;
import com.byted.cast.common.api.ISurfaceListener;
import com.byted.cast.common.api.IWriteCacheListener;
import com.byted.cast.common.api.MirrorInfo;
import com.byted.cast.common.api.PlayerInfo;
import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.bean.Subtitle;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.config.IMediaInfoListener;
import com.byted.cast.common.sink.ClientInfo;
import com.byted.cast.common.sink.ServerInfo;
import com.byted.cast.common.sink.Statistics;
import com.byted.cast.common.source.IMessageListener;
import com.byted.cast.common.source.IMirrorListener;
import com.byted.cast.common.source.ISendResultListener;
import com.byted.cast.common.source.ISinkDeviceInfoListener;
import com.byted.cast.common.source.ISinkRuntimeInfoListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.source.Statistics;
import com.byted.cast.mediacommon.render.parameters.CodecId;
import com.byted.cast.vcast.api.ILocalServerListener;
import com.byted.cast.vcast.server.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class VastCastSourceWrapper implements ICastSource {
    public LocalServer localServer;
    public CastLogger mLogger;
    public IMessageListener mMessageListener;
    public CastMonitor mMonitor;
    public IPlayerListener mPlayerListener;
    public IServerListener mServerListener;
    public int ERROR_CODE_VASTCAST_RTMP = 15000001;
    public String ERROR_MSG_VASTCAST_RTMP = "creat rtmp server failed";
    public int ERROR_CODE_VASTCAST_HTTP = 15000002;
    public String ERROR_MSG_VASTCAST_HTTP = "creat http server failed";
    public int ERROR_CODE_VASTCAST_URL = 15000003;
    public String ERROR_MSG_VASTCAST_URL = "error url format";
    public int ERROR_CODE_VASTCAST_TYPE = 15000004;
    public String ERROR_MSG_VASTCAST_TYPE = "not support flv_muxer error";
    public int ERROR_CODE_VASTCAST_NULLPTR = 15000005;
    public String ERROR_MSG_VASTCAST_NULLPTR = "nullptr";
    public int ERROR_CODE_VASTCAST_SEND = 15000006;
    public String ERROR_MSG_VASTCAST_SEND = "creat rtmp server failed";
    public int ERROR_CODE_VASTCAST_MEMORY = 15000007;
    public String ERROR_MSG_VASTCAST_MEMORY = "creat rtmp server failed";
    public int ERROR_CODE_VASTCAST_OCCUPIED = 15000008;
    public String ERROR_MSG_VASTCAST_OCCUPIED = "port occupied";

    private int transeBitRate(int i) {
        if (i != 4) {
            return i != 5 ? 7168 : 10240;
        }
        return 16384;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener) {
        ICastSource.CC.$default$addDramaList(this, dramaBeanArr, str, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void addOutputSurface(Surface surface) {
        ICastSource.CC.$default$addOutputSurface(this, surface);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void addVolume() {
        ICastSource.CC.$default$addVolume(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void changeCameraID(int i) {
        ICastSource.CC.$default$changeCameraID(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void changeDanmakuSetting(DanmakuBean danmakuBean) {
        ICastSource.CC.$default$changeDanmakuSetting(this, danmakuBean);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void changeResolution(Resolution resolution) {
        ICastSource.CC.$default$changeResolution(this, resolution);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void changeSpeed(Speed speed) {
        ICastSource.CC.$default$changeSpeed(this, speed);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void clearDramaList() {
        ICastSource.CC.$default$clearDramaList(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void connect(ServiceInfo serviceInfo) {
        ICastSource.CC.$default$connect(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void deleteDramaList(List list) {
        ICastSource.CC.$default$deleteDramaList(this, list);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ int detect(ServiceInfo serviceInfo, int i, int i2) {
        return ICastSource.CC.$default$detect(this, serviceInfo, i, i2);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ boolean disConnect(ServiceInfo serviceInfo) {
        return ICastSource.CC.$default$disConnect(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void disableQueryPlayState() {
        ICastSource.CC.$default$disableQueryPlayState(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void enableAudio(boolean z) {
        ICastSource.CC.$default$enableAudio(this, z);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void enableFlash(boolean z) {
        ICastSource.CC.$default$enableFlash(this, z);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void enableQueryPlayState() {
        ICastSource.CC.$default$enableQueryPlayState(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ ServiceInfo getCurrentPlayServiceInfo() {
        return ICastSource.CC.$default$getCurrentPlayServiceInfo(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getDeviceInfo(ServiceInfo serviceInfo, IGetDeviceInfoListener iGetDeviceInfoListener) {
        ICastSource.CC.$default$getDeviceInfo(this, serviceInfo, iGetDeviceInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getMediaInfo(ServiceInfo serviceInfo) {
        ICastSource.CC.$default$getMediaInfo(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getMsg(ServiceInfo serviceInfo, String str, ISendResultListener iSendResultListener) {
        ICastSource.CC.$default$getMsg(this, serviceInfo, str, iSendResultListener);
    }

    public String getName(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "" : "VCAST_HTTP_FLV" : "VCAST_RTMP" : "VCAST_ALL";
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ Object getOption(int i, Object... objArr) {
        return ICastSource.CC.$default$getOption(this, i, objArr);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ ServiceInfo getServiceInfo() {
        return ICastSource.CC.$default$getServiceInfo(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ DeviceInfo getSinkDeviceInfo(String str, int i) {
        return ICastSource.CC.$default$getSinkDeviceInfo(this, str, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getSinkDeviceInfo(ServiceInfo serviceInfo, ISinkDeviceInfoListener iSinkDeviceInfoListener) {
        ICastSource.CC.$default$getSinkDeviceInfo(this, serviceInfo, iSinkDeviceInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ List getSsdpServiceInfoList() {
        return ICastSource.CC.$default$getSsdpServiceInfoList(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ Statistics getStatistics() {
        return ICastSource.CC.$default$getStatistics(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getStatusAndMediaInfo(ServiceInfo serviceInfo, IResultListener iResultListener) {
        ICastSource.CC.$default$getStatusAndMediaInfo(this, serviceInfo, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getStatusInfo(ServiceInfo serviceInfo, IResultListener iResultListener) {
        ICastSource.CC.$default$getStatusInfo(this, serviceInfo, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getVolume(IResultListener iResultListener) {
        ICastSource.CC.$default$getVolume(this, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void onDiskCacheFoundService(ServiceInfo serviceInfo) {
        ICastSource.CC.$default$onDiskCacheFoundService(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void onNetworkChangeReady() {
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void onSsdpDeviceOffline(ServiceInfo serviceInfo) {
        ICastSource.CC.$default$onSsdpDeviceOffline(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void pause() {
        ICastSource.CC.$default$pause(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ boolean ping(String str, int i) {
        return ICastSource.CC.$default$ping(this, str, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void play(PlayerInfo playerInfo) {
        ICastSource.CC.$default$play(this, playerInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void play(PlayerInfo playerInfo, IResultListener iResultListener) {
        ICastSource.CC.$default$play(this, playerInfo, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void play(ServiceInfo serviceInfo, Uri uri, int i) {
        ICastSource.CC.$default$play(this, serviceInfo, uri, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void playDramaId(String str, IResultListener iResultListener) {
        ICastSource.CC.$default$playDramaId(this, str, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void playDramaList(ServiceInfo serviceInfo, List list, String str, IResultListener iResultListener) {
        ICastSource.CC.$default$playDramaList(this, serviceInfo, list, str, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void playNextDrama() {
        ICastSource.CC.$default$playNextDrama(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void playPreDrama() {
        ICastSource.CC.$default$playPreDrama(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void register(ServiceInfo serviceInfo, IRegisterResultListener iRegisterResultListener) {
        ICastSource.CC.$default$register(this, serviceInfo, iRegisterResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void removeOutputSurface(Surface surface) {
        ICastSource.CC.$default$removeOutputSurface(this, surface);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void resetConnect(ServiceInfo serviceInfo, IResultListener iResultListener) {
        ICastSource.CC.$default$resetConnect(this, serviceInfo, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void resume() {
        ICastSource.CC.$default$resume(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void seekTo(long j, int i) {
        ICastSource.CC.$default$seekTo(this, j, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void send(ServiceInfo serviceInfo, String str, ISendResultListener iSendResultListener) {
        ICastSource.CC.$default$send(this, serviceInfo, str, iSendResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ String sendSync(ServiceInfo serviceInfo, String str) {
        return ICastSource.CC.$default$sendSync(this, serviceInfo, str);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setAudioMixScale(int i) {
        ICastSource.CC.$default$setAudioMixScale(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setBrowseResultListener(IBrowseListener iBrowseListener) {
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setConnectListener(IConnectListener iConnectListener) {
        ICastSource.CC.$default$setConnectListener(this, iConnectListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setInheritConfig(int i, IResultListener iResultListener) {
        ICastSource.CC.$default$setInheritConfig(this, i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setInputSurfaceCallback(ISurfaceListener iSurfaceListener) {
        ICastSource.CC.$default$setInputSurfaceCallback(this, iSurfaceListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setLibraryLoader(ILibraryLoader iLibraryLoader) {
        ICastSource.CC.$default$setLibraryLoader(this, iLibraryLoader);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setLogger(ILogger iLogger) {
        ICastSource.CC.$default$setLogger(this, iLogger);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setLoopMode(int i, int i2, IResultListener iResultListener) {
        ICastSource.CC.$default$setLoopMode(this, i, i2, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setMediaInfoListener(IMediaInfoListener iMediaInfoListener) {
        ICastSource.CC.$default$setMediaInfoListener(this, iMediaInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setMirrorListener(IMirrorListener iMirrorListener) {
        ICastSource.CC.$default$setMirrorListener(this, iMirrorListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setPlayerListener(com.byted.cast.common.source.IPlayerListener iPlayerListener) {
        ICastSource.CC.$default$setPlayerListener(this, iPlayerListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setPrivateChannel(String str) {
        ICastSource.CC.$default$setPrivateChannel(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setRepeatMode(int i, IResultListener iResultListener) {
        ICastSource.CC.$default$setRepeatMode(this, i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setServerInfo(PlayerInfo playerInfo) {
        ICastSource.CC.$default$setServerInfo(this, playerInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setShouldRestartBrowse(boolean z) {
        ICastSource.CC.$default$setShouldRestartBrowse(this, z);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSinkRuntimeInfoListener(ISinkRuntimeInfoListener iSinkRuntimeInfoListener) {
        ICastSource.CC.$default$setSinkRuntimeInfoListener(this, iSinkRuntimeInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSkip(int i, IResultListener iResultListener) {
        ICastSource.CC.$default$setSkip(this, i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSsdpBrowseResultListener(IBrowseListener iBrowseListener) {
        ICastSource.CC.$default$setSsdpBrowseResultListener(this, iBrowseListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSsdpPrivateChannel(String str) {
        ICastSource.CC.$default$setSsdpPrivateChannel(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSsdpWriteCacheListener(IWriteCacheListener iWriteCacheListener) {
        ICastSource.CC.$default$setSsdpWriteCacheListener(this, iWriteCacheListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setStretchMode(int i, IResultListener iResultListener) {
        ICastSource.CC.$default$setStretchMode(this, i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSubtitle(Subtitle subtitle, IResultListener iResultListener) {
        ICastSource.CC.$default$setSubtitle(this, subtitle, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSurfaceFillType(int i) {
        ICastSource.CC.$default$setSurfaceFillType(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setVolume(int i) {
        ICastSource.CC.$default$setVolume(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void startBrowse() {
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void startMirror(MirrorInfo mirrorInfo) {
        ICastSource.CC.$default$startMirror(this, mirrorInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void startSsdpBrowse() {
        ICastSource.CC.$default$startSsdpBrowse(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void stop() {
        ICastSource.CC.$default$stop(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stopBrowse() {
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void stopMirror() {
        ICastSource.CC.$default$stopMirror(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void stopSsdpBrowse() {
        ICastSource.CC.$default$stopSsdpBrowse(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void subVolume() {
        ICastSource.CC.$default$subVolume(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void unregister(ServiceInfo serviceInfo, IRegisterResultListener iRegisterResultListener) {
        ICastSource.CC.$default$unregister(this, serviceInfo, iRegisterResultListener);
    }

    public String getFlvUrl() {
        return this.localServer.getFlvUrl();
    }

    public String getHttpPlayUrl() {
        return this.localServer.getHttpPlayUrl();
    }

    public String getHttpUrl() {
        return this.localServer.getHttpUrl();
    }

    public String getRtmpUrl() {
        return this.localServer.getRtmpUrl();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public String getVersion() {
        return this.localServer.getVersion();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void destroy() {
        this.mLogger.i("VastCastSourceWrapper", "destroy");
        this.localServer.stopServer();
        this.localServer.stopRecorder();
        this.localServer.rmContext();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void startRecorder() throws JSONException {
        this.mLogger.i("VastCastSourceWrapper", "startRecorder");
        this.localServer.startRecorder();
        this.mMonitor.sendSourceEvent("VASTCAST_START_RECORDER", "");
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stopRecorder() throws JSONException {
        this.mLogger.i("VastCastSourceWrapper", "stopRecorder");
        this.localServer.stopRecorder();
        this.mMonitor.sendSourceEvent("VASTCAST_STOP_RECORDER", "");
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stopServer() throws JSONException {
        this.mLogger.i("VastCastSourceWrapper", "stopServer");
        this.localServer.stopServer();
        this.mMonitor.sendSourceEvent("VASTCAST_STOP", "");
    }

    /* renamed from: com.byted.cast.vcast.VastCastSourceWrapper$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$byted$cast$vcast$server$LogLevel;

        static {
            int[] iArr = new int[LogLevel.values().length];
            $SwitchMap$com$byted$cast$vcast$server$LogLevel = iArr;
            try {
                iArr[LogLevel.LL_INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$byted$cast$vcast$server$LogLevel[LogLevel.LL_WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$byted$cast$vcast$server$LogLevel[LogLevel.LL_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$byted$cast$vcast$server$LogLevel[LogLevel.LL_DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setMessageListener(IMessageListener iMessageListener) {
        this.mMessageListener = iMessageListener;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setPlayerListener(IPlayerListener iPlayerListener) {
        this.mPlayerListener = iPlayerListener;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setServerListener(IServerListener iServerListener) {
        this.mServerListener = iServerListener;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setAuthorizationResult(int i) {
        this.mLogger.i("VastCastSourceWrapper", "OPTION_SET_FORCEAUDIOMANAGER_ENABLED:");
        this.localServer.setAuthorizationState(i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setMediaProjection(MediaProjection mediaProjection) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OPTION_START_VIDEO_ENCODE, set projection:");
        sb.append(mediaProjection);
        castLogger.i("VastCastSourceWrapper", StringBuilderCache.release(sb));
        this.localServer.setMediaProjection(mediaProjection);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void startServer(String str) throws JSONException {
        this.mLogger.i("VastCastSourceWrapper", "startServer");
        this.localServer.setServiceName(str);
        this.localServer.startServer();
        this.mMonitor.sendSourceEvent("VASTCAST_START", "");
    }

    public VastCastSourceWrapper(ContextManager.CastContext castContext) {
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
        LocalServer localServer = new LocalServer(castContext);
        this.localServer = localServer;
        localServer.setServerListener(new ILocalServerListener() { // from class: com.byted.cast.vcast.VastCastSourceWrapper.1
            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onAudioOutput(String str, int i, byte[] bArr, int i2, int i3, int i4, int i5, long j) {
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onCancelRequest(String str, long j, long j2) {
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onCastRequest(String str, String str2) {
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onReceiveAudio(String str, CodecId codecId, byte[] bArr, long j) {
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStuck(int i, int i2) {
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onVideoSizeChanged(String str, int i, int i2, int i3, int i4) {
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public boolean onStartMirrorAuthorization() {
                VastCastSourceWrapper.this.mLogger.i("VastCastSourceWrapper", "onStartMirrorAuthorization ");
                IServerListener iServerListener = VastCastSourceWrapper.this.mServerListener;
                if (iServerListener != null) {
                    return iServerListener.onStartMirrorAuthorization();
                }
                return true;
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStartRecorder() {
                VastCastSourceWrapper.this.mLogger.i("VastCastSourceWrapper", "onStartRecorder ");
                IServerListener iServerListener = VastCastSourceWrapper.this.mServerListener;
                if (iServerListener != null) {
                    iServerListener.onStartRecorder(7);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStop() {
                VastCastSourceWrapper.this.mLogger.i("VastCastSourceWrapper", "onStop ");
                IServerListener iServerListener = VastCastSourceWrapper.this.mServerListener;
                if (iServerListener != null) {
                    iServerListener.onStop(7);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStopRecorder() {
                VastCastSourceWrapper.this.mLogger.i("VastCastSourceWrapper", "onStopRecorder ");
                IServerListener iServerListener = VastCastSourceWrapper.this.mServerListener;
                if (iServerListener != null) {
                    iServerListener.onStopRecorder(7);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStatistics(int i) {
                if (VastCastSourceWrapper.this.mServerListener != null) {
                    com.byted.cast.common.sink.Statistics statistics = new com.byted.cast.common.sink.Statistics();
                    Statistics.NetworkStatistics networkStatistics = new Statistics.NetworkStatistics();
                    networkStatistics.ClientId = "VastCast";
                    networkStatistics.rtt = i;
                    networkStatistics.lossRate = 0.0f;
                    statistics.nx.add(networkStatistics);
                    VastCastSourceWrapper.this.mServerListener.onStatistics(statistics);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStart(int i) {
                VastCastSourceWrapper.this.mLogger.i("VastCastSourceWrapper", "onStart ");
                if (VastCastSourceWrapper.this.mServerListener != null) {
                    ServerInfo serverInfo = new ServerInfo();
                    serverInfo.aliasName = "VastCast";
                    serverInfo.rtmpUrl = VastCastSourceWrapper.this.localServer.getRtmpUrl();
                    serverInfo.flvUrl = VastCastSourceWrapper.this.localServer.getFlvUrl();
                    serverInfo.httpUrl = VastCastSourceWrapper.this.localServer.getHttpUrl();
                    serverInfo.httpPlayUrl = VastCastSourceWrapper.this.localServer.getHttpPlayUrl();
                    serverInfo.serviceStatus = i;
                    VastCastSourceWrapper.this.mServerListener.onStart(7, serverInfo);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onMonitor(String str, String str2) throws JSONException {
                CastMonitor castMonitor = VastCastSourceWrapper.this.mMonitor;
                if (castMonitor != null) {
                    castMonitor.sendSourceEvent(str, str2);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onError(int i, String str) {
                CastLogger castLogger = VastCastSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError ");
                sb.append(i);
                sb.append(str);
                castLogger.i("VastCastSourceWrapper", StringBuilderCache.release(sb));
                IServerListener iServerListener = VastCastSourceWrapper.this.mServerListener;
                if (iServerListener != null) {
                    iServerListener.onError(7, i, 14800000 + i);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onLogger(LogLevel logLevel, String str) {
                if (VastCastSourceWrapper.this.mLogger != null) {
                    int i = AnonymousClass2.$SwitchMap$com$byted$cast$vcast$server$LogLevel[logLevel.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                VastCastSourceWrapper.this.mLogger.d(str);
                                return;
                            } else {
                                VastCastSourceWrapper.this.mLogger.e(str);
                                return;
                            }
                        }
                        VastCastSourceWrapper.this.mLogger.w(str);
                        return;
                    }
                    VastCastSourceWrapper.this.mLogger.i(str);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onMessage(String str, String str2) {
                CastLogger castLogger = VastCastSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMessage ");
                sb.append(str);
                sb.append(str2);
                castLogger.i("VastCastSourceWrapper", StringBuilderCache.release(sb));
                if (VastCastSourceWrapper.this.mMessageListener != null) {
                    ServiceInfo serviceInfo = new ServiceInfo();
                    serviceInfo.types = str;
                    VastCastSourceWrapper.this.mMessageListener.onMessage(serviceInfo, str2);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onConnected(int i, String str, int i2, String str2) {
                CastLogger castLogger = VastCastSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConnected ");
                sb.append(str);
                sb.append(" : ");
                sb.append(i2);
                castLogger.i("VastCastSourceWrapper", StringBuilderCache.release(sb));
                ClientInfo clientInfo = new ClientInfo();
                clientInfo.name = VastCastSourceWrapper.this.getName(i);
                clientInfo.ip = str;
                clientInfo.port = i2;
                clientInfo.state = str2;
                IServerListener iServerListener = VastCastSourceWrapper.this.mServerListener;
                if (iServerListener != null) {
                    iServerListener.onConnect(7, clientInfo);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onDisconnected(int i, String str, int i2, int i3, String str2) {
                VastCastSourceWrapper.this.mLogger.i("VastCastSourceWrapper", "onDisconnected ");
                ClientInfo clientInfo = new ClientInfo();
                clientInfo.name = VastCastSourceWrapper.this.getName(i);
                clientInfo.ip = str;
                clientInfo.port = i2;
                clientInfo.state = str2;
                IServerListener iServerListener = VastCastSourceWrapper.this.mServerListener;
                if (iServerListener != null) {
                    iServerListener.onDisconnect(7, clientInfo);
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setMirrorInfo(MirrorInfo mirrorInfo) throws JSONException {
        int encodeWidth;
        int encodeHeight;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMirrorInfo:");
        sb.append(mirrorInfo);
        castLogger.i("VastCastSourceWrapper", StringBuilderCache.release(sb));
        ServiceInfo serviceInfo = mirrorInfo.getServiceInfo();
        int resolutionLevel = mirrorInfo.getResolutionLevel();
        if (resolutionLevel != -1) {
            encodeWidth = 1920;
            encodeHeight = 1080;
            if (resolutionLevel != 1) {
                if (resolutionLevel != 2) {
                    if (resolutionLevel != 3) {
                        if (resolutionLevel != 4) {
                            if (resolutionLevel == 5) {
                                encodeWidth = 3840;
                                encodeHeight = 2160;
                            }
                        } else {
                            encodeWidth = 2560;
                            encodeHeight = 1440;
                        }
                    } else if (serviceInfo != null) {
                        encodeWidth = serviceInfo.width;
                        encodeHeight = serviceInfo.height;
                    } else {
                        encodeWidth = 1440;
                        encodeHeight = 1440;
                    }
                } else {
                    encodeWidth = OpenOptimizeTakePhotoMaxH.OPTION_H;
                    encodeHeight = OpenOptimizeTakePhotoMaxW.OPTION_W;
                }
            }
        } else {
            encodeWidth = mirrorInfo.getEncodeWidth();
            encodeHeight = mirrorInfo.getEncodeHeight();
        }
        if (mirrorInfo.getVirtualDisplayName() != "") {
            this.localServer.setVirtualDisplayName(mirrorInfo.getVirtualDisplayName());
        }
        if (mirrorInfo.getVirtualDisplayFlag() != -1) {
            this.localServer.setVirtualDisplayFlag(mirrorInfo.getVirtualDisplayFlag());
        }
        if (mirrorInfo.getVirtualDisplayWidth() != -1 && mirrorInfo.getVirtualDisplayHeight() != -1) {
            this.localServer.setVirtualDisplayWH(mirrorInfo.getVirtualDisplayWidth(), mirrorInfo.getVirtualDisplayHeight());
        }
        if (mirrorInfo.isEncodeSizeToScreen()) {
            this.localServer.setRecorderNeedResize(mirrorInfo.isEncodeSizeToScreen());
        }
        if (mirrorInfo.getCaptureAudioWay() != 0) {
            this.localServer.setForceAudioManager(true);
        }
        if (mirrorInfo.getHttpServerRoot() != "") {
            this.localServer.setHttpServerDir(mirrorInfo.getHttpServerRoot());
        }
        if (serviceInfo != null) {
            this.localServer.setDeviceSN(serviceInfo.serviceIdentifierUDN);
            this.localServer.setServiceName(serviceInfo.name);
            this.localServer.setDefaultPort(serviceInfo.portMirror);
        }
        int iTranseBitRate = transeBitRate(mirrorInfo.getBitRateLevel());
        if (mirrorInfo.getBitrate() != -1) {
            iTranseBitRate = mirrorInfo.getBitrate();
        }
        this.localServer.setDisplay(encodeWidth, encodeHeight, iTranseBitRate, mirrorInfo.getFps());
        this.localServer.setServerType(mirrorInfo.getServerType());
        this.localServer.setServerMode(mirrorInfo.getServerMode());
        this.localServer.setAudioEnable(mirrorInfo.isAudioEnable());
        if (mirrorInfo.getVideoSrc() == 0) {
            this.localServer.setCaptureSource(0);
        } else if (mirrorInfo.getVideoSrc() == 1) {
            this.localServer.setCaptureSource(1);
        } else {
            this.localServer.setCaptureSource(2);
        }
        this.mMonitor.sendSourceEvent("VASTCAST_SETTING", String.format("w: %d, h: %d, bitrate: %d, fps: %d, server type: %d, servermode: %d", Integer.valueOf(encodeWidth), Integer.valueOf(encodeHeight), Integer.valueOf(transeBitRate(mirrorInfo.getBitRateLevel())), Integer.valueOf(mirrorInfo.getFps()), Integer.valueOf(mirrorInfo.getServerType()), Integer.valueOf(mirrorInfo.getServerMode())));
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setOption(int i, Object... objArr) {
        if (i != 10012) {
            if (i != 10013) {
                if (i != 10015) {
                    if (i != 10017) {
                        if (i != 10078) {
                            switch (i) {
                                case 10050:
                                    Object obj = objArr[0];
                                    if (obj instanceof Integer) {
                                        this.localServer.setAuthorizationState(((Integer) obj).intValue());
                                        break;
                                    }
                                    break;
                                case 10052:
                                    Object obj2 = objArr[0];
                                    if (obj2 instanceof String) {
                                        this.localServer.setHttpServerDir((String) obj2);
                                        break;
                                    }
                                    break;
                                case 10053:
                                    Object obj3 = objArr[0];
                                    if (obj3 instanceof Boolean) {
                                        this.localServer.setRecorderNeedResize(((Boolean) obj3).booleanValue());
                                        break;
                                    }
                                    break;
                            }
                            return;
                        }
                        Object obj4 = objArr[0];
                        if (!(obj4 instanceof Boolean)) {
                            return;
                        }
                        this.localServer.enableSetMaxFps(((Boolean) obj4).booleanValue());
                        return;
                    }
                    Object obj5 = objArr[0];
                    if (!(obj5 instanceof Boolean)) {
                        return;
                    }
                    this.localServer.setAudioEnable(((Boolean) obj5).booleanValue());
                    return;
                }
                Object obj6 = objArr[0];
                if (obj6 instanceof MediaProjection) {
                    this.localServer.setMediaProjection((MediaProjection) obj6);
                }
                Object obj7 = objArr[0];
                if (!(obj7 instanceof Boolean)) {
                    return;
                }
                this.localServer.setForceAudioManager(((Boolean) obj7).booleanValue());
                return;
            }
            Object obj8 = objArr[0];
            if (!(obj8 instanceof String)) {
                return;
            }
            this.localServer.setVirtualDisplayName((String) obj8);
            return;
        }
        Object obj9 = objArr[0];
        if (!(obj9 instanceof Integer)) {
            return;
        }
        this.localServer.setVirtualDisplayFlag(((Integer) obj9).intValue());
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void init(Context context, Config config, IInitListener iInitListener) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init:");
        sb.append(config);
        castLogger.i("VastCastSourceWrapper", StringBuilderCache.release(sb));
        this.localServer.setContext(context);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void sendData(int i, byte[] bArr, long j, long j2, long j3, long j4) {
        this.localServer.sendData(i, bArr, j, j2, j3, j4);
    }
}
