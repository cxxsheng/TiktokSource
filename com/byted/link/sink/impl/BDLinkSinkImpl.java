package com.byted.link.sink.impl;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.DeviceInfoManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.Logger;
import com.byted.cast.common.MD5;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.api.IActionListener;
import com.byted.cast.common.api.IBrowseDataListener;
import com.byted.cast.common.api.IMediaServiceListener;
import com.byted.cast.common.api.IReverseControl;
import com.byted.cast.common.api.IServerListener;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.DramaInfo;
import com.byted.cast.common.bean.MediaInfo;
import com.byted.cast.common.bean.SourceDeviceInfo;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.network.NetworkMonitor;
import com.byted.cast.common.sink.CastInfo;
import com.byted.cast.common.sink.ClientInfo;
import com.byted.cast.common.sink.IPreemptListener;
import com.byted.cast.common.sink.ISendResultListener;
import com.byted.cast.common.sink.ISourceDeviceInfoListener;
import com.byted.cast.common.threadpool.CastThreadExecutorsUtils;
import com.byted.cast.common.threadpool.CastThreadFactory;
import com.byted.cast.common.threadpool.CastThreadPoolExecutor;
import com.byted.cast.common.utils.GsonUtils;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequestListener;
import com.byted.cast.linkcommon.cybergarage.http.HTTPResponse;
import com.byted.cast.linkcommon.security.SecurityUtil;
import com.byted.link.sink.api.BDLinkServiceInfo;
import com.byted.link.sink.api.IActionControl;
import com.byted.link.sink.api.IMessageListener;
import com.byted.link.sink.bean.Cmd;
import com.byted.link.sink.bean.DeviceInfo;
import com.byted.link.sink.bean.GetDeviceInfo;
import com.byted.link.sink.bean.GetMessage;
import com.byted.link.sink.bean.GetMessageResponse;
import com.byted.link.sink.bean.GetNetInfo;
import com.byted.link.sink.bean.GetStatusInfo;
import com.byted.link.sink.bean.GetVolumeInfo;
import com.byted.link.sink.bean.Message;
import com.byted.link.sink.bean.NetInfo;
import com.byted.link.sink.bean.Response;
import com.byted.link.sink.bean.StatusInfo;
import com.byted.link.sink.bean.VolumeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.cast.discovery.ssdp.CastDevice;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class BDLinkSinkImpl implements HTTPRequestListener, IBDLinkSink {
    public static final int VERSION = 1;
    public IActionListener actionListener;
    public IBrowseDataListener browseDataListener;
    public Context context;
    public Cmd currentPlayCmd;
    public HTTPRequest currentPlayRequest;
    public boolean debug;
    public ContextManager.CastContext mCastContext;
    public CastDevice mDevice;
    public boolean mEnableBDLink;
    public volatile boolean mIsInited;
    public NetworkMonitor mNetworkMonitor;
    public ISourceDeviceInfoListener mSourceDeviceInfoListener;
    public IMediaServiceListener mediaServiceListener;
    public IMessageListener messageListener;
    public IPreemptListener preemptListener;
    public IReverseControl reverseControl;
    public IServerListener serverListener;
    public String sourceIp;
    public int sourcePort;
    public ActionControl actionControl = new ActionControl();
    public String currentRequestHostAddress = "";
    public boolean allow = true;
    public String serverName = "ByteCast";
    public String privateChannel = "";
    public DramaBean[] dramaBeans = null;
    public String mServiceType = "_BDLink._tcp.";
    public Map<String, BDLinkServiceInfo> registerMap = new HashMap();
    public ThreadPoolExecutor sendMessageThreadExecutor = new CastThreadPoolExecutor(4, 32, 10, TimeUnit.SECONDS, new ArrayBlockingQueue(64), new CastThreadFactory("BDLinkSendMessage"), new ThreadPoolExecutor.DiscardOldestPolicy());
    public boolean isMediaServiceEnable = false;
    public Map<String, String> multipleCastMap = new HashMap();
    public Map<String, CastInfo> multipleCastInfo = new ConcurrentHashMap();
    public String mSsdpPrivateChannel = "";
    public ExecutorService mSsdpThreadExecutor = CastThreadExecutorsUtils.newSingleThreadExecutor(new CastThreadFactory("SsdpServer"));
    public Object mLock = new Object();
    public final BDLinkSinkServer bdLinkSinkServer = new BDLinkSinkServer();
    public int messageTimeout = 5000;

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public IActionControl getActionControl() {
        return this.actionControl;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00dc A[Catch: all -> 0x0975, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x004d, B:8:0x004f, B:10:0x005d, B:11:0x0067, B:13:0x0069, B:15:0x0073, B:17:0x0075, B:19:0x00ae, B:21:0x00b2, B:22:0x00d9, B:23:0x00dc, B:24:0x00df, B:26:0x00e2, B:28:0x00ea, B:29:0x00f5, B:31:0x00fd, B:32:0x0101, B:34:0x0109, B:36:0x0110, B:38:0x0114, B:40:0x0153, B:41:0x015a, B:43:0x015d, B:44:0x016a, B:46:0x0170, B:48:0x0174, B:50:0x0178, B:311:0x0959, B:51:0x0196, B:53:0x019e, B:55:0x01cc, B:56:0x01d1, B:57:0x01f7, B:59:0x01ff, B:61:0x0206, B:63:0x020a, B:65:0x0216, B:66:0x021d, B:68:0x0220, B:69:0x026a, B:71:0x0270, B:73:0x0274, B:75:0x0278, B:314:0x095c, B:76:0x0296, B:78:0x029e, B:79:0x02bf, B:81:0x02c7, B:82:0x02cc, B:84:0x02d4, B:85:0x02d9, B:87:0x02e1, B:88:0x02e6, B:90:0x02ee, B:92:0x02f2, B:94:0x02f6, B:96:0x0302, B:97:0x030c, B:107:0x0321, B:108:0x032b, B:112:0x0336, B:113:0x0362, B:111:0x0333, B:99:0x030f, B:101:0x0315, B:103:0x0319, B:104:0x031c, B:114:0x0367, B:116:0x036f, B:117:0x0374, B:119:0x037c, B:120:0x03ae, B:122:0x03b6, B:123:0x03bb, B:125:0x03c3, B:126:0x03c8, B:128:0x03d0, B:130:0x0403, B:131:0x0415, B:133:0x041d, B:135:0x0424, B:137:0x0428, B:139:0x0467, B:140:0x046e, B:142:0x0471, B:143:0x0481, B:145:0x0487, B:147:0x048b, B:149:0x048f, B:319:0x0961, B:150:0x04ba, B:152:0x04c2, B:154:0x04c9, B:156:0x04cd, B:158:0x04ec, B:160:0x04f6, B:162:0x050e, B:164:0x0516, B:166:0x0519, B:167:0x0561, B:169:0x0565, B:170:0x05a1, B:172:0x05a7, B:174:0x05ab, B:176:0x05af, B:322:0x0964, B:177:0x05bb, B:179:0x05c3, B:181:0x05ca, B:183:0x05ce, B:185:0x060d, B:186:0x0614, B:188:0x0617, B:189:0x0622, B:191:0x0628, B:193:0x062c, B:195:0x0630, B:325:0x0967, B:196:0x063c, B:198:0x0644, B:200:0x064b, B:202:0x064f, B:204:0x0698, B:205:0x069f, B:207:0x06a2, B:208:0x06af, B:210:0x06b5, B:212:0x06b9, B:214:0x06bd, B:328:0x096a, B:215:0x06db, B:217:0x06e3, B:218:0x06e8, B:220:0x06f0, B:221:0x06fe, B:223:0x0706, B:225:0x070f, B:227:0x0713, B:229:0x071f, B:230:0x072d, B:232:0x0730, B:234:0x074e, B:237:0x076b, B:236:0x0768, B:238:0x0799, B:240:0x079f, B:242:0x07a3, B:244:0x07a7, B:246:0x07b9, B:249:0x07ce, B:250:0x07d6, B:248:0x07cb, B:251:0x07db, B:252:0x07e4, B:254:0x07ec, B:257:0x07ff, B:259:0x080f, B:260:0x0827, B:261:0x082c, B:262:0x082f, B:264:0x0837, B:265:0x083c, B:267:0x0844, B:269:0x084b, B:271:0x084f, B:273:0x088e, B:274:0x0895, B:276:0x0898, B:277:0x08a3, B:279:0x08a9, B:281:0x08ad, B:283:0x08b1, B:332:0x096e, B:284:0x08bd, B:286:0x08c5, B:287:0x08ca, B:289:0x08d2, B:290:0x08d7, B:292:0x08df, B:294:0x08e6, B:296:0x08ea, B:298:0x0929, B:299:0x0930, B:301:0x0932, B:302:0x093d, B:304:0x0943, B:306:0x0947, B:308:0x094b, B:335:0x0971, B:337:0x0973), top: B:342:0x0005, inners: #1, #2 }] */
    @Override // com.byted.cast.linkcommon.cybergarage.http.HTTPRequestListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void httpRequestRecieved(com.byted.cast.linkcommon.cybergarage.http.HTTPRequest r11) {
        /*
            Method dump skipped, instructions count: 2538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.link.sink.impl.BDLinkSinkImpl.httpRequestRecieved(com.byted.cast.linkcommon.cybergarage.http.HTTPRequest):void");
    }

    public int getHTTPPort() {
        return this.bdLinkSinkServer.getHTTPPort();
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void destroy() {
        NetworkMonitor networkMonitor = this.mNetworkMonitor;
        if (networkMonitor != null) {
            networkMonitor.stop();
        }
        this.mIsInited = false;
    }

    public void restartServer() throws JSONException {
        if (!this.mEnableBDLink) {
            return;
        }
        stopServer();
        startServer(this.serverName);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void stopSsdpServer() {
        this.mSsdpThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkImpl.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                CastDevice castDevice = BDLinkSinkImpl.this.mDevice;
                if (castDevice != null) {
                    castDevice.stop();
                    ContextManager.getMonitor(BDLinkSinkImpl.this.mCastContext).sendSinkEvent("ssdp_stop_server", "");
                }
            }
        });
    }

    public static String getFirstIpv4LocalIp() {
        List<String> localIpAddr = NetworkUtil.getLocalIpAddr(null);
        if (localIpAddr == null || localIpAddr.size() < 1) {
            return null;
        }
        return localIpAddr.get(0);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void sendDramaInfo() throws JSONException {
        int i;
        if (!TextUtils.isEmpty(this.sourceIp) && (i = this.sourcePort) >= 0) {
            sendDramaMessage(this.sourceIp, i);
        }
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void stopServer() throws JSONException {
        Logger.i("BDLinkSinkImpl", "stopServer");
        this.bdLinkSinkServer.stopServer();
        ContextManager.getMonitor(this.mCastContext).sendSinkEvent("BDLink_Stop_Server", "");
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public List<BDLinkServiceInfo> getRegisterList() throws JSONException {
        Map<String, BDLinkServiceInfo> map = this.registerMap;
        if (map != null && map.size() >= 1) {
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = this.registerMap.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(this.registerMap.get(it.next()));
            }
            ContextManager.getMonitor(this.mCastContext).sentBDLinkSinkRegisterListEvent(arrayList.toString());
            return arrayList;
        }
        return null;
    }

    public BDLinkServiceInfo getServiceInfo() {
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        String serverIp = this.bdLinkSinkServer.getServerIp();
        if (TextUtils.isEmpty(serverIp)) {
            serverIp = getFirstIpv4LocalIp();
        }
        String serverIPv6 = this.bdLinkSinkServer.getServerIPv6();
        if (TextUtils.isEmpty(serverIp)) {
            serverIp = "";
        }
        bDLinkServiceInfo.ip = serverIp;
        if (TextUtils.isEmpty(serverIPv6)) {
            serverIPv6 = "";
        }
        bDLinkServiceInfo.ipv6 = serverIPv6;
        bDLinkServiceInfo.port = getHTTPPort();
        return bDLinkServiceInfo;
    }

    private void printThreadPool() {
        int size = this.sendMessageThreadExecutor.getQueue().size();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMessageThreadExecutor current queue size：");
        sb.append(size);
        Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb));
        int activeCount = this.sendMessageThreadExecutor.getActiveCount();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendMessageThreadExecutor current active thread count：");
        sb2.append(activeCount);
        Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb2));
        long taskCount = this.sendMessageThreadExecutor.getTaskCount();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sendMessageThreadExecutor total thread count：");
        sb3.append(taskCount);
        Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb3));
    }

    private boolean handlePlayCmd() throws JSONException {
        setCurrentRequestHostAddress(this.currentPlayRequest);
        if (this.actionListener != null) {
            CastInfo castInfo = new CastInfo();
            Cmd cmd = this.currentPlayCmd;
            castInfo.mimeType = cmd.mimeType;
            castInfo.url = cmd.url;
            castInfo.mediaTitle = cmd.mediaTitle;
            castInfo.startPosition = cmd.startPosition;
            castInfo.header = cmd.header;
            castInfo.aesIV = cmd.aesIV;
            castInfo.aesKey = cmd.aesKey;
            castInfo.connectID = cmd.connectID;
            if (!TextUtils.isEmpty(this.serverName)) {
                ClientInfo clientInfo = new ClientInfo();
                clientInfo.name = this.serverName;
                castInfo.clientInfo = clientInfo;
            }
            this.actionListener.onSetUrlSuccess(castInfo);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSetUrlSuccess castInfo:");
            sb.append(castInfo);
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
            this.actionListener.onPlay(this.currentPlayCmd.speed);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPlay speed:");
            sb2.append(this.currentPlayCmd.speed);
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb2));
            Dispatcher.getInstance().printThreadPool(null, "sink", "BDLink actionListener onPlay");
            Cmd cmd2 = this.currentPlayCmd;
            long j = cmd2.startPosition;
            if (0 != j) {
                this.actionListener.onSeek(j, cmd2.tag);
                return true;
            }
            return true;
        }
        return false;
    }

    private boolean multiplePlayCmd() {
        setCurrentRequestHostAddress(this.currentPlayRequest);
        CastInfo castInfo = new CastInfo();
        Cmd cmd = this.currentPlayCmd;
        castInfo.mimeType = cmd.mimeType;
        castInfo.url = cmd.url;
        castInfo.mediaTitle = cmd.mediaTitle;
        castInfo.startPosition = cmd.startPosition;
        castInfo.header = cmd.header;
        castInfo.aesIV = cmd.aesIV;
        castInfo.aesKey = cmd.aesKey;
        castInfo.connectID = cmd.connectID;
        castInfo.protocol = 2;
        String clientId = getClientId(this.currentPlayRequest);
        castInfo.clientID = clientId;
        boolean z = true;
        castInfo.castType = 1;
        castInfo.handleInside = false;
        if (this.serverListener != null && !TextUtils.isEmpty(clientId)) {
            CastInfo castInfo2 = new CastInfo(castInfo);
            castInfo2.infoType = 100;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiple start cast from ");
            sb.append(castInfo.clientID);
            sb.append(", version:");
            sb.append(this.currentPlayRequest.getIntegerHeaderValue("version"));
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            sb.append(", castInfoStart:");
            sb.append(castInfo2);
            Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb));
            this.serverListener.onCast(2, castInfo2);
            castInfo.infoType = 101;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("multiple on cast from ");
            sb2.append(castInfo.clientID);
            sb2.append(", version:");
            sb2.append(this.currentPlayRequest.getIntegerHeaderValue("version"));
            sb2.append(", thread:");
            sb2.append(ThreadMethodProxy.currentThread());
            sb2.append(", castInfo:");
            sb2.append(castInfo);
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb2));
            this.serverListener.onCast(2, castInfo);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("multiplePlayCmd, :");
            sb3.append(this.currentPlayCmd);
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb3));
            this.multipleCastInfo.put(this.currentPlayCmd.ip, castInfo);
        }
        IMediaServiceListener iMediaServiceListener = this.mediaServiceListener;
        if (iMediaServiceListener != null) {
            iMediaServiceListener.onSetUrlSuccess(castInfo);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("multiple play from ");
            sb4.append(castInfo.clientID);
            sb4.append(", version:");
            sb4.append(this.currentPlayRequest.getIntegerHeaderValue("version"));
            sb4.append(", thread:");
            sb4.append(ThreadMethodProxy.currentThread());
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb4));
            this.mediaServiceListener.onPlay(castInfo.clientID, this.currentPlayCmd.speed);
        } else {
            z = false;
        }
        Cmd cmd2 = this.currentPlayCmd;
        long j = cmd2.startPosition;
        if (0 != j) {
            this.mediaServiceListener.onSeek(castInfo.clientID, j, cmd2.tag);
        }
        return z;
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setActionListener(IActionListener iActionListener) {
        this.actionListener = iActionListener;
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setBrowseDataListener(IBrowseDataListener iBrowseDataListener) {
        this.browseDataListener = iBrowseDataListener;
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setMediaServiceEnable(boolean z) {
        this.isMediaServiceEnable = z;
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setMessageListener(IMessageListener iMessageListener) {
        this.messageListener = iMessageListener;
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setPreemptListener(IPreemptListener iPreemptListener) {
        this.preemptListener = iPreemptListener;
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setReverseControl(IReverseControl iReverseControl) {
        this.reverseControl = iReverseControl;
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setServerListener(IServerListener iServerListener) {
        this.serverListener = iServerListener;
    }

    public void setSourceDeviceInfoListener(ISourceDeviceInfoListener iSourceDeviceInfoListener) {
        this.mSourceDeviceInfoListener = iSourceDeviceInfoListener;
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setSsdpPrivateChannel(String str) {
        this.mSsdpPrivateChannel = str;
    }

    private String getRequestHostAddress(HTTPRequest hTTPRequest) {
        return hTTPRequest.getRemoteIp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleSwapDeviceInfo$0(List list) {
        this.mSourceDeviceInfoListener.onSuccess(list);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setMediaServiceListener(IMediaServiceListener iMediaServiceListener) {
        if (iMediaServiceListener != null) {
            this.mediaServiceListener = iMediaServiceListener;
        }
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setServerListener(com.byted.cast.common.sink.IServerListener iServerListener) {
        this.bdLinkSinkServer.setServerListener(iServerListener);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void startSsdpServer(final String str) {
        this.mSsdpThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkImpl.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                String str2;
                CastMonitor monitor = ContextManager.getMonitor(BDLinkSinkImpl.this.mCastContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("serviceName is: ");
                sb.append(str);
                monitor.sendSinkEvent("ssdp_start_server", StringBuilderCache.release(sb));
                BDLinkServiceInfo serviceInfo = BDLinkSinkImpl.this.getServiceInfo();
                if (serviceInfo == null) {
                    Logger.w("BDLinkSinkImpl", " startSsdpServer failed ,service info is null");
                    ContextManager.getMonitor(BDLinkSinkImpl.this.mCastContext).sendSinkEvent("ssdp_start_server_failed", "serviceInfo is null");
                    return;
                }
                CastDevice castDevice = BDLinkSinkImpl.this.mDevice;
                if (castDevice != null) {
                    castDevice.stop();
                }
                BDLinkSinkImpl.this.mDevice = new CastDevice(BDLinkSinkImpl.this.mCastContext);
                BDLinkSinkImpl bDLinkSinkImpl = BDLinkSinkImpl.this;
                bDLinkSinkImpl.mDevice.setDeviceId(Utils.getBdlinkDeviceUuid(bDLinkSinkImpl.context));
                BDLinkSinkImpl.this.mDevice.setIp(serviceInfo.ip);
                BDLinkSinkImpl.this.mDevice.setPort(serviceInfo.port);
                CastDevice castDevice2 = BDLinkSinkImpl.this.mDevice;
                if (TextUtils.isEmpty(str)) {
                    str2 = BDLinkSinkImpl.this.serverName;
                } else {
                    str2 = str;
                }
                castDevice2.setMyName(str2);
                BDLinkSinkImpl.this.mDevice.setSinkVersion("6.72.0.15");
                if (TextUtils.isEmpty(BDLinkSinkImpl.this.mSsdpPrivateChannel)) {
                    BDLinkSinkImpl.this.mDevice.setServiceType("BDLink");
                } else {
                    BDLinkSinkImpl bDLinkSinkImpl2 = BDLinkSinkImpl.this;
                    bDLinkSinkImpl2.mDevice.setServiceType(bDLinkSinkImpl2.mSsdpPrivateChannel);
                }
                BDLinkSinkImpl.this.mDevice.setProtocol("BDLink");
                BDLinkSinkImpl.this.mDevice.setLeaseTime(3);
                if (BDLinkSinkImpl.this.mDevice.start()) {
                    CastMonitor monitor2 = ContextManager.getMonitor(BDLinkSinkImpl.this.mCastContext);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("serviceName is: ");
                    sb2.append(str);
                    monitor2.sendSinkEvent("ssdp_start_server_success", StringBuilderCache.release(sb2));
                    return;
                }
                ContextManager.getMonitor(BDLinkSinkImpl.this.mCastContext).sendSinkEvent("ssdp_start_server_failed", "service info is null");
            }
        });
    }

    private int getRequestHostAddressPort(HTTPRequest hTTPRequest) {
        try {
            return Integer.parseInt(hTTPRequest.getRemoteAddress().split(Constants.COLON_SEPARATOR)[1]);
        } catch (Exception unused) {
            return -1;
        }
    }

    private void sendFailureResponse(HTTPRequest hTTPRequest) {
        Response response = new Response("failure");
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        hTTPResponse.setContent(GsonUtils.toJsonIgnoreException(response));
        hTTPRequest.post(hTTPResponse);
    }

    private void setCurrentRequestHostAddress(HTTPRequest hTTPRequest) {
        this.currentRequestHostAddress = getRequestHostAddress(hTTPRequest);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set CurrentRequestHostAddress:");
        sb.append(this.currentRequestHostAddress);
        Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb));
    }

    private boolean isCurrentRequestHostAddress(HTTPRequest hTTPRequest) {
        String requestHostAddress = getRequestHostAddress(hTTPRequest);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentRequestHostAddress:");
        sb.append(this.currentRequestHostAddress);
        sb.append(", address:");
        sb.append(requestHostAddress);
        Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb));
        return TextUtils.equals(this.currentRequestHostAddress, requestHostAddress);
    }

    private void sendSuccessResponse(HTTPRequest hTTPRequest) {
        Response response = new Response("success");
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        hTTPResponse.setContent(GsonUtils.toJsonIgnoreException(response));
        hTTPRequest.post(hTTPResponse);
    }

    public String getClientId(BDLinkServiceInfo bDLinkServiceInfo) {
        if (bDLinkServiceInfo != null && !TextUtils.isEmpty(bDLinkServiceInfo.ip)) {
            if (this.multipleCastMap == null) {
                this.multipleCastMap = new HashMap();
            }
            String str = this.multipleCastMap.get(bDLinkServiceInfo.ip);
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void setPrivateChannel(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPrivateChannel: ");
        sb.append(str);
        Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.privateChannel = str;
        this.mServiceType = String.format("_%s._tcp.", str);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void upDateServerName(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upDateServerName serverName is ");
        sb.append(this.serverName);
        sb.append(", newServerName is ");
        sb.append(str);
        Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(this.serverName) && !TextUtils.isEmpty(str) && !TextUtils.equals(this.serverName, str) && str.startsWith(this.serverName)) {
            this.serverName = str;
        }
    }

    private String getClientId(HTTPRequest hTTPRequest) {
        if (this.multipleCastMap == null) {
            this.multipleCastMap = new HashMap();
        }
        if (hTTPRequest == null) {
            Logger.d("BDLinkSinkImpl", "getClientId, httpRequest == null");
            return "";
        }
        String strReplace = getRequestHostAddress(hTTPRequest).replace("/", "");
        if (!this.multipleCastMap.containsKey(strReplace)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strReplace);
            sb.append("_");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strReplace);
            sb2.append(System.currentTimeMillis());
            sb.append(MD5.hexdigest(StringBuilderCache.release(sb2)));
            this.multipleCastMap.put(strReplace, StringBuilderCache.release(sb));
        }
        return this.multipleCastMap.get(strReplace);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void startServer(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startServer serviceName: ");
        sb.append(str);
        Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
        ContextManager.getMonitor(this.mCastContext).sendSinkEvent("BDLink_Start_Server", "");
        this.serverName = str;
        try {
            if (!this.bdLinkSinkServer.startServer(str) && this.serverListener != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startServer onError 10007 -1 serviceName: ");
                sb2.append(str);
                Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb2));
                ContextManager.getMonitor(this.mCastContext).sendSinkEvent("BDLink_Start_Server_Failure", "start server failure");
                this.serverListener.onError(2, 10007, 20003);
            }
        } catch (Throwable th) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("exception:");
            sb3.append(th);
            Logger.e("BDLinkSinkImpl", StringBuilderCache.release(sb3));
        }
    }

    private String getDramaInfo(String str) {
        String strRelease;
        DramaInfo dramaInfo = new DramaInfo();
        if (this.isMediaServiceEnable && this.mediaServiceListener != null) {
            if (this.multipleCastMap == null) {
                this.multipleCastMap = new HashMap();
            }
            if (!this.multipleCastMap.containsKey(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(System.currentTimeMillis());
                sb.append(MD5.hexdigest(StringBuilderCache.release(sb2)));
                strRelease = StringBuilderCache.release(sb);
                this.multipleCastMap.put(str, strRelease);
            } else {
                strRelease = this.multipleCastMap.get(str);
            }
            dramaInfo.dramaBeans = this.mediaServiceListener.getDramaList(strRelease);
            dramaInfo.dramaId = this.mediaServiceListener.getDramaId(strRelease);
        } else {
            IReverseControl iReverseControl = this.reverseControl;
            if (iReverseControl != null) {
                dramaInfo.dramaBeans = iReverseControl.getDramaList();
                dramaInfo.dramaId = this.reverseControl.getDramaId();
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getDramaInfo info:");
        sb3.append(dramaInfo);
        Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb3));
        return GsonUtils.toJsonIgnoreException(dramaInfo);
    }

    private void handleGetMediaInfo(HTTPRequest hTTPRequest) {
        IMediaServiceListener iMediaServiceListener;
        MediaInfo mediaInfo = new MediaInfo();
        if (this.isMediaServiceEnable && (iMediaServiceListener = this.mediaServiceListener) != null) {
            try {
                if (this.dramaBeans != null) {
                    mediaInfo.setDramaBeans(new ArrayList(Arrays.asList(iMediaServiceListener.getDramaList(getClientId(hTTPRequest)))));
                    mediaInfo.setDramaId(this.mediaServiceListener.getDramaId(getClientId(hTTPRequest)));
                }
            } catch (Exception e) {
                Logger.e("BDLinkSinkImpl", e.getMessage());
            }
            Logger.d("BDLinkSinkImpl", "multiple get mediaInfo from " + getClientId(hTTPRequest) + ", mediaInfo:" + mediaInfo);
        } else {
            IReverseControl iReverseControl = this.reverseControl;
            if (iReverseControl != null) {
                try {
                    if (this.dramaBeans != null) {
                        mediaInfo.setDramaBeans(new ArrayList(Arrays.asList(iReverseControl.getDramaList())));
                        mediaInfo.setDramaId(this.reverseControl.getDramaId());
                    }
                } catch (Exception e2) {
                    Logger.e("BDLinkSinkImpl", e2.getMessage());
                }
            }
        }
        sendGetMediaInfoResponse(hTTPRequest, mediaInfo);
    }

    private void sendSuccessResponse(HTTPRequest hTTPRequest, String str) {
        Response response = new Response(str);
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        hTTPResponse.setContent(GsonUtils.toJsonIgnoreException(response));
        hTTPRequest.post(hTTPResponse);
    }

    private void sendGetDeviceInfoResponse(HTTPRequest hTTPRequest, DeviceInfo deviceInfo) {
        GetDeviceInfo getDeviceInfo = new GetDeviceInfo();
        getDeviceInfo.status = "success";
        getDeviceInfo.result = deviceInfo;
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        hTTPResponse.setContent(GsonUtils.toJsonIgnoreException(getDeviceInfo));
        hTTPRequest.post(hTTPResponse);
    }

    private void sendGetMediaInfoResponse(HTTPRequest hTTPRequest, MediaInfo mediaInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendGetMediaInfoResponse: ");
        sb.append(mediaInfo);
        Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb));
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        hTTPResponse.setContent(GsonUtils.toJsonIgnoreException(mediaInfo));
        hTTPRequest.post(hTTPResponse);
    }

    private void sendGetNetInfoResponse(HTTPRequest hTTPRequest, NetInfo netInfo) {
        GetNetInfo getNetInfo = new GetNetInfo();
        getNetInfo.status = "success";
        getNetInfo.result = netInfo;
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        hTTPResponse.setContent(GsonUtils.toJsonIgnoreException(getNetInfo));
        hTTPRequest.post(hTTPResponse);
    }

    private void sendGetStatusInfoResponse(HTTPRequest hTTPRequest, StatusInfo statusInfo) {
        GetStatusInfo getStatusInfo = new GetStatusInfo();
        getStatusInfo.status = "success";
        getStatusInfo.result = statusInfo;
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        hTTPResponse.setContent(GsonUtils.toJsonIgnoreException(getStatusInfo));
        hTTPRequest.post(hTTPResponse);
    }

    private void sendGetVolumeInfoResponse(HTTPRequest hTTPRequest, VolumeInfo volumeInfo) {
        GetVolumeInfo getVolumeInfo = new GetVolumeInfo();
        getVolumeInfo.status = "success";
        getVolumeInfo.result = volumeInfo;
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        hTTPResponse.setContent(GsonUtils.toJsonIgnoreException(getVolumeInfo));
        hTTPRequest.post(hTTPResponse);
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

    public void fillDramaInfo(String str, Message message) {
        if (message != null && !TextUtils.isEmpty(message.message)) {
            String str2 = message.message;
            str2.getClass();
            if (str2.equals("Track_Drama")) {
                message.handleInside = true;
                message.message = getDramaInfo(str);
            }
        }
    }

    private void handleDanmakuCmd(Cmd cmd, HTTPRequest hTTPRequest) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive danmaku cmd, isMediaServiceEnable is ");
        sb.append(this.isMediaServiceEnable);
        sb.append(", mediaServiceListener is ");
        sb.append(this.mediaServiceListener);
        Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb));
        if (this.isMediaServiceEnable && this.mediaServiceListener != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("danmakuSetting is ");
            sb2.append(cmd.danmakuSetting);
            Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb2));
            this.mediaServiceListener.onDanmakuSetting(getClientId(hTTPRequest), cmd.danmakuSetting);
            sendSuccessResponse(hTTPRequest);
            return;
        }
        sendSuccessResponse(hTTPRequest, "listenerIsNull");
    }

    private void handleRepeatMode(Cmd cmd, HTTPRequest hTTPRequest) {
        IActionListener iActionListener;
        Logger.i("BDLinkSinkImpl", "received action RepeatMode");
        if (this.isMediaServiceEnable && this.mediaServiceListener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiple RepeatMode from ");
            sb.append(getClientId(hTTPRequest));
            sb.append(", version:");
            sb.append(hTTPRequest.getIntegerHeaderValue("version"));
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
            this.mediaServiceListener.onRepeatMode(getClientId(hTTPRequest), cmd.repeatMode);
        } else if (isCurrentRequestHostAddress(hTTPRequest) && this.allow && (iActionListener = this.actionListener) != null) {
            iActionListener.onRepeatMode(cmd.repeatMode);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRepeatMode repeatMode:");
            sb2.append(cmd.repeatMode);
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb2));
        }
        sendSuccessResponse(hTTPRequest);
    }

    private void handleResolutionCmd(Cmd cmd, HTTPRequest hTTPRequest) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive resolution cmd, isMediaServiceEnable is ");
        sb.append(this.isMediaServiceEnable);
        sb.append(", mediaServiceListener is ");
        sb.append(this.mediaServiceListener);
        Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
        if (this.isMediaServiceEnable && this.mediaServiceListener != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resolution is ");
            sb2.append(cmd.resolution);
            Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb2));
            this.mediaServiceListener.onResolution(getClientId(hTTPRequest), cmd.resolution);
            sendSuccessResponse(hTTPRequest);
            return;
        }
        sendSuccessResponse(hTTPRequest, "listenerIsNull");
    }

    private void handleSpeedV2Cmd(Cmd cmd, HTTPRequest hTTPRequest) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive speedV2 cmd, isMediaServiceEnable is ");
        sb.append(this.isMediaServiceEnable);
        sb.append(", mediaServiceListener is ");
        sb.append(this.mediaServiceListener);
        Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
        if (this.isMediaServiceEnable && this.mediaServiceListener != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("speed is ");
            sb2.append(cmd.speedInfo);
            Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb2));
            this.mediaServiceListener.onSpeed(getClientId(hTTPRequest), cmd.speedInfo);
            sendSuccessResponse(hTTPRequest);
            return;
        }
        sendSuccessResponse(hTTPRequest, "listenerIsNull");
    }

    private void sendDramaMessage(String str, int i) throws JSONException {
        String str2;
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        bDLinkServiceInfo.ip = str;
        bDLinkServiceInfo.port = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendDramaMessage to serviceinfo:");
        sb.append(bDLinkServiceInfo);
        Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
        CastInfo castInfo = this.multipleCastInfo.get(str);
        if (castInfo != null) {
            str2 = castInfo.connectID;
        } else {
            str2 = "";
        }
        CastMonitor monitor = ContextManager.getMonitor(this.mCastContext);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ServiceInfo:");
        sb2.append(bDLinkServiceInfo);
        monitor.sendByteCastSinkEvent("bytecast_sink_drama_info", StringBuilderCache.release(sb2), str2, (String) null);
        send(bDLinkServiceInfo, "Track_Drama", null);
    }

    private void handleAddDramaList(Cmd cmd, HTTPRequest hTTPRequest) {
        IActionListener iActionListener;
        Logger.i("BDLinkSinkImpl", "received action AddDramaList");
        if (cmd.dramaList == null) {
            Logger.e("BDLinkSinkImpl", "AddDramaList, however received dramaList is null.");
            sendSuccessResponse(hTTPRequest, "dramaListNull");
            return;
        }
        if (this.isMediaServiceEnable && this.mediaServiceListener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiple AddDramaList from ");
            sb.append(getClientId(hTTPRequest));
            sb.append(", version:");
            sb.append(hTTPRequest.getIntegerHeaderValue("version"));
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
            this.mediaServiceListener.onAddDramaList(getClientId(hTTPRequest), cmd.dramaList, cmd.insertBeforeDramaId);
        } else if (isCurrentRequestHostAddress(hTTPRequest) && this.allow && (iActionListener = this.actionListener) != null) {
            iActionListener.onAddDramaList(cmd.dramaList, cmd.insertBeforeDramaId);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onAddDramaList dramaList:");
            sb2.append(Arrays.toString(cmd.dramaList));
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb2));
        }
        sendSuccessResponse(hTTPRequest);
    }

    private void handleClearDramaList(Cmd cmd, HTTPRequest hTTPRequest) {
        DramaBean[] dramaList;
        Logger.i("BDLinkSinkImpl", "received action ClearDramaList");
        if (this.isMediaServiceEnable && this.mediaServiceListener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiple ClearDramaList from ");
            sb.append(getClientId(hTTPRequest));
            sb.append(", version:");
            sb.append(hTTPRequest.getIntegerHeaderValue("version"));
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
            DramaBean[] dramaList2 = this.mediaServiceListener.getDramaList(getClientId(hTTPRequest));
            if (dramaList2 != null && dramaList2.length != 0) {
                this.mediaServiceListener.onClearDramaList(getClientId(hTTPRequest));
                this.dramaBeans = null;
            } else {
                sendSuccessResponse(hTTPRequest, "dramaListNull");
                return;
            }
        } else if (isCurrentRequestHostAddress(hTTPRequest) && this.allow && this.actionListener != null) {
            Logger.i("BDLinkSinkImpl", "onClearDramaList");
            IReverseControl iReverseControl = this.reverseControl;
            if (iReverseControl != null && ((dramaList = iReverseControl.getDramaList()) == null || dramaList.length == 0)) {
                sendSuccessResponse(hTTPRequest, "dramaListNull");
                return;
            } else {
                this.actionListener.onClearDramaList();
                this.dramaBeans = null;
            }
        }
        sendSuccessResponse(hTTPRequest);
    }

    private void handlePlayDramaId(Cmd cmd, HTTPRequest hTTPRequest) {
        DramaBean[] dramaList;
        Logger.i("BDLinkSinkImpl", "received action PlayDramaId");
        if (cmd.dramaId == null) {
            sendSuccessResponse(hTTPRequest, "dramaIdNull");
            Logger.e("BDLinkSinkImpl", "PlayDramaId, however received dramaId is null.");
            return;
        }
        if (this.isMediaServiceEnable && this.mediaServiceListener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiple PlayDramaId from ");
            sb.append(getClientId(hTTPRequest));
            sb.append(", version:");
            sb.append(hTTPRequest.getIntegerHeaderValue("version"));
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
            DramaBean[] dramaList2 = this.mediaServiceListener.getDramaList(getClientId(hTTPRequest));
            if (dramaList2 != null && dramaList2.length != 0) {
                this.mediaServiceListener.onPlayDramaId(getClientId(hTTPRequest), cmd.dramaId);
            } else {
                sendSuccessResponse(hTTPRequest, "dramaListNull");
                return;
            }
        } else if (isCurrentRequestHostAddress(hTTPRequest) && this.allow && this.actionListener != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPlayDramaId dramaId:");
            sb2.append(cmd.dramaId);
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb2));
            IReverseControl iReverseControl = this.reverseControl;
            if (iReverseControl != null && ((dramaList = iReverseControl.getDramaList()) == null || dramaList.length == 0)) {
                sendSuccessResponse(hTTPRequest, "dramaListNull");
                return;
            }
            this.actionListener.onPlayDramaId(cmd.dramaId);
        }
        sendSuccessResponse(hTTPRequest);
    }

    private void handlePlayNextDrama(Cmd cmd, HTTPRequest hTTPRequest) {
        DramaBean[] dramaList;
        Logger.i("BDLinkSinkImpl", "received action PlayNextDrama");
        if (this.isMediaServiceEnable && this.mediaServiceListener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiple PlayNextDrama from ");
            sb.append(getClientId(hTTPRequest));
            sb.append(", version:");
            sb.append(hTTPRequest.getIntegerHeaderValue("version"));
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
            DramaBean[] dramaList2 = this.mediaServiceListener.getDramaList(getClientId(hTTPRequest));
            if (dramaList2 != null && dramaList2.length != 0) {
                this.mediaServiceListener.onPlayNextDrama(getClientId(hTTPRequest));
            } else {
                sendSuccessResponse(hTTPRequest, "dramaListNull");
                return;
            }
        } else if (isCurrentRequestHostAddress(hTTPRequest) && this.allow && this.actionListener != null) {
            Logger.i("BDLinkSinkImpl", "onPlayNextDrama");
            IReverseControl iReverseControl = this.reverseControl;
            if (iReverseControl != null && ((dramaList = iReverseControl.getDramaList()) == null || dramaList.length == 0)) {
                sendSuccessResponse(hTTPRequest, "dramaListNull");
                return;
            }
            this.actionListener.onPlayNextDrama();
        }
        sendSuccessResponse(hTTPRequest);
    }

    private void handlePlayPreDrama(Cmd cmd, HTTPRequest hTTPRequest) {
        DramaBean[] dramaList;
        Logger.i("BDLinkSinkImpl", "received action PlayPreDrama");
        if (this.isMediaServiceEnable && this.mediaServiceListener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiple PlayPreDrama from ");
            sb.append(getClientId(hTTPRequest));
            sb.append(", version:");
            sb.append(hTTPRequest.getIntegerHeaderValue("version"));
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
            DramaBean[] dramaList2 = this.mediaServiceListener.getDramaList(getClientId(hTTPRequest));
            if (dramaList2 != null && dramaList2.length != 0) {
                this.mediaServiceListener.onPlayPreDrama(getClientId(hTTPRequest));
            } else {
                sendSuccessResponse(hTTPRequest, "dramaListNull");
                return;
            }
        } else if (isCurrentRequestHostAddress(hTTPRequest) && this.allow && this.actionListener != null) {
            Logger.i("BDLinkSinkImpl", "onPlayPreDrama");
            IReverseControl iReverseControl = this.reverseControl;
            if (iReverseControl != null && ((dramaList = iReverseControl.getDramaList()) == null || dramaList.length == 0)) {
                sendSuccessResponse(hTTPRequest, "dramaListNull");
                return;
            }
            this.actionListener.onPlayPreDrama();
        }
        sendSuccessResponse(hTTPRequest);
    }

    private void handleSetDramaList(Cmd cmd, HTTPRequest hTTPRequest) {
        IActionListener iActionListener;
        Logger.i("BDLinkSinkImpl", "received action SetDramaList");
        DramaBean[] dramaBeanArr = cmd.dramaList;
        if (dramaBeanArr == null) {
            Logger.e("BDLinkSinkImpl", "SetDramaList, however received dramaList is null.");
            sendSuccessResponse(hTTPRequest, "dramaListNull");
            return;
        }
        this.dramaBeans = dramaBeanArr;
        if (this.isMediaServiceEnable && this.mediaServiceListener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiple SetDramaList from ");
            sb.append(getClientId(hTTPRequest));
            sb.append(", version:");
            sb.append(hTTPRequest.getIntegerHeaderValue("version"));
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
            this.mediaServiceListener.onSetDramaList(getClientId(hTTPRequest), cmd.dramaList);
        } else if (isCurrentRequestHostAddress(hTTPRequest) && this.allow && (iActionListener = this.actionListener) != null) {
            iActionListener.onSetDramaList(cmd.dramaList);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSetDramaList dramaList:");
            sb2.append(Arrays.toString(cmd.dramaList));
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb2));
        }
        sendSuccessResponse(hTTPRequest);
    }

    private void handleSwapDeviceInfo(Cmd cmd, HTTPRequest hTTPRequest) {
        SourceDeviceInfo sourceDeviceInfo = cmd.deviceInfo;
        sourceDeviceInfo.clientId = getClientId(hTTPRequest);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessageReceived, sourceDeviceInfo: ");
        sb.append(sourceDeviceInfo);
        Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb));
        DeviceInfoManager.getInstance().saveSourceDeviceInfo(sourceDeviceInfo.clientId, sourceDeviceInfo);
        String jsonIgnoreException = GsonUtils.toJsonIgnoreException(DeviceInfoManager.getInstance().getLocalDeviceInfo());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onMessageReceived, respMessageBean: ");
        sb2.append(jsonIgnoreException);
        Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb2));
        if (this.mSourceDeviceInfoListener != null) {
            final List<SourceDeviceInfo> sourceDeviceInfo2 = DeviceInfoManager.getInstance().getSourceDeviceInfo();
            Dispatcher.getInstance().runOnMainThread(new Runnable() { // from class: X.1Bay
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$handleSwapDeviceInfo$0(sourceDeviceInfo2);
                }
            });
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onMessageReceivedCallback: ");
            sb3.append(sourceDeviceInfo2);
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb3));
        }
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        hTTPResponse.setContent(jsonIgnoreException);
        hTTPRequest.post(hTTPResponse);
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void init(Context context, Config config) throws JSONException {
        boolean z;
        this.context = context;
        this.bdLinkSinkServer.init(context, this.mCastContext);
        this.bdLinkSinkServer.setRequestListener(this);
        if (config == null) {
            return;
        }
        String localProtocols = config.getLocalProtocols();
        if (!TextUtils.isEmpty(localProtocols) && localProtocols.contains("BDLink")) {
            z = true;
        } else {
            z = false;
        }
        this.mEnableBDLink = z;
        if (!z) {
            return;
        }
        int bdlinkSinkMessageTimeout = config.getBdlinkSinkMessageTimeout();
        if (bdlinkSinkMessageTimeout > 0) {
            this.messageTimeout = bdlinkSinkMessageTimeout;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("messageTimeout is ");
        sb.append(this.messageTimeout);
        Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb));
        this.debug = config.isEnableDebug();
        setPrivateChannel(config.getPrivateChannel());
        if (!TextUtils.isEmpty(config.getServiceName())) {
            this.serverName = config.getServiceName();
        }
        if (this.mNetworkMonitor == null) {
            this.mNetworkMonitor = new NetworkMonitor(null, 1, new NetworkMonitor.INetworkChangeListener() { // from class: com.byted.link.sink.impl.BDLinkSinkImpl.1
                @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
                public void onLost(NetworkUtil.NetworkType networkType) {
                }

                @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
                public void onAvailable(NetworkUtil.NetworkType networkType, NetworkUtil.NetworkType networkType2) throws JSONException {
                    if (BDLinkSinkImpl.this.mIsInited) {
                        BDLinkSinkImpl.this.restartServer();
                    }
                }
            });
        }
        Logger.d("BDLinkSinkImpl", "init startServer");
        restartServer();
        NetworkMonitor networkMonitor = this.mNetworkMonitor;
        if (networkMonitor != null) {
            networkMonitor.start();
        }
        this.mIsInited = true;
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public boolean notifyPreempt(boolean z, ClientInfo clientInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyPreempt:");
        sb.append(z);
        sb.append(", clientInfo:");
        sb.append(clientInfo);
        Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb));
        this.allow = z;
        if (z) {
            if (this.isMediaServiceEnable) {
                return multiplePlayCmd();
            }
            return handlePlayCmd();
        }
        if (this.isMediaServiceEnable && this.serverListener != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notifyPreempt, multipleCastInfo.size:");
            sb2.append(this.multipleCastInfo.size());
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb2));
            for (Map.Entry<String, CastInfo> entry : this.multipleCastInfo.entrySet()) {
                if (entry != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("notifyPreempt, key:");
                    sb3.append(entry.getKey());
                    sb3.append(", clientInfo.ip:");
                    sb3.append(clientInfo.ip);
                    Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb3));
                    if (!TextUtils.isEmpty(clientInfo.ip) && !TextUtils.isEmpty(entry.getKey()) && entry.getKey().contains(clientInfo.ip)) {
                        CastInfo value = entry.getValue();
                        if (value != null) {
                            value.infoType = 102;
                            value.stopInfo = new CastInfo.StopInfo(1, 101);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("multiple stop cast from ");
                            sb4.append(value);
                            sb4.append(", thread:");
                            sb4.append(ThreadMethodProxy.currentThread());
                            Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb4));
                            this.serverListener.onCast(2, value);
                            this.multipleCastInfo.remove(entry.getKey());
                            return true;
                        }
                        return false;
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public String sendSync(BDLinkServiceInfo bDLinkServiceInfo, String str) throws JSONException {
        int statusCode;
        if (bDLinkServiceInfo != null && !TextUtils.isEmpty(bDLinkServiceInfo.ip) && bDLinkServiceInfo.port >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendSync BDLinkServiceInfo:");
            sb.append(bDLinkServiceInfo);
            sb.append(", message:");
            sb.append(str);
            Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb));
            ContextManager.getMonitor(this.mCastContext).sentBDLinkSinkSendMessageEvent(bDLinkServiceInfo.toString(), str);
            HTTPResponse hTTPResponseSendMessageCmd = sendMessageCmd(bDLinkServiceInfo.ip, bDLinkServiceInfo.port, str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendSync BDLinkServiceInfo:");
            sb2.append(bDLinkServiceInfo);
            sb2.append(",  message:");
            sb2.append(str);
            sb2.append(",result:");
            sb2.append(hTTPResponseSendMessageCmd);
            Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb2));
            if (hTTPResponseSendMessageCmd != null) {
                if (hTTPResponseSendMessageCmd.getStatusCode() == 200) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("sendSync http response:");
                    sb3.append(hTTPResponseSendMessageCmd.getContentString());
                    Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb3));
                    ContextManager.getMonitor(this.mCastContext).sentBDLinkSinkSendSuccessMessageEvent(bDLinkServiceInfo.toString(), str);
                    GetMessageResponse getMessageResponse = (GetMessageResponse) GsonUtils.fromJsonIgnoreException(hTTPResponseSendMessageCmd.getContentString(), GetMessageResponse.class);
                    if (getMessageResponse != null && TextUtils.equals(getMessageResponse.status, "success")) {
                        return getMessageResponse.message;
                    }
                    return "";
                }
                statusCode = hTTPResponseSendMessageCmd.getStatusCode();
            } else {
                statusCode = -1;
            }
            CastMonitor monitor = ContextManager.getMonitor(this.mCastContext);
            String string = bDLinkServiceInfo.toString();
            String strValueOf = String.valueOf(23110002);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("bdlink http error, status code is ");
            sb4.append(statusCode);
            monitor.sentBDLinkSinkSendFailureMessageEvent(statusCode, string, "", strValueOf, StringBuilderCache.release(sb4));
            return "";
        }
        return null;
    }

    @Override // com.byted.link.sink.impl.IBDLinkSink
    public void send(final BDLinkServiceInfo bDLinkServiceInfo, final String str, final ISendResultListener iSendResultListener) throws JSONException {
        if (bDLinkServiceInfo != null && !TextUtils.isEmpty(bDLinkServiceInfo.ip) && bDLinkServiceInfo.port >= 0) {
            ContextManager.getMonitor(this.mCastContext).sentBDLinkSinkSendMessageEvent(bDLinkServiceInfo.toString(), str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send BDLinkServiceInfo:");
            sb.append(bDLinkServiceInfo);
            sb.append(",  message:");
            sb.append(str);
            Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb));
            this.sendMessageThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkImpl.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    BDLinkSinkImpl bDLinkSinkImpl = BDLinkSinkImpl.this;
                    BDLinkServiceInfo bDLinkServiceInfo2 = bDLinkServiceInfo;
                    HTTPResponse hTTPResponseSendMessageCmd = bDLinkSinkImpl.sendMessageCmd(bDLinkServiceInfo2.ip, bDLinkServiceInfo2.port, str);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("send BDLinkServiceInfo:");
                    sb2.append(bDLinkServiceInfo);
                    sb2.append(",  message:");
                    sb2.append(str);
                    sb2.append(",result:");
                    sb2.append(hTTPResponseSendMessageCmd);
                    Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb2));
                    if (hTTPResponseSendMessageCmd != null) {
                        if (hTTPResponseSendMessageCmd.getStatusCode() == 200) {
                            ISendResultListener iSendResultListener2 = iSendResultListener;
                            if (iSendResultListener2 != null) {
                                iSendResultListener2.onSuccess();
                            }
                            ContextManager.getMonitor(BDLinkSinkImpl.this.mCastContext).sentBDLinkSinkSendSuccessMessageEvent(bDLinkServiceInfo.toString(), str);
                            return;
                        }
                        ISendResultListener iSendResultListener3 = iSendResultListener;
                        if (iSendResultListener3 != null) {
                            String clientId = BDLinkSinkImpl.this.getClientId(bDLinkServiceInfo);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("bdlink http error, status code is ");
                            sb3.append(hTTPResponseSendMessageCmd.getStatusCode());
                            iSendResultListener3.onError(clientId, 23110002, StringBuilderCache.release(sb3));
                        }
                        CastMonitor monitor = ContextManager.getMonitor(BDLinkSinkImpl.this.mCastContext);
                        int statusCode = hTTPResponseSendMessageCmd.getStatusCode();
                        String string = bDLinkServiceInfo.toString();
                        String strValueOf = String.valueOf(23110002);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("bdlink http error, status code is ");
                        sb4.append(hTTPResponseSendMessageCmd.getStatusCode());
                        monitor.sentBDLinkSinkSendFailureMessageEvent(statusCode, string, "", strValueOf, StringBuilderCache.release(sb4));
                        return;
                    }
                    ISendResultListener iSendResultListener4 = iSendResultListener;
                    if (iSendResultListener4 != null) {
                        iSendResultListener4.onError(BDLinkSinkImpl.this.getClientId(bDLinkServiceInfo), 23110001, "bdlink no response");
                    }
                    ContextManager.getMonitor(BDLinkSinkImpl.this.mCastContext).sentBDLinkSinkSendFailureMessageEvent(-1, bDLinkServiceInfo.toString(), "", String.valueOf(23110001), "bdlink no response");
                }
            });
        }
    }

    public HTTPResponse sendMessageCmd(String str, int i, String str2) throws JSONException {
        String str3;
        Message message = new Message();
        List<String> localIpAddr = NetworkUtil.getLocalIpAddr(this.mCastContext);
        if (localIpAddr != null && localIpAddr.size() >= 1) {
            String strFilterIp = localIpAddr.get(0);
            if (localIpAddr.size() > 1) {
                List<BDLinkServiceInfo> registerList = getRegisterList();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("local multiple ip before send message sourceIp:");
                sb.append(this.sourceIp);
                sb.append(",subscribe ip:");
                if (registerList != null && registerList.size() > 0) {
                    str3 = registerList.get(0).ip;
                } else {
                    str3 = "null";
                }
                sb.append(str3);
                Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(this.sourceIp)) {
                    strFilterIp = NetworkUtil.filterIp(localIpAddr, this.sourceIp);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("local multiple ip before send message, final ip:");
                    sb2.append(strFilterIp);
                    sb2.append(" by source ip:");
                    sb2.append(this.sourceIp);
                    Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb2));
                } else if (registerList != null && registerList.size() > 0 && !TextUtils.isEmpty(registerList.get(0).ip)) {
                    strFilterIp = NetworkUtil.filterIp(localIpAddr, registerList.get(0).ip);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("local multiple ip before send message, final ip:");
                    sb3.append(strFilterIp);
                    sb3.append(" by subscribeList ip:");
                    sb3.append(registerList.get(0).ip);
                    Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb3));
                }
            }
            message.name = this.serverName;
            message.ip = strFilterIp;
            message.port = this.bdLinkSinkServer.getHTTPPort();
            message.message = str2;
            message.name = this.serverName;
            fillDramaInfo(str, message);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("sendMessageCmd message:");
            sb4.append(message);
            Logger.i("BDLinkSinkImpl", StringBuilderCache.release(sb4));
            IBrowseDataListener iBrowseDataListener = this.browseDataListener;
            if (iBrowseDataListener != null) {
                message.data = iBrowseDataListener.getBrowseData();
            }
            String jsonIgnoreException = GsonUtils.toJsonIgnoreException(message);
            HTTPRequest hTTPRequest = new HTTPRequest(this.mCastContext);
            hTTPRequest.setMethod("POST");
            hTTPRequest.setURI("/");
            hTTPRequest.setTimeout(this.messageTimeout);
            hTTPRequest.setHeader("version", 1);
            String strEncodeToString = Base64.encodeToString(jsonIgnoreException.getBytes(), 2);
            String strEncode = SecurityUtil.encode(strEncodeToString);
            hTTPRequest.setContent(strEncode);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("send http request ip:");
            sb5.append(str);
            sb5.append(", port:");
            sb5.append(i);
            sb5.append(", content:");
            sb5.append(jsonIgnoreException);
            sb5.append(", base64:");
            sb5.append(strEncodeToString);
            sb5.append(", encryptContent:");
            sb5.append(strEncode);
            Logger.d("BDLinkSinkImpl", StringBuilderCache.release(sb5));
            return hTTPRequest.post(this.context, "sink", str, i);
        }
        return null;
    }
}
