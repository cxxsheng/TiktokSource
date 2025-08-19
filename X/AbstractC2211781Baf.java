package X;

import Y.ARunnableS11S0310000_47;
import Y.ARunnableS383S0100000_47;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.IConnectListener;
import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.api.PlayerInfo;
import com.byted.cast.common.bean.PrivateStateConfig;
import com.byted.cast.common.bean.SourceDeviceInfo;
import com.byted.cast.common.bean.StatusInfo;
import com.byted.cast.common.config.IMediaInfoListener;
import com.byted.cast.common.source.IPlayerListener;
import com.byted.cast.common.source.ISinkDeviceInfoListener;
import com.byted.cast.common.source.ISinkRuntimeInfoListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.threadpool.CastThreadExecutorsUtils;
import com.byted.cast.common.threadpool.CastThreadFactory;
import com.byted.cast.common.threadpool.CastThreadPoolExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.api.Cmd;
import com.ss.cast.command.bean.api.EncryptCmd;
import com.ss.cast.command.bean.api.PlayControlInfo;
import com.ss.cast.command.bean.impl.cmd.PlayCmd;
import com.ss.cast.command.bean.impl.request.AddVolumeRequest;
import com.ss.cast.command.bean.impl.request.GetDeviceInfoRequest;
import com.ss.cast.command.bean.impl.request.GetStatusInfoRequest;
import com.ss.cast.command.bean.impl.request.PlayRequest;
import com.ss.cast.command.bean.impl.request.SeekRequest;
import com.ss.cast.command.bean.impl.request.SubVolumeRequest;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;

/* renamed from: X.1Baf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2211781Baf {
    public final TransmitHandler LIZIZ;
    public final HandlerC2211631BaQ LIZLLL;
    public IMediaInfoListener LJ;
    public CastThreadPoolExecutor LJFF;
    public CastThreadPoolExecutor LJI;
    public volatile ServiceInfo LJIIIIZZ;
    public final ContextManager.CastContext LJIIIZ;
    public final CastLogger LJIIJ;
    public final CastMonitor LJIIJJI;
    public final SourceMonitor LJIIL;
    public final TeaEventTrack LJIILJJIL;
    public C2211811Bai LJIILL;
    public IConnectListener LJIILLIIL;
    public ISinkDeviceInfoListener LJIIZILJ;
    public PthreadHandlerThreadV2 LJIJI;
    public HandlerC2211641BaR LJIJJ;
    public String LJIJJLI;
    public ISinkRuntimeInfoListener LJJI;
    public final C2211791Bag LIZ = new C2211791Bag();
    public final AtomicLong LIZJ = new AtomicLong(0);
    public final ExecutorService LJII = CastThreadExecutorsUtils.newSingleThreadExecutor(new CastThreadFactory("SourceControlReceiveCommand"));
    public String LJIILIIL = "";
    public final Map<String, C2211511BaE> LJIJ = new ConcurrentHashMap();
    public final Map<String, ISinkDeviceInfoListener> LJIL = new ConcurrentHashMap();
    public int LJJ = 0;
    public int LJJIFFI = 0;
    public final C2211501BaD LJJII = new C2211501BaD(this);

    public abstract void LJIIIZ(String str, boolean z);

    public abstract void LJIIJJI(ServiceInfo serviceInfo, String str);

    public abstract String LJIILLIIL(Object obj);

    public final void LJI() {
        this.LJIIJ.i("AbstractSourceControl", "playSuccess");
        C2211811Bai c2211811Bai = this.LJIILL;
        if (c2211811Bai != null) {
            c2211811Bai.onPlayCommandSuccess();
        }
        LJIILL();
    }

    public final void LJIILL() {
        if (!C2211531BaG.LIZJ(this.LJIIIZ)) {
            return;
        }
        if (this.LJIJI == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Private-State");
            this.LJIJI = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        if (this.LJIJJ == null) {
            final Looper looper = this.LJIJI.getLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.1BaR
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        super.handleMessage(message);
                        if (message.what == 1) {
                            AbstractC2211781Baf abstractC2211781Baf = this.r;
                            abstractC2211781Baf.LJIIJ.i("AbstractSourceControl", "getStatusInfo");
                            abstractC2211781Baf.LJIILIIL(new GetStatusInfoRequest(null), null);
                        }
                    } finally {
                        StackCarrier.restore();
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "AbstractSourceControl_checkAndCreateStateThread_stateHandler");
            this.LJIJJ = (HandlerC2211641BaR) transmitHandler;
        }
        HandlerC2211641BaR handlerC2211641BaR = this.LJIJJ;
        if (handlerC2211641BaR == null) {
            this.LJIIJ.i("AbstractSourceControl", " startQueryTransportState handler is null");
        } else {
            QmiHandler.removeMessages2(handlerC2211641BaR, 1);
            sendEmptyMessageDelayed(1, 1000L);
        }
    }

    public final void LIZ() {
        long jElapsedRealtime = ((long) ((SystemClock.elapsedRealtime() - this.LIZ.LIZ) * this.LIZ.LIZIZ)) + this.LIZ.LIZJ;
        if (this.LJIILL != null && this.LIZ.LIZLLL > 0) {
            this.LJIILL.onPositionUpdate(this.LIZ.LIZLLL, Math.min(Math.abs(jElapsedRealtime), Math.abs(this.LIZ.LIZLLL)));
        }
        if (this.LIZJ.getAndIncrement() % 100 == 1) {
            CastLogger castLogger = this.LJIIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calculateProgress, count: ");
            sb.append(this.LIZJ.get());
            sb.append(", position: ");
            sb.append(jElapsedRealtime);
            sb.append(", duration: ");
            sb.append(this.LIZ.LIZLLL);
            castLogger.i("AbstractSourceControl", StringBuilderCache.release(sb));
        }
        if (this.LIZ.LJ) {
            QmiHandler.removeCallbacksAndMessages2(this.LIZIZ, null);
            this.LIZIZ.postDelayed(new ARunnableS383S0100000_47(this, 21), 1000L);
        }
    }

    public final void LJIILJJIL(String str) {
        Message message = new Message();
        message.obj = str;
        sendMessageDelayed(message, 5000L);
    }

    public static boolean LIZLLL(BaseCmd baseCmd) {
        if (baseCmd == null) {
            return false;
        }
        if (!(baseCmd instanceof GetStatusInfoRequest) && !(baseCmd instanceof AddVolumeRequest) && !(baseCmd instanceof SubVolumeRequest) && !(baseCmd instanceof SeekRequest) && !(baseCmd instanceof GetDeviceInfoRequest)) {
            return false;
        }
        return true;
    }

    public AbstractC2211781Baf(ContextManager.CastContext castContext) {
        this.LJIIIZ = castContext;
        this.LJIIJ = ContextManager.getLogger(castContext);
        this.LJIIJJI = ContextManager.getMonitor(castContext);
        this.LJIILJJIL = ContextManager.getTeaEventTrack(castContext);
        this.LJIIL = SourceMonitor.getSourceMonitor(castContext);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AbstractSourceControlGetStatus");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "AbstractSourceControl_<init>_statusHandler");
        this.LIZIZ = transmitHandler;
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = new PthreadHandlerThreadV2("AbstractSourceControlRetry");
        ThreadMethodProxy.start(pthreadHandlerThreadV22);
        final Looper looper = pthreadHandlerThreadV22.getLooper();
        TransmitHandler transmitHandler2 = new TransmitHandler(looper) { // from class: X.1BaQ
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) throws JSONException {
                ISinkDeviceInfoListener iSinkDeviceInfoListener;
                int i;
                boolean z;
                super.handleMessage(message);
                Object obj = message.obj;
                if (!(obj instanceof String)) {
                    this.r.LJIIJ.w("AbstractSourceControl", "messageId not exist");
                    return;
                }
                String str = (String) obj;
                CastLogger castLogger = this.r.LJIIJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handler, messageId: ");
                sb.append(str);
                sb.append(", map: ");
                sb.append(this.r.LJIJ);
                castLogger.d("AbstractSourceControl", StringBuilderCache.release(sb));
                if (((ConcurrentHashMap) this.r.LJIJ).containsKey(str)) {
                    C2211511BaE c2211511BaE = (C2211511BaE) ((ConcurrentHashMap) this.r.LJIJ).get(str);
                    CastLogger castLogger2 = this.r.LJIIJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("retryObject: ");
                    sb2.append(c2211511BaE);
                    castLogger2.d("AbstractSourceControl", StringBuilderCache.release(sb2));
                    if (c2211511BaE != null) {
                        i = c2211511BaE.LIZLLL;
                    } else {
                        i = 3;
                    }
                    if (c2211511BaE != null && !c2211511BaE.LJ) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (i < 3 && !z) {
                        int i2 = i + 1;
                        c2211511BaE.LIZLLL = i2;
                        this.r.LJIIL(null, c2211511BaE.LIZ, true);
                        if (i2 < 3) {
                            this.r.LJIILJJIL(str);
                        } else {
                            C2211651BaS c2211651BaS = (C2211651BaS) this.r;
                            c2211651BaS.LJIIJ.d("AbstractSourceControl", "retrySendMessageFail");
                            C2211741Bab c2211741Bab = c2211651BaS.LJJIII;
                            if (c2211741Bab != null) {
                                c2211741Bab.LIZ();
                            }
                        }
                    } else {
                        AbstractC2211781Baf abstractC2211781Baf = this.r;
                        CastMonitor castMonitor = abstractC2211781Baf.LJIIJJI;
                        abstractC2211781Baf.getClass();
                        castMonitor.sendCustomEvent("source", "BDLE", String.format(Locale.SIMPLIFIED_CHINESE, "reason:%s, retry count:%s", "retry failed", Integer.valueOf(i)));
                    }
                }
                if (((ConcurrentHashMap) this.r.LJIL).containsKey(str) && (iSinkDeviceInfoListener = (ISinkDeviceInfoListener) ((ConcurrentHashMap) this.r.LJIL).get(str)) != null) {
                    iSinkDeviceInfoListener.onError(null, 17020002, "Network Communication Error");
                    ((ConcurrentHashMap) this.r.LJIL).remove(str);
                }
            }
        };
        QmiHandler.setName2(transmitHandler2, "AbstractSourceControl_<init>_handler");
        this.LIZLLL = (HandlerC2211631BaQ) transmitHandler2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.byted.cast.common.bean.StatusInfo r8) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2211781Baf.LJII(com.byted.cast.common.bean.StatusInfo):void");
    }

    public final void LJ(int i, String str) {
        C2211811Bai c2211811Bai = this.LJIILL;
        if (c2211811Bai == null) {
            return;
        }
        IPlayerListener.CC.$default$onError(c2211811Bai, this.LJIIIIZZ, i, str);
    }

    public final void LIZIZ(ISinkDeviceInfoListener iSinkDeviceInfoListener, ServiceInfo serviceInfo) {
        HashMap map;
        this.LJIIJ.i("AbstractSourceControl", "getDeviceInfo");
        SourceDeviceInfo sourceDeviceInfo = (SourceDeviceInfo) ContextManager.getDeviceInfoManager(this.LJIIIZ).getLocalDeviceInfo();
        if (TextUtils.equals("BDLE", "DIAL")) {
            sourceDeviceInfo.deviceId = null;
            sourceDeviceInfo.userId = null;
            sourceDeviceInfo.appId = null;
        }
        sourceDeviceInfo.copyright = "BDLE/1.0";
        if (C2211531BaG.LIZIZ(this.LJIIIZ)) {
            C21758119yq.LIZIZ(this.LJIIIZ, sourceDeviceInfo);
        }
        String string = UUID.randomUUID().toString();
        GetDeviceInfoRequest getDeviceInfoRequest = new GetDeviceInfoRequest(string, sourceDeviceInfo);
        ((ConcurrentHashMap) this.LJIL).put(string, iSinkDeviceInfoListener);
        if (serviceInfo != null && !TextUtils.isEmpty(serviceInfo.protocols) && TextUtils.equals(serviceInfo.protocols, "BDDLNA") && (map = (HashMap) serviceInfo.deviceParams) != null && Boolean.parseBoolean((String) map.get("short_connect"))) {
            if (TextUtils.isEmpty(getDeviceInfoRequest.getMessageId())) {
                getDeviceInfoRequest.setMessageId(UUID.randomUUID().toString());
            }
            getDeviceInfoRequest.setConnectId(this.LJIILIIL);
            LJIIL(serviceInfo, getDeviceInfoRequest, false);
        } else {
            LJIILIIL(getDeviceInfoRequest, null);
        }
        Message message = new Message();
        message.obj = string;
        sendMessageDelayed(message, 2000L);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void LIZJ(StatusInfo statusInfo, boolean z) {
        int queryStateErrorRetryCount;
        C2211811Bai c2211811Bai;
        if (statusInfo != null && (c2211811Bai = this.LJIILL) != null) {
            if (z) {
                this.LJJ = 0;
            }
            c2211811Bai.onPositionUpdate(statusInfo.getDuration(), statusInfo.getPosition());
            String status = statusInfo.getStatus();
            if (!TextUtils.isEmpty(status) && TextUtils.equals(status, "PLAYING")) {
                LJIILL();
            }
            if (TextUtils.equals(status, this.LJIJJLI)) {
                return;
            }
            if (this.LJIJJLI == null && TextUtils.equals(status, "STOPPED")) {
                return;
            }
            this.LJIJJLI = status;
            status.getClass();
            switch (status.hashCode()) {
                case -1166336595:
                    if (status.equals("STOPPED")) {
                        this.LJIILL.onStop();
                        break;
                    }
                    break;
                case -953262580:
                    if (status.equals("PAUSED_PLAYBACK")) {
                        this.LJIILL.onPause();
                        break;
                    }
                    break;
                case 224418830:
                    if (status.equals("PLAYING")) {
                        this.LJIILL.onStart();
                        break;
                    }
                    break;
                case 1054633244:
                    if (status.equals("LOADING")) {
                        this.LJIILL.onLoading();
                        break;
                    }
                    break;
                case 1383663147:
                    if (status.equals("COMPLETED")) {
                        this.LJIILL.onCompletion();
                        break;
                    }
                    break;
            }
            return;
        }
        int i = this.LJJ;
        PrivateStateConfig privateStateConfig = ContextManager.getConfigManager(this.LJIIIZ).getInitConfig().getPrivateStateConfig();
        if (privateStateConfig != null) {
            queryStateErrorRetryCount = privateStateConfig.getQueryStateErrorRetryCount();
        } else {
            queryStateErrorRetryCount = 10;
        }
        if (i <= queryStateErrorRetryCount) {
            LJIILL();
        }
        this.LJJ++;
    }

    public final void LJFF(PlayerInfo playerInfo, IResultListener iResultListener) {
        String str;
        this.LJIIJ.d("AbstractSourceControl", "playImpl");
        String str2 = "";
        if (playerInfo.getServiceInfo() == null) {
            str = "";
        } else {
            str = playerInfo.getServiceInfo().connectID;
        }
        if (C2211531BaG.LIZJ(this.LJIIIZ)) {
            HandlerC2211641BaR handlerC2211641BaR = this.LJIJJ;
            if (handlerC2211641BaR == null) {
                this.LJIIJ.i("AbstractSourceControl", " stopQueryTransportState handler is null");
            } else {
                QmiHandler.removeMessages2(handlerC2211641BaR, 1);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str2 = this.LJIIJJI.sourceConnectID;
        }
        this.LJIILIIL = str2;
        this.LJIJJLI = null;
        PlayCmd playCmd = new PlayCmd(playerInfo.getStartDramaId(), playerInfo.getDramaBeans());
        PlayControlInfo playControlInfo = new PlayControlInfo();
        playControlInfo.setDanmaku(playerInfo.getDanmaku());
        playControlInfo.setShuffle(playerInfo.getShuffle());
        playControlInfo.setLoopMode(playerInfo.getLoopMode());
        playControlInfo.setStretch(playerInfo.getStretch());
        playControlInfo.setSpeed(playerInfo.getSpeed());
        playControlInfo.setSkip(playerInfo.getSkip());
        playControlInfo.setInheritConfig(playerInfo.getInheritConfig());
        playControlInfo.setFeatureConfig(playerInfo.getFeatureConfig());
        playCmd.setPlayControlInfo(playControlInfo);
        PlayRequest playRequest = new PlayRequest(null, playCmd);
        playRequest.setConnectId(str2);
        if (playerInfo.isFakePlay()) {
            LJI();
            ((C2211651BaS) this).LJIJ(playRequest, null);
        } else {
            LJIILIIL(playRequest, iResultListener);
        }
    }

    public final void LJIIIIZZ(BaseCmd<? extends Cmd> baseCmd, boolean z) throws JSONException {
        String strLJIILLIIL;
        Map<String, String> map;
        int cryptoMode;
        if (C2211531BaG.LIZIZ(this.LJIIIZ)) {
            strLJIILLIIL = LJIILLIIL(new EncryptCmd(baseCmd));
            CastLogger castLogger = this.LJIIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendCmd msg : ");
            sb.append(strLJIILLIIL);
            castLogger.d("AbstractSourceControl", StringBuilderCache.release(sb));
            if (!(baseCmd instanceof GetDeviceInfoRequest) && (cryptoMode = ContextManager.getConfigManager(this.LJIIIZ).getInitConfig().getCryptoMode()) != 0) {
                String strLJFF = C21758119yq.LJFF(this.LJIIIZ, C21758119yq.LIZJ(this.LJIIIIZZ), strLJIILLIIL);
                if (cryptoMode == 1) {
                    if (!z && !TextUtils.equals("DEFAULT_CRYPTO_RESULT_ERROR", strLJFF) && this.LJJIFFI < 3) {
                        LJIIIZ(strLJFF, false);
                    } else {
                        LJIIIZ(strLJIILLIIL, z);
                    }
                } else if (!TextUtils.equals("DEFAULT_CRYPTO_RESULT_ERROR", strLJFF)) {
                    LJIIIZ(strLJFF, z);
                }
            } else {
                LJIIIZ(strLJIILLIIL, z);
            }
        } else {
            strLJIILLIIL = LJIILLIIL(baseCmd);
            LJIIIZ(strLJIILLIIL, z);
        }
        String cmd = baseCmd.getBody().getCmd();
        HashMap map2 = new HashMap();
        map2.put("cast_protocol", "BDLE".toLowerCase(Locale.ROOT));
        map2.put("action", cmd);
        map2.put("message", strLJIILLIIL);
        if (this.LJIIIIZZ != null && (map = this.LJIIIIZZ.deviceParams) != null) {
            map2.putAll(map);
        }
        this.LJIILJJIL.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PRIVATE_SEND, map2);
        this.LJIIJJI.sendSourceEvent("private_protocol_send", map2, null, this.LJIILIIL);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.ss.cast.command.bean.api.BaseCmd<? extends com.ss.cast.command.bean.api.Cmd> r6, com.byted.cast.common.api.IResultListener r7) {
        /*
            r5 = this;
            java.lang.String r0 = r6.getMessageId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lcc
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r2 = r0.toString()
            r6.setMessageId(r2)
        L15:
            java.lang.String r0 = r5.LJIILIIL
            r6.setConnectId(r0)
            boolean r0 = r6 instanceof com.ss.cast.command.bean.impl.request.PlayRequest
            if (r0 == 0) goto L35
            com.byted.cast.common.threadpool.CastThreadPoolExecutor r0 = r5.LJFF
            if (r0 == 0) goto L25
            r0.clearQueue()
        L25:
            com.byted.cast.common.threadpool.CastThreadPoolExecutor r0 = r5.LJI
            if (r0 == 0) goto L2c
            r0.clearQueue()
        L2c:
            java.util.Map<java.lang.String, X.1BaE> r0 = r5.LJIJ
            if (r0 == 0) goto L35
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            r0.clear()
        L35:
            boolean r0 = LIZLLL(r6)
            r1 = 0
            if (r0 == 0) goto L62
            com.ss.cast.command.bean.api.Cmd r0 = r6.getBody()
            if (r0 == 0) goto L5e
            com.ss.cast.command.bean.api.Cmd r0 = r6.getBody()
            java.lang.String r0 = r0.getCmd()
            if (r0 == 0) goto L5e
            com.ss.cast.command.bean.api.Cmd r0 = r6.getBody()
            java.lang.String r3 = r0.getCmd()
            r3.getClass()
            int r0 = r3.hashCode()
            switch(r0) {
                case -1856187144: goto L8d;
                case -1291192338: goto L96;
                case -112446428: goto L9f;
                case 409809585: goto La8;
                case 1619511497: goto Lb1;
                case 1740897856: goto Lba;
                case 1743785976: goto Lc3;
                default: goto L5e;
            }
        L5e:
            boolean r0 = r6 instanceof com.ss.cast.command.bean.impl.request.GetStatusInfoRequest
            if (r0 == 0) goto L88
        L62:
            com.byted.cast.common.CastLogger r4 = r5.LJIIJ
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "add cmd to retry map: "
            r3.append(r0)
            r3.append(r6)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r0 = "AbstractSourceControl"
            r4.i(r0, r3)
            X.1BaE r3 = new X.1BaE
            r3.<init>(r6, r7)
            java.util.Map<java.lang.String, X.1BaE> r0 = r5.LJIJ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            r0.put(r2, r3)
            r5.LJIILJJIL(r2)
        L88:
            r0 = 0
            r5.LJIIL(r0, r6, r1)
            return
        L8d:
            java.lang.String r0 = "PlayPreDrama"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L62
            goto L5e
        L96:
            java.lang.String r0 = "PlayDramaId"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L62
            goto L5e
        L9f:
            java.lang.String r0 = "AddDramaList"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L62
            goto L5e
        La8:
            java.lang.String r0 = "PlayDramaList"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L62
            goto L5e
        Lb1:
            java.lang.String r0 = "SetLoopMode"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L62
            goto L5e
        Lba:
            java.lang.String r0 = "PlayNextDrama"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L62
            goto L5e
        Lc3:
            java.lang.String r0 = "ClearDramaList"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L62
            goto L5e
        Lcc:
            java.lang.String r2 = r6.getMessageId()
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2211781Baf.LJIILIIL(com.ss.cast.command.bean.api.BaseCmd, com.byted.cast.common.api.IResultListener):void");
    }

    public final void LJIIJ(ServiceInfo serviceInfo, BaseCmd<? extends Cmd> baseCmd, boolean z) {
        if (C2211531BaG.LIZIZ(this.LJIIIZ)) {
            String strLJIILLIIL = LJIILLIIL(new EncryptCmd(baseCmd));
            if (baseCmd instanceof GetDeviceInfoRequest) {
                LJIIJJI(serviceInfo, strLJIILLIIL);
                return;
            }
            int cryptoMode = ContextManager.getConfigManager(this.LJIIIZ).getInitConfig().getCryptoMode();
            if (cryptoMode == 0) {
                LJIIJJI(serviceInfo, strLJIILLIIL);
                return;
            }
            String strLJFF = C21758119yq.LJFF(this.LJIIIZ, C21758119yq.LIZJ(this.LJIIIIZZ), strLJIILLIIL);
            if (cryptoMode == 1) {
                if (!z && !TextUtils.equals("DEFAULT_CRYPTO_RESULT_ERROR", strLJFF) && this.LJJIFFI < 3) {
                    LJIIJJI(serviceInfo, strLJFF);
                    return;
                } else {
                    LJIIJJI(serviceInfo, strLJIILLIIL);
                    return;
                }
            }
            if (TextUtils.equals("DEFAULT_CRYPTO_RESULT_ERROR", strLJFF)) {
                return;
            }
            LJIIJJI(serviceInfo, strLJFF);
            return;
        }
        LJIIJJI(serviceInfo, LJIILLIIL(baseCmd));
    }

    public final void LJIIL(ServiceInfo serviceInfo, BaseCmd baseCmd, boolean z) {
        if (LIZLLL(baseCmd)) {
            if (this.LJI == null) {
                this.LJI = new CastThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(128), new CastThreadFactory("AbstractSourceControl.sendInfoThreadExecutor"));
            }
            this.LJI.execute(new ARunnableS11S0310000_47(this, serviceInfo, baseCmd, z, 0));
        } else {
            if (this.LJFF == null) {
                this.LJFF = new CastThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(128), new CastThreadFactory("AbstractSourceControl.sendCommandThreadExecutor"));
            }
            this.LJFF.execute(new ARunnableS11S0310000_47(this, serviceInfo, baseCmd, z, 1));
        }
    }
}
