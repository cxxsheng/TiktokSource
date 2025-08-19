package com.byted.link.source.impl;

import android.content.Context;
import android.media.projection.MediaProjection;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.MainThreadExecutor;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.Utils;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.api.IConnectListener;
import com.byted.cast.common.api.IGetDeviceInfoListener;
import com.byted.cast.common.api.ILibraryLoader;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.common.api.IPlayerListener;
import com.byted.cast.common.api.IRegisterResultListener;
import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.api.ISendResultListener;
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
import com.byted.cast.common.source.IMessageListener;
import com.byted.cast.common.source.IMirrorListener;
import com.byted.cast.common.source.IPlayerListener;
import com.byted.cast.common.source.ISendResultListener;
import com.byted.cast.common.source.ISinkDeviceInfoListener;
import com.byted.cast.common.source.ISinkRuntimeInfoListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.source.Statistics;
import com.byted.cast.common.utils.PlayerInfoUtils;
import com.byted.link.source.api.BDLinkServiceInfo;
import com.byted.link.source.api.BDLinkSource;
import com.byted.link.source.api.IBrowseListener;
import com.byted.link.source.utils.ErrorCodeUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class BDLinkSourceWrapper implements ICastSource {
    public BDLinkSource bdLinkSource;
    public Context context;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public SourceMonitor mSourceMonitor;
    public TeaEventTrack mTeaEventTrack;
    public MainThreadExecutor mainThreadExecutor = new MainThreadExecutor();
    public String lastState = "STOPPED";
    public boolean isFirstDevice = true;
    public PlayerInfo playerInfo = null;
    public String playContent = "";
    public boolean isStartBrowse = false;
    public boolean isResume = false;

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void addOutputSurface(Surface surface) {
        ICastSource.CC.$default$addOutputSurface(this, surface);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void changeCameraID(int i) {
        ICastSource.CC.$default$changeCameraID(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void deleteDramaList(List list) {
        ICastSource.CC.$default$deleteDramaList(this, list);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void destroy() {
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
    public final /* synthetic */ void getDeviceInfo(ServiceInfo serviceInfo, IGetDeviceInfoListener iGetDeviceInfoListener) {
        ICastSource.CC.$default$getDeviceInfo(this, serviceInfo, iGetDeviceInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ Object getOption(int i, Object... objArr) {
        return ICastSource.CC.$default$getOption(this, i, objArr);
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
    public String getVersion() {
        return "6.72.0.17";
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getVolume(IResultListener iResultListener) {
        ICastSource.CC.$default$getVolume(this, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void onNetworkChangeReady() {
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void play(PlayerInfo playerInfo, IResultListener iResultListener) {
        ICastSource.CC.$default$play(this, playerInfo, iResultListener);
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
    public final /* synthetic */ void sendData(int i, byte[] bArr, long j, long j2, long j3, long j4) {
        ICastSource.CC.$default$sendData(this, i, bArr, j, j2, j3, j4);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setAudioMixScale(int i) {
        ICastSource.CC.$default$setAudioMixScale(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setAuthorizationResult(int i) {
        ICastSource.CC.$default$setAuthorizationResult(this, i);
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
    public final /* synthetic */ void setMediaProjection(MediaProjection mediaProjection) {
        ICastSource.CC.$default$setMediaProjection(this, mediaProjection);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setMirrorInfo(MirrorInfo mirrorInfo) {
        ICastSource.CC.$default$setMirrorInfo(this, mirrorInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setMirrorListener(IMirrorListener iMirrorListener) {
        ICastSource.CC.$default$setMirrorListener(this, iMirrorListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setOption(int i, Object... objArr) {
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setPlayerListener(IPlayerListener iPlayerListener) {
        ICastSource.CC.$default$setPlayerListener(this, iPlayerListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setServerInfo(PlayerInfo playerInfo) {
        ICastSource.CC.$default$setServerInfo(this, playerInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setServerListener(IServerListener iServerListener) {
        ICastSource.CC.$default$setServerListener(this, iServerListener);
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
    public final /* synthetic */ void startMirror(MirrorInfo mirrorInfo) {
        ICastSource.CC.$default$startMirror(this, mirrorInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void startRecorder() {
        ICastSource.CC.$default$startRecorder(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void stopMirror() {
        ICastSource.CC.$default$stopMirror(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void stopRecorder() {
        ICastSource.CC.$default$stopRecorder(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void addVolume() {
        this.bdLinkSource.addVolume();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void clearDramaList() {
        this.bdLinkSource.clearDramaList();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void disableQueryPlayState() {
        this.bdLinkSource.disableQueryPlayState();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void enableQueryPlayState() throws JSONException {
        this.bdLinkSource.enableQueryPlayState();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public List<ServiceInfo> getSsdpServiceInfoList() {
        return this.bdLinkSource.getSsdpServiceInfoList();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void pause() {
        this.bdLinkSource.pause();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playNextDrama() {
        this.bdLinkSource.playNextDrama();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playPreDrama() {
        this.bdLinkSource.playPreDrama();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void startSsdpBrowse() throws JSONException {
        this.bdLinkSource.startSsdpBrowse();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stop() throws InterruptedException {
        this.bdLinkSource.stop();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stopServer() {
        this.bdLinkSource.stopServer();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stopSsdpBrowse() throws JSONException {
        this.bdLinkSource.stopSsdpBrowse();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void subVolume() {
        this.bdLinkSource.subVolume();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void resume() {
        this.bdLinkSource.resume();
        this.isResume = true;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public ServiceInfo getCurrentPlayServiceInfo() {
        BDLinkServiceInfo currentPlayServiceInfo = this.bdLinkSource.getCurrentPlayServiceInfo();
        if (currentPlayServiceInfo == null) {
            return null;
        }
        ServiceInfo serviceInfo = new ServiceInfo();
        serviceInfo.name = currentPlayServiceInfo.name;
        serviceInfo.ip = currentPlayServiceInfo.ip;
        serviceInfo.port = currentPlayServiceInfo.port;
        return serviceInfo;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public ServiceInfo getServiceInfo() {
        BDLinkServiceInfo serviceInfo = this.bdLinkSource.getServiceInfo();
        if (serviceInfo == null) {
            return null;
        }
        ServiceInfo serviceInfo2 = new ServiceInfo();
        serviceInfo2.ip = serviceInfo.ip;
        serviceInfo2.port = serviceInfo.port;
        return serviceInfo2;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void startBrowse() throws JSONException {
        this.bdLinkSource.startBrowse();
        if (!this.isStartBrowse) {
            this.mMonitor.sendSourceEvent("BDLink_Start_Browse", "");
            this.isStartBrowse = true;
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stopBrowse() throws JSONException {
        this.isFirstDevice = true;
        this.bdLinkSource.stopBrowse();
        this.mMonitor.sendSourceEvent("BDLink_Stop_Browse", "");
        this.isStartBrowse = false;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void changeDanmakuSetting(DanmakuBean danmakuBean) {
        this.bdLinkSource.changeDanmakuSetting(danmakuBean);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void changeResolution(Resolution resolution) {
        this.bdLinkSource.changeResolution(resolution);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void changeSpeed(Speed speed) {
        this.bdLinkSource.changeSpeed(speed);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getMediaInfo(ServiceInfo serviceInfo) {
        this.bdLinkSource.getMediaInfo(serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void onDiskCacheFoundService(ServiceInfo serviceInfo) throws JSONException {
        this.bdLinkSource.onDiskCacheFoundService(serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void onSsdpDeviceOffline(ServiceInfo serviceInfo) throws JSONException {
        this.bdLinkSource.onSsdpDeviceOffline(serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setMediaInfoListener(IMediaInfoListener iMediaInfoListener) {
        this.bdLinkSource.setMediaInfoListener(iMediaInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setPrivateChannel(String str) {
        this.bdLinkSource.setPrivateChannel(str);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setSsdpPrivateChannel(String str) {
        this.bdLinkSource.setSsdpPrivateChannel(str);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setSsdpWriteCacheListener(IWriteCacheListener iWriteCacheListener) {
        this.bdLinkSource.setSsdpWriteCacheListener(iWriteCacheListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setVolume(int i) {
        this.bdLinkSource.setVolume(i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void startServer(String str) {
        this.bdLinkSource.startServer(str);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setBrowseResultListener(final IBrowseListener iBrowseListener) {
        this.bdLinkSource.setBrowseResultListener(new com.byted.link.source.api.IBrowseListener() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.1
            @Override // com.byted.link.source.api.IBrowseListener
            public final /* synthetic */ void onSsdpBrowse(int i, List list) {
                IBrowseListener.CC.$default$onSsdpBrowse(this, i, list);
            }

            @Override // com.byted.link.source.api.IBrowseListener
            public void onBrowse(final int i, final List<BDLinkServiceInfo> list) {
                if (iBrowseListener != null && list != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            ArrayList arrayList = new ArrayList();
                            for (BDLinkServiceInfo bDLinkServiceInfo : list) {
                                ServiceInfo serviceInfo = new ServiceInfo();
                                serviceInfo.name = bDLinkServiceInfo.name;
                                serviceInfo.ip = bDLinkServiceInfo.ip;
                                serviceInfo.port = bDLinkServiceInfo.port;
                                serviceInfo.data = bDLinkServiceInfo.data;
                                arrayList.add(serviceInfo);
                            }
                            iBrowseListener.onBrowse(i, arrayList);
                            BDLinkSourceWrapper bDLinkSourceWrapper = BDLinkSourceWrapper.this;
                            if (bDLinkSourceWrapper.isFirstDevice && i == 1) {
                                bDLinkSourceWrapper.mMonitor.sendSourceEvent("BDLink_Browse_Success", arrayList.toString());
                                BDLinkSourceWrapper.this.isFirstDevice = false;
                            }
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setConnectListener(final IConnectListener iConnectListener) {
        this.bdLinkSource.setConnectListener(new com.byted.link.source.api.IConnectListener() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.2
            @Override // com.byted.link.source.api.IConnectListener
            public void onConnect(BDLinkServiceInfo bDLinkServiceInfo, int i) {
                ServiceInfo serviceInfo = new ServiceInfo();
                if (bDLinkServiceInfo != null) {
                    serviceInfo.ip = bDLinkServiceInfo.ip;
                    serviceInfo.name = bDLinkServiceInfo.name;
                    serviceInfo.port = bDLinkServiceInfo.port;
                    serviceInfo.portMirror = -1;
                    serviceInfo.protocols = bDLinkServiceInfo.protocols;
                    serviceInfo.types = "BDLink";
                    serviceInfo.isSupportPlayList = Utils.isSupportPlayList(bDLinkServiceInfo.version);
                    serviceInfo.deviceParams.put("com.ss.cast:sink-bdlink", bDLinkServiceInfo.version);
                }
                CastLogger castLogger = BDLinkSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDLink onConnect serviceInfo:");
                sb.append(serviceInfo);
                castLogger.d("BDLinkSourceWrapper", StringBuilderCache.release(sb));
                iConnectListener.onConnect(serviceInfo, i);
            }

            @Override // com.byted.link.source.api.IConnectListener
            public void onDisconnect(BDLinkServiceInfo bDLinkServiceInfo, int i, int i2) {
                ServiceInfo serviceInfo = new ServiceInfo();
                if (bDLinkServiceInfo != null) {
                    serviceInfo.ip = bDLinkServiceInfo.ip;
                    serviceInfo.name = bDLinkServiceInfo.name;
                    serviceInfo.port = bDLinkServiceInfo.port;
                    serviceInfo.portMirror = -1;
                    serviceInfo.protocols = bDLinkServiceInfo.protocols;
                    serviceInfo.types = bDLinkServiceInfo.types;
                }
                CastLogger castLogger = BDLinkSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDLink onDisconnect serviceInfo:");
                sb.append(serviceInfo);
                sb.append(",what:");
                sb.append(i);
                sb.append(",extra:");
                sb.append(i2);
                castLogger.d("BDLinkSourceWrapper", StringBuilderCache.release(sb));
                if (i == 200) {
                    iConnectListener.onDisconnect(serviceInfo, ErrorCodeUtils.generateErrorCode(i), i2);
                } else {
                    iConnectListener.onError(serviceInfo, ErrorCodeUtils.generateErrorCode(i), ErrorCodeUtils.generateErrorMsg(i));
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setMessageListener(final IMessageListener iMessageListener) {
        this.bdLinkSource.setMessageListener(new com.byted.link.source.api.IMessageListener() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.8
            @Override // com.byted.link.source.api.IMessageListener
            public String onMessageSync(String str) {
                IMessageListener iMessageListener2 = iMessageListener;
                if (iMessageListener2 != null) {
                    return iMessageListener2.onMessageSync(str);
                }
                return "";
            }

            @Override // com.byted.link.source.api.IMessageListener
            public void onMessage(final BDLinkServiceInfo bDLinkServiceInfo, final String str) {
                if (iMessageListener != null || bDLinkServiceInfo == null || TextUtils.isEmpty(str)) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.8.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            ServiceInfo serviceInfo = new ServiceInfo();
                            BDLinkServiceInfo bDLinkServiceInfo2 = bDLinkServiceInfo;
                            serviceInfo.name = bDLinkServiceInfo2.name;
                            serviceInfo.data = bDLinkServiceInfo2.data;
                            serviceInfo.ip = bDLinkServiceInfo2.ip;
                            serviceInfo.port = bDLinkServiceInfo2.port;
                            serviceInfo.types = bDLinkServiceInfo2.types;
                            serviceInfo.protocols = bDLinkServiceInfo2.protocols;
                            iMessageListener.onMessage(serviceInfo, str);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setPlayerListener(final com.byted.cast.common.source.IPlayerListener iPlayerListener) {
        this.bdLinkSource.setPlayerListener(new com.byted.cast.common.source.IPlayerListener() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3
            @Override // com.byted.cast.common.source.IPlayerListener
            public final /* synthetic */ void onInfo(int i, int i2, String str) {
                IPlayerListener.CC.$default$onInfo(this, i, i2, str);
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onCompletion() {
                BDLinkSourceWrapper.this.mLogger.d("BDLinkSourceWrapper", "onCompletion");
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onCompletion();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onLoading() {
                BDLinkSourceWrapper.this.mLogger.d("BDLinkSourceWrapper", "onLoading");
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onLoading();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onPause() {
                BDLinkSourceWrapper.this.mLogger.d("BDLinkSourceWrapper", "onPause");
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onPause();
                            BDLinkSourceWrapper.this.lastState = "PAUSED_PLAYBACK";
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onPlayCommandSuccess() {
                BDLinkSourceWrapper.this.mLogger.d("BDLinkSourceWrapper", "onPlayCommandSuccess");
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onPlayCommandSuccess();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onStart() {
                BDLinkSourceWrapper.this.mLogger.d("BDLinkSourceWrapper", "onStart");
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            String str;
                            String string;
                            iPlayerListener.onStart();
                            if (TextUtils.equals(BDLinkSourceWrapper.this.lastState, "STOPPED")) {
                                BDLinkSourceWrapper bDLinkSourceWrapper = BDLinkSourceWrapper.this;
                                if (!bDLinkSourceWrapper.isResume) {
                                    PlayerInfo playerInfo = bDLinkSourceWrapper.playerInfo;
                                    if (playerInfo != null && playerInfo.getServiceInfo() != null) {
                                        str = BDLinkSourceWrapper.this.playerInfo.getServiceInfo().connectID;
                                    } else {
                                        str = "";
                                    }
                                    BDLinkSourceWrapper bDLinkSourceWrapper2 = BDLinkSourceWrapper.this;
                                    CastMonitor castMonitor = bDLinkSourceWrapper2.mMonitor;
                                    PlayerInfo playerInfo2 = bDLinkSourceWrapper2.playerInfo;
                                    if (playerInfo2 == null) {
                                        string = bDLinkSourceWrapper2.playContent;
                                    } else {
                                        string = playerInfo2.toString();
                                    }
                                    castMonitor.sendSourceEvent("BDLink_Play_Success", string, str);
                                }
                            }
                            BDLinkSourceWrapper.this.lastState = "PLAYING";
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onStop() {
                BDLinkSourceWrapper.this.mLogger.d("BDLinkSourceWrapper", "onStop");
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onStop();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onSeekComplete(final long j) {
                CastLogger castLogger = BDLinkSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSeekComplete position:");
                sb.append(j);
                castLogger.d("BDLinkSourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onSeekComplete(j);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onVolumeChanged(final float f) {
                CastLogger castLogger = BDLinkSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVolumeChanged percent:");
                sb.append(f);
                castLogger.d("BDLinkSourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onVolumeChanged(f);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onDramaId(final ServiceInfo serviceInfo, final String str) {
                CastLogger castLogger = BDLinkSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDramaId serviceInfo:");
                sb.append(serviceInfo);
                sb.append(", id:");
                sb.append(str);
                castLogger.d("BDLinkSourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null && str != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.11
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onDramaId(serviceInfo, str);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onDramaList(final ServiceInfo serviceInfo, final DramaBean[] dramaBeanArr) {
                CastLogger castLogger = BDLinkSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDramaList serviceInfo:");
                sb.append(serviceInfo);
                sb.append(", dramaBeans:");
                sb.append(Arrays.toString(dramaBeanArr));
                castLogger.d("BDLinkSourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null && dramaBeanArr != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.12
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onDramaList(serviceInfo, dramaBeanArr);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onError(final int i, final String str) {
                CastLogger castLogger = BDLinkSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError errCode:");
                sb.append(i);
                sb.append(", errMsg:");
                sb.append(str);
                castLogger.d("BDLinkSourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.14
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onError(i, str);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onInfo(final int i, final int i2) {
                CastLogger castLogger = BDLinkSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInfo what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("BDLinkSourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onInfo(i, i2);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onPositionUpdate(final long j, final long j2) {
                CastLogger castLogger = BDLinkSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPositionUpdate duration:");
                sb.append(j);
                sb.append(", position:");
                sb.append(j2);
                castLogger.d("BDLinkSourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.10
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onPositionUpdate(j, j2);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onError(final int i, final int i2) {
                CastLogger castLogger = BDLinkSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("BDLinkSourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.13
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onError(i, i2);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.IPlayerListener
            public void onError(final ServiceInfo serviceInfo, final int i, final String str) {
                CastLogger castLogger = BDLinkSourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError errCode:");
                sb.append(i);
                sb.append(", errMsg:");
                sb.append(str);
                castLogger.d("BDLinkSourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.3.15
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onError(serviceInfo, i, str);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setSsdpBrowseResultListener(final com.byted.cast.common.api.IBrowseListener iBrowseListener) {
        this.bdLinkSource.setSsdpBrowseResultListener(new com.byted.link.source.api.IBrowseListener() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.9
            @Override // com.byted.link.source.api.IBrowseListener
            public final /* synthetic */ void onBrowse(int i, List list) {
                IBrowseListener.CC.$default$onBrowse(this, i, list);
            }

            @Override // com.byted.link.source.api.IBrowseListener
            public void onSsdpBrowse(final int i, final List<ServiceInfo> list) {
                if (iBrowseListener != null && list != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.9.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iBrowseListener.onBrowse(i, list);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void connect(ServiceInfo serviceInfo) {
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        bDLinkServiceInfo.ip = serviceInfo.ip;
        bDLinkServiceInfo.name = serviceInfo.name;
        bDLinkServiceInfo.port = serviceInfo.port;
        bDLinkServiceInfo.types = serviceInfo.types;
        bDLinkServiceInfo.protocols = serviceInfo.protocols;
        this.bdLinkSource.connect(bDLinkServiceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public boolean disConnect(ServiceInfo serviceInfo) {
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        bDLinkServiceInfo.ip = serviceInfo.ip;
        bDLinkServiceInfo.name = serviceInfo.name;
        bDLinkServiceInfo.port = serviceInfo.port;
        bDLinkServiceInfo.types = serviceInfo.types;
        bDLinkServiceInfo.protocols = serviceInfo.protocols;
        return this.bdLinkSource.disConnect(bDLinkServiceInfo);
    }

    public BDLinkSourceWrapper(ContextManager.CastContext castContext) {
        this.bdLinkSource = new BDLinkSource(castContext);
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.mSourceMonitor = SourceMonitor.getSourceMonitor(castContext);
    }

    private BDLinkServiceInfo getBdlinkServiceInfo(ServiceInfo serviceInfo) {
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        bDLinkServiceInfo.name = serviceInfo.name;
        bDLinkServiceInfo.ip = serviceInfo.ip;
        bDLinkServiceInfo.port = serviceInfo.port;
        Map<String, String> map = serviceInfo.deviceParams;
        if (map != null && map.containsKey("com.ss.cast:sink-bdlink")) {
            bDLinkServiceInfo.version = serviceInfo.deviceParams.get("com.ss.cast:sink-bdlink");
        }
        bDLinkServiceInfo.connectId = serviceInfo.connectID;
        return bDLinkServiceInfo;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void play(PlayerInfo playerInfo) throws JSONException {
        com.byted.link.source.api.PlayerInfo playerInfo2 = new com.byted.link.source.api.PlayerInfo();
        playerInfo2.setStartPosition(playerInfo.getStartPosition(), playerInfo.getTag());
        playerInfo2.setLocalPath(playerInfo.getLocalPath());
        playerInfo2.setType(playerInfo.getType());
        playerInfo2.setServiceInfo(getBdlinkServiceInfo(playerInfo.getServiceInfo()));
        playerInfo2.setUrl(playerInfo.getUrl());
        playerInfo2.setSpeed(playerInfo.getSpeed());
        playerInfo2.setAesIV(playerInfo.getAesIV());
        playerInfo2.setAesKey(playerInfo.getAesKey());
        playerInfo2.setStartDramaId(playerInfo.getStartDramaId());
        this.bdLinkSource.play(playerInfo2);
        this.playerInfo = playerInfo;
        String str = "";
        this.playContent = "";
        this.isResume = false;
        this.lastState = "STOPPED";
        if (playerInfo.getServiceInfo() != null) {
            str = playerInfo.getServiceInfo().connectID;
        }
        SourceMonitor sourceMonitor = this.mSourceMonitor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playInfo:");
        sb.append(playerInfo);
        String strRelease = StringBuilderCache.release(sb);
        String bdLinkUrl = PlayerInfoUtils.getBdLinkUrl(playerInfo.getUrl());
        sourceMonitor.getClass();
        HashMap map = new HashMap();
        map.put(MiPushMessage.KEY_CONTENT, strRelease);
        HashMap map2 = new HashMap();
        map2.put("url", bdLinkUrl);
        sourceMonitor.LIZIZ.sendSourceEvent("BDLink_Play", map, map2, str);
        map.put("state", "start");
        TeaEventTrack teaEventTrack = sourceMonitor.LIZJ;
        teaEventTrack.castUrl = bdLinkUrl;
        teaEventTrack.castProtocol = "BDLink";
        map.put("cast_url", bdLinkUrl);
        map.put("cast_protocol", "BDLink");
        sourceMonitor.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BDLINK_PLAY, map, map2);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getSinkDeviceInfo(ServiceInfo serviceInfo, ISinkDeviceInfoListener iSinkDeviceInfoListener) {
        this.bdLinkSource.getSinkDeviceInfo(serviceInfo, iSinkDeviceInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public boolean ping(String str, int i) {
        return this.bdLinkSource.ping(str, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playDramaId(String str, IResultListener iResultListener) {
        this.bdLinkSource.playDramaId(str, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void seekTo(long j, int i) {
        this.bdLinkSource.seekTo(j, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setRepeatMode(int i, IResultListener iResultListener) {
        this.bdLinkSource.setRepeatMode(i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public DeviceInfo getSinkDeviceInfo(String str, int i) {
        return this.bdLinkSource.getSinkDeviceInfo(str, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void register(ServiceInfo serviceInfo, final IRegisterResultListener iRegisterResultListener) throws JSONException {
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        bDLinkServiceInfo.name = serviceInfo.name;
        bDLinkServiceInfo.ip = serviceInfo.ip;
        bDLinkServiceInfo.port = serviceInfo.port;
        this.bdLinkSource.register(bDLinkServiceInfo, new com.byted.link.source.api.IRegisterResultListener() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.6
            @Override // com.byted.link.source.api.IRegisterResultListener
            public void onSuccess(final String str) {
                if (iRegisterResultListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.6.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iRegisterResultListener.onSuccess(str);
                        }
                    });
                }
            }

            @Override // com.byted.link.source.api.IRegisterResultListener
            public void onFailure(final String str, final int i, final String str2) {
                if (iRegisterResultListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.6.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iRegisterResultListener.onFailure(str, i, str2);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public String sendSync(ServiceInfo serviceInfo, String str) {
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        bDLinkServiceInfo.name = serviceInfo.name;
        bDLinkServiceInfo.ip = serviceInfo.ip;
        bDLinkServiceInfo.port = serviceInfo.port;
        return this.bdLinkSource.sendSync(bDLinkServiceInfo, str);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void unregister(ServiceInfo serviceInfo, final IRegisterResultListener iRegisterResultListener) throws JSONException {
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        bDLinkServiceInfo.name = serviceInfo.name;
        bDLinkServiceInfo.ip = serviceInfo.ip;
        bDLinkServiceInfo.port = serviceInfo.port;
        this.bdLinkSource.unregister(bDLinkServiceInfo, new com.byted.link.source.api.IRegisterResultListener() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.7
            @Override // com.byted.link.source.api.IRegisterResultListener
            public void onSuccess(final String str) {
                if (iRegisterResultListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.7.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iRegisterResultListener.onSuccess(str);
                        }
                    });
                }
            }

            @Override // com.byted.link.source.api.IRegisterResultListener
            public void onFailure(final String str, final int i, final String str2) {
                if (iRegisterResultListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.7.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iRegisterResultListener.onFailure(str, i, str2);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener) {
        this.bdLinkSource.addDramaList(dramaBeanArr, str, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public int detect(ServiceInfo serviceInfo, int i, int i2) {
        return this.bdLinkSource.detect(serviceInfo, i, i2);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void init(Context context, Config config, IInitListener iInitListener) {
        this.bdLinkSource.init(context, config);
        this.context = context;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void play(ServiceInfo serviceInfo, Uri uri, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getMsg(ServiceInfo serviceInfo, String str, final ISendResultListener iSendResultListener) throws JSONException {
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        bDLinkServiceInfo.name = serviceInfo.name;
        bDLinkServiceInfo.ip = serviceInfo.ip;
        bDLinkServiceInfo.port = serviceInfo.port;
        this.bdLinkSource.getMsg(bDLinkServiceInfo, str, new ISendResultListener() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.5
            @Override // com.byted.cast.common.api.ISendResultListener
            public final /* synthetic */ void onFailure(int i, String str2) {
                ISendResultListener.CC.$default$onFailure(this, i, str2);
            }

            @Override // com.byted.cast.common.source.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public void onSuccess() {
                if (iSendResultListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.5.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iSendResultListener.onSuccess();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public void onReceive(final String str2) {
                if (iSendResultListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.5.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iSendResultListener.onReceive(str2);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.ISendResultListener
            public void onError(final ServiceInfo serviceInfo2, final int i, final String str2) {
                if (iSendResultListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.5.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iSendResultListener.onError(serviceInfo2, i, str2);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void send(ServiceInfo serviceInfo, final String str, final com.byted.cast.common.source.ISendResultListener iSendResultListener) throws JSONException {
        if (!TextUtils.isEmpty(serviceInfo.protocols) && !serviceInfo.protocols.contains("BDLink")) {
            this.mLogger.d("BDLinkSourceWrapper", "send protocols not contains bdlink");
            return;
        }
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        bDLinkServiceInfo.name = serviceInfo.name;
        bDLinkServiceInfo.ip = serviceInfo.ip;
        bDLinkServiceInfo.port = serviceInfo.port;
        this.bdLinkSource.send(bDLinkServiceInfo, str, new com.byted.cast.common.source.ISendResultListener() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.4
            @Override // com.byted.cast.common.api.ISendResultListener
            public final /* synthetic */ void onFailure(int i, String str2) {
                ISendResultListener.CC.$default$onFailure(this, i, str2);
            }

            @Override // com.byted.cast.common.source.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public final /* synthetic */ void onReceive(String str2) {
                ISendResultListener.CC.$default$onReceive(this, str2);
            }

            @Override // com.byted.cast.common.source.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public void onSuccess() {
                if (iSendResultListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.4.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iSendResultListener.onSuccess();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.ISendResultListener
            public void onError(final ServiceInfo serviceInfo2, final int i, String str2) {
                if (iSendResultListener != null) {
                    BDLinkSourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceWrapper.4.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                            iSendResultListener.onError(serviceInfo2, i, str);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playDramaList(ServiceInfo serviceInfo, List<DramaBean> list, String str, IResultListener iResultListener) throws JSONException {
        this.bdLinkSource.playDramaList(getBdlinkServiceInfo(serviceInfo), list, str, iResultListener);
    }
}
