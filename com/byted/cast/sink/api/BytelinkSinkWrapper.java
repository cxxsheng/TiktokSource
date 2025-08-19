package com.byted.cast.sink.api;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.CommonOptionConstants;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.MD5;
import com.byted.cast.common.MainThreadExecutor;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.api.CodecType;
import com.byted.cast.common.api.IActionListener;
import com.byted.cast.common.api.IAudioDataListener;
import com.byted.cast.common.api.IBrowseDataListener;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.api.IMediaServiceListener;
import com.byted.cast.common.api.IReverseControl;
import com.byted.cast.common.api.ISendResultListener;
import com.byted.cast.common.api.ISinkDataListener;
import com.byted.cast.common.api.cloud.ICastIdListener;
import com.byted.cast.common.api.multiple.IMultipleActiveControl;
import com.byted.cast.common.api.multiple.IMultipleLoader;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.network.NetworkMonitor;
import com.byted.cast.common.sink.CastInfo;
import com.byted.cast.common.sink.IMessageListener;
import com.byted.cast.common.sink.IMirrorListener;
import com.byted.cast.common.sink.ISourceDeviceInfoListener;
import com.byted.cast.common.sink.ServiceInfo;
import com.byted.cast.common.sink.Statistics;
import com.byted.cast.sdk.RTCStatistics;
import com.byted.cast.sink.api.CastInfo;
import com.byted.cast.sink.api.multiple.IMultipleReverseControl;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class BytelinkSinkWrapper implements ICastSink, IOnLogMonitor {
    public Application mApplication;
    public IAudioDataListener mAudioDataListener;
    public Boolean mAutoPlayAudio;
    public String mBrowseId;
    public ByteLinkSink mByteLinkSink;
    public Boolean mCallbackDataToUser;
    public ContextManager.CastContext mCastContext;
    public com.byted.cast.common.sink.ClientInfo mClientInfo;
    public String mConnectId;
    public Context mContext;
    public Boolean mEnablePlaying;
    public Boolean mEnableVideoNativeDecode;
    public long mFirstVideoFrameTimeMs;
    public IMultipleLoader mLoader;
    public CastLogger mLogger;
    public Boolean mMediaRenderExists;
    public IMediaServiceListener mMediaServiceListener;
    public IMessageListener mMessageListener;
    public CastMonitor mMonitor;
    public IMultipleActiveControl mMultiActiveControl;
    public NetworkMonitor mNetworkMonitor;
    public com.byted.cast.common.api.IServerListener mServerListener;
    public ISinkDataListener mSinkDataListener;
    public String mSourceMirrorVersion;
    public int mState;
    public long mVideoStartTimeMs;
    public WifiManager.WifiLock mWifiLock;
    public WifiManager mWifiManager;
    public MainThreadExecutor mainThreadExecutor;
    public com.byted.cast.sink.api.multiple.IMultipleActiveControl multiactivecontrol;
    public com.byted.cast.sink.api.multiple.IMultipleLoader multipleLoader;
    public IMultipleReverseControl multipleReverseCtrl;
    public IServerListener serverListener;
    public boolean bUseOldInterface = true;
    public String mServiceName = "BYTELINK";
    public IMirrorListener mMirrorListener = new a();
    public boolean mIsBinded = false;
    public int mAVSyncType = 0;
    public int mRenderMode = 0;

    public class a implements IMirrorListener {
        public a() {
        }

        @Override // com.byted.cast.common.sink.IMirrorListener
        public void onAudioOutput(String str, CodecType.ACODEC_ID acodec_id, byte[] bArr, int i, int i2, int i3, int i4, long j) {
            IAudioDataListener iAudioDataListener;
            if (acodec_id == CodecType.ACODEC_ID.AUTO && (iAudioDataListener = BytelinkSinkWrapper.this.mAudioDataListener) != null) {
                iAudioDataListener.onAudioOutput(str, bArr, i, i2, i3, i4, j);
                return;
            }
            ISinkDataListener iSinkDataListener = BytelinkSinkWrapper.this.mSinkDataListener;
            if (iSinkDataListener != null) {
                iSinkDataListener.onAudioOutput(str, acodec_id, bArr, i, i2, i3, i4, j);
            }
        }

        @Override // com.byted.cast.common.sink.IMirrorListener
        public void onCast(int i, com.byted.cast.common.sink.CastInfo castInfo) {
        }

        @Override // com.byted.cast.common.sink.IMirrorListener
        public void onError(String str, int i, String str2) {
        }

        @Override // com.byted.cast.common.sink.IMirrorListener
        public void onInviteResult(boolean z) {
        }

        @Override // com.byted.cast.common.sink.IMirrorListener
        public void onNotifyLatency(String str, Long l, HashMap<String, Long> map) {
            ISinkDataListener iSinkDataListener = BytelinkSinkWrapper.this.mSinkDataListener;
            if (iSinkDataListener != null) {
                iSinkDataListener.onNotifyLatency(str, l, map);
            }
        }

        @Override // com.byted.cast.common.sink.IMirrorListener
        public void onSinkLatencyStat(int i, String str, String str2) {
        }

        @Override // com.byted.cast.common.sink.IMirrorListener
        public void onSinkStuckStat(int i, String str, String str2) {
        }

        @Override // com.byted.cast.common.sink.IMirrorListener
        public void onStatistics(Statistics statistics) {
        }

        @Override // com.byted.cast.common.sink.IMirrorListener
        public void onVideoOutput(String str, CodecType.VCODEC_ID vcodec_id, byte[] bArr, int i, int i2, long j, int i3) {
            ISinkDataListener iSinkDataListener = BytelinkSinkWrapper.this.mSinkDataListener;
            if (iSinkDataListener != null) {
                iSinkDataListener.onVideoOutput(str, vcodec_id, bArr, i, i2, j, i3);
            }
        }

        @Override // com.byted.cast.common.sink.IMirrorListener
        public void onVolume(String str, int i) {
            IMediaServiceListener iMediaServiceListener = BytelinkSinkWrapper.this.mMediaServiceListener;
            if (iMediaServiceListener != null) {
                iMediaServiceListener.onVolume(str, i);
            }
            CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVolume:");
            sb.append(str);
            sb.append(i);
            castLogger.d(StringBuilderCache.release(sb));
        }
    }

    public class b implements IAudioDataListener {
        public b() {
        }

        @Override // com.byted.cast.common.api.IAudioDataListener
        public void onAudioOutput(String str, byte[] bArr, int i, int i2, int i3, int i4, long j) {
            IMirrorListener iMirrorListener;
            BytelinkSinkWrapper bytelinkSinkWrapper = BytelinkSinkWrapper.this;
            if (bytelinkSinkWrapper.bUseOldInterface || (iMirrorListener = bytelinkSinkWrapper.mMirrorListener) == null) {
                return;
            }
            iMirrorListener.onAudioOutput(str, CodecType.ACODEC_ID.AUTO, bArr, i, i2, i3, i4, j);
        }
    }

    public class c implements ISinkDataListener {
        public c() {
        }

        @Override // com.byted.cast.common.api.ISinkDataListener
        public void onAudioOutput(String str, CodecType.ACODEC_ID acodec_id, byte[] bArr, int i, int i2, int i3, int i4, long j) {
            IMirrorListener iMirrorListener;
            BytelinkSinkWrapper bytelinkSinkWrapper = BytelinkSinkWrapper.this;
            if (bytelinkSinkWrapper.bUseOldInterface || (iMirrorListener = bytelinkSinkWrapper.mMirrorListener) == null) {
                return;
            }
            iMirrorListener.onAudioOutput(str, acodec_id, bArr, i, i2, i3, i4, j);
        }

        @Override // com.byted.cast.common.api.ISinkDataListener
        public void onNotifyLatency(String str, Long l, HashMap<String, Long> map) {
            IMirrorListener iMirrorListener;
            BytelinkSinkWrapper bytelinkSinkWrapper = BytelinkSinkWrapper.this;
            if (bytelinkSinkWrapper.bUseOldInterface || (iMirrorListener = bytelinkSinkWrapper.mMirrorListener) == null) {
                return;
            }
            iMirrorListener.onNotifyLatency(str, l, map);
        }

        @Override // com.byted.cast.common.api.ISinkDataListener
        public void onVideoOutput(String str, CodecType.VCODEC_ID vcodec_id, byte[] bArr, int i, int i2, long j, int i3) {
            IMirrorListener iMirrorListener;
            BytelinkSinkWrapper bytelinkSinkWrapper = BytelinkSinkWrapper.this;
            if (bytelinkSinkWrapper.bUseOldInterface || (iMirrorListener = bytelinkSinkWrapper.mMirrorListener) == null) {
                return;
            }
            iMirrorListener.onVideoOutput(str, vcodec_id, bArr, i, i2, j, i3);
        }
    }

    public class d implements NetworkMonitor.INetworkChangeListener {
        public d() {
        }

        @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
        public void onAvailable(NetworkUtil.NetworkType networkType, NetworkUtil.NetworkType networkType2) throws JSONException {
            BytelinkSinkWrapper bytelinkSinkWrapper = BytelinkSinkWrapper.this;
            if (bytelinkSinkWrapper.mIsBinded) {
                bytelinkSinkWrapper.stopServer();
                BytelinkSinkWrapper bytelinkSinkWrapper2 = BytelinkSinkWrapper.this;
                bytelinkSinkWrapper2.startServer(bytelinkSinkWrapper2.mServiceName);
            }
        }

        @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
        public void onLost(NetworkUtil.NetworkType networkType) {
        }
    }

    public class e implements IServerListener {

        public class a implements Runnable {
            public CallbackRunnable _d_p;
            public final /* synthetic */ ServerInfo a;
            public final /* synthetic */ int b;

            public a(ServerInfo serverInfo, int i) {
                this.a = serverInfo;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (this.a == null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("what", 1000);
                        jSONObject.put("code", 10010002);
                        jSONObject.put("msg", "serviceinfo is null");
                        jSONObject.put("serviceId", this.b);
                        jSONObject.put("protocol", "ByteLink");
                        BytelinkSinkWrapper.this.sendSinkEvent("bytecast_start_server_failure", jSONObject);
                        return;
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                com.byted.cast.common.sink.ServerInfo serverInfo = new com.byted.cast.common.sink.ServerInfo();
                ServerInfo serverInfo2 = this.a;
                serverInfo.surfaceType = serverInfo2.surfaceType;
                serverInfo.showFps = serverInfo2.showFps;
                serverInfo.serviceStatus = serverInfo2.serviceStatus;
                serverInfo.serverPort = serverInfo2.serverPort;
                serverInfo.resolution = serverInfo2.resolution;
                serverInfo.remotePort = serverInfo2.remotePort;
                serverInfo.playerType = serverInfo2.playerType;
                serverInfo.networkName = serverInfo2.networkName;
                serverInfo.netDelay = serverInfo2.netDelay;
                serverInfo.maxFps = serverInfo2.maxFps;
                serverInfo.localPreemptModel = serverInfo2.localPreemptModel;
                serverInfo.language = serverInfo2.language;
                serverInfo.forceResetMirrorPlayer = serverInfo2.forceResetMirrorPlayer;
                serverInfo.displayMode = serverInfo2.displayMode;
                serverInfo.deviceName = serverInfo2.deviceName;
                serverInfo.cloudPreemptModel = serverInfo2.cloudPreemptModel;
                serverInfo.aliasName = "ByteLink";
                BytelinkSinkWrapper.this.mServerListener.onStart(this.b, serverInfo);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("serviceId", this.b);
                    jSONObject2.put("serviceInfo", serverInfo);
                    jSONObject2.put("protocol", "ByteLink");
                    jSONObject2.put("serverPort", serverInfo.serverPort);
                    BytelinkSinkWrapper.this.sendSinkEvent("bytecast_start_server_success", jSONObject2);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }

        public class b implements Runnable {
            public CallbackRunnable _d_p;
            public final /* synthetic */ int a;

            public b(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                BytelinkSinkWrapper.this.mServerListener.onStop(this.a);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("serviceId", this.a);
                    BytelinkSinkWrapper.this.sendSinkEvent("bytelink_server_onStop", jSONObject);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        public class c implements Runnable {
            public CallbackRunnable _d_p;
            public final /* synthetic */ int a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;
            public final /* synthetic */ String d;

            public c(int i, int i2, int i3, String str) {
                this.a = i;
                this.b = i2;
                this.c = i3;
                this.d = str;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                BytelinkSinkWrapper bytelinkSinkWrapper;
                String str;
                BytelinkSinkWrapper.this.mServerListener.onError(this.a, this.b, this.c);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("what", this.b);
                    jSONObject.put("code", this.c);
                    jSONObject.put("msg", this.d);
                    jSONObject.put("serviceId", this.a);
                    jSONObject.put("protocol", "ByteLink");
                    if (this.b == 1000 && this.c == 10010001) {
                        bytelinkSinkWrapper = BytelinkSinkWrapper.this;
                        str = "bytecast_start_server_failure";
                    } else {
                        bytelinkSinkWrapper = BytelinkSinkWrapper.this;
                        str = "bytelink_onError";
                    }
                    bytelinkSinkWrapper.sendSinkEvent(str, jSONObject);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        public class d implements Runnable {
            public CallbackRunnable _d_p;
            public final /* synthetic */ CastInfo a;
            public final /* synthetic */ int b;

            public d(CastInfo castInfo, int i) {
                this.a = castInfo;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                int i;
                long j;
                BytelinkSinkWrapper bytelinkSinkWrapper;
                String str;
                CastInfo castInfo = this.a;
                castInfo.protocol = 3;
                com.byted.cast.common.sink.CastInfo castInfoConversionCastInfo = BytelinkSinkWrapper.this.conversionCastInfo(castInfo);
                CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCast, castInfo: ");
                sb.append(this.a);
                sb.append(" infoType:");
                sb.append(this.a.infoType);
                castLogger.d("BytelinkSinkWrapper", StringBuilderCache.release(sb));
                CastLogger castLogger2 = BytelinkSinkWrapper.this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onCast, info: ");
                sb2.append(castInfoConversionCastInfo);
                sb2.append(" hashcode:");
                sb2.append(castInfoConversionCastInfo.hashCode());
                castLogger2.d("BytelinkSinkWrapper", StringBuilderCache.release(sb2));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("castInfo", castInfoConversionCastInfo);
                    jSONObject.put("protocol", "ByteLink");
                    jSONObject.put("userId", MD5.hexdigest(this.a.clientID.split("_")[0].trim()));
                    i = this.a.infoType;
                    j = 0;
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                if (i != 100) {
                    if (i == 102) {
                        long jNanoTime = System.nanoTime() / 1000000;
                        long j2 = BytelinkSinkWrapper.this.mFirstVideoFrameTimeMs;
                        if (j2 != 0) {
                            long j3 = jNanoTime - j2;
                            if (j3 >= 0) {
                                j = j3;
                            }
                        }
                        castInfoConversionCastInfo.stopInfo.stopTime = System.currentTimeMillis();
                        jSONObject.put("total_duration", j);
                        bytelinkSinkWrapper = BytelinkSinkWrapper.this;
                        str = "bytecast_oncast_stop";
                    }
                    BytelinkSinkWrapper.this.sendSinkEvent("bytelink_onCast", jSONObject);
                    BytelinkSinkWrapper.this.mServerListener.onCast(this.b, castInfoConversionCastInfo);
                }
                BytelinkSinkWrapper.this.mFirstVideoFrameTimeMs = 0L;
                BytelinkSinkWrapper.this.mVideoStartTimeMs = System.nanoTime() / 1000000;
                CastInfo.StartInfo startInfo = castInfoConversionCastInfo.startInfo;
                if (startInfo == null) {
                    castInfoConversionCastInfo.startInfo = new CastInfo.StartInfo(System.currentTimeMillis());
                } else {
                    startInfo.startTime = System.currentTimeMillis();
                }
                bytelinkSinkWrapper = BytelinkSinkWrapper.this;
                str = "bytecast_on_cast_request";
                bytelinkSinkWrapper.sendSinkEvent(str, jSONObject);
                BytelinkSinkWrapper.this.sendSinkEvent("bytelink_onCast", jSONObject);
                BytelinkSinkWrapper.this.mServerListener.onCast(this.b, castInfoConversionCastInfo);
            }
        }

        /* renamed from: com.byted.cast.sink.api.BytelinkSinkWrapper$e$e, reason: collision with other inner class name */
        public class RunnableC0047e implements Runnable {
            public CallbackRunnable _d_p;
            public final /* synthetic */ ClientInfo a;
            public final /* synthetic */ int b;

            public RunnableC0047e(ClientInfo clientInfo, int i) {
                this.a = clientInfo;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.byted.cast.common.sink.ClientInfo clientInfo;
                if (this.a != null) {
                    clientInfo = new com.byted.cast.common.sink.ClientInfo();
                    ClientInfo clientInfo2 = this.a;
                    clientInfo.clientID = clientInfo2.clientID;
                    clientInfo.ip = clientInfo2.ip;
                    clientInfo.name = clientInfo2.name;
                    clientInfo.mirrorSourceType = clientInfo2.mirrorSourceType;
                } else {
                    clientInfo = null;
                }
                com.byted.cast.common.api.IServerListener iServerListener = BytelinkSinkWrapper.this.mServerListener;
                if (iServerListener != null) {
                    iServerListener.onConnect(this.b, clientInfo);
                }
                CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on connect id:");
                sb.append(this.b);
                sb.append(",info:");
                sb.append(clientInfo);
                castLogger.d("ServerListener", StringBuilderCache.release(sb));
                BytelinkSinkWrapper.this.mClientInfo = clientInfo;
            }
        }

        public class f implements Runnable {
            public CallbackRunnable _d_p;
            public final /* synthetic */ ClientInfo a;
            public final /* synthetic */ int b;

            public f(ClientInfo clientInfo, int i) {
                this.a = clientInfo;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                com.byted.cast.common.sink.ClientInfo clientInfo;
                if (this.a != null) {
                    clientInfo = new com.byted.cast.common.sink.ClientInfo();
                    ClientInfo clientInfo2 = this.a;
                    clientInfo.clientID = clientInfo2.clientID;
                    clientInfo.ip = clientInfo2.ip;
                    clientInfo.name = clientInfo2.name;
                    clientInfo.mirrorSourceType = clientInfo2.mirrorSourceType;
                } else {
                    clientInfo = null;
                }
                com.byted.cast.common.api.IServerListener iServerListener = BytelinkSinkWrapper.this.mServerListener;
                if (iServerListener != null) {
                    iServerListener.onDisconnect(this.b, clientInfo);
                }
                CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on disconnect id:");
                sb.append(this.b);
                sb.append(",info:");
                sb.append(clientInfo);
                castLogger.d("ServerListener", StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("clientInfo", clientInfo);
                    BytelinkSinkWrapper.this.sendSinkEvent("bytelink_onDisConnect", jSONObject);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        public class g implements Runnable {
            public CallbackRunnable _d_p;
            public final /* synthetic */ ClientInfo a;
            public final /* synthetic */ String b;

            public g(ClientInfo clientInfo, String str) {
                this.a = clientInfo;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                ServiceInfo serviceInfo = new ServiceInfo();
                ClientInfo clientInfo = this.a;
                serviceInfo.ip = clientInfo.ip;
                serviceInfo.name = clientInfo.name;
                BytelinkSinkWrapper.this.mMessageListener.onMessage(serviceInfo, this.b);
            }
        }

        public e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i, String str, String str2) {
            com.byted.cast.common.api.IServerListener iServerListener = BytelinkSinkWrapper.this.mServerListener;
            if (iServerListener != null) {
                iServerListener.onSinkLatencyStat(i, str, str2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i, String str, String str2) {
            com.byted.cast.common.api.IServerListener iServerListener = BytelinkSinkWrapper.this.mServerListener;
            if (iServerListener != null) {
                iServerListener.onSinkStuckStat(i, str, str2);
            }
        }

        @Override // com.byted.cast.sink.api.IServerListener
        public void onCast(int i, CastInfo castInfo) {
            CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCast, id:");
            sb.append(i);
            sb.append(", ");
            sb.append(castInfo);
            sb.append(", infoType:");
            sb.append(castInfo.infoType);
            castLogger.d("BytelinkSinkWrapper", StringBuilderCache.release(sb));
            try {
                switch (castInfo.infoType) {
                    case 100:
                        BytelinkSinkWrapper.this.mState = 101;
                        BytelinkSinkWrapper bytelinkSinkWrapper = BytelinkSinkWrapper.this;
                        if (bytelinkSinkWrapper.mWifiLock != null) {
                            bytelinkSinkWrapper.mLogger.d("BytelinkSinkWrapper", "onCast, acquire WifiLock");
                            BytelinkSinkWrapper.this.mWifiLock.acquire();
                        }
                        break;
                    case 101:
                        BytelinkSinkWrapper.this.mState = 102;
                        break;
                    case 102:
                        BytelinkSinkWrapper.this.mState = 100;
                        BytelinkSinkWrapper bytelinkSinkWrapper2 = BytelinkSinkWrapper.this;
                        if (bytelinkSinkWrapper2.mWifiLock != null) {
                            bytelinkSinkWrapper2.mLogger.d("BytelinkSinkWrapper", "onCast, release WifiLock");
                            BytelinkSinkWrapper.this.mWifiLock.release();
                        }
                        break;
                }
            } catch (Exception unused) {
            }
            BytelinkSinkWrapper bytelinkSinkWrapper3 = BytelinkSinkWrapper.this;
            if (bytelinkSinkWrapper3.mServerListener != null) {
                bytelinkSinkWrapper3.mainThreadExecutor.execute(new d(castInfo, i));
            }
        }

        @Override // com.byted.cast.sink.api.IServerListener
        public void onConnect(int i, ClientInfo clientInfo) {
            CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConnect, id:");
            sb.append(i);
            castLogger.d("BytelinkSinkWrapper", StringBuilderCache.release(sb));
            BytelinkSinkWrapper.this.mainThreadExecutor.execute(new RunnableC0047e(clientInfo, i));
        }

        @Override // com.byted.cast.sink.api.IServerListener
        public void onDisconnect(int i, ClientInfo clientInfo) {
            CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDisconnect, id:");
            sb.append(i);
            castLogger.d("BytelinkSinkWrapper", StringBuilderCache.release(sb));
            BytelinkSinkWrapper.this.mainThreadExecutor.execute(new f(clientInfo, i));
        }

        @Override // com.byted.cast.sink.api.IServerListener
        public void onError(int i, int i2, int i3, String str) {
            CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError, serviceId:");
            sb.append(i);
            sb.append(", what:");
            sb.append(i2);
            sb.append(", extra:");
            sb.append(i3);
            castLogger.d("BytelinkSinkWrapper", StringBuilderCache.release(sb));
            BytelinkSinkWrapper bytelinkSinkWrapper = BytelinkSinkWrapper.this;
            if (bytelinkSinkWrapper.mServerListener != null) {
                bytelinkSinkWrapper.mainThreadExecutor.execute(new c(i, i2, i3, str));
            }
        }

        @Override // com.byted.cast.sink.api.IServerListener
        public void onFirstVideoFrame(String str) throws JSONException {
            BytelinkSinkWrapper.this.mLogger.i("BytelinkSinkWrapper", "onFirstVideoFrame");
            BytelinkSinkWrapper.this.mFirstVideoFrameTimeMs = System.nanoTime() / 1000000;
            BytelinkSinkWrapper bytelinkSinkWrapper = BytelinkSinkWrapper.this;
            long j = bytelinkSinkWrapper.mFirstVideoFrameTimeMs - bytelinkSinkWrapper.mVideoStartTimeMs;
            if (j > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                j = 1;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("total_delay", j);
                jSONObject.put("protocol", "ByteLink");
                jSONObject.put("userId", MD5.hexdigest(str));
                BytelinkSinkWrapper.this.sendSinkEvent("loadMirror", jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // com.byted.cast.sink.api.IServerListener
        public void onMonitorEvent(String str, String str2) {
            try {
                BytelinkSinkWrapper.this.sendSinkEvent(str, new JSONObject(str2));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
        @Override // com.byted.cast.sink.api.IServerListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onRecvMetaData(int r9, com.byted.cast.sink.api.ClientInfo r10, java.lang.String r11) throws org.json.JSONException {
            /*
                r8 = this;
                java.lang.String r5 = "browseId"
                java.lang.String r6 = "connectId"
                com.byted.cast.sink.api.BytelinkSinkWrapper r0 = com.byted.cast.sink.api.BytelinkSinkWrapper.this
                com.byted.cast.common.CastLogger r2 = r0.mLogger
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "onRecvMetaData, meta:"
                r1.append(r0)
                r1.append(r11)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r3 = "BytelinkSinkWrapper"
                r2.i(r3, r0)
                r2 = 1
                org.json.JSONObject r7 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lce
                r7.<init>(r11)     // Catch: org.json.JSONException -> Lce
                java.lang.String r0 = "cmd"
                java.lang.String r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r7, r0)     // Catch: org.json.JSONException -> Lce
                java.lang.String r0 = "setConnectId"
                boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: org.json.JSONException -> Lce
                r4 = 0
                if (r0 == 0) goto L90
                com.byted.cast.sink.api.BytelinkSinkWrapper r1 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Ld0
                java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r7, r6)     // Catch: org.json.JSONException -> Ld0
                com.byted.cast.sink.api.BytelinkSinkWrapper.access$1602(r1, r0)     // Catch: org.json.JSONException -> Ld0
                com.byted.cast.sink.api.BytelinkSinkWrapper r1 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Ld0
                java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r7, r5)     // Catch: org.json.JSONException -> Ld0
                com.byted.cast.sink.api.BytelinkSinkWrapper.access$1702(r1, r0)     // Catch: org.json.JSONException -> Ld0
                com.byted.cast.sink.api.BytelinkSinkWrapper r1 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Ld0
                java.lang.String r0 = "mirrorVersion"
                java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r7, r0)     // Catch: org.json.JSONException -> Ld0
                com.byted.cast.sink.api.BytelinkSinkWrapper.access$1802(r1, r0)     // Catch: org.json.JSONException -> Ld0
                org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> Ld0
                r4.<init>()     // Catch: org.json.JSONException -> Ld0
                com.byted.cast.sink.api.BytelinkSinkWrapper r0 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Ld0
                java.lang.String r0 = r0.mConnectId     // Catch: org.json.JSONException -> Ld0
                r4.put(r6, r0)     // Catch: org.json.JSONException -> Ld0
                com.byted.cast.sink.api.BytelinkSinkWrapper r0 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Ld0
                java.lang.String r0 = r0.mBrowseId     // Catch: org.json.JSONException -> Ld0
                r4.put(r5, r0)     // Catch: org.json.JSONException -> Ld0
                com.byted.cast.sink.api.BytelinkSinkWrapper r0 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Ld0
                com.byted.cast.common.sink.ClientInfo r0 = r0.mClientInfo     // Catch: org.json.JSONException -> Ld0
                if (r0 == 0) goto L71
                java.lang.String r1 = "clientInfo"
                java.lang.String r0 = r0.toString()     // Catch: org.json.JSONException -> Ld0
                r4.put(r1, r0)     // Catch: org.json.JSONException -> Ld0
            L71:
                com.byted.cast.sink.api.BytelinkSinkWrapper r0 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Ld0
                com.byted.cast.common.CastLogger r2 = r0.mLogger     // Catch: org.json.JSONException -> Ld0
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: org.json.JSONException -> Ld0
                java.lang.String r0 = "send onConnect event:"
                r1.append(r0)     // Catch: org.json.JSONException -> Ld0
                r1.append(r4)     // Catch: org.json.JSONException -> Ld0
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: org.json.JSONException -> Ld0
                r2.i(r3, r0)     // Catch: org.json.JSONException -> Ld0
                com.byted.cast.sink.api.BytelinkSinkWrapper r1 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Ld0
                java.lang.String r0 = "bytelink_onConnect"
                r1.sendSinkEvent(r0, r4)     // Catch: org.json.JSONException -> Ld0
                return
            L90:
                java.lang.String r0 = "inviteAccepted"
                boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: org.json.JSONException -> Lce
                if (r0 == 0) goto Laf
                com.byted.cast.sink.api.BytelinkSinkWrapper r0 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Lce
                com.byted.cast.common.CastLogger r1 = r0.mLogger     // Catch: org.json.JSONException -> Lce
                java.lang.String r0 = "onRecvMetaData: Invite Cast Accepted"
                r1.i(r3, r0)     // Catch: org.json.JSONException -> Lce
                com.byted.cast.sink.api.BytelinkSinkWrapper r1 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Lce
                boolean r0 = r1.bUseOldInterface     // Catch: org.json.JSONException -> Lce
                if (r0 != 0) goto Ld7
                com.byted.cast.common.sink.IMirrorListener r0 = r1.mMirrorListener     // Catch: org.json.JSONException -> Lce
                if (r0 == 0) goto Ld7
                r0.onInviteResult(r2)     // Catch: org.json.JSONException -> Lce
                return
            Laf:
                java.lang.String r0 = "inviteDenied"
                boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: org.json.JSONException -> Lce
                if (r0 == 0) goto Ld7
                com.byted.cast.sink.api.BytelinkSinkWrapper r0 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Lce
                com.byted.cast.common.CastLogger r1 = r0.mLogger     // Catch: org.json.JSONException -> Lce
                java.lang.String r0 = "onRecvMetaData: Invite Cast Denied"
                r1.i(r3, r0)     // Catch: org.json.JSONException -> Lce
                com.byted.cast.sink.api.BytelinkSinkWrapper r1 = com.byted.cast.sink.api.BytelinkSinkWrapper.this     // Catch: org.json.JSONException -> Lce
                boolean r0 = r1.bUseOldInterface     // Catch: org.json.JSONException -> Lce
                if (r0 != 0) goto Ld7
                com.byted.cast.common.sink.IMirrorListener r0 = r1.mMirrorListener     // Catch: org.json.JSONException -> Lce
                if (r0 == 0) goto Ld7
                r0.onInviteResult(r4)     // Catch: org.json.JSONException -> Lce
                return
            Lce:
                r0 = move-exception
                goto Ld2
            Ld0:
                r0 = move-exception
                r2 = 0
            Ld2:
                r0.printStackTrace()
                if (r2 == 0) goto Le7
            Ld7:
                com.byted.cast.sink.api.BytelinkSinkWrapper r1 = com.byted.cast.sink.api.BytelinkSinkWrapper.this
                com.byted.cast.common.sink.IMessageListener r0 = r1.mMessageListener
                if (r0 == 0) goto Le7
                com.byted.cast.common.MainThreadExecutor r1 = r1.mainThreadExecutor
                com.byted.cast.sink.api.BytelinkSinkWrapper$e$g r0 = new com.byted.cast.sink.api.BytelinkSinkWrapper$e$g
                r0.<init>(r10, r11)
                r1.execute(r0)
            Le7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.sink.api.BytelinkSinkWrapper.e.onRecvMetaData(int, com.byted.cast.sink.api.ClientInfo, java.lang.String):void");
        }

        @Override // com.byted.cast.sink.api.IServerListener
        public void onSinkLatencyStat(final int i, final String str, final String str2) {
            CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSinkLatencyStat:");
            sb.append(str2);
            castLogger.v("BytelinkSinkWrapper", StringBuilderCache.release(sb));
            BytelinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: X.1Bb2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a(i, str, str2);
                }
            });
            try {
                BytelinkSinkWrapper.this.sendSinkEvent("bytelink_latency_stat", new JSONObject(str2));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // com.byted.cast.sink.api.IServerListener
        public void onSinkStuckStat(final int i, final String str, final String str2) {
            CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSinkStuckStat:");
            sb.append(str2);
            castLogger.i("BytelinkSinkWrapper", StringBuilderCache.release(sb));
            BytelinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: X.1Bb1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(i, str, str2);
                }
            });
            try {
                BytelinkSinkWrapper.this.sendSinkEvent("bytelink_stuck_stat", new JSONObject(str2));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // com.byted.cast.sink.api.IServerListener
        public void onStart(int i, ServerInfo serverInfo) {
            CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("server started, devicename:");
            sb.append(serverInfo.deviceName);
            sb.append(", port:");
            sb.append(serverInfo.serverPort);
            castLogger.d("BytelinkSinkWrapper", StringBuilderCache.release(sb));
            BytelinkSinkWrapper.this.mainThreadExecutor.execute(new a(serverInfo, i));
        }

        @Override // com.byted.cast.sink.api.IServerListener
        public void onStop(int i) {
            BytelinkSinkWrapper.this.mLogger.d("BytelinkSinkWrapper", "server stopped.");
            BytelinkSinkWrapper bytelinkSinkWrapper = BytelinkSinkWrapper.this;
            if (bytelinkSinkWrapper.mIsBinded && bytelinkSinkWrapper.mServerListener != null) {
                bytelinkSinkWrapper.mainThreadExecutor.execute(new b(i));
            }
        }
    }

    public class f implements IMultipleReverseControl {

        public class a implements Runnable {
            public CallbackRunnable _d_p;
            public final /* synthetic */ String a;
            public final /* synthetic */ int b;

            public a(String str, int i) {
                this.a = str;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                IMirrorListener iMirrorListener = BytelinkSinkWrapper.this.mMirrorListener;
                if (iMirrorListener != null) {
                    iMirrorListener.onVolume(this.a, this.b);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("sessionId", this.a);
                        jSONObject.put("volume", this.b);
                        BytelinkSinkWrapper.this.sendSinkEvent("bytelink_onVolume", jSONObject);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public f() {
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleReverseControl
        public int getCurrentPosition(String str) {
            return 0;
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleReverseControl
        public int getDuration(String str) {
            return 0;
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleReverseControl
        public void lowerVolume(String str) {
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleReverseControl
        public boolean pause(String str) {
            return false;
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleReverseControl
        public void raiseVolume(String str) {
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleReverseControl
        public void seekTo(String str, int i) {
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleReverseControl
        public void sendMetaData(String str) {
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleReverseControl
        public void setVolume(String str, int i) {
            CastLogger castLogger = BytelinkSinkWrapper.this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVolume: ");
            sb.append(i);
            castLogger.d("BytelinkSinkWrapper", StringBuilderCache.release(sb));
            BytelinkSinkWrapper.this.mainThreadExecutor.execute(new a(str, i));
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleReverseControl
        public boolean start(String str) {
            return false;
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleReverseControl
        public boolean stop(String str) {
            return false;
        }
    }

    public class g implements IMultipleLoader {
        public g() {
        }

        @Override // com.byted.cast.common.api.multiple.IMultipleLoader
        public void loadAudio(String str, Context context, FrameLayout frameLayout) {
            BytelinkSinkWrapper.this.multipleLoader.loadAudio(str, context, frameLayout);
        }

        @Override // com.byted.cast.common.api.multiple.IMultipleLoader
        public void loadMirror(String str, Context context, FrameLayout frameLayout) {
            BytelinkSinkWrapper.this.multipleLoader.loadMirror(str, context, frameLayout);
        }

        @Override // com.byted.cast.common.api.multiple.IMultipleLoader
        public void loadPhoto(String str, Context context, FrameLayout frameLayout) {
            BytelinkSinkWrapper.this.multipleLoader.loadPhoto(str, context, frameLayout);
        }

        @Override // com.byted.cast.common.api.multiple.IMultipleLoader
        public void loadVideo(String str, Context context, FrameLayout frameLayout) {
            BytelinkSinkWrapper.this.multipleLoader.loadVideo(str, context, frameLayout);
        }
    }

    public class h implements IPreemptListener {
        public final /* synthetic */ com.byted.cast.common.sink.IPreemptListener a;

        public h(BytelinkSinkWrapper bytelinkSinkWrapper, com.byted.cast.common.sink.IPreemptListener iPreemptListener) {
            this.a = iPreemptListener;
        }

        @Override // com.byted.cast.sink.api.IPreemptListener
        public void onPreempt(ClientInfo clientInfo) {
            if (this.a != null) {
                com.byted.cast.common.sink.ClientInfo clientInfo2 = new com.byted.cast.common.sink.ClientInfo();
                clientInfo2.clientID = clientInfo.clientID;
                clientInfo2.icon = clientInfo.icon;
                clientInfo2.mirrorSourceType = clientInfo.mirrorSourceType;
                clientInfo2.name = clientInfo.name;
                clientInfo2.sourceType = clientInfo.sourceType;
                clientInfo2.ip = clientInfo.ip;
                this.a.onPreempt("ByteLink", clientInfo2);
            }
        }
    }

    public class i implements IMultipleActiveControl {
        public i() {
        }

        @Override // com.byted.cast.common.api.multiple.IMultipleActiveControl
        public float getPlayerVolume(String str) {
            return BytelinkSinkWrapper.this.multiactivecontrol.getPlayerVolume(str);
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public void pause(String str) {
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public void seekComplete(String str, int i) {
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public void seekStart(String str, int i) {
        }

        @Override // com.byted.cast.common.api.multiple.IMultipleActiveControl
        public void setPlayerVolume(String str, float f) {
            BytelinkSinkWrapper.this.multiactivecontrol.setPlayerVolume(str, f);
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public void start(String str) {
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public void stop(String str, boolean z) {
            BytelinkSinkWrapper.this.multiactivecontrol.stop(str, z);
        }

        @Override // com.byted.cast.common.api.multiple.IMultipleActiveControl
        public final /* synthetic */ void updateDrama(String str) {
            IMultipleActiveControl.CC.$default$updateDrama(this, str);
        }

        @Override // com.byted.cast.common.api.IActiveControl
        public void updateVolume(String str) {
            BytelinkSinkWrapper.this.multiactivecontrol.updateVolume(str);
        }
    }

    public BytelinkSinkWrapper() {
        Boolean bool = Boolean.TRUE;
        this.mAutoPlayAudio = bool;
        this.mAudioDataListener = new b();
        this.mSinkDataListener = new c();
        Boolean bool2 = Boolean.FALSE;
        this.mCallbackDataToUser = bool2;
        this.mEnablePlaying = bool;
        this.mEnableVideoNativeDecode = bool2;
        this.mState = 100;
        this.mConnectId = "";
        this.mBrowseId = "";
        this.mSourceMirrorVersion = "";
        this.mVideoStartTimeMs = 0L;
        this.mFirstVideoFrameTimeMs = 0L;
        this.mClientInfo = null;
        this.mainThreadExecutor = new MainThreadExecutor();
        this.serverListener = new e();
        this.multipleReverseCtrl = new f();
        this.mLoader = new g();
        this.mMultiActiveControl = new i();
        this.mCastContext = null;
        this.mLogger = ContextManager.getLogger(null);
        this.mMonitor = ContextManager.getMonitor(this.mCastContext);
        ByteLinkSink byteLinkSink = ByteLinkSink.getInstance(this.mCastContext);
        this.mByteLinkSink = byteLinkSink;
        byteLinkSink.setOnLogMonitor(this);
        this.mByteLinkSink.setLogLevel(4);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.render.MediaRender");
            this.mMediaRenderExists = bool;
        } catch (Exception unused) {
            this.mMediaRenderExists = Boolean.FALSE;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mMediaRenderExists=");
        sb.append(this.mMediaRenderExists);
        castLogger.d("BytelinkSinkWrapper", StringBuilderCache.release(sb));
        this.mNetworkMonitor = new NetworkMonitor(null, 1, new d());
    }

    private void setDebugMode(boolean z) {
        ByteLinkSink byteLinkSink;
        int i2;
        if (z) {
            byteLinkSink = this.mByteLinkSink;
            i2 = 3;
        } else {
            byteLinkSink = this.mByteLinkSink;
            i2 = 5;
        }
        byteLinkSink.setLogLevel(i2);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void addCastIdListener(ICastIdListener iCastIdListener) {
        ICastSink.CC.$default$addCastIdListener(this, iCastIdListener);
    }

    public com.byted.cast.common.sink.CastInfo conversionCastInfo(CastInfo castInfo) {
        com.byted.cast.common.sink.CastInfo castInfo2 = new com.byted.cast.common.sink.CastInfo();
        if (castInfo != null) {
            castInfo2 = new com.byted.cast.common.sink.CastInfo();
            castInfo2.sourceDeviceType = castInfo.sourceDeviceType;
            castInfo2.protocol = castInfo.protocol;
            castInfo2.mediaArtist = castInfo.mediaArtist;
            castInfo2.mediaAlbumUrl = castInfo.mediaAlbumUrl;
            castInfo2.mediaAlbum = castInfo.mediaAlbum;
            castInfo2.audioSessionId = castInfo.audioSessionId;
            castInfo2.handleInside = castInfo.handleInside;
            castInfo2.clientID = castInfo.clientID;
            castInfo2.connectID = castInfo.token;
            castInfo2.castType = 2;
            castInfo2.infoType = castInfo.infoType;
            castInfo2.url = castInfo.url;
            castInfo2.mediaTitle = castInfo.mediaTitle;
            castInfo2.mimeType = castInfo.mimeType;
            if (castInfo.startInfo != null) {
                CastInfo.StartInfo startInfo = new CastInfo.StartInfo();
                CastInfo.StartInfo startInfo2 = castInfo.startInfo;
                startInfo.width = startInfo2.width;
                startInfo.type = startInfo2.type;
                startInfo.height = startInfo2.height;
                startInfo.frameRate = startInfo2.frameRate;
                startInfo.bitRate = startInfo2.bitRate;
                castInfo2.startInfo = startInfo;
            }
            if (castInfo.stopInfo != null) {
                CastInfo.StopInfo stopInfo = new CastInfo.StopInfo();
                CastInfo.StopInfo stopInfo2 = castInfo.stopInfo;
                stopInfo.stopReason = stopInfo2.stopReason;
                stopInfo.stopDetail = stopInfo2.stopDetail;
                castInfo2.stopInfo = stopInfo;
            }
            if (castInfo.sizeInfo != null) {
                CastInfo.SizeInfo sizeInfo = new CastInfo.SizeInfo();
                CastInfo.SizeInfo sizeInfo2 = castInfo.sizeInfo;
                sizeInfo.width = sizeInfo2.width;
                sizeInfo.height = sizeInfo2.height;
                castInfo2.sizeInfo = sizeInfo;
            }
        }
        return castInfo2;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void deliverIntent(Intent intent) {
        ICastSink.CC.$default$deliverIntent(this, intent);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void destroy() {
        this.mLogger.i("BytelinkSinkWrapper", "destroy");
        NetworkMonitor networkMonitor = this.mNetworkMonitor;
        if (networkMonitor != null) {
            networkMonitor.stop();
        }
        this.mByteLinkSink.destroy();
        this.mIsBinded = false;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ DeviceInfo getDeviceInfo(String str) {
        return ICastSink.CC.$default$getDeviceInfo(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public IMultipleActiveControl getMultipleActiveControl() {
        return this.mMultiActiveControl;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public IMultipleLoader getMultipleLoader() {
        return this.mLoader;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public Object getOption(int i2, Object... objArr) {
        return null;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ List getRegisterList() {
        return ICastSink.CC.$default$getRegisterList(this);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public ServiceInfo getServiceInfo() {
        ServerInfo serverInfo = this.mByteLinkSink.getServerInfo();
        if (serverInfo == null) {
            return null;
        }
        ServiceInfo serviceInfo = new ServiceInfo();
        serviceInfo.enableVideoNativeDecode = this.mEnableVideoNativeDecode.booleanValue();
        serviceInfo.ip = "";
        serviceInfo.name = serverInfo.deviceName;
        serviceInfo.portMirror = serverInfo.serverPort;
        serviceInfo.width = serverInfo.width;
        serviceInfo.height = serverInfo.height;
        serviceInfo.fps = serverInfo.fps;
        serviceInfo.features = serverInfo.features;
        serviceInfo.deviceID = serverInfo.deviceID;
        serviceInfo.bytelinkVersion = (String) this.mByteLinkSink.getOption(32, "");
        return serviceInfo;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public Statistics getStatistics() {
        Statistics statistics = new Statistics();
        for (RTCStatistics.NetworkStatistics networkStatistics : this.mByteLinkSink.getStatistics().nx) {
            Statistics.NetworkStatistics networkStatistics2 = new Statistics.NetworkStatistics();
            networkStatistics2.ClientId = networkStatistics.userId;
            networkStatistics2.rtt = networkStatistics.videoRtt;
            statistics.nx.add(networkStatistics2);
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getStatistics client:");
            sb.append(networkStatistics2.ClientId);
            sb.append(" rtt=");
            sb.append(networkStatistics2.rtt);
            castLogger.d("BytelinkSinkWrapper", StringBuilderCache.release(sb));
        }
        return statistics;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public String getVersion() {
        Object option = this.mByteLinkSink.getOption(32, new Object());
        return option instanceof String ? String.valueOf(option) : "";
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void init(Context context, Config config, IInitListener iInitListener) throws JSONException {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = new StringBuilder("init, debug");
        sb.append(config != null && config.isEnableDebug());
        castLogger.i("BytelinkSinkWrapper", sb.toString());
        setDebugMode(config != null && config.isEnableDebug());
        if (config != null) {
            String serviceName = config.getServiceName();
            if (!TextUtils.isEmpty(serviceName)) {
                this.mServiceName = serviceName;
            }
        }
        if (this.mIsBinded) {
            return;
        }
        this.mContext = context;
        this.mByteLinkSink.setAVSyncType(this.mAVSyncType);
        this.mByteLinkSink.setRenderMode(this.mRenderMode);
        ByteLinkSink byteLinkSink = this.mByteLinkSink;
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(config != null && config.isEnableFileLog());
        byteLinkSink.setOption(CommonOptionConstants.OPTION_SET_FILE_LOG_ENABLED, objArr);
        if (this.bUseOldInterface) {
            CastLogger castLogger2 = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init, bUseOldInterface=");
            sb2.append(this.bUseOldInterface);
            sb2.append(" mEnableVideoNativeDecode=");
            sb2.append(this.mEnableVideoNativeDecode);
            sb2.append(" mMediaRenderExists=");
            sb2.append(this.mMediaRenderExists);
            castLogger2.d("BytelinkSinkWrapper", StringBuilderCache.release(sb2));
            if (this.mMediaRenderExists.booleanValue()) {
                this.mByteLinkSink.setOption(10032, this.mEnableVideoNativeDecode);
            } else {
                this.mByteLinkSink.setOption(10032, Boolean.TRUE);
            }
        } else if (config != null) {
            CastLogger castLogger3 = this.mLogger;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("init, bUseOldInterface=");
            sb3.append(this.bUseOldInterface);
            sb3.append(" config.isEnableVideoNativeDecode()=");
            sb3.append(config.isEnableVideoNativeDecode());
            sb3.append(" mMediaRenderExists=");
            sb3.append(this.mMediaRenderExists);
            castLogger3.d("BytelinkSinkWrapper", StringBuilderCache.release(sb3));
            if (this.mMediaRenderExists.booleanValue()) {
                this.mByteLinkSink.setOption(10032, Boolean.valueOf(config.isEnableVideoNativeDecode()));
            } else {
                this.mByteLinkSink.setOption(10032, Boolean.TRUE);
            }
        }
        Context context2 = this.mContext;
        if (context2 != null) {
            this.mByteLinkSink.init(context2, config == null ? "" : config.getDeviceId());
            try {
                WifiManager wifiManager = (WifiManager) this.mContext.getSystemService("wifi");
                this.mWifiManager = wifiManager;
                if (wifiManager != null) {
                    this.mWifiLock = wifiManager.createWifiLock(4, "bytelink_wifi_lock");
                }
            } catch (Exception unused) {
            }
        }
        Application application = this.mApplication;
        if (application != null) {
            this.mByteLinkSink.setApplication(application);
        }
        if (this.bUseOldInterface) {
            this.mByteLinkSink.setOption(10028, this.mCallbackDataToUser, this.mEnablePlaying, this.mSinkDataListener);
            if (config != null) {
                this.mByteLinkSink.setOption(10028, Boolean.valueOf(config.isEnableCallbackData()), Boolean.valueOf(config.isEnablePlaying()), config.getSinkDataListener());
            }
        } else if (config != null) {
            this.mByteLinkSink.setOption(10028, Boolean.valueOf(config.isEnableCallbackData()), Boolean.valueOf(config.isEnablePlaying()), this.mSinkDataListener);
            this.mByteLinkSink.setOption(10025, Boolean.valueOf(config.isEnableCallbackPcm()), Boolean.valueOf(config.isEnableAudioPlaying()));
            this.mByteLinkSink.setOption(10028, Boolean.valueOf(config.isEnableCallbackData()), Boolean.valueOf(config.isEnablePlaying()), config.getSinkDataListener());
        }
        if (this.bUseOldInterface) {
            this.mByteLinkSink.setOption(10026, this.mAutoPlayAudio, this.mAudioDataListener);
        } else if (config != null) {
            this.mByteLinkSink.setOption(10026, Boolean.valueOf(config.isAutoPlayAudio()), this.mAudioDataListener);
        }
        this.mByteLinkSink.setServerListener(this.serverListener);
        this.mByteLinkSink.setMultipleReverseControl(this.multipleReverseCtrl);
        this.multipleLoader = this.mByteLinkSink.getMultipleLoader();
        this.multiactivecontrol = this.mByteLinkSink.getMultipleActiveControl();
        stopServer();
        startServer(this.mServiceName);
        NetworkMonitor networkMonitor = this.mNetworkMonitor;
        if (networkMonitor != null) {
            networkMonitor.start();
        }
        this.mIsBinded = true;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public boolean notifyPreempt(boolean z, com.byted.cast.common.sink.ClientInfo clientInfo) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyPreempt:");
        sb.append(z);
        sb.append(", mState:");
        sb.append(this.mState);
        sb.append(", clientInfo:");
        sb.append(clientInfo);
        castLogger.d("BytelinkSinkWrapper", StringBuilderCache.release(sb));
        if (this.mState == 100) {
            this.mLogger.d("BytelinkSinkWrapper", "notifyPreempt, no need preempt");
            return false;
        }
        ClientInfo clientInfo2 = new ClientInfo();
        clientInfo2.clientID = clientInfo.clientID;
        clientInfo2.name = clientInfo.name;
        clientInfo2.icon = clientInfo.icon;
        clientInfo2.sourceType = clientInfo.sourceType;
        clientInfo2.mirrorSourceType = clientInfo.mirrorSourceType;
        clientInfo2.ip = clientInfo.ip;
        return this.mByteLinkSink.notifyPreempt(z, clientInfo2);
    }

    @Override // com.byted.cast.sink.api.IOnLogMonitor
    public void onLogMonitor(String str, String[][] strArr) throws JSONException {
        this.mMonitor.sendCustomEvent("ByteLinkMonitor", str, strArr);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void requestIdrFromSource(com.byted.cast.common.sink.CastInfo castInfo) {
        ByteLinkSink byteLinkSink = this.mByteLinkSink;
        if (byteLinkSink != null) {
            byteLinkSink.requestIdrFromSource(castInfo.clientID);
        }
    }

    @Override // com.byted.cast.common.api.ICastSink
    public boolean reverseConnect(String str, int i2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reverseConnect: ip=");
        sb.append(str);
        sb.append(", port=");
        sb.append(i2);
        castLogger.i("BytelinkSinkWrapper", StringBuilderCache.release(sb));
        return this.mByteLinkSink.reverseConnect(str, i2);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public boolean reverseDisconnect() {
        this.mLogger.i("BytelinkSinkWrapper", "reverseDisconnect");
        return this.mByteLinkSink.reverseDisconnect();
    }

    @Override // com.byted.cast.common.api.ICastSink
    public boolean reverseInvite(String str) {
        this.mLogger.i("BytelinkSinkWrapper", "reverseInvite");
        return this.mByteLinkSink.reverseInvite(str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void send(com.byted.cast.common.sink.CastInfo castInfo, String str, ISendResultListener iSendResultListener) {
        ByteLinkSink byteLinkSink = this.mByteLinkSink;
        if (byteLinkSink != null) {
            byteLinkSink.sendMetaData(castInfo.clientID, str);
        }
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void send(ServiceInfo serviceInfo, String str, com.byted.cast.common.sink.ISendResultListener iSendResultListener) {
        ICastSink.CC.$default$send(this, serviceInfo, str, iSendResultListener);
    }

    public void sendSinkEvent(String str, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("sourceMirrorVersion", this.mSourceMirrorVersion);
            jSONObject.put("sinkMirrorVersion", "6.72.0.15");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSinkEvent, event:");
        sb.append(str);
        sb.append(", content:");
        sb.append(jSONObject);
        castLogger.v("BytelinkSinkWrapper", StringBuilderCache.release(sb));
        this.mMonitor.sendCustomEvent("sink", str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), this.mConnectId, this.mBrowseId);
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
    public void setMediaServiceEnable(boolean z) {
        if (z) {
            this.mByteLinkSink.setOption(25, Boolean.TRUE);
        }
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setMediaServiceListener(IMediaServiceListener iMediaServiceListener) {
        this.mMediaServiceListener = iMediaServiceListener;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setMessageListener(IMessageListener iMessageListener) {
        this.mMessageListener = iMessageListener;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setMirrorListener(IMirrorListener iMirrorListener) {
        this.mMirrorListener = iMirrorListener;
        this.bUseOldInterface = false;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public Object setOption(int i2, Object... objArr) {
        if (i2 == 10026) {
            Object obj = objArr[0];
            if (!(obj instanceof Boolean)) {
                return null;
            }
            Object obj2 = objArr[1];
            if (!(obj2 instanceof IAudioDataListener)) {
                return null;
            }
            this.mAutoPlayAudio = (Boolean) obj;
            this.mAudioDataListener = (IAudioDataListener) obj2;
        } else if (i2 == 10028) {
            Object obj3 = objArr[0];
            if (!(obj3 instanceof Boolean)) {
                return null;
            }
            Object obj4 = objArr[1];
            if (!(obj4 instanceof Boolean)) {
                return null;
            }
            Object obj5 = objArr[2];
            if (!(obj5 instanceof ISinkDataListener)) {
                return null;
            }
            this.mCallbackDataToUser = (Boolean) obj3;
            this.mEnablePlaying = (Boolean) obj4;
            this.mSinkDataListener = (ISinkDataListener) obj5;
        } else {
            if (i2 != 10032) {
                if (i2 != 10079) {
                    ByteLinkSink byteLinkSink = this.mByteLinkSink;
                    if (byteLinkSink == null) {
                        return null;
                    }
                    byteLinkSink.setOption(i2, objArr);
                    return null;
                }
                Object obj6 = objArr[0];
                if (!(obj6 instanceof Application)) {
                    return null;
                }
                this.mApplication = (Application) obj6;
                CastLogger castLogger = this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OPTION_SET_APPLICATION:");
                sb.append(this.mApplication);
                castLogger.i("BytelinkSinkWrapper", StringBuilderCache.release(sb));
                return null;
            }
            Object obj7 = objArr[0];
            if (!(obj7 instanceof Boolean)) {
                return null;
            }
            this.mEnableVideoNativeDecode = (Boolean) obj7;
        }
        this.bUseOldInterface = true;
        return null;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setPreemptListener(com.byted.cast.common.sink.IPreemptListener iPreemptListener) {
        this.mByteLinkSink.setPreemptListener(new h(this, iPreemptListener));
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
    public void setServerListener(com.byted.cast.common.api.IServerListener iServerListener) {
        this.mServerListener = iServerListener;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setServerListener(com.byted.cast.common.sink.IServerListener iServerListener) {
        ICastSink.CC.$default$setServerListener(this, iServerListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setSourceDeviceInfoListener(ISourceDeviceInfoListener iSourceDeviceInfoListener) {
        this.mByteLinkSink.setSourceDeviceInfoListener(iSourceDeviceInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setSsdpPrivateChannel(String str) {
        ICastSink.CC.$default$setSsdpPrivateChannel(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void startServer(String str) throws JSONException {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startService:");
        sb.append(str);
        castLogger.i("BytelinkSinkWrapper", StringBuilderCache.release(sb));
        this.mByteLinkSink.startServer(str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("serviceName", str);
            jSONObject.put("protocol", "ByteLink");
            sendSinkEvent("bytecast_start_server", jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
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
    public void stopServer() throws JSONException {
        this.mLogger.i("BytelinkSinkWrapper", "stopServer");
        this.mByteLinkSink.stopServer();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("protocol", "ByteLink");
            sendSinkEvent("bytecast_stop_server", jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void stopSsdpServer() {
        ICastSink.CC.$default$stopSsdpServer(this);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void upDateServerName(String str) {
        ICastSink.CC.$default$upDateServerName(this, str);
    }
}
