package com.byted.cast.common.api;

import android.content.Context;
import android.media.projection.MediaProjection;
import android.net.Uri;
import android.view.Surface;
import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.bean.Subtitle;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.config.IMediaInfoListener;
import com.byted.cast.common.source.IMessageListener;
import com.byted.cast.common.source.IMirrorListener;
import com.byted.cast.common.source.ISinkDeviceInfoListener;
import com.byted.cast.common.source.ISinkRuntimeInfoListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.source.Statistics;
import java.util.List;

/* loaded from: classes43.dex */
public interface ICastSource {
    void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener);

    void addOutputSurface(Surface surface);

    void addVolume();

    void changeCameraID(int i);

    void changeDanmakuSetting(DanmakuBean danmakuBean);

    void changeResolution(Resolution resolution);

    void changeSpeed(Speed speed);

    void clearDramaList();

    void connect(ServiceInfo serviceInfo);

    void deleteDramaList(List<String> list);

    void destroy();

    int detect(ServiceInfo serviceInfo, int i, int i2);

    boolean disConnect(ServiceInfo serviceInfo);

    void disableQueryPlayState();

    void enableAudio(boolean z);

    void enableFlash(boolean z);

    void enableQueryPlayState();

    ServiceInfo getCurrentPlayServiceInfo();

    void getDeviceInfo(ServiceInfo serviceInfo, IGetDeviceInfoListener iGetDeviceInfoListener);

    void getMediaInfo(ServiceInfo serviceInfo);

    void getMsg(ServiceInfo serviceInfo, String str, com.byted.cast.common.source.ISendResultListener iSendResultListener);

    Object getOption(int i, Object... objArr);

    ServiceInfo getServiceInfo();

    DeviceInfo getSinkDeviceInfo(String str, int i);

    void getSinkDeviceInfo(ServiceInfo serviceInfo, ISinkDeviceInfoListener iSinkDeviceInfoListener);

    List<ServiceInfo> getSsdpServiceInfoList();

    Statistics getStatistics();

    void getStatusAndMediaInfo(ServiceInfo serviceInfo, IResultListener iResultListener);

    void getStatusInfo(ServiceInfo serviceInfo, IResultListener iResultListener);

    String getVersion();

    void getVolume(IResultListener iResultListener);

    void init(Context context, Config config, IInitListener iInitListener);

    void onDiskCacheFoundService(ServiceInfo serviceInfo);

    void onNetworkChangeReady();

    void onSsdpDeviceOffline(ServiceInfo serviceInfo);

    void pause();

    boolean ping(String str, int i);

    void play(PlayerInfo playerInfo);

    void play(PlayerInfo playerInfo, IResultListener iResultListener);

    void play(ServiceInfo serviceInfo, Uri uri, int i);

    void playDramaId(String str, IResultListener iResultListener);

    void playDramaList(ServiceInfo serviceInfo, List<DramaBean> list, String str, IResultListener iResultListener);

    void playNextDrama();

    void playPreDrama();

    void register(ServiceInfo serviceInfo, IRegisterResultListener iRegisterResultListener);

    void removeOutputSurface(Surface surface);

    void resetConnect(ServiceInfo serviceInfo, IResultListener iResultListener);

    void resume();

    void seekTo(long j, int i);

    void send(ServiceInfo serviceInfo, String str, com.byted.cast.common.source.ISendResultListener iSendResultListener);

    void sendData(int i, byte[] bArr, long j, long j2, long j3, long j4);

    String sendSync(ServiceInfo serviceInfo, String str);

    void setAudioMixScale(int i);

    void setAuthorizationResult(int i);

    void setBrowseResultListener(IBrowseListener iBrowseListener);

    void setConnectListener(IConnectListener iConnectListener);

    void setInheritConfig(int i, IResultListener iResultListener);

    void setInputSurfaceCallback(ISurfaceListener iSurfaceListener);

    void setLibraryLoader(ILibraryLoader iLibraryLoader);

    void setLogger(ILogger iLogger);

    void setLoopMode(int i, int i2, IResultListener iResultListener);

    void setMediaInfoListener(IMediaInfoListener iMediaInfoListener);

    void setMediaProjection(MediaProjection mediaProjection);

    void setMessageListener(IMessageListener iMessageListener);

    void setMirrorInfo(MirrorInfo mirrorInfo);

    void setMirrorListener(IMirrorListener iMirrorListener);

    void setOption(int i, Object... objArr);

    void setPlayerListener(IPlayerListener iPlayerListener);

    void setPlayerListener(com.byted.cast.common.source.IPlayerListener iPlayerListener);

    void setPrivateChannel(String str);

    void setRepeatMode(int i, IResultListener iResultListener);

    void setServerInfo(PlayerInfo playerInfo);

    void setServerListener(IServerListener iServerListener);

    void setShouldRestartBrowse(boolean z);

    void setSinkRuntimeInfoListener(ISinkRuntimeInfoListener iSinkRuntimeInfoListener);

    void setSkip(int i, IResultListener iResultListener);

    void setSsdpBrowseResultListener(IBrowseListener iBrowseListener);

    void setSsdpPrivateChannel(String str);

    void setSsdpWriteCacheListener(IWriteCacheListener iWriteCacheListener);

    void setStretchMode(int i, IResultListener iResultListener);

    void setSubtitle(Subtitle subtitle, IResultListener iResultListener);

    void setSurfaceFillType(int i);

    void setVolume(int i);

    void startBrowse();

    void startMirror(MirrorInfo mirrorInfo);

    void startRecorder();

    void startServer(String str);

    void startSsdpBrowse();

    void stop();

    void stopBrowse();

    void stopMirror();

    void stopRecorder();

    void stopServer();

    void stopSsdpBrowse();

    void subVolume();

    void unregister(ServiceInfo serviceInfo, IRegisterResultListener iRegisterResultListener);

    /* renamed from: com.byted.cast.common.api.ICastSource$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$addDramaList(ICastSource iCastSource, DramaBean[] dramaBeanArr, String str, IResultListener iResultListener) {
        }

        public static void $default$addOutputSurface(ICastSource iCastSource, Surface surface) {
        }

        public static void $default$addVolume(ICastSource iCastSource) {
        }

        public static void $default$changeCameraID(ICastSource iCastSource, int i) {
        }

        public static void $default$changeDanmakuSetting(ICastSource iCastSource, DanmakuBean danmakuBean) {
        }

        public static void $default$changeResolution(ICastSource iCastSource, Resolution resolution) {
        }

        public static void $default$changeSpeed(ICastSource iCastSource, Speed speed) {
        }

        public static void $default$clearDramaList(ICastSource iCastSource) {
        }

        public static void $default$connect(ICastSource iCastSource, ServiceInfo serviceInfo) {
        }

        public static void $default$deleteDramaList(ICastSource iCastSource, List list) {
        }

        public static void $default$destroy(ICastSource iCastSource) {
        }

        public static int $default$detect(ICastSource iCastSource, ServiceInfo serviceInfo, int i, int i2) {
            return 1;
        }

        public static boolean $default$disConnect(ICastSource iCastSource, ServiceInfo serviceInfo) {
            return false;
        }

        public static void $default$disableQueryPlayState(ICastSource iCastSource) {
        }

        public static void $default$enableAudio(ICastSource iCastSource, boolean z) {
        }

        public static void $default$enableFlash(ICastSource iCastSource, boolean z) {
        }

        public static void $default$enableQueryPlayState(ICastSource iCastSource) {
        }

        public static ServiceInfo $default$getCurrentPlayServiceInfo(ICastSource iCastSource) {
            return null;
        }

        public static void $default$getDeviceInfo(ICastSource iCastSource, ServiceInfo serviceInfo, IGetDeviceInfoListener iGetDeviceInfoListener) {
        }

        public static void $default$getMediaInfo(ICastSource iCastSource, ServiceInfo serviceInfo) {
        }

        public static void $default$getMsg(ICastSource iCastSource, ServiceInfo serviceInfo, String str, com.byted.cast.common.source.ISendResultListener iSendResultListener) {
        }

        public static Object $default$getOption(ICastSource iCastSource, int i, Object... objArr) {
            return null;
        }

        public static ServiceInfo $default$getServiceInfo(ICastSource iCastSource) {
            return null;
        }

        public static void $default$getSinkDeviceInfo(ICastSource iCastSource, ServiceInfo serviceInfo, ISinkDeviceInfoListener iSinkDeviceInfoListener) {
        }

        public static List $default$getSsdpServiceInfoList(ICastSource iCastSource) {
            return null;
        }

        public static void $default$getStatusAndMediaInfo(ICastSource iCastSource, ServiceInfo serviceInfo, IResultListener iResultListener) {
        }

        public static void $default$getStatusInfo(ICastSource iCastSource, ServiceInfo serviceInfo, IResultListener iResultListener) {
        }

        public static void $default$getVolume(ICastSource iCastSource, IResultListener iResultListener) {
        }

        public static void $default$init(ICastSource iCastSource, Context context, Config config, IInitListener iInitListener) {
        }

        public static void $default$onDiskCacheFoundService(ICastSource iCastSource, ServiceInfo serviceInfo) {
        }

        public static void $default$onNetworkChangeReady(ICastSource iCastSource) {
        }

        public static void $default$onSsdpDeviceOffline(ICastSource iCastSource, ServiceInfo serviceInfo) {
        }

        public static void $default$pause(ICastSource iCastSource) {
        }

        public static boolean $default$ping(ICastSource iCastSource, String str, int i) {
            return false;
        }

        public static void $default$play(ICastSource iCastSource, PlayerInfo playerInfo) {
        }

        public static void $default$play(ICastSource iCastSource, PlayerInfo playerInfo, IResultListener iResultListener) {
        }

        public static void $default$play(ICastSource iCastSource, ServiceInfo serviceInfo, Uri uri, int i) {
        }

        public static void $default$playDramaId(ICastSource iCastSource, String str, IResultListener iResultListener) {
        }

        public static void $default$playDramaList(ICastSource iCastSource, ServiceInfo serviceInfo, List list, String str, IResultListener iResultListener) {
        }

        public static void $default$playNextDrama(ICastSource iCastSource) {
        }

        public static void $default$playPreDrama(ICastSource iCastSource) {
        }

        public static void $default$register(ICastSource iCastSource, ServiceInfo serviceInfo, IRegisterResultListener iRegisterResultListener) {
        }

        public static void $default$removeOutputSurface(ICastSource iCastSource, Surface surface) {
        }

        public static void $default$resetConnect(ICastSource iCastSource, ServiceInfo serviceInfo, IResultListener iResultListener) {
        }

        public static void $default$resume(ICastSource iCastSource) {
        }

        public static void $default$seekTo(ICastSource iCastSource, long j, int i) {
        }

        public static void $default$send(ICastSource iCastSource, ServiceInfo serviceInfo, String str, com.byted.cast.common.source.ISendResultListener iSendResultListener) {
        }

        public static void $default$sendData(ICastSource iCastSource, int i, byte[] bArr, long j, long j2, long j3, long j4) {
        }

        public static String $default$sendSync(ICastSource iCastSource, ServiceInfo serviceInfo, String str) {
            return "";
        }

        public static void $default$setAudioMixScale(ICastSource iCastSource, int i) {
        }

        public static void $default$setAuthorizationResult(ICastSource iCastSource, int i) {
        }

        public static void $default$setConnectListener(ICastSource iCastSource, IConnectListener iConnectListener) {
        }

        public static void $default$setInheritConfig(ICastSource iCastSource, int i, IResultListener iResultListener) {
        }

        public static void $default$setInputSurfaceCallback(ICastSource iCastSource, ISurfaceListener iSurfaceListener) {
        }

        public static void $default$setLibraryLoader(ICastSource iCastSource, ILibraryLoader iLibraryLoader) {
        }

        public static void $default$setLogger(ICastSource iCastSource, ILogger iLogger) {
        }

        public static void $default$setLoopMode(ICastSource iCastSource, int i, int i2, IResultListener iResultListener) {
        }

        public static void $default$setMediaInfoListener(ICastSource iCastSource, IMediaInfoListener iMediaInfoListener) {
        }

        public static void $default$setMediaProjection(ICastSource iCastSource, MediaProjection mediaProjection) {
        }

        public static void $default$setMessageListener(ICastSource iCastSource, IMessageListener iMessageListener) {
        }

        public static void $default$setMirrorInfo(ICastSource iCastSource, MirrorInfo mirrorInfo) {
        }

        public static void $default$setMirrorListener(ICastSource iCastSource, IMirrorListener iMirrorListener) {
        }

        public static void $default$setOption(ICastSource iCastSource, int i, Object... objArr) {
        }

        public static void $default$setPlayerListener(ICastSource iCastSource, IPlayerListener iPlayerListener) {
        }

        public static void $default$setPlayerListener(ICastSource iCastSource, com.byted.cast.common.source.IPlayerListener iPlayerListener) {
        }

        public static void $default$setPrivateChannel(ICastSource iCastSource, String str) {
        }

        public static void $default$setRepeatMode(ICastSource iCastSource, int i, IResultListener iResultListener) {
        }

        public static void $default$setServerInfo(ICastSource iCastSource, PlayerInfo playerInfo) {
        }

        public static void $default$setServerListener(ICastSource iCastSource, IServerListener iServerListener) {
        }

        public static void $default$setShouldRestartBrowse(ICastSource iCastSource, boolean z) {
        }

        public static void $default$setSinkRuntimeInfoListener(ICastSource iCastSource, ISinkRuntimeInfoListener iSinkRuntimeInfoListener) {
        }

        public static void $default$setSkip(ICastSource iCastSource, int i, IResultListener iResultListener) {
        }

        public static void $default$setSsdpBrowseResultListener(ICastSource iCastSource, IBrowseListener iBrowseListener) {
        }

        public static void $default$setSsdpPrivateChannel(ICastSource iCastSource, String str) {
        }

        public static void $default$setSsdpWriteCacheListener(ICastSource iCastSource, IWriteCacheListener iWriteCacheListener) {
        }

        public static void $default$setStretchMode(ICastSource iCastSource, int i, IResultListener iResultListener) {
        }

        public static void $default$setSubtitle(ICastSource iCastSource, Subtitle subtitle, IResultListener iResultListener) {
        }

        public static void $default$setSurfaceFillType(ICastSource iCastSource, int i) {
        }

        public static void $default$setVolume(ICastSource iCastSource, int i) {
        }

        public static void $default$startMirror(ICastSource iCastSource, MirrorInfo mirrorInfo) {
        }

        public static void $default$startRecorder(ICastSource iCastSource) {
        }

        public static void $default$startServer(ICastSource iCastSource, String str) {
        }

        public static void $default$startSsdpBrowse(ICastSource iCastSource) {
        }

        public static void $default$stop(ICastSource iCastSource) {
        }

        public static void $default$stopMirror(ICastSource iCastSource) {
        }

        public static void $default$stopRecorder(ICastSource iCastSource) {
        }

        public static void $default$stopServer(ICastSource iCastSource) {
        }

        public static void $default$stopSsdpBrowse(ICastSource iCastSource) {
        }

        public static void $default$subVolume(ICastSource iCastSource) {
        }

        public static void $default$unregister(ICastSource iCastSource, ServiceInfo serviceInfo, IRegisterResultListener iRegisterResultListener) {
        }

        public static Statistics $default$getStatistics(ICastSource iCastSource) {
            return new Statistics();
        }

        public static DeviceInfo $default$getSinkDeviceInfo(ICastSource iCastSource, String str, int i) {
            return new DeviceInfo();
        }
    }
}
