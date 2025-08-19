package com.byted.link.source.impl;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.PreferenceUtils;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.Utils;
import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.api.IWriteCacheListener;
import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.DramaInfo;
import com.byted.cast.common.bean.GetDeviceInfo;
import com.byted.cast.common.bean.MediaInfo;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.SinkDeviceInfo;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IMediaInfoListener;
import com.byted.cast.common.network.NetworkMonitor;
import com.byted.cast.common.source.IPlayerListener;
import com.byted.cast.common.source.ISendResultListener;
import com.byted.cast.common.source.ISinkDeviceInfoListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.threadpool.CastThreadExecutorsUtils;
import com.byted.cast.common.threadpool.CastThreadFactory;
import com.byted.cast.common.threadpool.CastThreadPoolExecutor;
import com.byted.cast.common.utils.CommandUtils;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.common.utils.GsonUtils;
import com.byted.cast.common.utils.PlayerInfoUtils;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequestListener;
import com.byted.cast.linkcommon.cybergarage.http.HTTPResponse;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServer;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServerList;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServerType;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.security.SecurityUtil;
import com.byted.link.source.api.BDLinkServiceInfo;
import com.byted.link.source.api.IBrowseListener;
import com.byted.link.source.api.IConnectListener;
import com.byted.link.source.api.IMessageListener;
import com.byted.link.source.api.IRegisterResultListener;
import com.byted.link.source.api.PlayerInfo;
import com.byted.link.source.bean.AddDramaList;
import com.byted.link.source.bean.ChangeResolution;
import com.byted.link.source.bean.Cmd;
import com.byted.link.source.bean.Danmaku;
import com.byted.link.source.bean.GetMessage;
import com.byted.link.source.bean.GetMessageResponse;
import com.byted.link.source.bean.GetNetInfo;
import com.byted.link.source.bean.GetNetInfoResponse;
import com.byted.link.source.bean.GetStatusInfo;
import com.byted.link.source.bean.NetInfo;
import com.byted.link.source.bean.Play;
import com.byted.link.source.bean.PlayDramaId;
import com.byted.link.source.bean.Register;
import com.byted.link.source.bean.RepeatModeCmd;
import com.byted.link.source.bean.Response;
import com.byted.link.source.bean.Resume;
import com.byted.link.source.bean.Seek;
import com.byted.link.source.bean.SetDramaList;
import com.byted.link.source.bean.SetVolume;
import com.byted.link.source.bean.SpeedV2;
import com.byted.link.source.bean.StatusInfo;
import com.byted.link.source.bean.SwapDeviceInfo;
import com.byted.link.source.bean.Unregister;
import com.byted.link.source.utils.DramaUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.cast.discovery.ssdp.CastControlPoint;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class BDLinkSourceImpl implements IBDLinkSource, HTTPRequestListener {
    public static final int VERSION = 1;
    public BDLinkSourceThread bdlinkSourceThread;
    public IBrowseListener browseListener;
    public IConnectListener connectListener;
    public Context context;
    public boolean debug;
    public Handler handler;
    public int ignoreStoppedCount;
    public volatile boolean isBrowseState;
    public String lastStatus;
    public IBrowseListener mBrowseListener;
    public ContextManager.CastContext mCastContext;
    public CastControlPoint mControlPoint;
    public SsdpDeviceManager mDeviceManager;
    public boolean mEnableBDLink;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public NetworkMonitor mNetworkMonitor;
    public SourceMonitor mSourceMonitor;
    public IMediaInfoListener mediaInfoListener;
    public IMessageListener messageListener;
    public IPlayerListener playerListener;
    public int queryStateCount;
    public int retryCountForGetStatusInfo;
    public volatile BDLinkServiceInfo serviceInfo;
    public String sinkIp;
    public TeaEventTrack teaEventTrack;
    public int status = -1;
    public String privateChannel = "BDLink";
    public String mServiceType = "_BDLink._tcp.";
    public ExecutorService singleThreadExecutor = CastThreadExecutorsUtils.newSingleThreadExecutor(new CastThreadFactory("BDLinkCommand"));
    public ThreadPoolExecutor sendMessageThreadExecutor = new CastThreadPoolExecutor(4, 32, 10, TimeUnit.SECONDS, new ArrayBlockingQueue(64), new CastThreadFactory("BDLinkSourceImpl"), new ThreadPoolExecutor.DiscardOldestPolicy());
    public float currentSpeed = 1.0f;
    public String deviceName = "ByteCast";
    public CopyOnWriteArrayList<String> browsedIps = new CopyOnWriteArrayList<>();
    public PlayerInfo playerInfo = null;
    public String playContent = "";
    public String mSsdpPrivateChannel = "";
    public boolean isEnableQueryPlayState = true;
    public final Map<String, String> cmdCacheMap = new ConcurrentHashMap();
    public HTTPServerList httpServerList = null;
    public InetAddress[] httpBinds = null;
    public int httpPort = 3531;

    public interface DeviceInfoListener {
        void onResult(DeviceInfo deviceInfo);
    }

    public interface NetInfoListener {
        void onResult(NetInfo netInfo);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public BDLinkServiceInfo getCurrentPlayServiceInfo() {
        return this.serviceInfo;
    }

    public InetAddress[] getHTTPBindAddress() {
        return this.httpBinds;
    }

    public int getHTTPPort() {
        return this.httpPort;
    }

    private void prepareForGetStatusInfo() {
        removeQueryMessage();
        this.status = 110;
        this.retryCountForGetStatusInfo = 0;
        this.lastStatus = null;
        this.ignoreStoppedCount = 0;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void addVolume() {
        this.mLogger.d("BDLinkSourceImpl", "addVolume");
        sendAddVolumeCmd();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void disableQueryPlayState() {
        this.mLogger.i("BDLinkSourceImpl", "bdlink disableQueryPlayState success");
        this.isEnableQueryPlayState = false;
        removeQueryMessage();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public List<ServiceInfo> getSsdpServiceInfoList() {
        SsdpDeviceManager ssdpDeviceManager = this.mDeviceManager;
        if (ssdpDeviceManager != null) {
            return ssdpDeviceManager.getServiceInfoList();
        }
        return null;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void pause() {
        this.mLogger.d("BDLinkSourceImpl", "pause");
        sendPauseCmd();
    }

    public void removeQueryMessage() {
        Handler handler = this.handler;
        if (handler == null) {
            return;
        }
        QmiHandler.removeMessages2(handler, 1);
    }

    public void restartServer() {
        if (!this.mEnableBDLink) {
            return;
        }
        stopServer();
        startServer();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void resume() {
        this.mLogger.d("BDLinkSourceImpl", "resume");
        sendResumeCmd();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void stop() throws InterruptedException {
        this.mLogger.d("BDLinkSourceImpl", "stop");
        sendStopCmd();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void stopBrowse() {
        this.mLogger.d("BDLinkSourceImpl", "stopBrowse ");
        this.isBrowseState = false;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void subVolume() {
        this.mLogger.d("BDLinkSourceImpl", "subVolume");
        sendSubVolumeCmd();
    }

    public class BDLinkSourceThread extends TransmitThread {
        public CallbackRunnable _d_p;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_byted_link_source_impl_BDLinkSourceImpl$BDLinkSourceThread_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void com_byted_link_source_impl_BDLinkSourceImpl$BDLinkSourceThread_fork_by_async_run() {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
            BDLinkSourceImpl bDLinkSourceImpl = BDLinkSourceImpl.this;
            TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper(), new Handler.Callback() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.BDLinkSourceThread.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        return com_byted_link_source_impl_BDLinkSourceImpl$BDLinkSourceThread$1_fork_by_async_handleMessage(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public boolean com_byted_link_source_impl_BDLinkSourceImpl$BDLinkSourceThread$1_fork_by_async_handleMessage(Message message) {
                    if (message.what == 1) {
                        BDLinkSourceImpl bDLinkSourceImpl2 = BDLinkSourceImpl.this;
                        bDLinkSourceImpl2.getStatusInfo(bDLinkSourceImpl2.serviceInfo);
                    }
                    return true;
                }
            });
            QmiHandler.setName2(transmitHandler, "BDLinkSourceImpl$BDLinkSourceThread_com_byted_link_source_impl_BDLinkSourceImpl$BDLinkSourceThread_fork_by_async_run");
            bDLinkSourceImpl.handler = transmitHandler;
            Looper.loop();
        }

        public BDLinkSourceThread(String str) {
            super(str);
        }
    }

    private String getDeviceConnectId() {
        String str;
        String str2 = this.mMonitor.sourceConnectID;
        if (this.serviceInfo == null || (str = this.serviceInfo.connectId) == null) {
            return str2;
        }
        return str;
    }

    private void startServer() {
        this.mLogger.d("BDLinkSourceImpl", "startServer");
        Dispatcher.getInstance().runOnByteCastThread(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                BDLinkSourceImpl.this.startHTTPServer();
            }
        });
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void clearDramaList() {
        this.mLogger.d("BDLinkSourceImpl", "ClearDramaList");
        sendDramaCmd(new Cmd("ClearDramaList"), null);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void destroy() {
        if (this.mNetworkMonitor != null) {
            this.mLogger.d("BDLinkSourceImpl", "mNetworkMonitor stop");
            this.mNetworkMonitor.stop();
        }
    }

    public HTTPServerList getHTTPServerList() {
        if (this.httpServerList == null) {
            this.httpServerList = new HTTPServerList(this.mCastContext, this.httpBinds, this.httpPort, HTTPServerType.BDLINK_SOURCE);
        }
        return this.httpServerList;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void playNextDrama() {
        this.mLogger.d("BDLinkSourceImpl", "PlayNextDrama");
        prepareForGetStatusInfo();
        sendDramaCmd(new Cmd("PlayNextDrama"), null);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void playPreDrama() {
        this.mLogger.d("BDLinkSourceImpl", "PlayPreDrama");
        prepareForGetStatusInfo();
        sendDramaCmd(new Cmd("PlayPreDrama"), null);
    }

    public void stopHTTPServer() {
        this.mLogger.d("BDLinkSourceImpl", "stop HTTP Server");
        HTTPServerList hTTPServerList = getHTTPServerList();
        hTTPServerList.stop();
        hTTPServerList.close();
        hTTPServerList.clear();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void stopServer() {
        this.mLogger.d("BDLinkSourceImpl", "stopServer");
        Dispatcher.getInstance().runOnByteCastThread(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.18
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BDLinkSourceImpl.this.stopHTTPServer();
            }
        });
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void stopSsdpBrowse() throws JSONException {
        this.mLogger.d("BDLinkSourceImpl", " stopSsdpBrowse");
        this.mMonitor.getSourceMonitor().trackSsdpBrowseEvent("ssdp_stop_browse", null);
        this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.21
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws IOException {
                BDLinkSourceImpl.this.mControlPoint.stop();
                BDLinkSourceImpl.this.mDeviceManager.clearBrowseResult();
            }
        });
    }

    private void sendAddVolumeCmd() {
        if (this.serviceInfo != null && this.serviceInfo.ip != null) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (BDLinkSourceImpl.this.serviceInfo != null && BDLinkSourceImpl.this.serviceInfo.ip != null) {
                        String cachedCmd = BDLinkSourceImpl.this.getCachedCmd("AddVolume");
                        BDLinkSourceImpl bDLinkSourceImpl = BDLinkSourceImpl.this;
                        HTTPResponse hTTPResponseSendEncryptCmd = bDLinkSourceImpl.sendEncryptCmd(cachedCmd, 15000, bDLinkSourceImpl.serviceInfo.ip, BDLinkSourceImpl.this.serviceInfo.port);
                        if (BDLinkSourceImpl.this.playerListener != null) {
                            if (hTTPResponseSendEncryptCmd != null && hTTPResponseSendEncryptCmd.getStatusCode() == 200) {
                                CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("addVolume http response:");
                                sb.append(hTTPResponseSendEncryptCmd.getContentString());
                                castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                                Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponseSendEncryptCmd.getContentString(), Response.class);
                                if (response == null || !TextUtils.equals(response.status, "success")) {
                                    BDLinkSourceImpl.this.playerListener.onError(23100401, "BDLink add volume error no response");
                                    return;
                                }
                                return;
                            }
                            BDLinkSourceImpl.this.playerListener.onError(23100401, "BDLink add volume error no response");
                            return;
                        }
                        return;
                    }
                    IPlayerListener iPlayerListener = BDLinkSourceImpl.this.playerListener;
                    if (iPlayerListener != null) {
                        iPlayerListener.onError(23100402, "BDLink add volume error invalid info");
                    }
                }
            });
            return;
        }
        IPlayerListener iPlayerListener = this.playerListener;
        if (iPlayerListener != null) {
            iPlayerListener.onError(23100402, "BDLink add volume error invalid info");
        }
    }

    private void sendPauseCmd() {
        if (this.serviceInfo != null && this.serviceInfo.ip != null) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (BDLinkSourceImpl.this.serviceInfo != null && BDLinkSourceImpl.this.serviceInfo.ip != null) {
                        String cachedCmd = BDLinkSourceImpl.this.getCachedCmd("Pause");
                        BDLinkSourceImpl bDLinkSourceImpl = BDLinkSourceImpl.this;
                        HTTPResponse hTTPResponseSendEncryptCmd = bDLinkSourceImpl.sendEncryptCmd(cachedCmd, 15000, bDLinkSourceImpl.serviceInfo.ip, BDLinkSourceImpl.this.serviceInfo.port);
                        if (BDLinkSourceImpl.this.playerListener != null) {
                            if (hTTPResponseSendEncryptCmd != null && hTTPResponseSendEncryptCmd.getStatusCode() == 200) {
                                CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("pause http response:");
                                sb.append(hTTPResponseSendEncryptCmd.getContentString());
                                castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                                Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponseSendEncryptCmd.getContentString(), Response.class);
                                if (response != null && TextUtils.equals(response.status, "success")) {
                                    return;
                                }
                                BDLinkSourceImpl.this.playerListener.onError(23100101, "BDLink pause error no response");
                                return;
                            }
                            BDLinkSourceImpl.this.playerListener.onError(23100101, "BDLink pause error no response");
                        }
                    }
                }
            });
            return;
        }
        IPlayerListener iPlayerListener = this.playerListener;
        if (iPlayerListener != null) {
            iPlayerListener.onError(23100102, "BDLink pause error invalid info");
        }
    }

    private void sendResumeCmd() {
        if (this.serviceInfo != null && this.serviceInfo.ip != null) {
            final Resume resume = new Resume();
            resume.speed = this.currentSpeed;
            final String jsonIgnoreException = GsonUtils.toJsonIgnoreException(resume);
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    HTTPResponse hTTPResponseSendCmd = BDLinkSourceImpl.this.sendCmd(resume, jsonIgnoreException);
                    if (BDLinkSourceImpl.this.playerListener != null) {
                        if (hTTPResponseSendCmd != null && hTTPResponseSendCmd.getStatusCode() == 200) {
                            CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("resume http response:");
                            sb.append(hTTPResponseSendCmd.getContentString());
                            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                            Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponseSendCmd.getContentString(), Response.class);
                            if (response != null && TextUtils.equals(response.status, "success")) {
                                return;
                            }
                            BDLinkSourceImpl.this.playerListener.onError(23100201, "BDLink resume error no response");
                            return;
                        }
                        BDLinkSourceImpl.this.playerListener.onError(23100201, "BDLink resume error no response");
                    }
                }
            });
            return;
        }
        IPlayerListener iPlayerListener = this.playerListener;
        if (iPlayerListener != null) {
            iPlayerListener.onError(23100202, "BDLink resume error invalid info");
        }
    }

    private void sendStopCmd() throws InterruptedException {
        if (this.serviceInfo != null && this.serviceInfo.ip != null) {
            removeQueryMessage();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (BDLinkSourceImpl.this.serviceInfo != null && BDLinkSourceImpl.this.serviceInfo.ip != null) {
                        String cachedCmd = BDLinkSourceImpl.this.getCachedCmd("Stop");
                        BDLinkSourceImpl bDLinkSourceImpl = BDLinkSourceImpl.this;
                        HTTPResponse hTTPResponseSendEncryptCmd = bDLinkSourceImpl.sendEncryptCmd(cachedCmd, 15000, bDLinkSourceImpl.serviceInfo.ip, BDLinkSourceImpl.this.serviceInfo.port);
                        if (BDLinkSourceImpl.this.playerListener != null && hTTPResponseSendEncryptCmd != null && hTTPResponseSendEncryptCmd.getStatusCode() == 200) {
                            CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("stop http response:");
                            sb.append(hTTPResponseSendEncryptCmd.getContentString());
                            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                            Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponseSendEncryptCmd.getContentString(), Response.class);
                            if (response != null) {
                                TextUtils.equals(response.status, "success");
                            }
                        }
                        BDLinkSourceImpl.this.mLogger.d("BDLinkSourceImpl", "notify stop finished");
                        countDownLatch.countDown();
                    }
                }
            });
            try {
                countDownLatch.await(500L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (this.playerListener != null) {
                this.mLogger.d("BDLinkSourceImpl", "will onStop");
                this.playerListener.onStop();
            }
        }
    }

    private void sendSubVolumeCmd() {
        if (this.serviceInfo != null && this.serviceInfo.ip != null) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.10
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (BDLinkSourceImpl.this.serviceInfo != null && BDLinkSourceImpl.this.serviceInfo.ip != null) {
                        String cachedCmd = BDLinkSourceImpl.this.getCachedCmd("SubVolume");
                        BDLinkSourceImpl bDLinkSourceImpl = BDLinkSourceImpl.this;
                        HTTPResponse hTTPResponseSendEncryptCmd = bDLinkSourceImpl.sendEncryptCmd(cachedCmd, 15000, bDLinkSourceImpl.serviceInfo.ip, BDLinkSourceImpl.this.serviceInfo.port);
                        if (BDLinkSourceImpl.this.playerListener != null) {
                            if (hTTPResponseSendEncryptCmd != null && hTTPResponseSendEncryptCmd.getStatusCode() == 200) {
                                CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("subVolume http response:");
                                sb.append(hTTPResponseSendEncryptCmd.getContentString());
                                castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                                Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponseSendEncryptCmd.getContentString(), Response.class);
                                if (response == null || !TextUtils.equals(response.status, "success")) {
                                    BDLinkSourceImpl.this.playerListener.onError(23100501, "BDLink sub volume error no response");
                                    return;
                                }
                                return;
                            }
                            BDLinkSourceImpl.this.playerListener.onError(23100501, "BDLink sub volume error no response");
                            return;
                        }
                        return;
                    }
                    IPlayerListener iPlayerListener = BDLinkSourceImpl.this.playerListener;
                    if (iPlayerListener != null) {
                        iPlayerListener.onError(23100502, "BDLink sub volume error no response");
                    }
                }
            });
            return;
        }
        IPlayerListener iPlayerListener = this.playerListener;
        if (iPlayerListener != null) {
            iPlayerListener.onError(23100502, "BDLink sub volume error no response");
        }
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void startBrowse() {
        String str;
        this.mLogger.d("BDLinkSourceImpl", "startBrowse ");
        this.isBrowseState = true;
        if (TextUtils.isEmpty(this.privateChannel)) {
            str = "_BDLink._tcp.";
        } else {
            str = String.format("_%s._tcp.", this.privateChannel);
        }
        this.mServiceType = str;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startBrowse, mServiceType:");
        sb.append(this.mServiceType);
        castLogger.i("BDLinkSourceImpl", StringBuilderCache.release(sb));
    }

    private int findAvaiablePort() throws IOException {
        ServerSocket serverSocket;
        try {
            serverSocket = new ServerSocket(0);
            try {
                try {
                    int localPort = serverSocket.getLocalPort();
                    try {
                        serverSocket.close();
                        return localPort;
                    } catch (IOException e) {
                        e.printStackTrace();
                        return localPort;
                    }
                } catch (IOException e2) {
                    e = e2;
                    this.mLogger.d("BDLinkSourceImpl", "Couldn't assign port to your service.");
                    CastMonitor castMonitor = this.mMonitor;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("find Couldn't assign port to your service.e:");
                    sb.append(e.getMessage());
                    castMonitor.sendSourceEvent("BDLink_Start_Server_Info", StringBuilderCache.release(sb));
                    e.printStackTrace();
                    if (serverSocket != null) {
                        try {
                            serverSocket.close();
                            return -1;
                        } catch (IOException e3) {
                            e3.printStackTrace();
                            return -1;
                        }
                    }
                    return -1;
                }
            } catch (Throwable th) {
                if (serverSocket != null) {
                    try {
                        serverSocket.close();
                        throw th;
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            serverSocket = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void firstSendQueryMessageDelay() throws JSONException {
        if (this.handler == null) {
            return;
        }
        if (!this.isEnableQueryPlayState) {
            this.mLogger.w("BDLinkSourceImpl", "isEnableQueryPlayState is false.");
            this.teaEventTrack.trackSourceBDLinkPlayTrace("disable_query");
            return;
        }
        this.teaEventTrack.trackSourceBDLinkPlayTrace("start_query");
        this.queryStateCount = 1;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryStateCount:");
        sb.append(this.queryStateCount);
        sb.append(", delayMills:");
        sb.append(LivePhotoEditExperiments.DEFAULT);
        castLogger.i("BDLinkSourceImpl", StringBuilderCache.release(sb));
        this.handler.sendEmptyMessageDelayed(1, 500L);
    }

    private int getHTTPServerPort() throws Throwable {
        String projectId;
        Context context = this.context;
        if (context == null) {
            return 3531;
        }
        ContextManager.CastContext castContext = this.mCastContext;
        String projectId2 = "";
        if (castContext == null) {
            projectId = "";
        } else {
            projectId = castContext.getProjectId();
        }
        int iCheckDefaultPort = checkDefaultPort(PreferenceUtils.getValue(context, "BDLink", projectId, "http_server_port", 3531));
        if (-1 == iCheckDefaultPort) {
            iCheckDefaultPort = findAvaiablePort();
            if (iCheckDefaultPort >= 0 && iCheckDefaultPort <= 65535) {
                Context context2 = this.context;
                ContextManager.CastContext castContext2 = this.mCastContext;
                if (castContext2 != null) {
                    projectId2 = castContext2.getProjectId();
                }
                PreferenceUtils.setValue(context2, "BDLink", projectId2, "http_server_port", iCheckDefaultPort);
            } else {
                CastMonitor castMonitor = this.mMonitor;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get Http server port failure cause port range. port:");
                sb.append(iCheckDefaultPort);
                castMonitor.sendSourceEvent("BDLink_Start_Server_Info", StringBuilderCache.release(sb));
                return iCheckDefaultPort;
            }
        }
        return iCheckDefaultPort;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void enableQueryPlayState() throws JSONException {
        this.mLogger.i("BDLinkSourceImpl", "bdlink enableQueryPlayState success");
        this.isEnableQueryPlayState = true;
        if (!TextUtils.equals(this.lastStatus, "STOPPED") && this.status == 111) {
            this.mLogger.d("BDLinkSourceImpl", "enableQueryPlayState, send query message.");
            removeQueryMessage();
            firstSendQueryMessageDelay();
            return;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableQueryPlayState, needn't send query message, lastStatus is ");
        sb.append(this.lastStatus);
        sb.append(", status is ");
        sb.append(this.status);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
    }

    public void sendQueryMessageDelay() {
        long j;
        int i;
        if (this.handler == null) {
            return;
        }
        if (!this.isEnableQueryPlayState) {
            this.mLogger.w("BDLinkSourceImpl", "isEnableQueryPlayState is false.");
            return;
        }
        if (DLNAOptionUtils.isEnableBdlinkQuickQuery(this.mCastContext) && this.lastStatus == null && (i = this.queryStateCount) < 10) {
            this.queryStateCount = i + 1;
            j = 500;
        } else {
            j = 1000;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryStateCount:");
        sb.append(this.queryStateCount);
        sb.append(", delayMills:");
        sb.append(j);
        castLogger.i("BDLinkSourceImpl", StringBuilderCache.release(sb));
        this.handler.sendEmptyMessageDelayed(1, j);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void startSsdpBrowse() throws JSONException {
        this.mLogger.d("BDLinkSourceImpl", " startSsdpBrowse");
        this.mMonitor.getSourceMonitor().trackSsdpBrowseEvent("ssdp_start_browse", null);
        this.mDeviceManager.setBrowseListener(this.mBrowseListener);
        this.mControlPoint.setProtocol("BDLink");
        this.mControlPoint.setSourceVersion("6.72.0.17");
        if (TextUtils.isEmpty(this.mSsdpPrivateChannel)) {
            this.mControlPoint.setSearchTarget("BDLink");
        } else {
            this.mControlPoint.setSearchTarget(this.mSsdpPrivateChannel);
        }
        this.mDeviceManager.onBrowseAlreadyExistDeviceList();
        if (this.mControlPoint.isStart() && DLNAOptionUtils.isEnableSsdpCycleSearch(this.mCastContext)) {
            this.mLogger.d("BDLinkSourceImpl", " startSsdpBrowse cycle search is open,return!");
        } else {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.20
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException, IOException {
                    if (BDLinkSourceImpl.this.mControlPoint.isStart()) {
                        BDLinkSourceImpl.this.mControlPoint.search();
                    } else {
                        BDLinkSourceImpl.this.mControlPoint.start();
                    }
                }
            });
        }
    }

    public BDLinkServiceInfo getServiceInfo() {
        String str;
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        List<String> localIpAddr = NetworkUtil.getLocalIpAddr(this.mCastContext);
        if (localIpAddr != null && localIpAddr.size() >= 1) {
            String strFilterIp = localIpAddr.get(0);
            if (localIpAddr.size() > 1) {
                CastLogger castLogger = this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("local multiple ip before get ServiceInfo  sink ip:");
                sb.append(this.sinkIp);
                sb.append(",browsed ip:");
                CopyOnWriteArrayList<String> copyOnWriteArrayList = this.browsedIps;
                if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                    str = this.browsedIps.get(0);
                } else {
                    str = "null";
                }
                sb.append(str);
                castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(this.sinkIp)) {
                    strFilterIp = NetworkUtil.filterIp(localIpAddr, this.sinkIp);
                    CastLogger castLogger2 = this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("local multiple ip before get ServiceInfo, final ip:");
                    sb2.append(strFilterIp);
                    sb2.append(" by sink ip:");
                    sb2.append(this.sinkIp);
                    castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                } else {
                    CopyOnWriteArrayList<String> copyOnWriteArrayList2 = this.browsedIps;
                    if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0 && !TextUtils.isEmpty(this.browsedIps.get(0))) {
                        strFilterIp = NetworkUtil.filterIp(localIpAddr, this.browsedIps.get(0));
                        CastLogger castLogger3 = this.mLogger;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("local multiple ip before get ServiceInfo, final ip:");
                        sb3.append(strFilterIp);
                        sb3.append(" by browsedIps ip:");
                        sb3.append(this.browsedIps.get(0));
                        castLogger3.d("BDLinkSourceImpl", StringBuilderCache.release(sb3));
                    }
                }
            }
            bDLinkServiceInfo.ip = strFilterIp;
            bDLinkServiceInfo.port = getHTTPPort();
            return bDLinkServiceInfo;
        }
        return null;
    }

    public boolean startHTTPServer() throws Throwable {
        this.mLogger.d("BDLinkSourceImpl", "start HTTP Server");
        if (!DLNAOptionUtils.isEnableSourceBDLinkIpv6(this.mCastContext)) {
            HostInterface.USE_ONLY_IPV4_ADDR = true;
            this.mLogger.d("BDLinkSourceImpl", "startHTTPServer close bdlink ipv6");
        }
        HTTPServerList hTTPServerList = getHTTPServerList();
        if (hTTPServerList.size() > 0) {
            for (int i = 0; i < hTTPServerList.size(); i++) {
                HTTPServer hTTPServer = hTTPServerList.getHTTPServer(i);
                if (hTTPServer != null && hTTPServer.isOpened()) {
                    return true;
                }
            }
        }
        int hTTPServerPort = getHTTPServerPort();
        if (-1 == hTTPServerPort) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start server failure, port:");
            sb.append(hTTPServerPort);
            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
            this.mMonitor.sendSourceEvent("BDLink_Start_Server_Failure", "Start server failure, failed to allocate port -1");
            return false;
        }
        setHTTPPort(hTTPServerPort);
        if (!hTTPServerList.open(getHTTPPort())) {
            CastLogger castLogger2 = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start server failure, open failure port:");
            sb2.append(getHTTPPort());
            castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
            CastMonitor castMonitor = this.mMonitor;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("start server failure, open failure. port:");
            sb3.append(getHTTPPort());
            castMonitor.sendSourceEvent("BDLink_Start_Server_Failure", StringBuilderCache.release(sb3));
            return false;
        }
        hTTPServerList.addRequestListener(this);
        hTTPServerList.start();
        CastLogger castLogger3 = this.mLogger;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("start server success, port:");
        sb4.append(getHTTPPort());
        castLogger3.d("BDLinkSourceImpl", StringBuilderCache.release(sb4));
        CastMonitor castMonitor2 = this.mMonitor;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Start server success, server port:");
        sb5.append(getHTTPPort());
        castMonitor2.sendSourceEvent("BDLink_Start_Server_Success", StringBuilderCache.release(sb5));
        return true;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setBrowseResultListener(IBrowseListener iBrowseListener) {
        this.browseListener = iBrowseListener;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setConnectListener(IConnectListener iConnectListener) {
        this.connectListener = iConnectListener;
    }

    public void setHTTPBindAddress(InetAddress[] inetAddressArr) {
        this.httpBinds = inetAddressArr;
    }

    public void setHTTPPort(int i) {
        this.httpPort = i;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setMediaInfoListener(IMediaInfoListener iMediaInfoListener) {
        this.mediaInfoListener = iMediaInfoListener;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setMessageListener(IMessageListener iMessageListener) {
        this.messageListener = iMessageListener;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setPlayerListener(IPlayerListener iPlayerListener) {
        this.playerListener = iPlayerListener;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setSsdpBrowseResultListener(IBrowseListener iBrowseListener) {
        this.mBrowseListener = iBrowseListener;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setSsdpPrivateChannel(String str) {
        this.mSsdpPrivateChannel = str;
    }

    public void getStatusInfo(final BDLinkServiceInfo bDLinkServiceInfo) {
        this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.13
            public CallbackRunnable _d_p;

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                BDLinkServiceInfo bDLinkServiceInfo2 = bDLinkServiceInfo;
                if (bDLinkServiceInfo2 != null && bDLinkServiceInfo2.ip != null) {
                    String cachedCmd = BDLinkSourceImpl.this.getCachedCmd("GetStatusInfo");
                    BDLinkSourceImpl bDLinkSourceImpl = BDLinkSourceImpl.this;
                    BDLinkServiceInfo bDLinkServiceInfo3 = bDLinkServiceInfo;
                    HTTPResponse hTTPResponseSendEncryptCmd = bDLinkSourceImpl.sendEncryptCmd(cachedCmd, 15000, bDLinkServiceInfo3.ip, bDLinkServiceInfo3.port);
                    if (hTTPResponseSendEncryptCmd != null && hTTPResponseSendEncryptCmd.getStatusCode() == 200) {
                        BDLinkSourceImpl.this.teaEventTrack.trackSourceBDLinkPlayTrace("query_success");
                        BDLinkSourceImpl bDLinkSourceImpl2 = BDLinkSourceImpl.this;
                        if (bDLinkSourceImpl2.status != 111) {
                            bDLinkSourceImpl2.teaEventTrack.trackSourceBDLinkPlayTrace("status_not_play_success");
                            return;
                        }
                        CastLogger castLogger = bDLinkSourceImpl2.mLogger;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getStatusInfo http response:");
                        sb.append(hTTPResponseSendEncryptCmd.getContentString());
                        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                        GetStatusInfo getStatusInfo = (GetStatusInfo) GsonUtils.fromJsonIgnoreException(hTTPResponseSendEncryptCmd.getContentString(), GetStatusInfo.class);
                        if (getStatusInfo != null && TextUtils.equals(getStatusInfo.status, "success")) {
                            BDLinkSourceImpl bDLinkSourceImpl3 = BDLinkSourceImpl.this;
                            bDLinkSourceImpl3.retryCountForGetStatusInfo = 0;
                            StatusInfo statusInfo = getStatusInfo.result;
                            if (statusInfo != null) {
                                IPlayerListener iPlayerListener = bDLinkSourceImpl3.playerListener;
                                if (iPlayerListener != null) {
                                    iPlayerListener.onPositionUpdate(statusInfo.trackDuration, statusInfo.relTime);
                                    if (!TextUtils.isEmpty(getStatusInfo.result.status)) {
                                        BDLinkSourceImpl.this.removeQueryMessage();
                                        BDLinkSourceImpl.this.sendQueryMessageDelay();
                                    }
                                    if (getStatusInfo.result.dramaBeans != null) {
                                        BDLinkSourceImpl bDLinkSourceImpl4 = BDLinkSourceImpl.this;
                                        bDLinkSourceImpl4.playerListener.onDramaList(bDLinkSourceImpl4.bdLinkServiceInfo2ServiceInfo(bDLinkServiceInfo), getStatusInfo.result.dramaBeans);
                                    }
                                    if (!TextUtils.isEmpty(getStatusInfo.result.dramaId)) {
                                        BDLinkSourceImpl bDLinkSourceImpl5 = BDLinkSourceImpl.this;
                                        bDLinkSourceImpl5.playerListener.onDramaId(bDLinkSourceImpl5.bdLinkServiceInfo2ServiceInfo(bDLinkServiceInfo), getStatusInfo.result.dramaId);
                                    }
                                }
                                String str = getStatusInfo.result.status;
                                if (BDLinkSourceImpl.this.lastStatus == null && TextUtils.equals(str, "STOPPED")) {
                                    BDLinkSourceImpl bDLinkSourceImpl6 = BDLinkSourceImpl.this;
                                    bDLinkSourceImpl6.ignoreStoppedCount++;
                                    CastLogger castLogger2 = bDLinkSourceImpl6.mLogger;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("ignoreStoppedCount is ");
                                    sb2.append(BDLinkSourceImpl.this.ignoreStoppedCount);
                                    castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                                    BDLinkSourceImpl bDLinkSourceImpl7 = BDLinkSourceImpl.this;
                                    if (bDLinkSourceImpl7.ignoreStoppedCount >= 10) {
                                        bDLinkSourceImpl7.ignoreStoppedCount = 0;
                                        bDLinkSourceImpl7.removeQueryMessage();
                                        BDLinkSourceImpl.this.playerListener.onStop();
                                        return;
                                    }
                                    return;
                                }
                                CastLogger castLogger3 = BDLinkSourceImpl.this.mLogger;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("lastStatus:");
                                sb3.append(BDLinkSourceImpl.this.lastStatus);
                                sb3.append(", status:");
                                sb3.append(str);
                                castLogger3.d("BDLinkSourceImpl", StringBuilderCache.release(sb3));
                                if (!TextUtils.equals(BDLinkSourceImpl.this.lastStatus, str)) {
                                    BDLinkSourceImpl.this.lastStatus = str;
                                    if (!TextUtils.isEmpty(str) && BDLinkSourceImpl.this.playerListener != null) {
                                        str.getClass();
                                        switch (str.hashCode()) {
                                            case -1775020766:
                                                if (str.equals("NO_MEDIA_PRESENT")) {
                                                    BDLinkSourceImpl.this.removeQueryMessage();
                                                    BDLinkSourceImpl.this.playerListener.onError(23100003, "BDLink play error no media present");
                                                    break;
                                                }
                                                break;
                                            case -1166336595:
                                                if (str.equals("STOPPED")) {
                                                    BDLinkSourceImpl.this.removeQueryMessage();
                                                    BDLinkSourceImpl.this.playerListener.onStop();
                                                    break;
                                                }
                                                break;
                                            case -953262580:
                                                if (str.equals("PAUSED_PLAYBACK")) {
                                                    BDLinkSourceImpl.this.playerListener.onPause();
                                                    break;
                                                }
                                                break;
                                            case 224418830:
                                                if (str.equals("PLAYING")) {
                                                    BDLinkSourceImpl.this.teaEventTrack.trackSourceBDLinkPlayTrace("notify_play_start");
                                                    BDLinkSourceImpl.this.playerListener.onStart();
                                                    break;
                                                }
                                                break;
                                            case 1383663147:
                                                if (str.equals("COMPLETED")) {
                                                    BDLinkSourceImpl.this.removeQueryMessage();
                                                    BDLinkSourceImpl.this.playerListener.onCompletion();
                                                    break;
                                                }
                                                break;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        BDLinkSourceImpl.this.playerListener.onError(23100701, "BDLink query error no response");
                        BDLinkSourceImpl bDLinkSourceImpl8 = BDLinkSourceImpl.this;
                        if (bDLinkSourceImpl8.retryCountForGetStatusInfo < 10) {
                            bDLinkSourceImpl8.removeQueryMessage();
                            BDLinkSourceImpl.this.sendQueryMessageDelay();
                        } else {
                            bDLinkSourceImpl8.teaEventTrack.trackSourceBDLinkPlayTrace("query_failure_status_error");
                        }
                        BDLinkSourceImpl.this.retryCountForGetStatusInfo++;
                        return;
                    }
                    BDLinkSourceImpl.this.playerListener.onError(23100701, "BDLink query error no response");
                    BDLinkSourceImpl bDLinkSourceImpl9 = BDLinkSourceImpl.this;
                    if (bDLinkSourceImpl9.retryCountForGetStatusInfo < 10) {
                        bDLinkSourceImpl9.removeQueryMessage();
                        BDLinkSourceImpl.this.sendQueryMessageDelay();
                    } else {
                        bDLinkSourceImpl9.teaEventTrack.trackSourceBDLinkPlayTrace("query_failure_net_error");
                    }
                    BDLinkSourceImpl.this.retryCountForGetStatusInfo++;
                    return;
                }
                BDLinkSourceImpl.this.teaEventTrack.trackSourceBDLinkPlayTrace("query_info_is_null");
            }
        });
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setSsdpWriteCacheListener(IWriteCacheListener iWriteCacheListener) {
        if (this.mDeviceManager != null) {
            this.mDeviceManager.setSsdpWriteCacheListener(iWriteCacheListener);
        }
    }

    private void sendSuccessResponse(HTTPRequest hTTPRequest) {
        Response response = new Response("success");
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        hTTPResponse.setContent(GsonUtils.toJsonIgnoreException(response));
        hTTPRequest.post(hTTPResponse);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public boolean disConnect(BDLinkServiceInfo bDLinkServiceInfo) {
        this.mLogger.i("BDLinkSourceImpl", "disConnect");
        IConnectListener iConnectListener = this.connectListener;
        if (iConnectListener != null) {
            iConnectListener.onDisconnect(bDLinkServiceInfo, CameraPositionSearchWaitTime.DEFAULT, 400);
            return false;
        }
        return false;
    }

    public boolean isHandleInside(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.getClass();
        if (!str.equals("Track_Drama")) {
            return false;
        }
        return true;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void onDiskCacheFoundService(ServiceInfo serviceInfo) throws JSONException {
        SsdpDeviceManager ssdpDeviceManager;
        if (DLNAOptionUtils.isEnableSsdpSearch(this.mCastContext) && (ssdpDeviceManager = this.mDeviceManager) != null) {
            ssdpDeviceManager.onDiskCacheFoundService(serviceInfo);
        }
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void onSsdpDeviceOffline(ServiceInfo serviceInfo) throws JSONException {
        if (!DLNAOptionUtils.isEnableSsdpSearch(this.mCastContext)) {
            return;
        }
        CastControlPoint castControlPoint = this.mControlPoint;
        if (castControlPoint != null) {
            castControlPoint.onDeviceOffline(serviceInfo);
        }
        SsdpDeviceManager ssdpDeviceManager = this.mDeviceManager;
        if (ssdpDeviceManager != null) {
            ssdpDeviceManager.ensureDeviceRemoved(serviceInfo);
        }
    }

    private void sendSeekCmd(final Seek seek) {
        if (this.serviceInfo != null && this.serviceInfo.ip != null) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (BDLinkSourceImpl.this.serviceInfo != null && BDLinkSourceImpl.this.serviceInfo.ip != null) {
                        HTTPResponse hTTPResponseSendCmd = BDLinkSourceImpl.this.sendCmd(seek, GsonUtils.toJsonIgnoreException(seek));
                        if (BDLinkSourceImpl.this.playerListener != null) {
                            if (hTTPResponseSendCmd != null && hTTPResponseSendCmd.getStatusCode() == 200) {
                                CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("seek http response:");
                                sb.append(hTTPResponseSendCmd.getContentString());
                                castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                                Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponseSendCmd.getContentString(), Response.class);
                                if (response != null && TextUtils.equals(response.status, "success")) {
                                    return;
                                }
                                BDLinkSourceImpl.this.playerListener.onError(23100301, "BDLink seek error no response");
                                return;
                            }
                            BDLinkSourceImpl.this.playerListener.onError(23100301, "BDLink seek error no response");
                            return;
                        }
                        return;
                    }
                    IPlayerListener iPlayerListener = BDLinkSourceImpl.this.playerListener;
                    if (iPlayerListener != null) {
                        iPlayerListener.onError(23100302, "BDLink seek error invalid info");
                    }
                }
            });
            return;
        }
        IPlayerListener iPlayerListener = this.playerListener;
        if (iPlayerListener != null) {
            iPlayerListener.onError(23100302, "BDLink seek error invalid info");
        }
    }

    private void sendSetVolumeCmd(final SetVolume setVolume) {
        if (this.serviceInfo != null && this.serviceInfo.ip != null) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.11
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (BDLinkSourceImpl.this.serviceInfo != null && BDLinkSourceImpl.this.serviceInfo.ip != null) {
                        HTTPResponse hTTPResponseSendCmd = BDLinkSourceImpl.this.sendCmd(setVolume, GsonUtils.toJsonIgnoreException(setVolume));
                        if (BDLinkSourceImpl.this.playerListener != null) {
                            if (hTTPResponseSendCmd != null && hTTPResponseSendCmd.getStatusCode() == 200) {
                                CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("setVolume http response:");
                                sb.append(hTTPResponseSendCmd.getContentString());
                                castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                                Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponseSendCmd.getContentString(), Response.class);
                                if (response == null || !TextUtils.equals(response.status, "success")) {
                                    BDLinkSourceImpl.this.playerListener.onError(23100601, "BDLink set volume error no response");
                                    return;
                                }
                                return;
                            }
                            BDLinkSourceImpl.this.playerListener.onError(23100601, "BDLink set volume error no response");
                            return;
                        }
                        return;
                    }
                    IPlayerListener iPlayerListener = BDLinkSourceImpl.this.playerListener;
                    if (iPlayerListener != null) {
                        iPlayerListener.onError(23100602, "BDLink set volume error invalid info");
                    }
                }
            });
            return;
        }
        IPlayerListener iPlayerListener = this.playerListener;
        if (iPlayerListener != null) {
            iPlayerListener.onError(23100602, "BDLink set volume error invalid info");
        }
    }

    private boolean shouldTrackCmd(Cmd cmd) {
        if (cmd == null) {
            return false;
        }
        String cmd2 = cmd.getCmd();
        if (TextUtils.isEmpty(cmd2)) {
            return false;
        }
        cmd2.getClass();
        if (!cmd2.equals("Play") && !cmd2.equals("GetDeviceInfo")) {
            return false;
        }
        return true;
    }

    public ServiceInfo bdLinkServiceInfo2ServiceInfo(BDLinkServiceInfo bDLinkServiceInfo) {
        if (bDLinkServiceInfo != null) {
            ServiceInfo serviceInfo = new ServiceInfo();
            serviceInfo.ip = bDLinkServiceInfo.ip;
            serviceInfo.isSupportPlayList = Utils.isSupportPlayList(bDLinkServiceInfo.version);
            serviceInfo.name = bDLinkServiceInfo.name;
            serviceInfo.data = bDLinkServiceInfo.data;
            serviceInfo.protocols = bDLinkServiceInfo.protocols;
            serviceInfo.port = bDLinkServiceInfo.port;
            serviceInfo.types = bDLinkServiceInfo.types;
            return serviceInfo;
        }
        return null;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void changeDanmakuSetting(final DanmakuBean danmakuBean) {
        this.mLogger.d("BDLinkSourceImpl", "changeDanmakuSetting");
        if (danmakuBean == null) {
            this.mLogger.w("BDLinkSourceImpl", "changeDanmakuSetting fail, danmakuSetting is null.");
            notifyPlayerError(23100802, "BDLink danmaku error invalid info");
        } else {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.22
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (BDLinkSourceImpl.this.serviceInfo != null && BDLinkSourceImpl.this.serviceInfo.ip != null) {
                        Danmaku danmaku = new Danmaku(danmakuBean);
                        HTTPResponse hTTPResponseSendCmd = BDLinkSourceImpl.this.sendCmd(danmaku, GsonUtils.toJsonIgnoreException(danmaku), 15000);
                        if (hTTPResponseSendCmd != null && hTTPResponseSendCmd.getStatusCode() == 200) {
                            CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("changeDanmakuSetting http response:");
                            sb.append(hTTPResponseSendCmd.getContentString());
                            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                            Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponseSendCmd.getContentString(), Response.class);
                            if (response != null) {
                                if (TextUtils.equals(response.status, "success")) {
                                    return;
                                }
                                if (TextUtils.equals(response.status, "listenerIsNull")) {
                                    BDLinkSourceImpl.this.notifyPlayerError(23100803, "BDLink danmaku error sink listener is null");
                                    return;
                                }
                            }
                            BDLinkSourceImpl.this.notifyPlayerError(23100801, "BDLink danmaku error no response");
                            return;
                        }
                        BDLinkSourceImpl.this.notifyPlayerError(23100801, "BDLink danmaku error no response");
                        return;
                    }
                    CastLogger castLogger2 = BDLinkSourceImpl.this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("changeDanmakuSetting fail, serviceInfo is ");
                    sb2.append(BDLinkSourceImpl.this.serviceInfo);
                    castLogger2.w("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                    BDLinkSourceImpl.this.notifyPlayerError(23100802, "BDLink danmaku error invalid info");
                }
            });
        }
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void changeResolution(final Resolution resolution) {
        this.mLogger.d("BDLinkSourceImpl", "changeResolution");
        if (resolution == null) {
            this.mLogger.w("BDLinkSourceImpl", "changeResolution fail, resolution is null.");
            notifyPlayerError(23100902, "BDLink resolution error invalid info");
        } else {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.23
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (BDLinkSourceImpl.this.serviceInfo != null && BDLinkSourceImpl.this.serviceInfo.ip != null) {
                        ChangeResolution changeResolution = new ChangeResolution(resolution);
                        HTTPResponse hTTPResponseSendCmd = BDLinkSourceImpl.this.sendCmd(changeResolution, GsonUtils.toJsonIgnoreException(changeResolution), 15000);
                        if (hTTPResponseSendCmd != null && hTTPResponseSendCmd.getStatusCode() == 200) {
                            CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("changeResolution http response:");
                            sb.append(hTTPResponseSendCmd.getContentString());
                            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                            Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponseSendCmd.getContentString(), Response.class);
                            if (response != null) {
                                if (TextUtils.equals(response.status, "success")) {
                                    return;
                                }
                                if (TextUtils.equals(response.status, "listenerIsNull")) {
                                    BDLinkSourceImpl.this.notifyPlayerError(23100903, "BDLink resolution error sink listener is null");
                                    return;
                                }
                            }
                            BDLinkSourceImpl.this.notifyPlayerError(23100901, "BDLink resolution error no response");
                            return;
                        }
                        BDLinkSourceImpl.this.notifyPlayerError(23100901, "BDLink resolution error no response");
                        return;
                    }
                    CastLogger castLogger2 = BDLinkSourceImpl.this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("changeResolution fail, serviceInfo is ");
                    sb2.append(BDLinkSourceImpl.this.serviceInfo);
                    castLogger2.w("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                    BDLinkSourceImpl.this.notifyPlayerError(23100902, "BDLink resolution error invalid info");
                }
            });
        }
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void changeSpeed(final Speed speed) {
        this.mLogger.d("BDLinkSourceImpl", "changeSpeed");
        if (speed == null) {
            this.mLogger.w("BDLinkSourceImpl", "changeSpeed fail, speed is null.");
            notifyPlayerError(23101002, "BDLink speed error invalid info");
        } else {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.24
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (BDLinkSourceImpl.this.serviceInfo != null && BDLinkSourceImpl.this.serviceInfo.ip != null) {
                        SpeedV2 speedV2 = new SpeedV2(speed);
                        HTTPResponse hTTPResponseSendCmd = BDLinkSourceImpl.this.sendCmd(speedV2, GsonUtils.toJsonIgnoreException(speedV2), 15000);
                        if (hTTPResponseSendCmd != null && hTTPResponseSendCmd.getStatusCode() == 200) {
                            CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("changeResolution http response:");
                            sb.append(hTTPResponseSendCmd.getContentString());
                            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                            Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponseSendCmd.getContentString(), Response.class);
                            if (response != null) {
                                if (TextUtils.equals(response.status, "success")) {
                                    return;
                                }
                                if (TextUtils.equals(response.status, "listenerIsNull")) {
                                    BDLinkSourceImpl.this.notifyPlayerError(23101003, "BDLink speed error sink listener is null");
                                    return;
                                }
                            }
                            BDLinkSourceImpl.this.notifyPlayerError(23101001, "BDLink speed error no response");
                            return;
                        }
                        BDLinkSourceImpl.this.notifyPlayerError(23101001, "BDLink speed error no response");
                        return;
                    }
                    CastLogger castLogger2 = BDLinkSourceImpl.this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("changeSpeed fail, serviceInfo is ");
                    sb2.append(BDLinkSourceImpl.this.serviceInfo);
                    castLogger2.w("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                    BDLinkSourceImpl.this.notifyPlayerError(23101002, "BDLink speed error invalid info");
                }
            });
        }
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void connect(final BDLinkServiceInfo bDLinkServiceInfo) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connect(), serviceInfo:");
        sb.append(bDLinkServiceInfo);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        this.serviceInfo = bDLinkServiceInfo;
        getDeviceInfo(bDLinkServiceInfo.ip, bDLinkServiceInfo.port, new DeviceInfoListener() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.19
            @Override // com.byted.link.source.impl.BDLinkSourceImpl.DeviceInfoListener
            public void onResult(DeviceInfo deviceInfo) {
                CastLogger castLogger2 = BDLinkSourceImpl.this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("connect(), connectListener.onConnect deviceInfo:");
                sb2.append(deviceInfo);
                castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                IConnectListener iConnectListener = BDLinkSourceImpl.this.connectListener;
                if (iConnectListener != null) {
                    if (deviceInfo == null) {
                        iConnectListener.onDisconnect(bDLinkServiceInfo, 201, 400);
                        return;
                    }
                    BDLinkServiceInfo bDLinkServiceInfo2 = bDLinkServiceInfo;
                    bDLinkServiceInfo2.name = deviceInfo.name;
                    bDLinkServiceInfo2.data = deviceInfo.data;
                    bDLinkServiceInfo2.version = deviceInfo.version;
                    iConnectListener.onConnect(bDLinkServiceInfo2, 0);
                    CastLogger castLogger3 = BDLinkSourceImpl.this.mLogger;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("connect(), connectListener.onConnect serviceInfo:");
                    sb3.append(bDLinkServiceInfo);
                    castLogger3.d("BDLinkSourceImpl", StringBuilderCache.release(sb3));
                }
            }
        });
    }

    public String getCachedCmd(String str) {
        String str2 = this.cmdCacheMap.get(str);
        if (TextUtils.isEmpty(str2)) {
            String strEncode = SecurityUtil.encode(Base64.encodeToString(GsonUtils.toJsonIgnoreException(new Cmd(str)).getBytes(), 2));
            this.cmdCacheMap.put(str, strEncode);
            return strEncode;
        }
        return str2;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void getMediaInfo(final ServiceInfo serviceInfo) {
        this.mLogger.i("BDLinkSourceImpl", "getMediaInfo");
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("serviceInfo: ");
        sb.append(serviceInfo);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        if (serviceInfo != null && serviceInfo.ip != null) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: X.1Bau
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$getMediaInfo$1(serviceInfo);
                }
            });
        } else {
            this.mLogger.w("BDLinkSourceImpl", "serviceInfo is not qualified.");
        }
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void play(PlayerInfo playerInfo) throws JSONException {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play playerInfo:");
        sb.append(playerInfo);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        removeQueryMessage();
        this.status = 110;
        this.retryCountForGetStatusInfo = 0;
        this.currentSpeed = playerInfo.getSpeed();
        this.serviceInfo = playerInfo.getServiceInfo();
        if (TextUtils.isEmpty(playerInfo.getUrl())) {
            getNetInfo(playerInfo);
        } else {
            playImpl(playerInfo);
        }
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setPrivateChannel(String str) {
        if (TextUtils.equals(str, this.privateChannel)) {
            return;
        }
        this.privateChannel = str;
        this.mServiceType = String.format("_%s._tcp.", str);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPrivateChannel, privateChannel:");
        sb.append(str);
        sb.append(", mServiceType:");
        sb.append(this.mServiceType);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setVolume(int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVolume volume:");
        sb.append(i);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        SetVolume setVolume = new SetVolume();
        setVolume.volume = i;
        sendSetVolumeCmd(setVolume);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void startServer(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startServer serviceName is ");
        sb.append(str);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        this.deviceName = str;
        startServer();
    }

    private boolean isInsideMessage(com.byted.link.source.bean.Message message) {
        if (!message.handleInside) {
            return false;
        }
        try {
            DramaInfo dramaInfo = (DramaInfo) GsonUtils.fromJsonIgnoreException(message.message, DramaInfo.class);
            if (dramaInfo != null && this.playerListener != null && dramaInfo.dramaBeans != null && dramaInfo.dramaId != null) {
                ServiceInfo serviceInfo = new ServiceInfo();
                serviceInfo.port = message.port;
                serviceInfo.ip = message.ip;
                serviceInfo.name = message.name;
                serviceInfo.isSupportPlayList = true;
                this.playerListener.onDramaId(serviceInfo, dramaInfo.dramaId);
                this.playerListener.onDramaList(serviceInfo, dramaInfo.dramaBeans);
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getMediaInfo$1(ServiceInfo serviceInfo) {
        HTTPResponse hTTPResponseSendEncryptCmd = sendEncryptCmd(getCachedCmd("GetMediaInfo"), 15000, serviceInfo.ip, serviceInfo.port);
        if (hTTPResponseSendEncryptCmd != null && hTTPResponseSendEncryptCmd.getStatusCode() == 200) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMediaInfo http response:");
            sb.append(hTTPResponseSendEncryptCmd.getContentString());
            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
            MediaInfo mediaInfo = (MediaInfo) GsonUtils.fromJsonIgnoreException(hTTPResponseSendEncryptCmd.getContentString(), MediaInfo.class);
            IMediaInfoListener iMediaInfoListener = this.mediaInfoListener;
            if (iMediaInfoListener != null) {
                this.retryCountForGetStatusInfo = 0;
                if (mediaInfo != null) {
                    mediaInfo.serviceInfo = serviceInfo;
                }
                iMediaInfoListener.onSuccess(mediaInfo);
                return;
            }
            return;
        }
        IMediaInfoListener iMediaInfoListener2 = this.mediaInfoListener;
        if (iMediaInfoListener2 == null) {
            return;
        }
        iMediaInfoListener2.onFail(210012, "not respond");
    }

    private void onLoadingEventForDramaCmd(Cmd cmd) {
        if (cmd != null && this.playerListener != null) {
            String cmd2 = cmd.getCmd();
            cmd2.getClass();
            switch (cmd2.hashCode()) {
                case -1856187144:
                    if (!cmd2.equals("PlayPreDrama")) {
                        return;
                    }
                    break;
                case -1291192338:
                    if (!cmd2.equals("PlayDramaId")) {
                        return;
                    }
                    break;
                case 1740897856:
                    if (!cmd2.equals("PlayNextDrama")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            this.playerListener.onLoading();
        }
    }

    private void playImpl(PlayerInfo playerInfo) throws JSONException {
        String str;
        Play play = new Play();
        play.mediaAlbum = playerInfo.getMediaAlbum();
        play.mediaAlbumUrl = playerInfo.getMediaAlbumUrl();
        play.mediaArtist = playerInfo.getMediaArtist();
        play.mediaTitle = playerInfo.getMediaTitle();
        play.mimeType = playerInfo.getType();
        play.url = playerInfo.getUrl();
        play.aesIV = playerInfo.getAesIV();
        play.aesKey = playerInfo.getAesKey();
        play.bullet = playerInfo.getBullet();
        play.loopMode = playerInfo.getLoopMode();
        play.speed = playerInfo.getSpeed();
        play.startPosition = playerInfo.getStartPosition();
        play.tag = playerInfo.getTag();
        play.localPath = playerInfo.getLocalPath();
        play.header = playerInfo.getHeader();
        if (playerInfo.getServiceInfo() != null) {
            str = playerInfo.getServiceInfo().connectId;
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            str = this.mMonitor.sourceConnectID;
        }
        play.connectID = str;
        sendPlayCmd(play);
    }

    private void startGetStatusInfoForDramaCmd(Cmd cmd) {
        if (cmd != null && !TextUtils.equals(this.lastStatus, "PLAYING") && !TextUtils.equals(this.lastStatus, "PAUSED_PLAYBACK")) {
            String cmd2 = cmd.getCmd();
            cmd2.getClass();
            switch (cmd2.hashCode()) {
                case -1856187144:
                    if (!cmd2.equals("PlayPreDrama")) {
                        return;
                    }
                    break;
                case -1291192338:
                    if (!cmd2.equals("PlayDramaId")) {
                        return;
                    }
                    break;
                case 1740897856:
                    if (!cmd2.equals("PlayNextDrama")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            this.status = 111;
            removeQueryMessage();
            sendQueryMessageDelay();
        }
    }

    public BDLinkSourceImpl(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.teaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.mSourceMonitor = SourceMonitor.getSourceMonitor(castContext);
        BDLinkSourceThread bDLinkSourceThread = new BDLinkSourceThread("BDLinkSource");
        this.bdlinkSourceThread = bDLinkSourceThread;
        ThreadMethodProxy.start(bDLinkSourceThread);
        this.mControlPoint = new CastControlPoint(this.mCastContext);
        this.mDeviceManager = new SsdpDeviceManager(this.mCastContext, this, this.mControlPoint);
    }

    private int checkDefaultPort(int i) throws Throwable {
        ServerSocket serverSocket;
        if (i >= 0 && i <= 65535) {
            ServerSocket serverSocket2 = null;
            try {
                try {
                    serverSocket = new ServerSocket(i);
                } catch (Throwable th) {
                    th = th;
                    if (serverSocket2 != null) {
                    }
                    throw th;
                }
            } catch (IOException e) {
                e = e;
            }
            try {
                int localPort = serverSocket.getLocalPort();
                if (localPort != i) {
                    CastLogger castLogger = this.mLogger;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("check Http server port port:");
                    sb.append(i);
                    sb.append(",local port:");
                    sb.append(localPort);
                    castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                    CastMonitor castMonitor = this.mMonitor;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("check Http server port port:");
                    sb2.append(i);
                    sb2.append(",local port:");
                    sb2.append(localPort);
                    castMonitor.sendSourceEvent("BDLink_Start_Server_Info", StringBuilderCache.release(sb2));
                }
                try {
                    serverSocket.close();
                    return localPort;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return localPort;
                }
            } catch (IOException e3) {
                e = e3;
                serverSocket2 = serverSocket;
                this.mLogger.d("BDLinkSourceImpl", "Couldn't assign port to your service.");
                CastMonitor castMonitor2 = this.mMonitor;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("check Couldn't assign port to your service.e:");
                sb3.append(e.getMessage());
                castMonitor2.sendSourceEvent("BDLink_Start_Server_Info", StringBuilderCache.release(sb3));
                e.printStackTrace();
                if (serverSocket2 != null) {
                    try {
                        serverSocket2.close();
                        return -1;
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        return -1;
                    }
                }
                return -1;
            } catch (Throwable th2) {
                th = th2;
                serverSocket2 = serverSocket;
                try {
                    serverSocket2.close();
                    throw th;
                } catch (IOException e5) {
                    e5.printStackTrace();
                    throw th;
                }
            }
        }
        CastMonitor castMonitor3 = this.mMonitor;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("port range error port:");
        sb4.append(i);
        castMonitor3.sendSourceEvent("BDLink_Start_Server_Info", StringBuilderCache.release(sb4));
        return -1;
    }

    private void getNetInfo(PlayerInfo playerInfo) throws JSONException {
        List<String> localIpAddr = NetworkUtil.getLocalIpAddr(this.mCastContext);
        if (localIpAddr != null && localIpAddr.size() != 0) {
            String connectionIP = Utils.getConnectionIP(playerInfo.getServiceInfo().ip, this.mCastContext);
            if (!TextUtils.isEmpty(connectionIP)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("http://");
                sb.append(connectionIP);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(this.mCastContext.getHttpPort());
                sb.append(playerInfo.getLocalPath());
                String strRelease = StringBuilderCache.release(sb);
                CastLogger castLogger = this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("local url:");
                sb2.append(strRelease);
                castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                playerInfo.setUrl(strRelease);
                playImpl(playerInfo);
                this.playerInfo = playerInfo;
                this.playContent = "";
            }
        }
    }

    private void sendPlayCmd(final Play play) throws JSONException {
        final String str;
        String string;
        String strRelease;
        this.lastStatus = null;
        this.ignoreStoppedCount = 0;
        if (play != null) {
            str = play.connectID;
        } else {
            str = "";
        }
        if (this.serviceInfo != null && this.serviceInfo.ip != null) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play bean:");
            sb.append(play);
            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
            final String jsonIgnoreException = GsonUtils.toJsonIgnoreException(play);
            CastLogger castLogger2 = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("play content:");
            sb2.append(jsonIgnoreException);
            castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    String strRelease2;
                    String strRelease3 = "";
                    boolean z = false;
                    int i = 1;
                    do {
                        HTTPResponse hTTPResponseSendCmd = BDLinkSourceImpl.this.sendCmd(play, jsonIgnoreException, 30000);
                        if (hTTPResponseSendCmd == null) {
                            strRelease2 = "http response is null";
                        } else if (hTTPResponseSendCmd.getStatusCode() == 200) {
                            CastLogger castLogger3 = BDLinkSourceImpl.this.mLogger;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("play http response:");
                            sb3.append(hTTPResponseSendCmd.getContentString());
                            castLogger3.d("BDLinkSourceImpl", StringBuilderCache.release(sb3));
                            Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponseSendCmd.getContentString(), Response.class);
                            if (response != null && TextUtils.equals(response.status, "success")) {
                                BDLinkSourceImpl.this.playSuccess(play.mimeType, i, strRelease3, str);
                                return;
                            }
                            strRelease2 = "response data is null or response status is not success";
                        } else {
                            if (hTTPResponseSendCmd.getStatusCode() == 502) {
                                z = true;
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("http status code : ");
                            sb4.append(hTTPResponseSendCmd.getStatusCode());
                            strRelease2 = StringBuilderCache.release(sb4);
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease3);
                        sb5.append("Failed round ");
                        sb5.append(i);
                        sb5.append(" : ");
                        sb5.append(strRelease2);
                        sb5.append("\n");
                        strRelease3 = StringBuilderCache.release(sb5);
                        BDLinkSourceImpl.this.mLogger.d("BDLinkSourceImpl", strRelease2);
                        i++;
                        if (i > 2) {
                            break;
                        }
                    } while (!z);
                    BDLinkSourceImpl.this.playFailure(i - 1, strRelease3, str);
                }
            });
            return;
        }
        IPlayerListener iPlayerListener = this.playerListener;
        if (iPlayerListener != null) {
            iPlayerListener.onError(210010, 210017);
        }
        IPlayerListener iPlayerListener2 = this.playerListener;
        if (iPlayerListener2 != null) {
            iPlayerListener2.onError(23100002, "BDLink play error invalid info");
        }
        if (this.serviceInfo == null) {
            strRelease = "serviceInfo is null";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("serviceInfo.ip is null");
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo == null) {
                string = this.playContent;
            } else {
                string = playerInfo.toString();
            }
            sb3.append(string);
            strRelease = StringBuilderCache.release(sb3);
        }
        SourceMonitor sourceMonitor = this.mSourceMonitor;
        String bdLinkUrl = PlayerInfoUtils.getBdLinkUrl(play.url);
        sourceMonitor.getClass();
        HashMap map = new HashMap();
        map.put(MiPushMessage.KEY_CONTENT, strRelease);
        HashMap map2 = new HashMap();
        map2.put("url", bdLinkUrl);
        sourceMonitor.LIZIZ.sendSourceEvent("BDLink_Play_Failure", map, map2, str);
    }

    @Override // com.byted.cast.linkcommon.cybergarage.http.HTTPRequestListener
    public void httpRequestRecieved(HTTPRequest hTTPRequest) throws JSONException {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive http request:");
        sb.append(hTTPRequest.getContentString());
        sb.append(", remote address:");
        sb.append(hTTPRequest.getRemoteAddress());
        sb.append(", version:");
        sb.append(hTTPRequest.getIntegerHeaderValue("version"));
        sb.append(", thread:");
        sb.append(ThreadMethodProxy.currentThread());
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        if (hTTPRequest.getIntegerHeaderValue("version") < 1) {
            return;
        }
        String contentString = hTTPRequest.getContentString();
        if (TextUtils.isEmpty(contentString)) {
            return;
        }
        String str = new String(Base64.decode(SecurityUtil.decode(contentString), 2));
        CastLogger castLogger2 = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("receive http body:");
        sb2.append(str);
        castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
        this.sinkIp = hTTPRequest.getRemoteIp();
        com.byted.link.source.bean.Message message = (com.byted.link.source.bean.Message) GsonUtils.fromJsonIgnoreException(str, com.byted.link.source.bean.Message.class);
        if (message == null) {
            return;
        }
        this.mMonitor.sentBDLinkSourceReceiveMessageEvent(message.toString());
        if (this.messageListener != null && !isInsideMessage(message)) {
            String cmd = message.getCmd();
            cmd.getClass();
            if (cmd.equals("Message")) {
                BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
                bDLinkServiceInfo.ip = message.ip;
                bDLinkServiceInfo.port = message.port;
                bDLinkServiceInfo.name = message.name;
                bDLinkServiceInfo.data = message.data;
                sendMessageResponse(hTTPRequest, message.message);
                CastLogger castLogger3 = this.mLogger;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("receive http request: message serviceInfo:");
                sb3.append(bDLinkServiceInfo);
                sb3.append(", message:");
                sb3.append(message.message);
                castLogger3.d("BDLinkSourceImpl", StringBuilderCache.release(sb3));
                this.messageListener.onMessage(bDLinkServiceInfo, message.message);
            }
        }
    }

    public HTTPResponse sendCmd(Cmd cmd, String str) {
        return sendCmd(cmd, str, 15000);
    }

    public void notifyPlayerError(int i, String str) {
        IPlayerListener iPlayerListener = this.playerListener;
        if (iPlayerListener == null) {
            return;
        }
        iPlayerListener.onError(i, str);
    }

    public void setRepeatMode(int i, IResultListener iResultListener) {
        if (iResultListener == null) {
            return;
        }
        sendDramaCmd(new RepeatModeCmd(i), iResultListener);
    }

    private void getNetInfo(final GetNetInfo getNetInfo, final NetInfoListener netInfoListener) {
        if (this.serviceInfo != null && this.serviceInfo.ip != null) {
            final String jsonIgnoreException = GsonUtils.toJsonIgnoreException(getNetInfo);
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.12
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    NetInfo netInfo;
                    NetInfoListener netInfoListener2;
                    HTTPResponse hTTPResponseSendCmd = BDLinkSourceImpl.this.sendCmd(getNetInfo, jsonIgnoreException);
                    if (hTTPResponseSendCmd != null && hTTPResponseSendCmd.getStatusCode() == 200) {
                        CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getNetInfo http response:");
                        sb.append(hTTPResponseSendCmd.getContentString());
                        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                        GetNetInfoResponse getNetInfoResponse = (GetNetInfoResponse) GsonUtils.fromJsonIgnoreException(hTTPResponseSendCmd.getContentString(), GetNetInfoResponse.class);
                        if (getNetInfoResponse != null && TextUtils.equals(getNetInfoResponse.status, "success") && (netInfo = getNetInfoResponse.result) != null && (netInfoListener2 = netInfoListener) != null) {
                            netInfoListener2.onResult(netInfo);
                            return;
                        } else {
                            netInfoListener.onResult(null);
                            return;
                        }
                    }
                    netInfoListener.onResult(null);
                }
            });
        }
    }

    public void getSinkDeviceInfo(final ServiceInfo serviceInfo, final ISinkDeviceInfoListener iSinkDeviceInfoListener) {
        final SwapDeviceInfo swapDeviceInfo = new SwapDeviceInfo();
        swapDeviceInfo.deviceInfo = ContextManager.getDeviceInfoManager(this.mCastContext).getLocalDeviceInfo();
        Dispatcher.getInstance().enqueue(new Runnable() { // from class: X.1Bap
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.lambda$getSinkDeviceInfo$5(swapDeviceInfo, serviceInfo, iSinkDeviceInfoListener);
            }
        });
    }

    private void sendMessageResponse(HTTPRequest hTTPRequest, String str) {
        String strRelease = "";
        if (this.messageListener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this.messageListener.onMessageSync(str));
            strRelease = StringBuilderCache.release(sb);
        }
        GetMessage getMessage = new GetMessage();
        getMessage.status = "success";
        getMessage.message = strRelease;
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        hTTPResponse.setContent(GsonUtils.toJsonIgnoreException(getMessage));
        hTTPRequest.post(hTTPResponse);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void playDramaId(String str, IResultListener iResultListener) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayDramaId, dramaId: ");
        sb.append(str);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        prepareForGetStatusInfo();
        PlayDramaId playDramaId = new PlayDramaId();
        playDramaId.dramaId = str;
        sendDramaCmd(playDramaId, null);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void seekTo(long j, int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekTo progress:");
        sb.append(j);
        sb.append(", tag:");
        sb.append(i);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        Seek seek = new Seek();
        seek.position = j;
        seek.tag = i;
        sendSeekCmd(seek);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void unregister(BDLinkServiceInfo bDLinkServiceInfo, IRegisterResultListener iRegisterResultListener) throws JSONException {
        if (bDLinkServiceInfo != null && bDLinkServiceInfo.ip != null) {
            for (String str : NetworkUtil.getLocalIpAddr(this.mCastContext)) {
                Unregister unregister = new Unregister();
                unregister.ip = str;
                unregister.port = getHTTPPort();
                unregister.name = this.deviceName;
                this.mMonitor.sentBDLinkUnregisterEvent(unregister.toString(), bDLinkServiceInfo.toString());
                unregister(unregister, bDLinkServiceInfo, iRegisterResultListener);
            }
        }
    }

    private void sendDramaCmd(final Cmd cmd, final IResultListener iResultListener) {
        if (this.serviceInfo != null && this.serviceInfo.ip != null) {
            onLoadingEventForDramaCmd(cmd);
            final String jsonIgnoreException = GsonUtils.toJsonIgnoreException(cmd);
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cmd.getCmd());
            sb.append(", json content is: ");
            sb.append(jsonIgnoreException);
            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
            this.singleThreadExecutor.execute(new Runnable() { // from class: X.1Bat
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.lambda$sendDramaCmd$0(cmd, jsonIgnoreException, iResultListener);
                }
            });
            return;
        }
        Pair<Integer, String> dramaCmdErrorInfo = DramaUtils.getDramaCmdErrorInfo(this.mCastContext, cmd, 2);
        if (dramaCmdErrorInfo != null) {
            notifyPlayerError(((Integer) dramaCmdErrorInfo.first).intValue(), (String) dramaCmdErrorInfo.second);
            if (iResultListener != null) {
                iResultListener.onFail(((Integer) dramaCmdErrorInfo.first).intValue(), (String) dramaCmdErrorInfo.second);
            }
        }
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void init(Context context, Config config) {
        boolean z;
        this.context = context;
        if (config != null) {
            this.debug = config.isEnableDebug();
            String serviceName = config.getServiceName();
            if (!TextUtils.isEmpty(serviceName)) {
                this.deviceName = serviceName;
            }
            String privateChannel = config.getPrivateChannel();
            if (!TextUtils.isEmpty(privateChannel)) {
                setPrivateChannel(privateChannel);
            }
            if (!TextUtils.isEmpty(config.getLocalProtocols()) && config.getLocalProtocols().contains("BDLink")) {
                z = true;
            } else {
                z = false;
            }
            this.mEnableBDLink = z;
        }
        this.mNetworkMonitor = new NetworkMonitor(this.mCastContext, 1, new NetworkMonitor.INetworkChangeListener() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.1
            @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
            public void onLost(NetworkUtil.NetworkType networkType) {
                BDLinkSourceImpl.this.mLogger.d("BDLinkSourceImpl", "mNetworkMonitor onLost");
            }

            @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
            public void onAvailable(NetworkUtil.NetworkType networkType, NetworkUtil.NetworkType networkType2) {
                BDLinkSourceImpl.this.mLogger.d("BDLinkSourceImpl", "mNetworkMonitor onAvailable");
                BDLinkSourceImpl.this.restartServer();
            }
        });
        this.mLogger.d("BDLinkSourceImpl", "init startServer");
        restartServer();
        if (this.mNetworkMonitor != null) {
            this.mLogger.d("BDLinkSourceImpl", "mNetworkMonitor start");
            this.mNetworkMonitor.start();
        }
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public DeviceInfo getSinkDeviceInfo(String str, int i) throws JSONException {
        boolean z;
        String str2;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSinkDeviceInfo, ip:");
        sb.append(str);
        sb.append(", port:");
        sb.append(i);
        castLogger.i("BDLinkSourceImpl", StringBuilderCache.release(sb));
        String cachedCmd = getCachedCmd("GetDeviceInfo");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HTTPResponse hTTPResponseSendEncryptCmd = sendEncryptCmd(cachedCmd, 5000, str, i);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (hTTPResponseSendEncryptCmd != null && hTTPResponseSendEncryptCmd.getStatusCode() == 200) {
            z = true;
        } else {
            z = false;
        }
        trackCmdResult("GetDeviceInfo", z, jCurrentTimeMillis2, cachedCmd.length());
        if (!z) {
            return null;
        }
        GetDeviceInfo getDeviceInfo = (GetDeviceInfo) GsonUtils.fromJsonIgnoreException(hTTPResponseSendEncryptCmd.getContentString(), GetDeviceInfo.class);
        CastLogger castLogger2 = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getSinkDeviceInfo, deviceInfo name:");
        String str3 = "getDeviceInfo null";
        if (getDeviceInfo == null) {
            str2 = "getDeviceInfo null";
        } else {
            str2 = getDeviceInfo.result.name;
        }
        sb2.append(str2);
        sb2.append(", status:");
        if (getDeviceInfo != null) {
            str3 = getDeviceInfo.status;
        }
        sb2.append(str3);
        castLogger2.i("BDLinkSourceImpl", StringBuilderCache.release(sb2));
        if (getDeviceInfo == null || !TextUtils.equals(getDeviceInfo.status, "success") || getDeviceInfo.result == null) {
            return null;
        }
        CastLogger castLogger3 = this.mLogger;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getSinkDeviceInfo, privateChannel:");
        sb3.append(this.privateChannel);
        sb3.append(", result.privateChannel:");
        sb3.append(getDeviceInfo.result.privateChannel);
        castLogger3.i("BDLinkSourceImpl", StringBuilderCache.release(sb3));
        if (!TextUtils.isEmpty(this.privateChannel) && !this.privateChannel.equalsIgnoreCase(getDeviceInfo.result.privateChannel)) {
            return null;
        }
        this.mLogger.i("BDLinkSourceImpl", "getSinkDeviceInfo, deviceInfoListener.onResult");
        return getDeviceInfo.result;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public boolean ping(String str, int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send ping request ip:");
        sb.append(str);
        sb.append(", port:");
        sb.append(i);
        castLogger.i("BDLinkSourceImpl", StringBuilderCache.release(sb));
        HTTPRequest hTTPRequest = new HTTPRequest(this.mCastContext);
        hTTPRequest.setMethod("POST");
        hTTPRequest.setTimeout(5000);
        hTTPRequest.setHeader("version", 1);
        hTTPRequest.setHeader("cmd", "ping");
        HTTPResponse hTTPResponsePost = hTTPRequest.post(this.context, "source", str, i);
        if (hTTPResponsePost != null && hTTPResponsePost.getStatusCode() == 200) {
            return true;
        }
        return false;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void register(BDLinkServiceInfo bDLinkServiceInfo, IRegisterResultListener iRegisterResultListener) throws JSONException {
        List<String> localIpAddr;
        String str;
        if (bDLinkServiceInfo != null && bDLinkServiceInfo.ip != null && (localIpAddr = NetworkUtil.getLocalIpAddr(this.mCastContext)) != null && localIpAddr.size() != 0) {
            String strFilterIp = localIpAddr.get(0);
            if (localIpAddr.size() > 1) {
                CastLogger castLogger = this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("local multiple ip before register sink ip:");
                sb.append(this.sinkIp);
                sb.append(",browsed ip:");
                CopyOnWriteArrayList<String> copyOnWriteArrayList = this.browsedIps;
                if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                    str = this.browsedIps.get(0);
                } else {
                    str = "null";
                }
                sb.append(str);
                castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(this.sinkIp)) {
                    strFilterIp = NetworkUtil.filterIp(localIpAddr, this.sinkIp);
                    CastLogger castLogger2 = this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("local multiple ip before register, final ip:");
                    sb2.append(strFilterIp);
                    sb2.append(" by sink ip:");
                    sb2.append(this.sinkIp);
                    castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                } else {
                    CopyOnWriteArrayList<String> copyOnWriteArrayList2 = this.browsedIps;
                    if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0 && !TextUtils.isEmpty(this.browsedIps.get(0))) {
                        strFilterIp = NetworkUtil.filterIp(localIpAddr, this.browsedIps.get(0));
                        CastLogger castLogger3 = this.mLogger;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("local multiple ip before register, final ip:");
                        sb3.append(strFilterIp);
                        sb3.append(" by browsedIps ip:");
                        sb3.append(this.browsedIps.get(0));
                        castLogger3.d("BDLinkSourceImpl", StringBuilderCache.release(sb3));
                    }
                }
            }
            Register register = new Register();
            register.ip = strFilterIp;
            register.port = getHTTPPort();
            register.name = this.deviceName;
            this.mMonitor.sentBDLinkRegisterEvent(register.toString(), bDLinkServiceInfo.toString());
            register(register, bDLinkServiceInfo, iRegisterResultListener);
        }
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public String sendSync(BDLinkServiceInfo bDLinkServiceInfo, String str) throws JSONException {
        int statusCode;
        String str2;
        if (bDLinkServiceInfo != null && !TextUtils.isEmpty(bDLinkServiceInfo.ip) && bDLinkServiceInfo.port >= 0) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendSync BDLinkServiceInfo:");
            sb.append(bDLinkServiceInfo);
            sb.append(", message:");
            sb.append(str);
            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
            com.byted.link.source.bean.Message message = new com.byted.link.source.bean.Message("Message");
            List<String> localIpAddr = NetworkUtil.getLocalIpAddr(this.mCastContext);
            if (localIpAddr != null && localIpAddr.size() >= 1) {
                String strFilterIp = localIpAddr.get(0);
                if (localIpAddr.size() > 1) {
                    CastLogger castLogger2 = this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("local multiple ip before sendSync message sink ip:");
                    sb2.append(this.sinkIp);
                    sb2.append(",browsed ip:");
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = this.browsedIps;
                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                        str2 = this.browsedIps.get(0);
                    } else {
                        str2 = "null";
                    }
                    sb2.append(str2);
                    castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                    if (!TextUtils.isEmpty(this.sinkIp)) {
                        strFilterIp = NetworkUtil.filterIp(localIpAddr, this.sinkIp);
                        CastLogger castLogger3 = this.mLogger;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("local multiple ip before sendSync message, final ip:");
                        sb3.append(strFilterIp);
                        sb3.append(" by sink ip:");
                        sb3.append(this.sinkIp);
                        castLogger3.d("BDLinkSourceImpl", StringBuilderCache.release(sb3));
                    } else {
                        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = this.browsedIps;
                        if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0 && !TextUtils.isEmpty(this.browsedIps.get(0))) {
                            strFilterIp = NetworkUtil.filterIp(localIpAddr, this.browsedIps.get(0));
                            CastLogger castLogger4 = this.mLogger;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("local multiple ip before sendSync message, final ip:");
                            sb4.append(strFilterIp);
                            sb4.append(" by browsedIps ip:");
                            sb4.append(this.browsedIps.get(0));
                            castLogger4.d("BDLinkSourceImpl", StringBuilderCache.release(sb4));
                        }
                    }
                }
                message.ip = strFilterIp;
                message.port = getHTTPPort();
                message.message = str;
                String jsonIgnoreException = GsonUtils.toJsonIgnoreException(message);
                this.mMonitor.sentBDLinkSourceSendMessageEvent(bDLinkServiceInfo.toString(), str);
                HTTPResponse hTTPResponseSendMessage = sendMessage(jsonIgnoreException, 5000, bDLinkServiceInfo.ip, bDLinkServiceInfo.port);
                if (hTTPResponseSendMessage != null) {
                    if (hTTPResponseSendMessage.getStatusCode() == 200) {
                        CastLogger castLogger5 = this.mLogger;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("sendSync http response:");
                        sb5.append(hTTPResponseSendMessage.getContentString());
                        castLogger5.d("BDLinkSourceImpl", StringBuilderCache.release(sb5));
                        this.mMonitor.sentBDLinkSourceSendSuccessMessageEvent(bDLinkServiceInfo.toString(), str);
                        this.teaEventTrack.trackBDLinkSourceSendMessageEvent("success", bDLinkServiceInfo.toString(), str, "", "");
                        GetMessageResponse getMessageResponse = (GetMessageResponse) GsonUtils.fromJsonIgnoreException(hTTPResponseSendMessage.getContentString(), GetMessageResponse.class);
                        if (getMessageResponse != null && TextUtils.equals(getMessageResponse.status, "success")) {
                            return getMessageResponse.message;
                        }
                        return "";
                    }
                    statusCode = hTTPResponseSendMessage.getStatusCode();
                } else {
                    statusCode = -1;
                }
                TeaEventTrack teaEventTrack = this.teaEventTrack;
                String string = bDLinkServiceInfo.toString();
                String strValueOf = String.valueOf(23111002);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("bdlink http error, status code is ");
                sb6.append(statusCode);
                teaEventTrack.trackBDLinkSourceSendMessageEvent("failure", string, str, strValueOf, StringBuilderCache.release(sb6));
                this.mMonitor.sentBDLinkSourceSendFailureMessageEvent(statusCode, bDLinkServiceInfo.toString(), str);
                return "";
            }
        }
        return null;
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void play(BDLinkServiceInfo bDLinkServiceInfo, Uri uri, int i) {
        this.serviceInfo = bDLinkServiceInfo;
        throw new UnsupportedOperationException();
    }

    private void getDeviceInfo(final String str, final int i, final DeviceInfoListener deviceInfoListener) {
        if (deviceInfoListener == null) {
            return;
        }
        Dispatcher.getInstance().enqueue(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.14
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:33:0x00dc  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 247
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.byted.link.source.impl.BDLinkSourceImpl.AnonymousClass14.run():void");
            }
        });
    }

    public void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener) {
        if (dramaBeanArr != null && dramaBeanArr.length != 0 && iResultListener != null) {
            sendDramaCmd(new AddDramaList(dramaBeanArr, str), iResultListener);
        }
    }

    private void playImpl(String str, int i, String str2) throws JSONException {
        Play play = new Play();
        play.mimeType = i;
        play.url = str;
        play.speed = 1.0f;
        play.connectID = str2;
        sendPlayCmd(play);
    }

    private void register(final Register register, final BDLinkServiceInfo bDLinkServiceInfo, final IRegisterResultListener iRegisterResultListener) {
        final String jsonIgnoreException = GsonUtils.toJsonIgnoreException(register);
        this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                HTTPRequest hTTPRequest = new HTTPRequest(BDLinkSourceImpl.this.mCastContext);
                hTTPRequest.setMethod("POST");
                hTTPRequest.setTimeout(15000);
                hTTPRequest.setHeader("version", 1);
                String strEncodeToString = Base64.encodeToString(jsonIgnoreException.getBytes(), 2);
                String strEncode = SecurityUtil.encode(strEncodeToString);
                hTTPRequest.setContent(strEncode);
                CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send http request ip:");
                sb.append(bDLinkServiceInfo.ip);
                sb.append(", port:");
                sb.append(bDLinkServiceInfo.port);
                sb.append(", content:");
                sb.append(jsonIgnoreException);
                sb.append(", base64:");
                sb.append(strEncodeToString);
                sb.append(", encryptContent:");
                sb.append(strEncode);
                castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                Context context = BDLinkSourceImpl.this.context;
                BDLinkServiceInfo bDLinkServiceInfo2 = bDLinkServiceInfo;
                HTTPResponse hTTPResponsePost = hTTPRequest.post(context, "source", bDLinkServiceInfo2.ip, bDLinkServiceInfo2.port);
                if (hTTPResponsePost != null) {
                    if (hTTPResponsePost.getStatusCode() == 200) {
                        CastLogger castLogger2 = BDLinkSourceImpl.this.mLogger;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("register http response:");
                        sb2.append(hTTPResponsePost.getContentString());
                        castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                        Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponsePost.getContentString(), Response.class);
                        if (response != null && TextUtils.equals(response.status, "success")) {
                            IRegisterResultListener iRegisterResultListener2 = iRegisterResultListener;
                            if (iRegisterResultListener2 != null) {
                                iRegisterResultListener2.onSuccess(register.ip);
                            }
                            BDLinkSourceImpl.this.mMonitor.sentBDLinkRegisterSuccessEvent(register.toString(), bDLinkServiceInfo.toString());
                            return;
                        }
                        IRegisterResultListener iRegisterResultListener3 = iRegisterResultListener;
                        if (iRegisterResultListener3 != null) {
                            iRegisterResultListener3.onFailure(register.ip, hTTPResponsePost.getStatusCode(), "register error not response");
                        }
                        BDLinkSourceImpl.this.mMonitor.sentBDLinkRegisterFailureEvent(hTTPResponsePost.getStatusCode(), register.toString(), bDLinkServiceInfo.toString());
                        return;
                    }
                    IRegisterResultListener iRegisterResultListener4 = iRegisterResultListener;
                    if (iRegisterResultListener4 != null) {
                        iRegisterResultListener4.onFailure(register.ip, hTTPResponsePost.getStatusCode(), "register error not response");
                    }
                    BDLinkSourceImpl.this.mMonitor.sentBDLinkRegisterFailureEvent(hTTPResponsePost.getStatusCode(), register.toString(), bDLinkServiceInfo.toString());
                    return;
                }
                IRegisterResultListener iRegisterResultListener5 = iRegisterResultListener;
                if (iRegisterResultListener5 != null) {
                    iRegisterResultListener5.onFailure(register.ip, -1, "register error not response");
                }
                throw new NullPointerException("getStatusCode");
            }
        });
    }

    private void unregister(final Unregister unregister, final BDLinkServiceInfo bDLinkServiceInfo, final IRegisterResultListener iRegisterResultListener) {
        final String jsonIgnoreException = GsonUtils.toJsonIgnoreException(unregister);
        this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                HTTPRequest hTTPRequest = new HTTPRequest(BDLinkSourceImpl.this.mCastContext);
                hTTPRequest.setMethod("POST");
                hTTPRequest.setTimeout(15000);
                hTTPRequest.setHeader("version", 1);
                String strEncodeToString = Base64.encodeToString(jsonIgnoreException.getBytes(), 2);
                String strEncode = SecurityUtil.encode(strEncodeToString);
                hTTPRequest.setContent(strEncode);
                CastLogger castLogger = BDLinkSourceImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send http request ip:");
                sb.append(bDLinkServiceInfo.ip);
                sb.append(", port:");
                sb.append(bDLinkServiceInfo.port);
                sb.append(", content:");
                sb.append(jsonIgnoreException);
                sb.append(", base64:");
                sb.append(strEncodeToString);
                sb.append(", encryptContent:");
                sb.append(strEncode);
                castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
                Context context = BDLinkSourceImpl.this.context;
                BDLinkServiceInfo bDLinkServiceInfo2 = bDLinkServiceInfo;
                HTTPResponse hTTPResponsePost = hTTPRequest.post(context, "source", bDLinkServiceInfo2.ip, bDLinkServiceInfo2.port);
                if (hTTPResponsePost != null) {
                    if (hTTPResponsePost.getStatusCode() == 200) {
                        CastLogger castLogger2 = BDLinkSourceImpl.this.mLogger;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("unregister http response:");
                        sb2.append(hTTPResponsePost.getContentString());
                        castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                        Response response = (Response) GsonUtils.fromJsonIgnoreException(hTTPResponsePost.getContentString(), Response.class);
                        if (response != null && TextUtils.equals(response.status, "success")) {
                            IRegisterResultListener iRegisterResultListener2 = iRegisterResultListener;
                            if (iRegisterResultListener2 != null) {
                                iRegisterResultListener2.onSuccess(unregister.ip);
                            }
                            BDLinkSourceImpl.this.mMonitor.sentBDLinkUnregisterSuccessEvent(unregister.toString(), bDLinkServiceInfo.toString());
                            return;
                        }
                        BDLinkSourceImpl.this.mMonitor.sentBDLinkUnregisterFailureEvent(hTTPResponsePost.getStatusCode(), unregister.toString(), bDLinkServiceInfo.toString());
                        IRegisterResultListener iRegisterResultListener3 = iRegisterResultListener;
                        if (iRegisterResultListener3 == null) {
                            return;
                        }
                        iRegisterResultListener3.onFailure(unregister.ip, hTTPResponsePost.getStatusCode(), "register error not response");
                        return;
                    }
                    BDLinkSourceImpl.this.mMonitor.sentBDLinkUnregisterFailureEvent(hTTPResponsePost.getStatusCode(), unregister.toString(), bDLinkServiceInfo.toString());
                    IRegisterResultListener iRegisterResultListener4 = iRegisterResultListener;
                    if (iRegisterResultListener4 == null) {
                        return;
                    }
                    iRegisterResultListener4.onFailure(unregister.ip, hTTPResponsePost.getStatusCode(), "register error not response");
                    return;
                }
                throw new NullPointerException("getStatusCode");
            }
        });
    }

    public HTTPResponse sendCmd(Cmd cmd, String str, int i) {
        return sendCmd(cmd, str, i, this.serviceInfo.ip, this.serviceInfo.port);
    }

    private void getNetInfo(String str, int i, String str2) throws JSONException {
        List<String> localIpAddr = NetworkUtil.getLocalIpAddr(this.mCastContext);
        if (localIpAddr != null && localIpAddr.size() != 0) {
            String connectionIP = Utils.getConnectionIP(this.serviceInfo.ip, this.mCastContext);
            if (!TextUtils.isEmpty(connectionIP)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("http://");
                sb.append(connectionIP);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(this.mCastContext.getHttpPort());
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                CastLogger castLogger = this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("local url:");
                sb2.append(strRelease);
                castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                playImpl(strRelease, i, str2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getSinkDeviceInfo$5(SwapDeviceInfo swapDeviceInfo, final ServiceInfo serviceInfo, final ISinkDeviceInfoListener iSinkDeviceInfoListener) throws JSONException {
        HTTPResponse hTTPResponseSendCmd = sendCmd(swapDeviceInfo, GsonUtils.toJsonIgnoreException(swapDeviceInfo), 5000, serviceInfo.ip, serviceInfo.port);
        if (hTTPResponseSendCmd != null && hTTPResponseSendCmd.isSuccessful()) {
            final SinkDeviceInfo sinkDeviceInfo = (SinkDeviceInfo) GsonUtils.fromJsonIgnoreException(hTTPResponseSendCmd.getContentString(), SinkDeviceInfo.class);
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSinkDeviceInfo sinkDeviceInfo:");
            sb.append(sinkDeviceInfo);
            castLogger.i("BDLinkSourceImpl", StringBuilderCache.release(sb));
            if (sinkDeviceInfo != null) {
                ContextManager.getDeviceInfoManager(this.mCastContext).saveSinkDeviceInfo(sinkDeviceInfo);
                if (iSinkDeviceInfoListener != null) {
                    Dispatcher.getInstance().runOnMainThread(new Runnable() { // from class: X.1Baq
                        @Override // java.lang.Runnable
                        public final void run() {
                            iSinkDeviceInfoListener.onSuccess(sinkDeviceInfo);
                        }
                    });
                    return;
                }
                return;
            }
            Dispatcher.getInstance().runOnMainThread(new Runnable() { // from class: X.1Bar
                @Override // java.lang.Runnable
                public final void run() {
                    iSinkDeviceInfoListener.onError(serviceInfo, 17020001, "Unsupported Device");
                }
            });
            return;
        }
        Dispatcher.getInstance().runOnMainThread(new Runnable() { // from class: X.1Bas
            @Override // java.lang.Runnable
            public final void run() {
                iSinkDeviceInfoListener.onError(serviceInfo, 17020002, "Network Communication Error");
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byted.link.source.impl.IBDLinkSource
    public int detect(ServiceInfo serviceInfo, int i, int i2) {
        boolean z;
        if (serviceInfo == null || TextUtils.isEmpty(serviceInfo.ip)) {
            return 1;
        }
        if (serviceInfo.isSupportPing()) {
            boolean zPing = ping(serviceInfo.ip, serviceInfo.port, i, i2);
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ping detect is ");
            sb.append(zPing);
            castLogger.i("BDLinkSourceImpl", StringBuilderCache.release(sb));
            return !zPing ? 1 : 0;
        }
        if (getDeviceInfo(serviceInfo.ip, serviceInfo.port, i, i2) != null) {
            z = 1;
        } else {
            z = 0;
        }
        CastLogger castLogger2 = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getDeviceInfo detect is ");
        sb2.append(z);
        castLogger2.i("BDLinkSourceImpl", StringBuilderCache.release(sb2));
        return !z;
    }

    public void playFailure(int i, String str, String str2) throws JSONException {
        String string;
        IPlayerListener iPlayerListener = this.playerListener;
        if (iPlayerListener != null) {
            iPlayerListener.onError(210010, 210012);
        }
        IPlayerListener iPlayerListener2 = this.playerListener;
        if (iPlayerListener2 != null) {
            iPlayerListener2.onError(23100001, "BDLink play error no response");
        }
        StringBuilder sb = StringBuilderCache.get();
        PlayerInfo playerInfo = this.playerInfo;
        if (playerInfo == null) {
            string = this.playContent;
        } else {
            string = playerInfo.toString();
        }
        sb.append(string);
        sb.append("\nfailed after ");
        sb.append(i);
        sb.append(" tries : ");
        sb.append(str);
        this.mMonitor.sendSourceEvent("BDLink_Play_Failure", StringBuilderCache.release(sb), str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void lambda$sendDramaCmd$0(com.byted.link.source.bean.Cmd r9, java.lang.String r10, com.byted.cast.common.api.IResultListener r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.link.source.impl.BDLinkSourceImpl.lambda$sendDramaCmd$0(com.byted.link.source.bean.Cmd, java.lang.String, com.byted.cast.common.api.IResultListener):void");
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void getMsg(final BDLinkServiceInfo bDLinkServiceInfo, final String str, final ISendResultListener iSendResultListener) throws JSONException {
        String str2;
        if (bDLinkServiceInfo != null && !TextUtils.isEmpty(bDLinkServiceInfo.ip) && bDLinkServiceInfo.port >= 0) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendSync BDLinkServiceInfo:");
            sb.append(bDLinkServiceInfo);
            sb.append(", message:");
            sb.append(str);
            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
            com.byted.link.source.bean.Message message = new com.byted.link.source.bean.Message("Message");
            List<String> localIpAddr = NetworkUtil.getLocalIpAddr(this.mCastContext);
            if (localIpAddr != null && localIpAddr.size() >= 1) {
                String strFilterIp = localIpAddr.get(0);
                if (localIpAddr.size() > 1) {
                    CastLogger castLogger2 = this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("local multiple ip before sendSync message sink ip:");
                    sb2.append(this.sinkIp);
                    sb2.append(",browsed ip:");
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = this.browsedIps;
                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                        str2 = this.browsedIps.get(0);
                    } else {
                        str2 = "null";
                    }
                    sb2.append(str2);
                    castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                    if (!TextUtils.isEmpty(this.sinkIp)) {
                        strFilterIp = NetworkUtil.filterIp(localIpAddr, this.sinkIp);
                        CastLogger castLogger3 = this.mLogger;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("local multiple ip before sendSync message, final ip:");
                        sb3.append(strFilterIp);
                        sb3.append(" by sink ip:");
                        sb3.append(this.sinkIp);
                        castLogger3.d("BDLinkSourceImpl", StringBuilderCache.release(sb3));
                    } else {
                        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = this.browsedIps;
                        if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0 && !TextUtils.isEmpty(this.browsedIps.get(0))) {
                            strFilterIp = NetworkUtil.filterIp(localIpAddr, this.browsedIps.get(0));
                            CastLogger castLogger4 = this.mLogger;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("local multiple ip before sendSync message, final ip:");
                            sb4.append(strFilterIp);
                            sb4.append(" by browsedIps ip:");
                            sb4.append(this.browsedIps.get(0));
                            castLogger4.d("BDLinkSourceImpl", StringBuilderCache.release(sb4));
                        }
                    }
                }
                message.ip = strFilterIp;
                message.port = getHTTPPort();
                message.message = str;
                final String jsonIgnoreException = GsonUtils.toJsonIgnoreException(message);
                this.mMonitor.sentBDLinkSourceSendMessageEvent(bDLinkServiceInfo.toString(), str);
                this.sendMessageThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        GetMessageResponse getMessageResponse;
                        BDLinkSourceImpl bDLinkSourceImpl = BDLinkSourceImpl.this;
                        String str3 = jsonIgnoreException;
                        BDLinkServiceInfo bDLinkServiceInfo2 = bDLinkServiceInfo;
                        HTTPResponse hTTPResponseSendMessage = bDLinkSourceImpl.sendMessage(str3, 5000, bDLinkServiceInfo2.ip, bDLinkServiceInfo2.port);
                        if (hTTPResponseSendMessage != null) {
                            if (hTTPResponseSendMessage.getStatusCode() == 200) {
                                CastLogger castLogger5 = BDLinkSourceImpl.this.mLogger;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("getMsg http response:");
                                sb5.append(hTTPResponseSendMessage.getContentString());
                                castLogger5.d("BDLinkSourceImpl", StringBuilderCache.release(sb5));
                                BDLinkSourceImpl.this.mMonitor.sentBDLinkSourceSendSuccessMessageEvent(bDLinkServiceInfo.toString(), str);
                                BDLinkSourceImpl.this.teaEventTrack.trackBDLinkSourceSendMessageEvent("success", bDLinkServiceInfo.toString(), str, "", "");
                                if (iSendResultListener != null && (getMessageResponse = (GetMessageResponse) GsonUtils.fromJsonIgnoreException(hTTPResponseSendMessage.getContentString(), GetMessageResponse.class)) != null && TextUtils.equals(getMessageResponse.status, "success")) {
                                    iSendResultListener.onReceive(getMessageResponse.message);
                                    return;
                                }
                                return;
                            }
                            ISendResultListener iSendResultListener2 = iSendResultListener;
                            if (iSendResultListener2 != null) {
                                ServiceInfo serviceInfoGenerateServiceInfo = com.byted.link.source.utils.Utils.generateServiceInfo(bDLinkServiceInfo);
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("bdlink http error, status code is ");
                                sb6.append(hTTPResponseSendMessage.getStatusCode());
                                iSendResultListener2.onError(serviceInfoGenerateServiceInfo, 23111002, StringBuilderCache.release(sb6));
                            }
                            TeaEventTrack teaEventTrack = BDLinkSourceImpl.this.teaEventTrack;
                            String string = bDLinkServiceInfo.toString();
                            String str4 = str;
                            String strValueOf = String.valueOf(23111002);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("bdlink http error, status code is ");
                            sb7.append(hTTPResponseSendMessage.getStatusCode());
                            teaEventTrack.trackBDLinkSourceSendMessageEvent("failure", string, str4, strValueOf, StringBuilderCache.release(sb7));
                            BDLinkSourceImpl.this.mMonitor.sentBDLinkSourceSendFailureMessageEvent(hTTPResponseSendMessage.getStatusCode(), bDLinkServiceInfo.toString(), str);
                            return;
                        }
                        ISendResultListener iSendResultListener3 = iSendResultListener;
                        if (iSendResultListener3 != null) {
                            iSendResultListener3.onError(com.byted.link.source.utils.Utils.generateServiceInfo(bDLinkServiceInfo), 23111001, "bdlink no response");
                        }
                        BDLinkSourceImpl.this.teaEventTrack.trackBDLinkSourceSendMessageEvent("failure", bDLinkServiceInfo.toString(), str, String.valueOf(23111001), "bdlink no response");
                        BDLinkSourceImpl.this.mMonitor.sentBDLinkSourceSendFailureMessageEvent(23111001, bDLinkServiceInfo.toString(), str);
                    }
                });
            }
        }
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void send(final BDLinkServiceInfo bDLinkServiceInfo, final String str, final ISendResultListener iSendResultListener) throws JSONException {
        String str2;
        if (bDLinkServiceInfo != null && !TextUtils.isEmpty(bDLinkServiceInfo.ip) && bDLinkServiceInfo.port >= 0) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send BDLinkServiceInfo:");
            sb.append(bDLinkServiceInfo);
            sb.append(", message:");
            sb.append(str);
            castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
            com.byted.link.source.bean.Message message = new com.byted.link.source.bean.Message("Message");
            List<String> localIpAddr = NetworkUtil.getLocalIpAddr(this.mCastContext);
            if (localIpAddr != null && localIpAddr.size() >= 1) {
                String strFilterIp = localIpAddr.get(0);
                if (localIpAddr.size() > 1) {
                    CastLogger castLogger2 = this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("local multiple ip before send message sink ip:");
                    sb2.append(this.sinkIp);
                    sb2.append(",browsed ip:");
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = this.browsedIps;
                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                        str2 = this.browsedIps.get(0);
                    } else {
                        str2 = "null";
                    }
                    sb2.append(str2);
                    castLogger2.d("BDLinkSourceImpl", StringBuilderCache.release(sb2));
                    if (!TextUtils.isEmpty(this.sinkIp)) {
                        strFilterIp = NetworkUtil.filterIp(localIpAddr, this.sinkIp);
                        CastLogger castLogger3 = this.mLogger;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("local multiple ip before send message, final ip:");
                        sb3.append(strFilterIp);
                        sb3.append(" by sink ip:");
                        sb3.append(this.sinkIp);
                        castLogger3.d("BDLinkSourceImpl", StringBuilderCache.release(sb3));
                    } else {
                        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = this.browsedIps;
                        if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0 && !TextUtils.isEmpty(this.browsedIps.get(0))) {
                            strFilterIp = NetworkUtil.filterIp(localIpAddr, this.browsedIps.get(0));
                            CastLogger castLogger4 = this.mLogger;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("local multiple ip before send message, final ip:");
                            sb4.append(strFilterIp);
                            sb4.append(" by browsedIps ip:");
                            sb4.append(this.browsedIps.get(0));
                            castLogger4.d("BDLinkSourceImpl", StringBuilderCache.release(sb4));
                        }
                    }
                }
                message.name = this.deviceName;
                message.data = "";
                message.ip = strFilterIp;
                message.port = getHTTPPort();
                message.message = str;
                message.handleInside = isHandleInside(str);
                final String jsonIgnoreException = GsonUtils.toJsonIgnoreException(message);
                this.mMonitor.sentBDLinkSourceSendMessageEvent(bDLinkServiceInfo.toString(), str);
                this.teaEventTrack.trackBDLinkSourceSendMessageEvent("start", bDLinkServiceInfo.toString(), str, "", "");
                this.sendMessageThreadExecutor.execute(new Runnable() { // from class: com.byted.link.source.impl.BDLinkSourceImpl.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        BDLinkSourceImpl bDLinkSourceImpl = BDLinkSourceImpl.this;
                        String str3 = jsonIgnoreException;
                        BDLinkServiceInfo bDLinkServiceInfo2 = bDLinkServiceInfo;
                        HTTPResponse hTTPResponseSendMessage = bDLinkSourceImpl.sendMessage(str3, 5000, bDLinkServiceInfo2.ip, bDLinkServiceInfo2.port);
                        if (hTTPResponseSendMessage != null) {
                            if (hTTPResponseSendMessage.getStatusCode() == 200) {
                                ISendResultListener iSendResultListener2 = iSendResultListener;
                                if (iSendResultListener2 != null) {
                                    iSendResultListener2.onSuccess();
                                }
                                BDLinkSourceImpl.this.mMonitor.sentBDLinkSourceSendSuccessMessageEvent(bDLinkServiceInfo.toString(), str);
                                BDLinkSourceImpl.this.teaEventTrack.trackBDLinkSourceSendMessageEvent("success", bDLinkServiceInfo.toString(), str, "", "");
                                return;
                            }
                            ISendResultListener iSendResultListener3 = iSendResultListener;
                            if (iSendResultListener3 != null) {
                                ServiceInfo serviceInfoGenerateServiceInfo = com.byted.link.source.utils.Utils.generateServiceInfo(bDLinkServiceInfo);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("bdlink http error, status code is ");
                                sb5.append(hTTPResponseSendMessage.getStatusCode());
                                iSendResultListener3.onError(serviceInfoGenerateServiceInfo, 23111002, StringBuilderCache.release(sb5));
                            }
                            BDLinkSourceImpl.this.mMonitor.sentBDLinkSourceSendFailureMessageEvent(hTTPResponseSendMessage.getStatusCode(), bDLinkServiceInfo.toString(), str);
                            TeaEventTrack teaEventTrack = BDLinkSourceImpl.this.teaEventTrack;
                            String string = bDLinkServiceInfo.toString();
                            String str4 = str;
                            String strValueOf = String.valueOf(23111002);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("bdlink http error, status code is ");
                            sb6.append(hTTPResponseSendMessage.getStatusCode());
                            teaEventTrack.trackBDLinkSourceSendMessageEvent("failure", string, str4, strValueOf, StringBuilderCache.release(sb6));
                            return;
                        }
                        ISendResultListener iSendResultListener4 = iSendResultListener;
                        if (iSendResultListener4 != null) {
                            iSendResultListener4.onError(com.byted.link.source.utils.Utils.generateServiceInfo(bDLinkServiceInfo), 23111001, "bdlink no response");
                        }
                        BDLinkSourceImpl.this.mMonitor.sentBDLinkSourceSendFailureMessageEvent(23111001, bDLinkServiceInfo.toString(), str);
                        BDLinkSourceImpl.this.teaEventTrack.trackBDLinkSourceSendMessageEvent("failure", bDLinkServiceInfo.toString(), str, String.valueOf(23111001), "bdlink no response");
                    }
                });
            }
        }
    }

    public void trackCmdResult(String str, boolean z, long j, long j2) throws JSONException {
        String str2;
        HashMap map = new HashMap();
        map.put("cmd_name", str);
        if (z) {
            str2 = "success";
        } else {
            str2 = "failure";
        }
        map.put("cmd_result", str2);
        HashMap map2 = new HashMap();
        map2.put("cmd_rtt", String.valueOf(j));
        map2.put("cmd_payload_length", String.valueOf(j2));
        this.mMonitor.sendSourceEvent("bdlink_cmd_result", map, map2, null);
    }

    private boolean ping(String str, int i, int i2, int i3) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send ping request ip:");
        sb.append(str);
        sb.append(", port:");
        sb.append(i);
        castLogger.i("BDLinkSourceImpl", StringBuilderCache.release(sb));
        HTTPRequest hTTPRequest = new HTTPRequest(this.mCastContext);
        hTTPRequest.setMethod("POST");
        hTTPRequest.setTimeout(i2);
        hTTPRequest.setSoTimeout(i3);
        hTTPRequest.setHeader("version", 1);
        hTTPRequest.setHeader("cmd", "ping");
        HTTPResponse hTTPResponsePost = hTTPRequest.post(this.context, "source", str, i);
        if (hTTPResponsePost != null && hTTPResponsePost.getStatusCode() == 200) {
            return true;
        }
        return false;
    }

    public void playDramaList(BDLinkServiceInfo bDLinkServiceInfo, List<DramaBean> list, String str, IResultListener iResultListener) throws JSONException {
        if (!Utils.isSupportPlayList(bDLinkServiceInfo.version)) {
            this.mLogger.w("BDLinkSourceImpl", "playDramaList denied, because it is not supported.");
        }
        this.serviceInfo = bDLinkServiceInfo;
        SetDramaList setDramaList = new SetDramaList();
        setDramaList.dramaList = CommandUtils.transferDramaListToArray(list);
        sendDramaCmd(setDramaList, null);
        CastMonitor castMonitor = this.mMonitor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDLink play Drama set list:");
        sb.append(Arrays.toString(setDramaList.dramaList));
        castMonitor.sendSourceEvent("bytecast_drama_set_url", StringBuilderCache.release(sb), getDeviceConnectId());
        SourceMonitor sourceMonitor = this.mSourceMonitor;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BDLink play Drama set list:");
        sb2.append(Arrays.toString(setDramaList.dramaList));
        sourceMonitor.LJIIL("BDLink", "set_url", StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(str)) {
            sendDramaCmd(new PlayDramaId(str), null);
        }
    }

    public void playSuccess(int i, int i2, String str, String str2) throws JSONException {
        String string;
        this.status = 111;
        removeQueryMessage();
        if (i < 2) {
            firstSendQueryMessageDelay();
        }
        IPlayerListener iPlayerListener = this.playerListener;
        if (iPlayerListener != null) {
            iPlayerListener.onLoading();
            this.playerListener.onPlayCommandSuccess();
        }
        PlayerInfo playerInfo = this.playerInfo;
        if (playerInfo == null) {
            string = this.playContent;
        } else {
            string = playerInfo.toString();
        }
        if (i2 > 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append("\npreviously has ");
            sb.append(i2 - 1);
            sb.append(" failed tries : \n");
            sb.append(str);
            string = StringBuilderCache.release(sb);
        }
        this.mMonitor.sendSourceEvent("BDLink_Play_Cmd_Success", string, str2);
        this.teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BDLINK_PLAY, new HashMap<String, String>(str2) { // from class: com.byted.link.source.impl.BDLinkSourceImpl.25
            public final /* synthetic */ String val$connectId;

            {
                this.val$connectId = str2;
                put("state", "success");
                put("connect_id", str2);
                put("cast_protocol", "BDLink");
            }
        });
    }

    public HTTPResponse sendEncryptCmd(String str, int i, String str2, int i2) {
        HTTPRequest hTTPRequest = new HTTPRequest(this.mCastContext);
        hTTPRequest.setMethod("POST");
        hTTPRequest.setTimeout(i);
        hTTPRequest.setHeader("version", 1);
        hTTPRequest.setContent(str);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send http request ip:");
        sb.append(str2);
        sb.append(", port:");
        sb.append(i2);
        sb.append(", encryptContent:");
        sb.append(str);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        return hTTPRequest.post(this.context, "source", str2, i2);
    }

    public HTTPResponse sendMessage(String str, int i, String str2, int i2) {
        HTTPRequest hTTPRequest = new HTTPRequest(this.mCastContext);
        hTTPRequest.setMethod("POST");
        hTTPRequest.setTimeout(i);
        hTTPRequest.setHeader("version", 1);
        String strEncodeToString = Base64.encodeToString(str.getBytes(), 2);
        String strEncode = SecurityUtil.encode(strEncodeToString);
        hTTPRequest.setContent(strEncode);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send http request ip:");
        sb.append(str2);
        sb.append(", port:");
        sb.append(i2);
        sb.append(", content:");
        sb.append(str);
        sb.append(", base64:");
        sb.append(strEncodeToString);
        sb.append(", encryptContent:");
        sb.append(strEncode);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        return hTTPRequest.post(this.context, "source", str2, i2);
    }

    private DeviceInfo getDeviceInfo(String str, int i, int i2, int i3) throws JSONException {
        boolean z;
        String str2;
        String cachedCmd = getCachedCmd("GetDeviceInfo");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HTTPResponse hTTPResponseSendEncryptCmd = sendEncryptCmd(cachedCmd, i2, i3, str, i);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (hTTPResponseSendEncryptCmd != null && hTTPResponseSendEncryptCmd.getStatusCode() == 200) {
            z = true;
        } else {
            z = false;
        }
        trackCmdResult("GetDeviceInfo", z, jCurrentTimeMillis2, cachedCmd.length());
        if (!z) {
            return null;
        }
        GetDeviceInfo getDeviceInfo = (GetDeviceInfo) GsonUtils.fromJsonIgnoreException(hTTPResponseSendEncryptCmd.getContentString(), GetDeviceInfo.class);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDeviceInfo, deviceInfo name:");
        String str3 = "getDeviceInfo null";
        if (getDeviceInfo == null) {
            str2 = "getDeviceInfo null";
        } else {
            str2 = getDeviceInfo.result.name;
        }
        sb.append(str2);
        sb.append(", status:");
        if (getDeviceInfo != null) {
            str3 = getDeviceInfo.status;
        }
        sb.append(str3);
        castLogger.i("BDLinkSourceImpl", StringBuilderCache.release(sb));
        if (getDeviceInfo == null || !TextUtils.equals(getDeviceInfo.status, "success") || getDeviceInfo.result == null) {
            return null;
        }
        CastLogger castLogger2 = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getDeviceInfo, privateChannel:");
        sb2.append(this.privateChannel);
        sb2.append(", result.privateChannel:");
        sb2.append(getDeviceInfo.result.privateChannel);
        castLogger2.i("BDLinkSourceImpl", StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(this.privateChannel) && !"BDLink".equals(getDeviceInfo.result.privateChannel) && !this.privateChannel.equals(getDeviceInfo.result.privateChannel)) {
            return null;
        }
        return getDeviceInfo.result;
    }

    private HTTPResponse sendCmd(Cmd cmd, String str, int i, String str2, int i2) throws JSONException {
        boolean z;
        HTTPRequest hTTPRequest = new HTTPRequest(this.mCastContext);
        hTTPRequest.setMethod("POST");
        hTTPRequest.setTimeout(i);
        hTTPRequest.setHeader("version", 1);
        String strEncodeToString = Base64.encodeToString(str.getBytes(), 2);
        String strEncode = SecurityUtil.encode(strEncodeToString);
        hTTPRequest.setContent(strEncode);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send http request ip:");
        sb.append(str2);
        sb.append(", port:");
        sb.append(i2);
        sb.append(", cmd:");
        sb.append(cmd);
        sb.append(", content:");
        sb.append(str);
        sb.append(", base64:");
        sb.append(strEncodeToString);
        sb.append(", encryptContent:");
        sb.append(strEncode);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        HTTPResponse hTTPResponsePost = hTTPRequest.post(this.context, "source", str2, i2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (hTTPResponsePost != null && hTTPResponsePost.isSuccessful()) {
            z = true;
        } else {
            z = false;
        }
        if (shouldTrackCmd(cmd)) {
            trackCmdResult(cmd.getCmd(), z, jCurrentTimeMillis2, strEncode.length());
        }
        return hTTPResponsePost;
    }

    private HTTPResponse sendEncryptCmd(String str, int i, int i2, String str2, int i3) {
        HTTPRequest hTTPRequest = new HTTPRequest(this.mCastContext);
        hTTPRequest.setMethod("POST");
        hTTPRequest.setTimeout(i);
        hTTPRequest.setSoTimeout(i2);
        hTTPRequest.setHeader("version", 1);
        hTTPRequest.setContent(str);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send http request ip:");
        sb.append(str2);
        sb.append(", port:");
        sb.append(i3);
        sb.append(", encryptContent:");
        sb.append(str);
        castLogger.d("BDLinkSourceImpl", StringBuilderCache.release(sb));
        return hTTPRequest.post(this.context, "source", str2, i3);
    }
}
