package com.byted.dlna.source.api;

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
import com.byted.cast.common.bean.MediaAssetBean;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.bean.Subtitle;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.config.IMediaInfoListener;
import com.byted.cast.common.source.IMessageListener;
import com.byted.cast.common.source.IMirrorListener;
import com.byted.cast.common.source.ISendResultListener;
import com.byted.cast.common.source.ISinkDeviceInfoListener;
import com.byted.cast.common.source.ISinkRuntimeInfoListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.source.Statistics;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.util.Debug;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class BDDLNASourceWrapper implements ICastSource {
    public static volatile boolean isFirstDevice = true;
    public Context context;
    public DLNASource dlnaSource;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public SourceMonitor mSourceMonitor;
    public TeaEventTrack mTeaEventTrack;
    public MainThreadExecutor mainThreadExecutor = new MainThreadExecutor();
    public boolean shouldSendPlaySuccessTrack = true;
    public DLNAPlayerInfo dlnaPlayerInfo = null;
    public String playContent = "";
    public boolean isStartBrowse = false;

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void addOutputSurface(Surface surface) {
        ICastSource.CC.$default$addOutputSurface(this, surface);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void changeCameraID(int i) {
        ICastSource.CC.$default$changeCameraID(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void connect(ServiceInfo serviceInfo) {
        ICastSource.CC.$default$connect(this, serviceInfo);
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
    public final /* synthetic */ void getMsg(ServiceInfo serviceInfo, String str, ISendResultListener iSendResultListener) {
        ICastSource.CC.$default$getMsg(this, serviceInfo, str, iSendResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ Object getOption(int i, Object... objArr) {
        return ICastSource.CC.$default$getOption(this, i, objArr);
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
    public String getVersion() {
        return "6.72.0.17";
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void onDiskCacheFoundService(ServiceInfo serviceInfo) {
        ICastSource.CC.$default$onDiskCacheFoundService(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void onSsdpDeviceOffline(ServiceInfo serviceInfo) {
        ICastSource.CC.$default$onSsdpDeviceOffline(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ boolean ping(String str, int i) {
        return ICastSource.CC.$default$ping(this, str, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void play(PlayerInfo playerInfo, IResultListener iResultListener) {
        ICastSource.CC.$default$play(this, playerInfo, iResultListener);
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
    public final /* synthetic */ void sendData(int i, byte[] bArr, long j, long j2, long j3, long j4) {
        ICastSource.CC.$default$sendData(this, i, bArr, j, j2, j3, j4);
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
    public final /* synthetic */ void setAuthorizationResult(int i) {
        ICastSource.CC.$default$setAuthorizationResult(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setConnectListener(IConnectListener iConnectListener) {
        ICastSource.CC.$default$setConnectListener(this, iConnectListener);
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
    public final /* synthetic */ void setPlayerListener(IPlayerListener iPlayerListener) {
        ICastSource.CC.$default$setPlayerListener(this, iPlayerListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setPrivateChannel(String str) {
        ICastSource.CC.$default$setPrivateChannel(this, str);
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
    public final /* synthetic */ void setSinkRuntimeInfoListener(ISinkRuntimeInfoListener iSinkRuntimeInfoListener) {
        ICastSource.CC.$default$setSinkRuntimeInfoListener(this, iSinkRuntimeInfoListener);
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
    public void startServer(String str) {
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void startSsdpBrowse() {
        ICastSource.CC.$default$startSsdpBrowse(this);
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
    public void stopServer() {
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void stopSsdpBrowse() {
        ICastSource.CC.$default$stopSsdpBrowse(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void unregister(ServiceInfo serviceInfo, IRegisterResultListener iRegisterResultListener) {
        ICastSource.CC.$default$unregister(this, serviceInfo, iRegisterResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void addVolume() {
        this.dlnaSource.addVolume();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void clearDramaList() {
        this.dlnaSource.clearDramaList();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void destroy() {
        this.dlnaSource.destroy();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public ServiceInfo getServiceInfo() {
        return this.dlnaSource.getServiceInfo();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void onNetworkChangeReady() throws JSONException {
        this.dlnaSource.onNetworkChangeReady();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void pause() {
        this.dlnaSource.pause();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playNextDrama() {
        this.dlnaSource.playNextDrama();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playPreDrama() {
        this.dlnaSource.playPreDrama();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void resume() {
        this.dlnaSource.resume();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stop() {
        this.dlnaSource.stop();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void subVolume() {
        this.dlnaSource.subVolume();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stopBrowse() throws JSONException {
        this.mTeaEventTrack.trackDlnaBrowse("stop", null);
        this.dlnaSource.stopBrowse();
        this.mMonitor.sendSourceEvent("BDDLNA_Stop_Browse", "");
        isFirstDevice = true;
        this.isStartBrowse = false;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void startBrowse() throws JSONException {
        this.mLogger.i("BDDLNASourceWrapper", "_DLNA_SEARCH startBrowse");
        this.mTeaEventTrack.trackDlnaBrowse("start", null);
        this.dlnaSource.startBrowse();
        if (!this.isStartBrowse) {
            this.isStartBrowse = true;
            this.mMonitor.sendSourceEvent("BDDLNA_Start_Browse", "");
        }
    }

    private void setDebugMode(boolean z) {
        if (!z) {
            Debug.off();
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void changeDanmakuSetting(DanmakuBean danmakuBean) {
        this.dlnaSource.changeDanmakuSetting(danmakuBean);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void changeResolution(Resolution resolution) {
        this.dlnaSource.changeResolution(resolution);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void changeSpeed(Speed speed) {
        this.dlnaSource.changeSpeed(speed);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void deleteDramaList(List<String> list) {
        this.dlnaSource.deleteDramaList(list);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getMediaInfo(ServiceInfo serviceInfo) {
        this.dlnaSource.getMediaInfo(serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setMediaInfoListener(IMediaInfoListener iMediaInfoListener) {
        this.dlnaSource.setMediaInfoListener(iMediaInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setShouldRestartBrowse(boolean z) {
        this.dlnaSource.setShouldRestartBrowse(z);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setVolume(int i) {
        this.dlnaSource.setVolume(i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getVolume(final IResultListener iResultListener) {
        this.dlnaSource.getVolume(new IResultListener() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.1
            @Override // com.byted.cast.common.api.IResultListener
            public void onSuccess() {
                BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        IResultListener iResultListener2 = iResultListener;
                        if (iResultListener2 != null) {
                            iResultListener2.onSuccess();
                        }
                    }
                });
            }

            @Override // com.byted.cast.common.api.IResultListener
            public void onSuccess(final Object obj) {
                BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.1.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        IResultListener iResultListener2 = iResultListener;
                        if (iResultListener2 != null) {
                            iResultListener2.onSuccess(obj);
                        }
                    }
                });
            }

            @Override // com.byted.cast.common.api.IResultListener
            public void onFail(final int i, final String str) {
                BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.1.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        IResultListener iResultListener2 = iResultListener;
                        if (iResultListener2 != null) {
                            iResultListener2.onFail(i, str);
                        }
                    }
                });
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setBrowseResultListener(final IBrowseListener iBrowseListener) {
        this.dlnaSource.setBrowseResultListener(new IDLNABrowseListener() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.5
            @Override // com.byted.dlna.source.api.IDLNABrowseListener
            public void onBrowse(final int i, final List<DLNAServiceInfo> list) {
                if (iBrowseListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.5.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            List<DLNAServiceInfo> list2 = list;
                            if (list2 != null) {
                                for (DLNAServiceInfo dLNAServiceInfo : list2) {
                                    ServiceInfo serviceInfo = new ServiceInfo();
                                    serviceInfo.name = dLNAServiceInfo.name;
                                    serviceInfo.ip = dLNAServiceInfo.ip;
                                    serviceInfo.port = dLNAServiceInfo.port;
                                    serviceInfo.manufacture = dLNAServiceInfo.manufacture;
                                    Map<String, String> map = dLNAServiceInfo.deviceParams;
                                    serviceInfo.deviceParams = map;
                                    serviceInfo.data = dLNAServiceInfo.data;
                                    if (map != null) {
                                        serviceInfo.serviceIdentifierUDN = map.get("UDN");
                                        serviceInfo.isSupportPlayList = Boolean.parseBoolean(dLNAServiceInfo.deviceParams.get("isSupportPlayList"));
                                    }
                                    String str = dLNAServiceInfo.applicationUrl;
                                    serviceInfo.dialServerUrl = str;
                                    if (TextUtils.isEmpty(str)) {
                                        arrayList.add(serviceInfo);
                                    } else {
                                        arrayList2.add(serviceInfo);
                                    }
                                }
                            }
                            if (BDDLNASourceWrapper.isFirstDevice && arrayList.size() > 0) {
                                BDDLNASourceWrapper.isFirstDevice = false;
                                BDDLNASourceWrapper.this.mMonitor.sendSourceEvent("BDDLNA_Browse_Success", arrayList.toString());
                            }
                            if (!arrayList2.isEmpty()) {
                                iBrowseListener.onBrowse(i, arrayList2);
                            }
                            iBrowseListener.onBrowse(i, arrayList);
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNABrowseListener
            public void onBrowseInvalidDevice(final int i, final List<DLNAServiceInfo> list) {
                if (iBrowseListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.5.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            ArrayList arrayList = new ArrayList();
                            List<DLNAServiceInfo> list2 = list;
                            if (list2 != null) {
                                for (DLNAServiceInfo dLNAServiceInfo : list2) {
                                    ServiceInfo serviceInfo = new ServiceInfo();
                                    serviceInfo.name = dLNAServiceInfo.name;
                                    serviceInfo.ip = dLNAServiceInfo.ip;
                                    serviceInfo.port = dLNAServiceInfo.port;
                                    serviceInfo.manufacture = dLNAServiceInfo.manufacture;
                                    serviceInfo.deviceParams = dLNAServiceInfo.deviceParams;
                                    arrayList.add(serviceInfo);
                                }
                            }
                            iBrowseListener.onBrowseInvalidDevice(i, arrayList);
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNABrowseListener
            public void onError(final int i, final String str) {
                if (iBrowseListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.5.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iBrowseListener.onError(i, str);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setMessageListener(final IMessageListener iMessageListener) {
        this.dlnaSource.setMessageListener(new IMessageListener() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.7
            @Override // com.byted.cast.common.source.IMessageListener
            public String onMessageSync(String str) {
                IMessageListener iMessageListener2 = iMessageListener;
                if (iMessageListener2 != null) {
                    return iMessageListener2.onMessageSync(str);
                }
                return "";
            }

            @Override // com.byted.cast.common.source.IMessageListener
            public void onMessage(final ServiceInfo serviceInfo, final String str) {
                if (iMessageListener != null || serviceInfo == null || TextUtils.isEmpty(str)) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.7.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iMessageListener.onMessage(serviceInfo, str);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setPlayerListener(final com.byted.cast.common.source.IPlayerListener iPlayerListener) {
        this.dlnaSource.setPlayerListener(iPlayerListener);
        this.dlnaSource.setPlayerListener(new IDLNAPlayerListener() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6
            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onCompletion() {
                BDDLNASourceWrapper.this.mLogger.d("BDDLNASourceWrapper", "onCompletion");
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onCompletion();
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onLoading() {
                BDDLNASourceWrapper.this.mLogger.d("BDDLNASourceWrapper", "onLoading");
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onLoading();
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onPause() {
                BDDLNASourceWrapper.this.mLogger.d("BDDLNASourceWrapper", "onPause");
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onPause();
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onPlayCommandSuccess() {
                BDDLNASourceWrapper.this.mLogger.d("BDDLNASourceWrapper", "onPlayCommandSuccess");
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onPlayCommandSuccess();
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onStart() {
                BDDLNASourceWrapper.this.mLogger.d("BDDLNASourceWrapper", "onStart");
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            String str;
                            String strRelease;
                            iPlayerListener.onStart();
                            BDDLNASourceWrapper bDDLNASourceWrapper = BDDLNASourceWrapper.this;
                            if (bDDLNASourceWrapper.shouldSendPlaySuccessTrack) {
                                bDDLNASourceWrapper.shouldSendPlaySuccessTrack = false;
                                DLNAPlayerInfo dLNAPlayerInfo = bDDLNASourceWrapper.dlnaPlayerInfo;
                                if (dLNAPlayerInfo != null && dLNAPlayerInfo.getDevice() != null) {
                                    str = BDDLNASourceWrapper.this.dlnaPlayerInfo.getDevice().connectId;
                                } else {
                                    str = "";
                                }
                                BDDLNASourceWrapper bDDLNASourceWrapper2 = BDDLNASourceWrapper.this;
                                CastMonitor castMonitor = bDDLNASourceWrapper2.mMonitor;
                                if (bDDLNASourceWrapper2.dlnaPlayerInfo != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("dlnaPlayInfo:");
                                    sb.append(BDDLNASourceWrapper.this.dlnaPlayerInfo);
                                    strRelease = StringBuilderCache.release(sb);
                                } else {
                                    strRelease = bDDLNASourceWrapper2.playContent;
                                }
                                castMonitor.sendSourceEvent("BDDLNA_Play_Success", strRelease, str);
                                HashMap map = new HashMap();
                                if (!TextUtils.isEmpty(str)) {
                                    map.put("connect_id", str);
                                }
                                DLNAPlayerInfo dLNAPlayerInfo2 = BDDLNASourceWrapper.this.dlnaPlayerInfo;
                                if (dLNAPlayerInfo2 != null) {
                                    map.putAll(dLNAPlayerInfo2.getPlayerInfoMap());
                                    BDDLNASourceWrapper bDDLNASourceWrapper3 = BDDLNASourceWrapper.this;
                                    Device device = bDDLNASourceWrapper3.dlnaSource.getDevice(bDDLNASourceWrapper3.dlnaPlayerInfo.getDevice());
                                    if (device != null) {
                                        map.putAll(device.getDeviceMap());
                                    }
                                }
                                map.put("cast_protocol", "BDDLNA");
                                map.put("dlna_query_state", "play_success");
                                BDDLNASourceWrapper.this.mTeaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_DEBUG_BDDLNA_PLAY_STASTE, map);
                            }
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onStop() {
                BDDLNASourceWrapper.this.mLogger.d("BDDLNASourceWrapper", "onStop");
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onStop();
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onSeekComplete(final long j) {
                CastLogger castLogger = BDDLNASourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSeekComplete position:");
                sb.append(j);
                castLogger.d("BDDLNASourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onSeekComplete(j);
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onVolumeChanged(final float f) {
                CastLogger castLogger = BDDLNASourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVolumeChanged percent:");
                sb.append(f);
                castLogger.d("BDDLNASourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.11
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onVolumeChanged(f);
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onError(final int i, final int i2) {
                CastLogger castLogger = BDDLNASourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("BDDLNASourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onError(i, i2);
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onInfo(final int i, final int i2) {
                CastLogger castLogger = BDDLNASourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInfo what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("BDDLNASourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onInfo(i, i2);
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onPositionUpdate(final long j, final long j2) {
                CastLogger castLogger = BDDLNASourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPositionUpdate duration:");
                sb.append(j);
                sb.append(", position:");
                sb.append(j2);
                castLogger.d("BDDLNASourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.12
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onPositionUpdate(j, j2);
                        }
                    });
                }
            }

            @Override // com.byted.dlna.source.api.IDLNAPlayerListener
            public void onError(final int i, final String str) {
                CastLogger castLogger = BDDLNASourceWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError err:");
                sb.append(i);
                sb.append(", errDesc:");
                sb.append(str);
                castLogger.d("BDDLNASourceWrapper", StringBuilderCache.release(sb));
                if (iPlayerListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.6.10
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iPlayerListener.onError(i, str);
                        }
                    });
                }
            }
        });
    }

    public BDDLNASourceWrapper(ContextManager.CastContext castContext) {
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.mSourceMonitor = SourceMonitor.getSourceMonitor(castContext);
        this.dlnaSource = new DLNASource(castContext);
    }

    private void trackBDDLNAPlayEvent(DLNAPlayerInfo dLNAPlayerInfo) throws JSONException {
        HashMap map = new HashMap(dLNAPlayerInfo.getPlayerInfoMap());
        if (dLNAPlayerInfo.getDevice() != null) {
            Device device = this.dlnaSource.getDevice(dLNAPlayerInfo.getDevice());
            if (device != null) {
                map.putAll(device.getDeviceMap());
            } else {
                map.putAll(dLNAPlayerInfo.getDevice().getDeviceMap());
            }
        }
        SourceMonitor sourceMonitor = this.mSourceMonitor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dlnaPlayerInfo:");
        sb.append(this.dlnaPlayerInfo);
        String strRelease = StringBuilderCache.release(sb);
        String url = this.dlnaPlayerInfo.getUrl();
        String str = dLNAPlayerInfo.getDevice().connectId;
        boolean zIsUseBdLedService = dLNAPlayerInfo.isUseBdLedService();
        sourceMonitor.getClass();
        HashMap map2 = new HashMap();
        map2.put(MiPushMessage.KEY_CONTENT, strRelease);
        HashMap map3 = new HashMap();
        map3.put("url", url);
        sourceMonitor.LIZIZ.sendSourceEvent("BDDLNA_Play", map2, map3, str);
        HashMap map4 = new HashMap();
        map4.put("state", "start");
        map4.putAll(map);
        TeaEventTrack teaEventTrack = sourceMonitor.LIZJ;
        teaEventTrack.castUrl = url;
        teaEventTrack.connectId = str;
        teaEventTrack.castProtocol = "BDDLNA";
        map4.put("cast_url", url);
        if (zIsUseBdLedService) {
            map4.put("cast_protocol", "BDLE");
        } else {
            map4.put("cast_protocol", "BDDLNA");
        }
        map4.put("connect_id", str);
        sourceMonitor.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BDDLNA_PLAY, map4, null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void play(PlayerInfo playerInfo) throws JSONException {
        this.shouldSendPlaySuccessTrack = true;
        DLNAPlayerInfo dLNAPlayerInfo = new DLNAPlayerInfo();
        if (playerInfo.getMetaDataBean() != null) {
            MediaAssetBean metaDataBean = playerInfo.getMetaDataBean();
            String customDlnaXmlElement = metaDataBean.getCustomDlnaXmlElement();
            if (!TextUtils.isEmpty(customDlnaXmlElement)) {
                HashMap map = new HashMap();
                map.put("setCustomDlnaXmlElement", customDlnaXmlElement);
                this.mMonitor.sendToMetricEvent("event_play", map);
            }
            dLNAPlayerInfo.setDlnaMediaAssetBean(metaDataBean);
        }
        dLNAPlayerInfo.setStartPosition(playerInfo.getStartPosition());
        dLNAPlayerInfo.setLocalPath(playerInfo.getLocalPath());
        dLNAPlayerInfo.setType(playerInfo.getType());
        dLNAPlayerInfo.setAesKey(playerInfo.getAesKey());
        dLNAPlayerInfo.setAesIV(playerInfo.getAesIV());
        dLNAPlayerInfo.setExtra(playerInfo.getExtra());
        dLNAPlayerInfo.setUseCustomizedService(playerInfo.isUseCustomizedService());
        dLNAPlayerInfo.setUseBdLedService(playerInfo.isUseBdLedService());
        dLNAPlayerInfo.setRedirectUrl(playerInfo.isRedirectUrl());
        DLNAServiceInfo dLNAServiceInfo = new DLNAServiceInfo();
        dLNAServiceInfo.name = playerInfo.getServiceInfo().name;
        dLNAServiceInfo.ip = playerInfo.getServiceInfo().ip;
        dLNAServiceInfo.port = playerInfo.getServiceInfo().port;
        dLNAServiceInfo.connectId = playerInfo.getServiceInfo().connectID;
        dLNAServiceInfo.manufacture = playerInfo.getServiceInfo().manufacture;
        dLNAServiceInfo.deviceParams = playerInfo.getServiceInfo().deviceParams;
        dLNAPlayerInfo.setDevice(dLNAServiceInfo);
        dLNAPlayerInfo.setUrl(playerInfo.getUrl());
        dLNAPlayerInfo.setSpeed(playerInfo.getSpeed());
        dLNAPlayerInfo.setDramaBeans(playerInfo.getDramaBeans());
        dLNAPlayerInfo.setStartDramaId(playerInfo.getStartDramaId());
        dLNAPlayerInfo.setDanmaku(playerInfo.getDanmaku());
        dLNAPlayerInfo.setShuffle(playerInfo.getShuffle());
        dLNAPlayerInfo.setLoopMode(playerInfo.getLoopMode());
        dLNAPlayerInfo.setStretch(playerInfo.getStretch());
        dLNAPlayerInfo.setSkip(playerInfo.getSkip());
        dLNAPlayerInfo.setInheritConfig(playerInfo.getInheritConfig());
        dLNAPlayerInfo.setFakePlay(playerInfo.isFakePlay());
        dLNAPlayerInfo.setFeatureConfig(playerInfo.getFeatureConfig());
        this.dlnaPlayerInfo = dLNAPlayerInfo;
        this.playContent = "";
        trackBDDLNAPlayEvent(dLNAPlayerInfo);
        this.dlnaSource.play(dLNAPlayerInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public DeviceInfo getSinkDeviceInfo(String str, int i) {
        return this.dlnaSource.getSinkDeviceInfo(str, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getStatusAndMediaInfo(ServiceInfo serviceInfo, IResultListener iResultListener) {
        this.dlnaSource.getStatusAndMediaInfo(serviceInfo, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getStatusInfo(ServiceInfo serviceInfo, IResultListener iResultListener) {
        this.dlnaSource.getStatusInfo(serviceInfo, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playDramaId(String str, IResultListener iResultListener) {
        this.dlnaSource.playDramaId(str, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void seekTo(long j, int i) {
        this.dlnaSource.seekTo(j, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setInheritConfig(int i, IResultListener iResultListener) {
        this.dlnaSource.setInheritConfig(i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setOption(int i, Object... objArr) {
        this.dlnaSource.setOption(i, objArr);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setRepeatMode(int i, IResultListener iResultListener) {
        this.dlnaSource.setRepeatMode(i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setSkip(int i, IResultListener iResultListener) {
        this.dlnaSource.setSkip(i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setStretchMode(int i, IResultListener iResultListener) {
        this.dlnaSource.setStretchMode(i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setSubtitle(Subtitle subtitle, IResultListener iResultListener) {
        this.dlnaSource.setSubtitle(subtitle, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getDeviceInfo(ServiceInfo serviceInfo, IGetDeviceInfoListener iGetDeviceInfoListener) {
        DLNAServiceInfo dLNAServiceInfo = new DLNAServiceInfo();
        dLNAServiceInfo.ip = serviceInfo.ip;
        dLNAServiceInfo.port = serviceInfo.port;
        dLNAServiceInfo.name = serviceInfo.name;
        this.dlnaSource.getDeviceInfo(dLNAServiceInfo, iGetDeviceInfoListener);
    }

    public void trackSendMessageEvent(String str, String str2) throws JSONException {
        this.mTeaEventTrack.trackSourceEvent("bytecastsdk_indicator_send_message_source", new HashMap<String, String>(str2, str) { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.3
            public final /* synthetic */ String val$message;
            public final /* synthetic */ String val$state;

            {
                this.val$state = str2;
                this.val$message = str;
                put("state", str2);
                put("message", str);
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener) {
        this.dlnaSource.addDramaList(dramaBeanArr, str, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public int detect(ServiceInfo serviceInfo, int i, int i2) {
        return this.dlnaSource.detect(serviceInfo, i, i2);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void play(ServiceInfo serviceInfo, Uri uri, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setLoopMode(int i, int i2, IResultListener iResultListener) {
        this.dlnaSource.setLoopMode(i, i2, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void init(Context context, Config config, IInitListener iInitListener) {
        boolean z;
        this.dlnaSource.init(context, config);
        if (config != null && config.isEnableDebug()) {
            z = true;
        } else {
            z = false;
        }
        setDebugMode(z);
        this.context = context;
    }

    public void trackSendMessageFailedEvent(String str, int i, String str2) throws JSONException {
        this.mTeaEventTrack.trackSourceEvent("bytecastsdk_indicator_send_message_source", new HashMap<String, String>(str2, i, str) { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.4
            public final /* synthetic */ int val$errCode;
            public final /* synthetic */ String val$errDesc;
            public final /* synthetic */ String val$message;

            {
                this.val$errDesc = str2;
                this.val$errCode = i;
                this.val$message = str;
                put("state", "failure");
                put("err_msg", str2);
                put("err_code", String.valueOf(i));
                put("message", str);
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void send(ServiceInfo serviceInfo, final String str, final ISendResultListener iSendResultListener) throws JSONException {
        if (!TextUtils.isEmpty(serviceInfo.protocols) && !serviceInfo.protocols.contains("BDDLNA")) {
            this.mLogger.d("BDDLNASourceWrapper", "send protocols not contains bddlna");
            return;
        }
        trackSendMessageEvent(str, "start");
        DLNAServiceInfo dLNAServiceInfo = new DLNAServiceInfo();
        dLNAServiceInfo.name = serviceInfo.name;
        dLNAServiceInfo.ip = serviceInfo.ip;
        dLNAServiceInfo.port = serviceInfo.port;
        dLNAServiceInfo.deviceParams = serviceInfo.deviceParams;
        this.dlnaSource.send(dLNAServiceInfo, str, new ISendResultListener() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.2
            @Override // com.byted.cast.common.api.ISendResultListener
            public final /* synthetic */ void onFailure(int i, String str2) {
                ISendResultListener.CC.$default$onFailure(this, i, str2);
            }

            @Override // com.byted.cast.common.source.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public void onSuccess() {
                if (iSendResultListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            iSendResultListener.onSuccess();
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            BDDLNASourceWrapper.this.trackSendMessageEvent(str, "success");
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.source.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public void onReceive(final String str2) {
                if (iSendResultListener != null) {
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.2.3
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
                    BDDLNASourceWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.api.BDDLNASourceWrapper.2.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            iSendResultListener.onError(serviceInfo2, i, str2);
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            BDDLNASourceWrapper.this.trackSendMessageFailedEvent(str, i, str2);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playDramaList(ServiceInfo serviceInfo, List<DramaBean> list, String str, IResultListener iResultListener) {
        this.dlnaSource.playDramaList(serviceInfo, list, str, iResultListener);
    }
}
