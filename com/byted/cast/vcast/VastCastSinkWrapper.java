package com.byted.cast.vcast;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.MD5;
import com.byted.cast.common.api.CodecType;
import com.byted.cast.common.api.IActionListener;
import com.byted.cast.common.api.IActiveControl;
import com.byted.cast.common.api.IAudioDataListener;
import com.byted.cast.common.api.IBrowseDataListener;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.api.IMediaServiceListener;
import com.byted.cast.common.api.IReverseControl;
import com.byted.cast.common.api.ISendResultListener;
import com.byted.cast.common.api.IServerListener;
import com.byted.cast.common.api.ISinkDataListener;
import com.byted.cast.common.api.cloud.ICastIdListener;
import com.byted.cast.common.api.multiple.IMultipleActiveControl;
import com.byted.cast.common.api.multiple.IMultipleLoader;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.sink.CastInfo;
import com.byted.cast.common.sink.ClientInfo;
import com.byted.cast.common.sink.IMessageListener;
import com.byted.cast.common.sink.IMirrorListener;
import com.byted.cast.common.sink.IPreemptListener;
import com.byted.cast.common.sink.ISourceDeviceInfoListener;
import com.byted.cast.common.sink.ServerInfo;
import com.byted.cast.common.sink.ServiceInfo;
import com.byted.cast.common.sink.Statistics;
import com.byted.cast.mediacommon.render.parameters.CodecId;
import com.byted.cast.vcast.api.ILocalServerListener;
import com.byted.cast.vcast.server.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class VastCastSinkWrapper implements ICastSink {
    public IAudioDataListener mAudioDataListener;
    public IMessageListener mMessageListener;
    public IMirrorListener mMirrorListener;
    public IServerListener mServerListener;
    public ISinkDataListener mSinkDataListener;
    public CastInfo mCastInfo = new CastInfo();
    public String mServiceName = "VASTCAST";
    public ConcurrentSkipListMap<String, ClientInfo> mUserClientMap = new ConcurrentSkipListMap<>();
    public IMultipleActiveControl mMultiActiveControl = new IMultipleActiveControl() { // from class: com.byted.cast.vcast.VastCastSinkWrapper.2
        @Override // com.byted.cast.common.api.multiple.IMultipleActiveControl
        public float getPlayerVolume(String str) {
            return 0.0f;
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public final /* synthetic */ void pause(String str) {
            IActiveControl.CC.$default$pause(this, str);
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public final /* synthetic */ void seekComplete(String str, int i) {
            IActiveControl.CC.$default$seekComplete(this, str, i);
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public final /* synthetic */ void seekStart(String str, int i) {
            IActiveControl.CC.$default$seekStart(this, str, i);
        }

        @Override // com.byted.cast.common.api.multiple.IMultipleActiveControl
        public void setPlayerVolume(String str, float f) {
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public final /* synthetic */ void start(String str) {
            IActiveControl.CC.$default$start(this, str);
        }

        @Override // com.byted.cast.common.api.multiple.IMultipleActiveControl
        public final /* synthetic */ void updateDrama(String str) {
            IMultipleActiveControl.CC.$default$updateDrama(this, str);
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public void updateVolume(String str) {
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public void stop(String str, boolean z) {
            CastLogger castLogger = VastCastSinkWrapper.this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop, stop by user, clientId:");
            sb.append(str);
            sb.append(", key:");
            sb.append(z);
            castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
            Iterator<String> it = VastCastSinkWrapper.this.mUserClientMap.keySet().iterator();
            ClientInfo clientInfo = null;
            while (true) {
                if (it.hasNext()) {
                    clientInfo = VastCastSinkWrapper.this.mUserClientMap.get(it.next());
                    if (clientInfo.clientID == str) {
                        break;
                    }
                } else if (clientInfo == null) {
                    return;
                }
            }
            if (clientInfo.clientID == str) {
                VastCastSinkWrapper.this.localServer.kickOutSource(clientInfo.ip, clientInfo.port);
            }
        }
    };
    public ContextManager.CastContext mCastContext = null;
    public CastLogger mLogger = ContextManager.getLogger(null);
    public CastMonitor mMonitor = ContextManager.getMonitor(this.mCastContext);
    public LocalServer localServer = new LocalServer(this.mCastContext);

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void addCastIdListener(ICastIdListener iCastIdListener) {
        ICastSink.CC.$default$addCastIdListener(this, iCastIdListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void deliverIntent(Intent intent) {
        ICastSink.CC.$default$deliverIntent(this, intent);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ DeviceInfo getDeviceInfo(String str) {
        return ICastSink.CC.$default$getDeviceInfo(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ IMultipleLoader getMultipleLoader() {
        return ICastSink.CC.$default$getMultipleLoader(this);
    }

    public String getName(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "" : "VCAST_HTTP_FLV" : "VCAST_RTMP" : "VCAST_ALL";
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ Object getOption(int i, Object... objArr) {
        return ICastSink.CC.$default$getOption(this, i, objArr);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ List getRegisterList() {
        return ICastSink.CC.$default$getRegisterList(this);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ ServiceInfo getServiceInfo() {
        return ICastSink.CC.$default$getServiceInfo(this);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ Statistics getStatistics() {
        return ICastSink.CC.$default$getStatistics(this);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public String getVersion() {
        return null;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ boolean notifyPreempt(boolean z, ClientInfo clientInfo) {
        return ICastSink.CC.$default$notifyPreempt(this, z, clientInfo);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void requestIdrFromSource(CastInfo castInfo) {
        ICastSink.CC.$default$requestIdrFromSource(this, castInfo);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ boolean reverseConnect(String str, int i) {
        return ICastSink.CC.$default$reverseConnect(this, str, i);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ boolean reverseDisconnect() {
        return ICastSink.CC.$default$reverseDisconnect(this);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ boolean reverseInvite(String str) {
        return ICastSink.CC.$default$reverseInvite(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void send(CastInfo castInfo, String str, ISendResultListener iSendResultListener) {
        ICastSink.CC.$default$send(this, castInfo, str, iSendResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void send(ServiceInfo serviceInfo, String str, com.byted.cast.common.sink.ISendResultListener iSendResultListener) {
        ICastSink.CC.$default$send(this, serviceInfo, str, iSendResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ String sendSync(ServiceInfo serviceInfo, String str) {
        return ICastSink.CC.$default$sendSync(this, serviceInfo, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setActionListener(IActionListener iActionListener) {
        ICastSink.CC.$default$setActionListener(this, iActionListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setBrowseDataListener(IBrowseDataListener iBrowseDataListener) {
        ICastSink.CC.$default$setBrowseDataListener(this, iBrowseDataListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setLogEnabled(boolean z) {
        ICastSink.CC.$default$setLogEnabled(this, z);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setMediaServiceEnable(boolean z) {
        ICastSink.CC.$default$setMediaServiceEnable(this, z);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setMediaServiceListener(IMediaServiceListener iMediaServiceListener) {
        ICastSink.CC.$default$setMediaServiceListener(this, iMediaServiceListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setPreemptListener(IPreemptListener iPreemptListener) {
        ICastSink.CC.$default$setPreemptListener(this, iPreemptListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setPrivateChannel(String str) {
        ICastSink.CC.$default$setPrivateChannel(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setReverseControl(IReverseControl iReverseControl) {
        ICastSink.CC.$default$setReverseControl(this, iReverseControl);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setServerListener(com.byted.cast.common.sink.IServerListener iServerListener) {
        ICastSink.CC.$default$setServerListener(this, iServerListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setSourceDeviceInfoListener(ISourceDeviceInfoListener iSourceDeviceInfoListener) {
        ICastSink.CC.$default$setSourceDeviceInfoListener(this, iSourceDeviceInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setSsdpPrivateChannel(String str) {
        ICastSink.CC.$default$setSsdpPrivateChannel(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void startSsdpServer(String str) {
        ICastSink.CC.$default$startSsdpServer(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ boolean stopInvite(String str) {
        return ICastSink.CC.$default$stopInvite(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void stopSsdpServer() {
        ICastSink.CC.$default$stopSsdpServer(this);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void upDateServerName(String str) {
        ICastSink.CC.$default$upDateServerName(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public IMultipleActiveControl getMultipleActiveControl() {
        return this.mMultiActiveControl;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void destroy() {
        this.mLogger.i("VastCastSinkWrapper", "destroy");
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void stopServer() throws JSONException {
        this.mLogger.i("VastCastSinkWrapper", "stopServer");
        this.localServer.stopServer();
        this.mMonitor.sendSourceEvent("VASTCAST_STOP", "");
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setMessageListener(IMessageListener iMessageListener) {
        this.mMessageListener = iMessageListener;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setMirrorListener(IMirrorListener iMirrorListener) {
        this.mMirrorListener = iMirrorListener;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setServerListener(IServerListener iServerListener) {
        this.mServerListener = iServerListener;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void startServer(String str) throws JSONException {
        this.mLogger.i("VastCastSinkWrapper", "startServer");
        this.localServer.setServiceName(str);
        this.localServer.startServer();
        CastMonitor castMonitor = this.mMonitor;
        if (castMonitor != null) {
            castMonitor.sendSourceEvent("VASTCAST_START", "");
        }
    }

    @Override // com.byted.cast.common.api.ICastSink
    public Object setOption(int i, Object... objArr) {
        if (i != 33) {
            if (i != 4097) {
                if (i != 10021) {
                    if (i != 10026) {
                        if (i != 10028) {
                            if (i != 10067) {
                                if (i != 10078) {
                                    if (i == 10094) {
                                        CastLogger castLogger = this.mLogger;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("setOption, OPTION_SET_VIDEO_JITTER_BUFFER_DELAY, val[0]: ");
                                        sb.append(objArr[0]);
                                        castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
                                        Object obj = objArr[0];
                                        if (obj instanceof Integer) {
                                            this.localServer.setVideoJitterBufferDelay(((Integer) obj).intValue());
                                            return null;
                                        }
                                        return null;
                                    }
                                    return null;
                                }
                                CastLogger castLogger2 = this.mLogger;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("setOption, OPTION_SET_MAX_FPS, val[0]: ");
                                sb2.append(objArr[0]);
                                castLogger2.i("VastCastSinkWrapper", StringBuilderCache.release(sb2));
                                Object obj2 = objArr[0];
                                if (!(obj2 instanceof Integer)) {
                                    return null;
                                }
                                this.localServer.setFps(((Integer) obj2).intValue());
                                return null;
                            }
                            CastLogger castLogger3 = this.mLogger;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("setOption, OPTION_SET_RESOLUTION, val[0]: ");
                            sb3.append(objArr[0]);
                            sb3.append("val[1]: ");
                            sb3.append(objArr[1]);
                            castLogger3.i("VastCastSinkWrapper", StringBuilderCache.release(sb3));
                            Object obj3 = objArr[0];
                            if (!(obj3 instanceof Integer) || !(objArr[1] instanceof Integer)) {
                                return null;
                            }
                            this.localServer.setResolution(((Integer) obj3).intValue(), ((Integer) objArr[1]).intValue());
                            return null;
                        }
                        Object obj4 = objArr[0];
                        if (!(obj4 instanceof Boolean)) {
                            return null;
                        }
                        Object obj5 = objArr[1];
                        if (!(obj5 instanceof Boolean)) {
                            return null;
                        }
                        Object obj6 = objArr[2];
                        if (!(obj6 instanceof ISinkDataListener)) {
                            return null;
                        }
                        this.mSinkDataListener = (ISinkDataListener) obj6;
                        CastLogger castLogger4 = this.mLogger;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("setOption, OPTION_SET_SINK_DATA_LISTENER, ");
                        sb4.append(obj4);
                        sb4.append(obj5);
                        castLogger4.i("VastCastSinkWrapper", StringBuilderCache.release(sb4));
                        return null;
                    }
                    Object obj7 = objArr[0];
                    if (!(obj7 instanceof Boolean)) {
                        return null;
                    }
                    Object obj8 = objArr[1];
                    if (!(obj8 instanceof IAudioDataListener)) {
                        return null;
                    }
                    this.mAudioDataListener = (IAudioDataListener) obj8;
                    CastLogger castLogger5 = this.mLogger;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("setOption, OPTION_SET_AUDIO_LISTENER, val[0]: ");
                    sb5.append(obj7);
                    castLogger5.i("VastCastSinkWrapper", StringBuilderCache.release(sb5));
                    return null;
                }
                CastLogger castLogger6 = this.mLogger;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("setOption, OPTION_SET_OUTPUT_SURFACE, val[0]: ");
                sb6.append(objArr[0]);
                castLogger6.i("VastCastSinkWrapper", StringBuilderCache.release(sb6));
                Object obj9 = objArr[0];
                if (!(obj9 instanceof String)) {
                    return null;
                }
                Object obj10 = objArr[1];
                if (!(obj10 instanceof Surface)) {
                    return null;
                }
                this.localServer.setOutputSurface((String) obj9, (Surface) obj10);
                return null;
            }
            Object obj11 = objArr[0];
            if (!(obj11 instanceof String)) {
                return null;
            }
            String str = (String) obj11;
            this.localServer.startForeService(str);
            CastLogger castLogger7 = this.mLogger;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("setOption, ACTION_PUBLISHSERVICE, val[0]: ");
            sb7.append(str);
            castLogger7.i("VastCastSinkWrapper", StringBuilderCache.release(sb7));
            return null;
        }
        Object obj12 = objArr[0];
        if (!(obj12 instanceof String)) {
            return null;
        }
        String str2 = (String) obj12;
        LocalServer localServer = this.localServer;
        if (localServer != null) {
            localServer.setAesKey(str2);
            CastLogger castLogger8 = this.mLogger;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("setOption, ACTION_PUBLISHSERVICE, val[0]: ");
            sb8.append(str2);
            castLogger8.i("VastCastSinkWrapper", StringBuilderCache.release(sb8));
            return null;
        }
        this.mLogger.e("VastCastSinkWrapper", "setOption, ACTION_PUBLISHSERVICE, localServer is null");
        return null;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void init(Context context, Config config, IInitListener iInitListener) {
        this.mLogger.i("VastCastSinkWrapper", "init");
        LocalServer localServer = this.localServer;
        localServer.bNetworkWatcher = false;
        localServer.setIsSink(true);
        this.localServer.setServerType(1);
        this.localServer.setContext(context);
        if (config != null) {
            String serviceName = config.getServiceName();
            if (!TextUtils.isEmpty(serviceName)) {
                this.mServiceName = serviceName;
            }
            this.mLogger.i("VastCastSinkWrapper", "init mSinkDataListener");
            this.mSinkDataListener = config.getSinkDataListener();
            this.localServer.setAesKey(config.getAesKey());
        }
        this.localServer.setServerListener(new ILocalServerListener() { // from class: com.byted.cast.vcast.VastCastSinkWrapper.1
            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onReceiveAudio(String str, CodecId codecId, byte[] bArr, long j) {
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public boolean onStartMirrorAuthorization() {
                return false;
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStartRecorder() {
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStatistics(int i) {
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStopRecorder() {
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStop() {
                VastCastSinkWrapper.this.mLogger.i("VastCastSinkWrapper", "onStop");
                IServerListener iServerListener = VastCastSinkWrapper.this.mServerListener;
                if (iServerListener != null) {
                    iServerListener.onStop(8);
                }
            }

            private String makeToken(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(System.currentTimeMillis());
                sb.append(MD5.hexdigest(StringBuilderCache.release(sb2)));
                return StringBuilderCache.release(sb);
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStart(int i) {
                ServerInfo serverInfo = new ServerInfo();
                serverInfo.aliasName = "VastCast";
                serverInfo.rtmpUrl = VastCastSinkWrapper.this.localServer.getRtmpUrl();
                serverInfo.flvUrl = VastCastSinkWrapper.this.localServer.getFlvUrl();
                serverInfo.httpUrl = VastCastSinkWrapper.this.localServer.getHttpUrl();
                serverInfo.httpPlayUrl = VastCastSinkWrapper.this.localServer.getHttpPlayUrl();
                serverInfo.serviceStatus = i;
                CastLogger castLogger = VastCastSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStart type: ");
                sb.append(i);
                sb.append("rtmpUrl: ");
                sb.append(serverInfo.rtmpUrl);
                castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
                VastCastSinkWrapper.this.mServerListener.onStart(8, serverInfo);
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onError(int i, String str) {
                CastLogger castLogger = VastCastSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError what: ");
                sb.append(i);
                sb.append("extra: ");
                sb.append(str);
                castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
                VastCastSinkWrapper.this.mServerListener.onError(8, 10007, 20003);
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onLogger(LogLevel logLevel, String str) {
                CastLogger castLogger = VastCastSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLogger level: ");
                sb.append(logLevel);
                sb.append("content: ");
                sb.append(str);
                castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onMessage(String str, String str2) {
                CastLogger castLogger = VastCastSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMessage ");
                sb.append(str);
                sb.append(str2);
                castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
                if (VastCastSinkWrapper.this.mMessageListener != null) {
                    ServiceInfo serviceInfo = new ServiceInfo();
                    serviceInfo.types = str;
                    VastCastSinkWrapper.this.mMessageListener.onMessage(serviceInfo, str2);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onMonitor(String str, String str2) throws JSONException {
                CastLogger castLogger = VastCastSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMonitor event: ");
                sb.append(str);
                sb.append("content: ");
                sb.append(str2);
                castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
                CastMonitor castMonitor = VastCastSinkWrapper.this.mMonitor;
                if (castMonitor != null) {
                    castMonitor.sendSourceEvent(str, str2);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onCastRequest(String str, String str2) {
                CastLogger castLogger = VastCastSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCastRequest, sourceIp: ");
                sb.append(str);
                sb.append(", token: ");
                sb.append(str2);
                castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
                VastCastSinkWrapper vastCastSinkWrapper = VastCastSinkWrapper.this;
                CastInfo castInfo = vastCastSinkWrapper.mCastInfo;
                castInfo.mimeType = 102;
                castInfo.castType = 2;
                castInfo.protocol = 8;
                castInfo.infoType = 101;
                castInfo.clientID = vastCastSinkWrapper.mUserClientMap.get(str).clientID;
                VastCastSinkWrapper vastCastSinkWrapper2 = VastCastSinkWrapper.this;
                IMirrorListener iMirrorListener = vastCastSinkWrapper2.mMirrorListener;
                if (iMirrorListener != null) {
                    iMirrorListener.onCast(8, vastCastSinkWrapper2.mCastInfo);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onStuck(int i, int i2) throws JSONException {
                CastLogger castLogger = VastCastSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStuck, stuckMs: ");
                sb.append(i);
                sb.append(", pts: ");
                sb.append(i2);
                castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("stuckMs", i);
                    jSONObject.put("pts", i2);
                    VastCastSinkWrapper vastCastSinkWrapper = VastCastSinkWrapper.this;
                    IServerListener iServerListener = vastCastSinkWrapper.mServerListener;
                    if (iServerListener != null) {
                        iServerListener.onSinkStuckStat(8, vastCastSinkWrapper.mUserClientMap.firstKey(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                } catch (JSONException e) {
                    CastLogger castLogger2 = VastCastSinkWrapper.this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onStuck, JSON build failed: ");
                    sb2.append(e.getMessage());
                    castLogger2.e("VastCastSinkWrapper", StringBuilderCache.release(sb2));
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onCancelRequest(String str, long j, long j2) {
                CastLogger castLogger = VastCastSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCancelRequest, sourceIp: ");
                sb.append(str);
                sb.append(", startTime: ");
                sb.append(j);
                sb.append(", endTime: ");
                sb.append(j2);
                castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
                CastInfo castInfo = VastCastSinkWrapper.this.mCastInfo;
                castInfo.mimeType = 102;
                castInfo.castType = 2;
                castInfo.protocol = 8;
                if (castInfo.startInfo == null) {
                    castInfo.startInfo = new CastInfo.StartInfo();
                }
                CastInfo castInfo2 = VastCastSinkWrapper.this.mCastInfo;
                if (castInfo2.stopInfo == null) {
                    castInfo2.stopInfo = new CastInfo.StopInfo();
                }
                CastInfo castInfo3 = VastCastSinkWrapper.this.mCastInfo;
                castInfo3.startInfo.startTime = j;
                castInfo3.stopInfo.stopTime = j2;
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onConnected(int i, String str, int i2, String str2) {
                CastLogger castLogger = VastCastSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConnected, ip: ");
                sb.append(str);
                sb.append(", port: ");
                sb.append(i2);
                sb.append(", data: ");
                sb.append(str2);
                castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
                ClientInfo clientInfo = new ClientInfo();
                clientInfo.ip = str;
                clientInfo.name = String.valueOf(i2);
                clientInfo.port = i2;
                clientInfo.clientID = makeToken(str);
                VastCastSinkWrapper.this.mUserClientMap.put(str, clientInfo);
                IServerListener iServerListener = VastCastSinkWrapper.this.mServerListener;
                if (iServerListener != null) {
                    iServerListener.onConnect(8, clientInfo);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onDisconnected(int i, String str, int i2, int i3, String str2) {
                VastCastSinkWrapper.this.mLogger.i("VastCastSinkWrapper", "onDisconnected");
                VastCastSinkWrapper vastCastSinkWrapper = VastCastSinkWrapper.this;
                if (vastCastSinkWrapper.mMirrorListener != null) {
                    CastInfo castInfo = vastCastSinkWrapper.mCastInfo;
                    castInfo.infoType = 102;
                    if (castInfo.stopInfo == null) {
                        castInfo.stopInfo = new CastInfo.StopInfo();
                    }
                    if (i3 != 0) {
                        if (i3 != 2) {
                            CastInfo.StopInfo stopInfo = VastCastSinkWrapper.this.mCastInfo.stopInfo;
                            stopInfo.stopReason = 3;
                            stopInfo.stopDetail = i3;
                        } else {
                            CastInfo.StopInfo stopInfo2 = VastCastSinkWrapper.this.mCastInfo.stopInfo;
                            stopInfo2.stopReason = 1;
                            stopInfo2.stopDetail = 103;
                        }
                    } else {
                        CastInfo.StopInfo stopInfo3 = VastCastSinkWrapper.this.mCastInfo.stopInfo;
                        stopInfo3.stopReason = 1;
                        stopInfo3.stopDetail = 102;
                    }
                    VastCastSinkWrapper vastCastSinkWrapper2 = VastCastSinkWrapper.this;
                    vastCastSinkWrapper2.mMirrorListener.onCast(8, vastCastSinkWrapper2.mCastInfo);
                }
                ClientInfo clientInfo = new ClientInfo();
                clientInfo.name = VastCastSinkWrapper.this.getName(i);
                clientInfo.ip = str;
                clientInfo.port = i2;
                clientInfo.state = str2;
                IServerListener iServerListener = VastCastSinkWrapper.this.mServerListener;
                if (iServerListener != null) {
                    iServerListener.onDisconnect(8, clientInfo);
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onVideoSizeChanged(String str, int i, int i2, int i3, int i4) {
                CastLogger castLogger = VastCastSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoSizeChanged, width: ");
                sb.append(i2);
                sb.append(", height: ");
                sb.append(i3);
                castLogger.i("VastCastSinkWrapper", StringBuilderCache.release(sb));
                CastInfo castInfo = VastCastSinkWrapper.this.mCastInfo;
                if (castInfo != null) {
                    castInfo.infoType = 103;
                    castInfo.sizeInfo = new CastInfo.SizeInfo();
                    VastCastSinkWrapper vastCastSinkWrapper = VastCastSinkWrapper.this;
                    CastInfo castInfo2 = vastCastSinkWrapper.mCastInfo;
                    CastInfo.SizeInfo sizeInfo = castInfo2.sizeInfo;
                    sizeInfo.width = i2;
                    sizeInfo.height = i3;
                    vastCastSinkWrapper.mServerListener.onCast(8, castInfo2);
                    CastLogger castLogger2 = VastCastSinkWrapper.this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onVideoSizeChanged, width: ");
                    sb2.append(i2);
                    sb2.append(", height: ");
                    sb2.append(i3);
                    castLogger2.i("VastCastSinkWrapper", StringBuilderCache.release(sb2));
                }
            }

            @Override // com.byted.cast.vcast.api.ILocalServerListener
            public void onAudioOutput(String str, int i, byte[] bArr, int i2, int i3, int i4, int i5, long j) {
                ISinkDataListener iSinkDataListener = VastCastSinkWrapper.this.mSinkDataListener;
                if (iSinkDataListener != null) {
                    iSinkDataListener.onAudioOutput(str, CodecType.ACODEC_ID.PCM, bArr, i2, i3, i4, i5, j);
                }
                IAudioDataListener iAudioDataListener = VastCastSinkWrapper.this.mAudioDataListener;
                if (iAudioDataListener != null) {
                    iAudioDataListener.onAudioOutput(str, bArr, i2, i3, i4, i5, j);
                }
            }
        });
    }
}
