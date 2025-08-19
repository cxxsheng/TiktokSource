package X;

import O.O;
import Y.ARunnableS169S0000000_47;
import Y.ARunnableS178S0200000_47;
import Y.ARunnableS383S0100000_47;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.Constants;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.DeviceInfoManager;
import com.byted.cast.common.DialSinkReceiver;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.Logger;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.PreferenceUtils;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.IAppCommonDataListener;
import com.byted.cast.common.api.IBindSdkInfoListener;
import com.byted.cast.common.api.IBrowseDataListener;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.common.api.cloud.ICastIdListener;
import com.byted.cast.common.api.multiple.IMultipleActiveControl;
import com.byted.cast.common.api.multiple.IMultipleLoader;
import com.byted.cast.common.api.pin.IQRListener;
import com.byted.cast.common.async.ConcurrentSubject;
import com.byted.cast.common.async.Observer;
import com.byted.cast.common.auth.ICastAuth;
import com.byted.cast.common.bean.SinkDeviceInfo;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.ConfigManager;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.network.NetworkManager;
import com.byted.cast.common.network.NetworkMonitor;
import com.byted.cast.common.pin.QRPinNetWork;
import com.byted.cast.common.sink.CallbackServerInfo;
import com.byted.cast.common.sink.CastInfo;
import com.byted.cast.common.sink.ClientInfo;
import com.byted.cast.common.sink.IPreemptListener;
import com.byted.cast.common.sink.IServer;
import com.byted.cast.common.sink.IServerListener;
import com.byted.cast.common.sink.ServerInfo;
import com.byted.cast.common.sink.ServiceInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.sink.ByteCastSinkImpl$11;
import com.ss.cast.sink.api.ByteCastSink;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Bb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2212041Bb5 {
    public ICastSink LIZ;
    public ICastSink LIZIZ;
    public ICastSink LIZJ;
    public ICastSink LIZLLL;
    public ICastSink LJ;
    public ICastSink LJFF;
    public ICastSink LJI;
    public ICastSink LJII;
    public ICastSink LJIIIIZZ;
    public ICastSink LJIIIZ;
    public final IServer LJIIJ;
    public final Map<String, ICastSink> LJIIJJI;
    public final Map<String, IMultipleLoader> LJIIL;
    public final Map<String, IMultipleActiveControl> LJIILIIL;
    public final Map<String, CastInfo> LJIILJJIL;
    public final ExecutorC2017707oa LJIILL;
    public volatile int LJIILLIIL;
    public volatile AtomicInteger LJIIZILJ;
    public final C2212131BbE LJIJ;
    public ICastAuth LJIJI;
    public List<String> LJIJJ;
    public String LJIJJLI;
    public Context LJIL;
    public Config LJJ;
    public IServerListener LJJI;
    public ByteCastSinkImpl$11 LJJIFFI;
    public volatile boolean LJJII;
    public final List<IBindSdkInfoListener> LJJIII;
    public final Map<String, CallbackServerInfo> LJJIIJ;
    public ConcurrentSubject<CallbackServerInfo> LJJIIJZLJL;
    public final Object LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public ScheduledExecutorService LJJIJIIJI;
    public final String LJJIJIIJIL;
    public volatile boolean LJJIJIL;
    public IQRListener LJJIJL;
    public NetworkMonitor LJJIJLIJ;
    public final ContextManager.CastContext LJJIL;
    public IBrowseDataListener LJJIZ;
    public int LJJJ;
    public final C2211991Bb0 LJJJI;
    public String LJJJIL;
    public final C2212311BbW LJJJJ;
    public QRPinNetWork LJJJJI;

    public final void LJIIIZ() {
        synchronized (this.LJJIIZ) {
            this.LJJIIJZLJL = new ConcurrentSubject<>();
        }
    }

    public final void LIZJ() {
        synchronized (this.LJJIIZ) {
            if (this.LJJIIJZLJL == null) {
                LJIIIZ();
            }
            if (this.LJJIIJZLJL.getObserverSize() == 0) {
                ConcurrentSubject<CallbackServerInfo> concurrentSubject = this.LJJIIJZLJL;
                concurrentSubject.setTimeout(20L, TimeUnit.SECONDS);
                concurrentSubject.addObserver(new Observer<CallbackServerInfo>() { // from class: X.1Bb8
                    public boolean LIZ;

                    @Override // com.byted.cast.common.async.Observer
                    public final void exception(Exception exc) {
                        if (this.LIZ && (exc instanceof TimeoutException)) {
                            Logger.d("ByteCastSinkImpl", "timeout, startServer success, so no need handle it.");
                        }
                    }

                    @Override // com.byted.cast.common.async.Observer
                    public final void call(CallbackServerInfo callbackServerInfo) throws JSONException {
                        CallbackServerInfo callbackServerInfo2 = callbackServerInfo;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("call: serviceId:");
                        sb.append(callbackServerInfo2.serviceId);
                        sb.append(", serverInfo:");
                        sb.append(callbackServerInfo2.serverInfo);
                        Logger.d("ByteCastSinkImpl", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("call: mCachedService.size():");
                        sb2.append(((HashMap) this.LIZIZ.LJJIIJ).size());
                        sb2.append(", castSinkMap.size():");
                        sb2.append(((ConcurrentHashMap) this.LIZIZ.LJIIJJI).size());
                        Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb2));
                        ServerInfo serverInfo = callbackServerInfo2.serverInfo;
                        serverInfo.appendPortInfo(this.LIZIZ.LJJIIJ);
                        Logger.i("ByteCastSinkImpl", "will notify onStart");
                        this.LIZIZ.getClass();
                        IServerListener iServerListener = this.LIZIZ.LJJI;
                        if (iServerListener != null) {
                            iServerListener.onStart(callbackServerInfo2.serviceId, serverInfo);
                        }
                        ContextManager.getMonitor(this.LIZIZ.LJJIL).sendSinkEvent("bytecast_start_server_success", String.valueOf(callbackServerInfo2.serviceId));
                        if (((HashMap) this.LIZIZ.LJJIIJ).size() == ((ConcurrentHashMap) this.LIZIZ.LJIIJJI).size()) {
                            this.LIZ = true;
                            ((HashMap) this.LIZIZ.LJJIIJ).clear();
                            ConcurrentSubject<CallbackServerInfo> concurrentSubject2 = this.LIZIZ.LJJIIJZLJL;
                            if (concurrentSubject2 != null) {
                                concurrentSubject2.dispose();
                                this.LIZIZ.LJJIIJZLJL.clearObservers();
                            }
                            if (this.LIZIZ.LIZ != null && !TextUtils.isEmpty(DialSinkReceiver.sourceAddress)) {
                                DialSinkReceiver.post();
                            }
                        }
                    }
                });
            }
        }
    }

    public final void LJIIJ() {
        if (!this.LJJIJ) {
            return;
        }
        Logger.d("ByteCastSinkImpl", "requestQRPingInfo ");
        if (this.LJJIJL != null) {
            Logger.d("ByteCastSinkImpl", "requestQRPingInfo mQRListener != null || mPinListener != null");
            if (Dispatcher.getInstance().taskIsAlive("qrcode_ping_timeout")) {
                Dispatcher.getInstance().shutdownScheduleService("qrcode_ping_timeout");
            }
            Dispatcher.getInstance().schedule("qrcode_ping_timeout", new ARunnableS383S0100000_47(this, 8), 3300, 1);
        }
    }

    public final void LJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("com.ss.cast:sink-link", "6.72.0.15");
            jSONObject.put("com.ss.cast:sink-bdlink", "6.72.0.15");
            jSONObject.put("com.ss.cast:sink-bddlna", "6.72.0.15");
            ICastSink iCastSink = this.LIZLLL;
            if (iCastSink != null) {
                jSONObject.put("com.ss.cast:sink-mirror", iCastSink.getVersion());
            }
            ICastSink iCastSink2 = this.LIZJ;
            if (iCastSink2 != null) {
                jSONObject.put("com.ss.cast:sink-airplay", iCastSink2.getVersion());
            }
            ICastSink iCastSink3 = this.LJFF;
            if (iCastSink3 != null) {
                jSONObject.put("com.hpplay.sdk:lesink", iCastSink3.getVersion());
            }
            ICastSink iCastSink4 = this.LJI;
            if (iCastSink4 != null) {
                jSONObject.put("com.ss.cast:sink-bdcloud", iCastSink4.getVersion());
            }
            ICastSink iCastSink5 = this.LJII;
            if (iCastSink5 != null) {
                jSONObject.put("com.ss.cast:sink-bdcloud", iCastSink5.getVersion());
            }
            ICastSink iCastSink6 = this.LJIIIIZZ;
            if (iCastSink6 != null) {
                jSONObject.put("com.ss.cast:sink-dial", iCastSink6.getVersion());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.sin1.byt5", "gve", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Logger.i("ByteCastSinkImpl", O.C("protocols version:", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        ContextManager.getMonitor(this.LJJIL).sendSinkEvent("ByteCast_Sink_Get_Protocols_Version", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public final void LIZIZ() {
        if (this.LIZ != null && !this.LJIJJ.contains("BDLink")) {
            ((HashMap) this.LJIILIIL).remove("BDLink");
            this.LIZ.destroy();
            this.LIZ = null;
        }
        if (this.LIZJ != null && !this.LJIJJ.contains("BDAirPlay")) {
            ((HashMap) this.LJIILIIL).remove("BDAirPlay");
            this.LIZJ.destroy();
            this.LIZJ = null;
        }
        if (this.LIZIZ != null && !this.LJIJJ.contains("BDDLNA")) {
            ((HashMap) this.LJIILIIL).remove("BDDLNA");
            this.LIZIZ.destroy();
            this.LIZIZ = null;
        }
        if (this.LIZLLL != null && !this.LJIJJ.contains("ByteLink")) {
            ((HashMap) this.LJIILIIL).remove("ByteLink");
            this.LIZLLL.destroy();
            this.LIZLLL = null;
        }
        if (this.LJ != null && !this.LJIJJ.contains("UsbSink")) {
            ((HashMap) this.LJIILIIL).remove("UsbSink");
            this.LJ.destroy();
            this.LJ = null;
        }
        if (this.LJFF != null && (!this.LJIJJ.contains("LeLink") || !TextUtils.isEmpty(this.LJJ.getLelinkAppId()) || !TextUtils.isEmpty(this.LJJ.getLelinkAppSecret()))) {
            ((HashMap) this.LJIILIIL).remove("LeLink");
            this.LJFF.destroy();
            this.LJFF = null;
        }
        if (this.LJI != null && !this.LJIJJ.contains("BDCloud")) {
            ((HashMap) this.LJIILIIL).remove("BDCloud");
            this.LJI.destroy();
            this.LJI = null;
        }
        if (this.LJII != null && !this.LJIJJ.contains("ChromeCast")) {
            ((HashMap) this.LJIILIIL).remove("ChromeCast");
            this.LJII.destroy();
            this.LJII = null;
        }
        if (this.LJIIIIZZ != null && !this.LJIJJ.contains("DIAL")) {
            ((HashMap) this.LJIILIIL).remove("DIAL");
            this.LJIIIIZZ.destroy();
            this.LJIIIIZZ = null;
        }
        if (this.LJIIIZ != null && !this.LJIJJ.contains("VastCast")) {
            ((HashMap) this.LJIILIIL).remove("VastCast");
            this.LJIIIZ.destroy();
            this.LJIIIZ = null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJI() {
        ICastSink iCastSink;
        ICastSink iCastSink2;
        ICastSink iCastSink3;
        ICastSink iCastSink4;
        ICastSink iCastSink5;
        ICastSink iCastSink6;
        ICastSink iCastSink7;
        ICastSink iCastSink8;
        StringBuffer stringBuffer = new StringBuffer();
        if (this.LJIJJ == null) {
            this.LJIJJ = new CopyOnWriteArrayList();
        }
        if (this.LJIJJ.size() > 0) {
            for (String str : this.LJIJJ) {
                if (TextUtils.isEmpty(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("castSinkMap:handleModulePriorityImpl protocol empty, protocols:");
                    sb.append(this.LJIJJ);
                    Logger.w("ByteCastSinkImpl", StringBuilderCache.release(sb));
                } else {
                    str.getClass();
                    switch (str.hashCode()) {
                        case -2023507661:
                            if (!str.equals("LeLink") || (iCastSink8 = this.LJFF) == null) {
                                break;
                            } else {
                                ((ConcurrentHashMap) this.LJIIJJI).put("LeLink", iCastSink8);
                                stringBuffer.append("LeLink,");
                                break;
                            }
                            break;
                        case -1803213502:
                            if (!str.equals("ByteLink") || this.LIZLLL == null) {
                                break;
                            } else {
                                Logger.i("ByteCastSinkImpl", "castSinkMap put BYTELINK");
                                ((ConcurrentHashMap) this.LJIIJJI).put("ByteLink", this.LIZLLL);
                                stringBuffer.append("ByteLink,");
                                break;
                            }
                        case -1147049013:
                            if (!str.equals("VastCast") || (iCastSink7 = this.LJIIIZ) == null) {
                                break;
                            } else {
                                ((ConcurrentHashMap) this.LJIIJJI).put("VastCast", iCastSink7);
                                stringBuffer.append("VastCast,");
                                break;
                            }
                        case -108862212:
                            if (!str.equals("BDAirPlay") || (iCastSink6 = this.LIZJ) == null) {
                                break;
                            } else {
                                ((ConcurrentHashMap) this.LJIIJJI).put("BDAirPlay", iCastSink6);
                                stringBuffer.append("BDAirPlay,");
                                break;
                            }
                            break;
                        case 2098032:
                            if (!str.equals("DIAL") || (iCastSink5 = this.LJIIIIZZ) == null) {
                                break;
                            } else {
                                ((ConcurrentHashMap) this.LJIIJJI).put("DIAL", iCastSink5);
                                stringBuffer.append("DIAL,");
                                break;
                            }
                            break;
                        case 457686803:
                            if (!str.equals("BDCloud") || (iCastSink4 = this.LJI) == null) {
                                break;
                            } else {
                                ((ConcurrentHashMap) this.LJIIJJI).put("BDCloud", iCastSink4);
                                stringBuffer.append("BDCloud,");
                                break;
                            }
                            break;
                        case 483315961:
                            if (!str.equals("ChromeCast") || (iCastSink3 = this.LJII) == null) {
                                break;
                            } else {
                                ((ConcurrentHashMap) this.LJIIJJI).put("ChromeCast", iCastSink3);
                                stringBuffer.append("ChromeCast,");
                                break;
                            }
                        case 1513836055:
                            if (!str.equals("UsbSink") || this.LJ == null) {
                                break;
                            } else {
                                Logger.i("ByteCastSinkImpl", "castSinkMap put USBSINK");
                                ((ConcurrentHashMap) this.LJIIJJI).put("UsbSink", this.LJ);
                                stringBuffer.append("UsbSink,");
                                break;
                            }
                            break;
                        case 1954424701:
                            if (!str.equals("BDDLNA") || (iCastSink2 = this.LIZIZ) == null) {
                                break;
                            } else {
                                ((ConcurrentHashMap) this.LJIIJJI).put("BDDLNA", iCastSink2);
                                stringBuffer.append("BDDLNA,");
                                break;
                            }
                        case 1954691932:
                            if (!str.equals("BDLink") || (iCastSink = this.LIZ) == null) {
                                break;
                            } else {
                                ((ConcurrentHashMap) this.LJIIJJI).put("BDLink", iCastSink);
                                stringBuffer.append("BDLink,");
                                break;
                            }
                    }
                }
            }
            ContextManager.getMonitor(this.LJJIL).setProtocols(this.LJIJJ.toString());
        }
        IServer iServer = this.LJIIJ;
        if (iServer != null) {
            iServer.addProtocols(this.LJIJJ);
        }
        int length = stringBuffer.length();
        if (length > 0) {
            stringBuffer = new StringBuffer(stringBuffer.substring(0, length - 1));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("protocols enabled:");
        sb2.append((Object) stringBuffer);
        Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb2));
    }

    public final void LIZLLL(Context context) {
        ServiceInfo serviceInfo;
        SinkDeviceInfo sinkDeviceInfo = new SinkDeviceInfo();
        sinkDeviceInfo.name = this.LJJ.getServiceName();
        sinkDeviceInfo.version = "6.72.0.15";
        sinkDeviceInfo.deviceId = this.LJJ.getDeviceId();
        sinkDeviceInfo.appId = this.LJJ.getAppId();
        sinkDeviceInfo.userId = this.LJJ.getUserId();
        sinkDeviceInfo.sessionId = TeaEventTrack.getInstance().sessionID;
        sinkDeviceInfo.castId = this.LJJJIL;
        sinkDeviceInfo.isSupportPlayList = true;
        IBrowseDataListener iBrowseDataListener = this.LJJIZ;
        if (iBrowseDataListener != null) {
            sinkDeviceInfo.data = iBrowseDataListener.getBrowseData();
        }
        ICastSink iCastSink = this.LIZ;
        if (iCastSink != null && (serviceInfo = iCastSink.getServiceInfo()) != null) {
            int i = serviceInfo.port;
            if (i <= 0) {
                i = 3530;
            }
            sinkDeviceInfo.port = i;
            sinkDeviceInfo.ip = serviceInfo.ip;
        }
        ICastSink iCastSink2 = this.LIZLLL;
        if (iCastSink2 != null) {
            ServiceInfo serviceInfo2 = iCastSink2.getServiceInfo();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestQRPingInfo  bytelinkSink.getServiceInfo():");
            sb.append(serviceInfo2);
            Logger.d("ByteCastSinkImpl", StringBuilderCache.release(sb));
            if (serviceInfo2 != null) {
                int i2 = serviceInfo2.portMirror;
                if (i2 <= 0) {
                    i2 = 3230;
                }
                sinkDeviceInfo.portMirror = i2;
            }
        }
        DeviceInfoManager.getInstance().saveLocalSinkDeviceInfo(context, sinkDeviceInfo);
    }

    public final void LJFF(Config config) {
        String[] strArrSplit;
        if (config == null) {
            return;
        }
        boolean zIsEnableDebug = config.isEnableDebug();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Is debug open? ");
        sb.append(zIsEnableDebug);
        Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
        Constants.isDebugMode = zIsEnableDebug;
        Logger.setEnable(zIsEnableDebug);
        String localProtocols = config.getLocalProtocols();
        if (!TextUtils.isEmpty(localProtocols)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parseProtocols: ");
            sb2.append(localProtocols);
            Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb2));
            if (this.LJIJJ == null) {
                this.LJIJJ = new CopyOnWriteArrayList();
            }
            ((CopyOnWriteArrayList) this.LJIJJ).clear();
            if (!TextUtils.isEmpty(localProtocols) && (strArrSplit = localProtocols.split(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length >= 1) {
                ((CopyOnWriteArrayList) this.LJIJJ).addAll(Arrays.asList(strArrSplit));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("parseProtocols: protocols: ");
                sb3.append(this.LJIJJ);
                Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb3));
            }
        }
        if (!config.isInitialModeBind()) {
            ILogger logger = config.getLogger();
            if (logger != null) {
                Logger.setLogger(logger);
            }
            IAppCommonDataListener commonDataListener = config.getCommonDataListener();
            if (commonDataListener != null) {
                ContextManager.getMonitor(this.LJJIL).setAppCommonDataListener(commonDataListener);
                TeaEventTrack.getInstance().setAppCommonDataListener(commonDataListener);
            }
            if (!this.LJJII && config.getBindSdkInfoListeners() != null && config.getBindSdkInfoListeners().size() > 0) {
                for (IBindSdkInfoListener iBindSdkInfoListener : config.getBindSdkInfoListeners()) {
                    if (iBindSdkInfoListener != null) {
                        ((ArrayList) this.LJJIII).add(new C2212271BbS(this, iBindSdkInfoListener));
                    }
                }
                this.LJJII = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1BbW] */
    /* JADX WARN: Type inference failed for: r14v1, types: [X.1BbE, com.byted.cast.common.sink.IPreemptListener] */
    public C2212041Bb5(final ContextManager.CastContext castContext) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.LJIIJJI = concurrentHashMap;
        HashMap map = new HashMap();
        this.LJIIL = map;
        HashMap map2 = new HashMap();
        this.LJIILIIL = map2;
        this.LJIILJJIL = new HashMap();
        this.LJIILL = new ExecutorC2017707oa();
        this.LJIILLIIL = 1;
        this.LJIIZILJ = new AtomicInteger(0);
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        ?? r14 = new IPreemptListener() { // from class: X.1BbE
            @Override // com.byted.cast.common.sink.IPreemptListener
            public final /* synthetic */ void onPreempt(ClientInfo clientInfo) {
                IPreemptListener.CC.$default$onPreempt(this, clientInfo);
            }

            @Override // com.byted.cast.common.sink.IPreemptListener
            public final void onPreempt(String str, ClientInfo clientInfo) {
                boolean z;
                synchronized (this) {
                    TeaEventTrack.getInstance().trackSinkReceiverPreempt(str, "start");
                    if (clientInfo == null || (TextUtils.isEmpty(clientInfo.ip) && TextUtils.isEmpty(clientInfo.clientID))) {
                        Logger.w("ByteCastSinkImpl", "clientInfo is empty");
                        return;
                    }
                    if (TextUtils.isEmpty(clientInfo.ip)) {
                        TextUtils.isEmpty(clientInfo.clientID);
                    }
                    this.LIZ.getClass();
                    if (this.LIZ.LJIILLIIL == 1) {
                        C2212041Bb5 c2212041Bb5 = this.LIZ;
                        c2212041Bb5.getClass();
                        Logger.i("ByteCastSinkImpl", "remoteClientInfo");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("removeClientInfo, clientInfo: ");
                        sb.append(clientInfo);
                        Logger.d("ByteCastSinkImpl", StringBuilderCache.release(sb));
                        boolean zNotifyPreempt = false;
                        if (TextUtils.equals("ByteLink", str)) {
                            Logger.w("ByteCastSinkImpl", "ByteLink does not support preempt");
                            z = false;
                        } else {
                            z = false;
                            for (String str2 : ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).keySet()) {
                                ICastSink iCastSink = (ICastSink) ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).get(str2);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("notify not allow execute:");
                                sb2.append(str2);
                                Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb2));
                                if (iCastSink != null) {
                                    if (TextUtils.equals("ByteLink", str) && !TextUtils.equals(str, str2)) {
                                        iCastSink.notifyPreempt(false, clientInfo);
                                    } else if (!TextUtils.equals("ByteLink", str) && iCastSink.notifyPreempt(false, clientInfo)) {
                                        z = true;
                                    }
                                }
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("addClientInfo, notify allow execute: ");
                        sb3.append(str);
                        Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("addClientInfo, clientInfo: ");
                        sb4.append(clientInfo);
                        Logger.d("ByteCastSinkImpl", StringBuilderCache.release(sb4));
                        ICastSink iCastSink2 = (ICastSink) ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).get(str);
                        if (iCastSink2 != null && (zNotifyPreempt = iCastSink2.notifyPreempt(true, clientInfo))) {
                            TeaEventTrack.getInstance().trackSinkReceiverPreempt(str, "success");
                        } else {
                            TeaEventTrack.getInstance().trackSinkReceiverPreempt(str, "failure");
                        }
                        if (!TextUtils.equals("ByteLink", str)) {
                            if (zNotifyPreempt) {
                                if (!z) {
                                    c2212041Bb5.LJIIZILJ.incrementAndGet();
                                }
                            } else if (z) {
                                c2212041Bb5.LJIIZILJ.decrementAndGet();
                            }
                        }
                        return;
                    }
                    this.LIZ.getClass();
                    throw null;
                }
            }
        };
        this.LJIJ = r14;
        this.LJIJJ = new CopyOnWriteArrayList();
        this.LJJII = false;
        this.LJJIII = new ArrayList();
        this.LJJIIJ = new HashMap();
        this.LJJIIZ = new Object();
        this.LJJIIZI = false;
        this.LJJIJIIJIL = "0";
        this.LJJIJIL = false;
        this.LJJIJL = null;
        this.LJJJ = -1;
        this.LJJJI = new C2211991Bb0(this);
        this.LJJJIL = null;
        this.LJJJJ = new ICastIdListener() { // from class: X.1BbW
            @Override // com.byted.cast.common.api.cloud.ICastIdListener
            public final void onCastIdReceived(long j) {
                C2212041Bb5 c2212041Bb5 = this.LIZ;
                c2212041Bb5.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mCastIdListener castId： ");
                sb.append(j);
                Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
                c2212041Bb5.LJJJIL = String.valueOf(j);
                c2212041Bb5.LJIIJ();
                c2212041Bb5.LIZLLL(c2212041Bb5.LJIL);
            }
        };
        this.LJJJJI = new QRPinNetWork();
        this.LJJIL = castContext;
        Constants.sinkCastContext = castContext;
        new Object(castContext) { // from class: X.1Bbf
            public ICastSink LIZ;

            {
                ContextManager.getConfigManager(castContext);
            }
        };
        try {
            ICastSink iCastSink = (ICastSink) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.link.sink.impl.BDLinkSinkWrapper").newInstance();
            this.LIZ = iCastSink;
            iCastSink.setPreemptListener(r14);
            concurrentHashMap.put("BDLink", this.LIZ);
            map.put("BDLink", this.LIZ.getMultipleLoader());
            map2.put("BDLink", this.LIZ.getMultipleActiveControl());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDLinkSinkWrapper:");
            sb.append(this.LIZ);
            Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.cas.sin1.byt5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            ICastSink iCastSink2 = (ICastSink) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.dlna.sink.impl.BDDLNASinkWrapper").newInstance();
            this.LIZIZ = iCastSink2;
            iCastSink2.setPreemptListener(this.LJIJ);
            ((ConcurrentHashMap) this.LJIIJJI).put("BDDLNA", this.LIZIZ);
            ((HashMap) this.LJIIL).put("BDDLNA", this.LIZIZ.getMultipleLoader());
            ((HashMap) this.LJIILIIL).put("BDDLNA", this.LIZIZ.getMultipleActiveControl());
            Logger.i("ByteCastSinkImpl", "BDDLNASinkWrapper:" + this.LIZIZ);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.cas.sin1.byt5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.hpplay.sdk.sink.api.LelinkCast");
            ICastSink iCastSink3 = (ICastSink) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.lelink.sink.LelinkSinkWrapper").newInstance();
            this.LJFF = iCastSink3;
            iCastSink3.setPreemptListener(this.LJIJ);
            ((ConcurrentHashMap) this.LJIIJJI).put("LeLink", this.LJFF);
            ((HashMap) this.LJIIL).put("LeLink", this.LJFF.getMultipleLoader());
            ((HashMap) this.LJIILIIL).put("LeLink", this.LJFF.getMultipleActiveControl());
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.cas.sin1.byt5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            ICastSink iCastSink4 = (ICastSink) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.airplay.BDAirPlaySinkWrapper").newInstance();
            this.LIZJ = iCastSink4;
            iCastSink4.setPreemptListener(this.LJIJ);
            ((ConcurrentHashMap) this.LJIIJJI).put("BDAirPlay", this.LIZJ);
            ((HashMap) this.LJIIL).put("BDAirPlay", this.LIZJ.getMultipleLoader());
            ((HashMap) this.LJIILIIL).put("BDAirPlay", this.LIZJ.getMultipleActiveControl());
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.cas.sin1.byt5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            ICastSink iCastSink5 = (ICastSink) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.sink.api.BytelinkSinkWrapper").newInstance();
            this.LIZLLL = iCastSink5;
            iCastSink5.setPreemptListener(this.LJIJ);
            ((ConcurrentHashMap) this.LJIIJJI).put("ByteLink", this.LIZLLL);
            Logger.i("ByteCastSinkImpl", "castSinkMap put BYTELINK");
            ((HashMap) this.LJIIL).put("ByteLink", this.LIZLLL.getMultipleLoader());
            ((HashMap) this.LJIILIIL).put("ByteLink", this.LIZLLL.getMultipleActiveControl());
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.cas.sin1.byt5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            ICastSink iCastSink6 = (ICastSink) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.usbdisplaysink.UsbCastSinkWrapper").newInstance();
            this.LJ = iCastSink6;
            iCastSink6.setPreemptListener(this.LJIJ);
            ((ConcurrentHashMap) this.LJIIJJI).put("UsbSink", this.LJ);
            Logger.i("ByteCastSinkImpl", "castSinkMap put USBSINK");
            ((HashMap) this.LJIIL).put("UsbSink", this.LJ.getMultipleLoader());
            ((HashMap) this.LJIILIIL).put("UsbSink", this.LJ.getMultipleActiveControl());
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.s.cas.sin1.byt5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            ICastSink iCastSink7 = (ICastSink) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cloud.sink.impl.BDCloudSinkWrapper").newInstance();
            this.LJI = iCastSink7;
            if (iCastSink7 != null) {
                iCastSink7.addCastIdListener(this.LJJJJ);
            }
            this.LJI.setPreemptListener(this.LJIJ);
            ((ConcurrentHashMap) this.LJIIJJI).put("BDCloud", this.LJI);
            ((HashMap) this.LJIIL).put("BDCloud", this.LJI.getMultipleLoader());
            ((HashMap) this.LJIILIIL).put("BDCloud", this.LJI.getMultipleActiveControl());
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.s.cas.sin1.byt5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            th7.getMessage();
        }
        try {
            ICastSink iCastSink8 = (ICastSink) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.chromecast.sink.impl.ChromeCastSinkWrapper").newInstance();
            this.LJII = iCastSink8;
            iCastSink8.setPreemptListener(this.LJIJ);
            ((ConcurrentHashMap) this.LJIIJJI).put("ChromeCast", this.LJII);
            ((HashMap) this.LJIIL).put("ChromeCast", this.LJII.getMultipleLoader());
            ((HashMap) this.LJIILIIL).put("ChromeCast", this.LJII.getMultipleActiveControl());
        } catch (Throwable th8) {
            CatcherTrace.reportThrowable(th8, "c.s.cas.sin1.byt5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            th8.getMessage();
        }
        try {
            ICastSink iCastSink9 = (ICastSink) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.vcast.VastCastSinkWrapper").newInstance();
            this.LJIIIZ = iCastSink9;
            iCastSink9.setPreemptListener(this.LJIJ);
            ((ConcurrentHashMap) this.LJIIJJI).put("VastCast", this.LJIIIZ);
            Logger.i("ByteCastSinkImpl", "castSinkMap put VASTCAST");
            ((HashMap) this.LJIIL).put("VastCast", this.LJIIIZ.getMultipleLoader());
            ((HashMap) this.LJIILIIL).put("VastCast", this.LJIIIZ.getMultipleActiveControl());
        } catch (Throwable th9) {
            CatcherTrace.reportThrowable(th9, "c.s.cas.sin1.byt5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            th9.getMessage();
        }
        try {
            ICastSink iCastSink10 = (ICastSink) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.cast.dialcastsink.api.DIALCastSinkWrapper").newInstance();
            this.LJIIIIZZ = iCastSink10;
            iCastSink10.setPreemptListener(this.LJIJ);
            ((ConcurrentHashMap) this.LJIIJJI).put("DIAL", this.LJIIIIZZ);
            ((HashMap) this.LJIIL).put("DIAL", this.LJIIIIZZ.getMultipleLoader());
            ((HashMap) this.LJIILIIL).put("DIAL", this.LJIIIIZZ.getMultipleActiveControl());
        } catch (Throwable th10) {
            CatcherTrace.reportThrowable(th10, "c.s.cas.sin1.byt5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            th10.getMessage();
        }
        try {
            IServer iServer = (IServer) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.cast.discovery.ServerProxy").getConstructor(ICastSink.class, ICastSink.class).newInstance(this.LIZ, this.LIZLLL);
            this.LJIIJ = iServer;
            CastLogger castLogger = CastLogger.getInstance();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mServerProxy is ");
            sb2.append(iServer);
            castLogger.d("ByteCastSinkImpl", StringBuilderCache.release(sb2));
        } catch (Throwable th11) {
            CatcherTrace.reportThrowable(th11, "c.s.cas.sin1.byt5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            CastLogger castLogger2 = CastLogger.getInstance();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mServerProxy reflect exception ");
            sb3.append(th11);
            castLogger2.d("ByteCastSinkImpl", StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = new StringBuilder("There is ");
        if (this.LIZ != null) {
            sb4.append("BDLink ");
        }
        if (this.LIZIZ != null) {
            sb4.append("BDDLNA ");
        }
        if (this.LIZLLL != null) {
            sb4.append("ByteLink ");
        }
        if (this.LJ != null) {
            sb4.append("UsbSink ");
        }
        if (this.LIZJ != null) {
            sb4.append("BDAirPlay ");
        }
        if (this.LJFF != null) {
            sb4.append("LeLink ");
        }
        if (this.LJI != null) {
            sb4.append("BDCloud ");
        }
        if (this.LJII != null) {
            sb4.append("ChromeCast ");
        }
        if (this.LJIIIIZZ != null) {
            sb4.append("DIAL ");
        }
        sb4.append("in the system.");
        Logger.i("ByteCastSinkImpl", sb4.toString());
    }

    public final void LIZ(Config config, ByteCastSink.AnonymousClass1 anonymousClass1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("authByLicense: projectId: ");
        sb.append(config.getProjectId());
        Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
        if (this.LJIJI == null) {
            this.LJIJI = ContextManager.getAuthManager(this.LJJIL);
        }
        this.LJIJI.init(config.getProjectId());
        this.LJIJI.verifyLicense(config.getLicensePath(), new C2212091BbA(this, anonymousClass1));
    }

    public final void LJIIL(Context context, final ByteCastSink.AnonymousClass1 anonymousClass1) throws JSONException {
        Logger.i("ByteCastSinkImpl", "setAuthByLocalOption");
        LIZIZ();
        LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set protocols by local protocols: ");
        sb.append(this.LJIJJ);
        Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
        CastMonitor monitor = ContextManager.getMonitor(this.LJJIL);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pkg:");
        sb2.append(context.getPackageName());
        sb2.append(",protocols:");
        sb2.append(this.LJIJJ);
        monitor.sendSinkEvent("ByteCast_SINK_Auth_LOCAL", StringBuilderCache.release(sb2));
        this.LJJIJ = true;
        this.LJIILL.execute(new Runnable() { // from class: X.1BbO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("set Auth by local, bind sdk info listener size:");
                sb3.append(((ArrayList) this.b.LJJIII).size());
                Logger.d("ByteCastSinkImpl", StringBuilderCache.release(sb3));
                IInitListener iInitListener = anonymousClass1;
                if (iInitListener != null) {
                    iInitListener.onSuccess();
                }
                Iterator it = ((ArrayList) this.b.LJJIII).iterator();
                while (it.hasNext()) {
                    ((IBindSdkInfoListener) it.next()).onByteCastSuccess();
                }
            }
        });
    }

    public final void LJIIJJI(String str, String str2, String str3) {
        CastInfo castInfo = (CastInfo) ((HashMap) this.LJIILJJIL).get(str);
        if (castInfo != null) {
            ContextManager.getMonitor(this.LJJIL).sendByteCastSinkEvent(str2, str3, castInfo.connectID, castInfo.toString());
        }
    }

    public final void LJIIIIZZ(Context context, Config config, ByteCastSink.AnonymousClass1 anonymousClass1) {
        String localProtocols = config.getLocalProtocols();
        if (!TextUtils.isEmpty(localProtocols)) {
            if (this.LIZ != null && localProtocols.contains("BDLink")) {
                this.LIZ.init(context, config, anonymousClass1);
            }
            if (this.LIZJ != null && localProtocols.contains("BDAirPlay")) {
                this.LIZJ.init(context, config, anonymousClass1);
            }
            if (this.LIZIZ != null && localProtocols.contains("BDDLNA")) {
                this.LIZIZ.init(context, config, anonymousClass1);
            }
            if (this.LIZLLL != null && localProtocols.contains("ByteLink")) {
                this.LIZLLL.init(context, config, anonymousClass1);
            }
            if (this.LJ != null && localProtocols.contains("UsbSink")) {
                this.LJ.init(context, config, anonymousClass1);
            }
            if (this.LJFF != null && localProtocols.contains("LeLink") && !TextUtils.isEmpty(config.getLelinkAppId()) && !TextUtils.isEmpty(config.getLelinkAppSecret())) {
                this.LJFF.init(context, config, anonymousClass1);
            }
            if (this.LJI != null && localProtocols.contains("BDCloud")) {
                this.LJI.init(context, config, anonymousClass1);
            }
            if (this.LJII != null && localProtocols.contains("ChromeCast")) {
                this.LJII.init(context, config, anonymousClass1);
            }
            if (this.LJIIIIZZ != null && localProtocols.contains("DIAL")) {
                this.LJIIIIZZ.init(context, config, anonymousClass1);
            }
            if (this.LJIIIZ != null && localProtocols.contains("VastCast")) {
                this.LJIIIZ.init(context, config, anonymousClass1);
            }
        }
    }

    public final synchronized void LJII(Context context, Config config, ByteCastSink.AnonymousClass1 anonymousClass1) {
        Constants.attachAppContext(context);
        this.LJIL = context;
        if (config == null) {
            anonymousClass1.onError(17010011, "Init with null config");
            return;
        }
        CastLogger castLogger = CastLogger.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: deviceId: ");
        sb.append(config.getDeviceId());
        sb.append(", originDeviceId: ");
        sb.append(config.getOriginDeviceId());
        sb.append(", sinkVersion: ");
        sb.append("6.72.0.15");
        castLogger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
        ConfigManager.getInstance().init(config);
        ContextManager.getConfigManager(this.LJJIL).init(config);
        ContextManager.getMonitor(null).initSessionID(config.getDeviceId(), config.getAppId(), config.getProjectId(), "sink");
        ContextManager.getMonitor(null).init(context, config.getDeviceId(), config.getMonitor());
        TeaEventTrack.getInstance().initSessionID(config.getProjectId());
        ContextManager.getMonitor(null).sendByteCastAuthEvent("start", -1);
        TeaEventTrack.getInstance().trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_AUTH, new HashMap<String, String>() { // from class: com.ss.cast.sink.ByteCastSinkImpl$1
            {
                put("state", "start");
                put("origin_from", "0");
            }
        });
        if (TextUtils.isEmpty(config.getProjectId())) {
            anonymousClass1.onError(17010019, "Init with empty projectId");
            return;
        }
        NetworkManager.start(Constants.sAppContext, this.LJJIL);
        LJFF(config);
        if (TextUtils.equals(this.LJJIJIIJIL, ProfileManager.VERSION) && this.LJJIJIIJI == null) {
            ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);
            this.LJJIJIIJI = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
            scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool.scheduleAtFixedRate(new ARunnableS169S0000000_47(0), 0L, 1000L, TimeUnit.MILLISECONDS);
        }
        this.LJJ = config;
        this.LJJJJI = new QRPinNetWork(config.getNetAdapter());
        LIZJ();
        LJIIIIZZ(context, config, anonymousClass1);
        ((ConcurrentHashMap) this.LJIIJJI).clear();
        if (config.isInitialModeBind()) {
            Logger.i("ByteCastSinkImpl", "local verify");
            LJIIL(context, anonymousClass1);
        } else {
            Logger.i("ByteCastSinkImpl", "license verify");
            LIZ(config, anonymousClass1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pullRemoteConfig: isByteUserToB=");
            sb2.append(PreferenceUtils.isByteUserToB());
            Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb2));
            if (PreferenceUtils.isByteUserToB()) {
                Dispatcher.getInstance().enqueue(new ARunnableS178S0200000_47(this, config, 1));
            }
        }
        IServer iServer = this.LJIIJ;
        if (iServer != null) {
            iServer.init(context, config);
        }
        if (this.LJJIJLIJ == null) {
            this.LJJIJLIJ = new NetworkMonitor(this.LJJIL, 1, 300, new NetworkMonitor.INetworkChangeListener() { // from class: X.1Bbe
                @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
                public final void onLost(NetworkUtil.NetworkType networkType) {
                }

                @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
                public final void onAvailable(NetworkUtil.NetworkType networkType, NetworkUtil.NetworkType networkType2) {
                    C2212041Bb5 c2212041Bb5 = this.LIZ;
                    c2212041Bb5.LIZLLL(c2212041Bb5.LJIL);
                    c2212041Bb5.LJIIJ();
                }
            });
        }
        this.LJJIJLIJ.start();
        LIZLLL(this.LJIL);
        LJIIJ();
        LJ();
    }
}
