package anet.channel.session;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.Config;
import anet.channel.DataFrameCb;
import anet.channel.IAuth;
import anet.channel.RequestCb;
import anet.channel.Session;
import anet.channel.heartbeat.IHeartbeat;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.StrategyCenter;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.Utils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.android.spdy.RequestPriority;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionInfo;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyByteArray;
import org.android.spdy.SpdyDataProvider;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdyRequest;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.Spdycb;
import org.android.spdy.SuperviseConnectInfo;
import org.android.spdy.SuperviseData;

/* loaded from: classes3.dex */
public class TnetSpdySession extends Session implements SessionCb {
    public IHeartbeat A;
    public IAuth B;
    public String C;
    public int D;
    public boolean E;

    /* renamed from: t, reason: collision with root package name */
    public SpdyAgent f5103t;
    public SpdySession u;
    public volatile boolean v;
    public long w;
    public long x;
    public int y;
    public DataFrameCb z;

    @Override // org.android.spdy.SessionCb
    public void bioPingRecvCallback(SpdySession spdySession, int i) {
    }

    @Override // org.android.spdy.SessionCb
    public byte[] getSSLMeta(SpdySession spdySession) {
        return null;
    }

    @Override // org.android.spdy.SessionCb
    public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        return -1;
    }

    private void e() {
        SpdyAgent.enableDebug = false;
        this.f5103t = SpdyAgent.getInstance(this.a, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
    }

    @Override // anet.channel.Session
    public void b() {
        this.v = false;
    }

    @Override // anet.channel.Session
    public boolean isAvailable() {
        if (this.f5101m == 4) {
            return true;
        }
        return false;
    }

    @Override // anet.channel.Session
    public Runnable a() {
        return new anet.channel.session.a(this);
    }

    public void d() {
        IAuth iAuth = this.B;
        if (iAuth != null) {
            iAuth.auth(this, new b(this));
            return;
        }
        b(4, null);
        IHeartbeat iHeartbeat = this.A;
        if (iHeartbeat == null) {
            return;
        }
        iHeartbeat.start(this);
    }

    @Override // anet.channel.Session
    public void close() {
        ALog.e("awcn.TnetSpdySession", "force close!", this.o, "session", this);
        b(7, null);
        try {
            IHeartbeat iHeartbeat = this.A;
            if (iHeartbeat != null) {
                iHeartbeat.stop();
                this.A = null;
            }
            SpdySession spdySession = this.u;
            if (spdySession != null) {
                spdySession.closeSession();
            }
        } catch (Exception unused) {
        }
    }

    @Override // anet.channel.Session
    public void connect() {
        String str;
        int i = this.f5101m;
        if (i != 1 && i != 0 && i != 4) {
            try {
                if (this.f5103t == null) {
                    e();
                }
                String strValueOf = String.valueOf(System.currentTimeMillis());
                ALog.e("awcn.TnetSpdySession", "connect", this.o, "host", this.c, "ip", this.f, "port", Integer.valueOf(this.g), "sessionId", strValueOf, "SpdyProtocol,", this.j, "proxyIp,", this.h, "proxyPort,", Integer.valueOf(this.i));
                String str2 = this.f;
                int i2 = this.g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.c);
                sb.append("_");
                sb.append(this.C);
                SessionInfo sessionInfo = new SessionInfo(str2, i2, StringBuilderCache.release(sb), this.h, this.i, strValueOf, this, this.j.getTnetConType());
                sessionInfo.setConnectionTimeoutMs((int) (this.p * Utils.getNetworkTimeFactor()));
                if (!this.j.isPublicKeyAuto() && !this.j.isH2S() && !this.j.isHTTP3()) {
                    int i3 = this.y;
                    if (i3 >= 0) {
                        sessionInfo.setPubKeySeqNum(i3);
                    } else {
                        int tnetPublicKey = this.j.getTnetPublicKey(true);
                        this.y = tnetPublicKey;
                        sessionInfo.setPubKeySeqNum(tnetPublicKey);
                    }
                } else {
                    if (this.l) {
                        str = this.e;
                    } else {
                        str = this.d;
                    }
                    sessionInfo.setCertHost(str);
                }
                SpdySession spdySessionCreateSession = this.f5103t.createSession(sessionInfo);
                this.u = spdySessionCreateSession;
                if (spdySessionCreateSession.getRefCount() > 1) {
                    ALog.e("awcn.TnetSpdySession", "get session ref count > 1!!!", this.o, new Object[0]);
                    b(0, new anet.channel.entity.b(1));
                    d();
                } else {
                    b(1, null);
                    this.w = System.currentTimeMillis();
                    this.x = 0L;
                }
            } catch (Throwable th) {
                b(2, null);
                ALog.e("awcn.TnetSpdySession", "connect exception ", this.o, th, new Object[0]);
            }
        }
    }

    public void setTnetPublicKey(int i) {
        this.y = i;
    }

    public static /* synthetic */ int d(TnetSpdySession tnetSpdySession) {
        int i = tnetSpdySession.D + 1;
        tnetSpdySession.D = i;
        return i;
    }

    @Override // anet.channel.Session
    public void ping(boolean z) {
        ping(z, this.q);
    }

    public void initConfig(Config config) {
        if (config != null) {
            this.C = config.getAppkey();
        }
    }

    public void initSessionInfo(anet.channel.SessionInfo sessionInfo) {
        if (sessionInfo != null) {
            this.z = sessionInfo.dataFrameCb;
            this.B = sessionInfo.auth;
            if (sessionInfo.isKeepAlive) {
                this.r = true;
                this.E = sessionInfo.isAccs;
                if (this.A == null) {
                    this.A = new anet.channel.heartbeat.a();
                }
            }
        }
    }

    public TnetSpdySession(Context context, anet.channel.entity.a aVar) {
        super(context, aVar);
        this.y = -1;
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        this.x = System.currentTimeMillis();
        b(0, new anet.channel.entity.b(1));
        d();
        ALog.e("awcn.TnetSpdySession", "spdySessionConnectCB connect", this.o, "connectTime", Integer.valueOf(superviseConnectInfo.connectTime), "sslTime", Integer.valueOf(superviseConnectInfo.handshakeTime));
        if (this.j.isHTTP3()) {
            ALog.e("awcn.TnetSpdySession", "[HTTP3 spdySessionConnectCB]", this.o, new Object[0]);
        }
    }

    @Override // anet.channel.Session
    public void ping(boolean z, int i) {
        if (ALog.isPrintLog(1)) {
            ALog.d("awcn.TnetSpdySession", "ping", this.o, "host", this.c, "thread", ThreadMethodProxy.currentThread().getName());
        }
        if (z) {
            try {
                if (this.u != null) {
                    int i2 = this.f5101m;
                    if (i2 == 0 || i2 == 4) {
                        a(64, (anet.channel.entity.b) null);
                        if (this.v) {
                            return;
                        }
                        this.v = true;
                        this.u.submitPing();
                        if (ALog.isPrintLog(1)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(this.c);
                            sb.append(" submit ping ms:");
                            sb.append(System.currentTimeMillis() - this.w);
                            sb.append(" force:");
                            sb.append(z);
                            ALog.d("awcn.TnetSpdySession", StringBuilderCache.release(sb), this.o, new Object[0]);
                        }
                        a(i);
                        this.w = System.currentTimeMillis();
                        IHeartbeat iHeartbeat = this.A;
                        if (iHeartbeat != null) {
                            iHeartbeat.reSchedule();
                            return;
                        }
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.c);
                sb2.append(" session null");
                ALog.e("awcn.TnetSpdySession", StringBuilderCache.release(sb2), this.o, new Object[0]);
                close();
            } catch (SpdyErrorException e) {
                if (e.SpdyErrorGetCode() == -1104 || e.SpdyErrorGetCode() == -1103) {
                    ALog.e("awcn.TnetSpdySession", "Send request on closed session!!!", this.o, new Object[0]);
                    b(6, new anet.channel.entity.b(2));
                }
                ALog.e("awcn.TnetSpdySession", "ping", this.o, e, new Object[0]);
            } catch (Exception e2) {
                ALog.e("awcn.TnetSpdySession", "ping", this.o, e2, new Object[0]);
            }
        }
    }

    @Override // anet.channel.Session
    public Cancelable request(Request request, RequestCb requestCb) {
        int i;
        SpdyRequest spdyRequest;
        String host;
        anet.channel.request.a aVar = anet.channel.request.a.NULL;
        if (request != null) {
            if (requestCb != null) {
                try {
                    if (this.u != null && ((i = this.f5101m) == 0 || i == 4)) {
                        if (this.l) {
                            request.setDnsOptimize(this.e, this.g);
                        }
                        request.setUrlScheme(this.j.isSSL());
                        URL url = request.getUrl();
                        if (ALog.isPrintLog(2)) {
                            ALog.i("awcn.TnetSpdySession", "", request.getSeq(), "request URL", url.toString(), "request Method", request.getMethod(), "request headers", request.getHeaders());
                        }
                        if (!TextUtils.isEmpty(this.h) && this.i > 0) {
                            spdyRequest = new SpdyRequest(url, url.getHost(), url.getPort(), this.h, this.i, request.getMethod(), RequestPriority.DEFAULT_PRIORITY, -1, request.getConnectTimeout(), 0);
                        } else {
                            spdyRequest = new SpdyRequest(url, request.getMethod(), RequestPriority.DEFAULT_PRIORITY, -1, request.getConnectTimeout());
                        }
                        spdyRequest.setRequestRdTimeoutMs(request.getReadTimeout());
                        Map<String, String> headers = request.getHeaders();
                        if (!headers.containsKey("Host")) {
                            spdyRequest.addHeaders(headers);
                            if (this.l) {
                                host = this.e;
                            } else {
                                host = request.getHost();
                            }
                            spdyRequest.addHeader(":host", host);
                        } else {
                            HashMap map = new HashMap(request.getHeaders());
                            String str = (String) map.remove("Host");
                            if (this.l) {
                                str = this.e;
                            }
                            map.put(":host", str);
                            spdyRequest.addHeaders(map);
                        }
                        int iSubmitRequest = this.u.submitRequest(spdyRequest, new SpdyDataProvider((byte[]) null), this, new a(request, requestCb));
                        if (ALog.isPrintLog(1)) {
                            ALog.d("awcn.TnetSpdySession", "", request.getSeq(), "streamId", Integer.valueOf(iSubmitRequest));
                        }
                        anet.channel.request.a aVar2 = new anet.channel.request.a(this.u, iSubmitRequest, request.getSeq());
                        try {
                            this.w = System.currentTimeMillis();
                            IHeartbeat iHeartbeat = this.A;
                            if (iHeartbeat != null) {
                                iHeartbeat.reSchedule();
                            }
                            return aVar2;
                        } catch (SpdyErrorException e) {
                            e = e;
                            aVar = aVar2;
                            if (e.SpdyErrorGetCode() == -1104 || e.SpdyErrorGetCode() == -1103) {
                                ALog.e("awcn.TnetSpdySession", "Send request on closed session!!!", this.o, new Object[0]);
                                b(6, new anet.channel.entity.b(2));
                            }
                            requestCb.onFinish(-300, ErrorConstant.formatMsg(-300, String.valueOf(e.SpdyErrorGetCode())));
                            return aVar;
                        } catch (Exception unused) {
                            aVar = aVar2;
                            requestCb.onFinish(-101, ErrorConstant.getErrMsg(-101));
                            return aVar;
                        }
                    }
                    requestCb.onFinish(-301, ErrorConstant.getErrMsg(-301));
                    return aVar;
                } catch (SpdyErrorException e2) {
                    e = e2;
                } catch (Exception unused2) {
                }
            }
        } else if (requestCb != null) {
            requestCb.onFinish(-102, ErrorConstant.getErrMsg(-102));
        }
        return aVar;
    }

    public class a implements Spdycb {
        public final Request b;
        public final RequestCb c;
        public int d;

        @Override // org.android.spdy.Spdycb
        public void spdyDataRecvCallback(SpdySession spdySession, boolean z, long j, int i, Object obj) {
        }

        @Override // org.android.spdy.Spdycb
        public void spdyDataSendCallback(SpdySession spdySession, boolean z, long j, int i, Object obj) {
        }

        @Override // org.android.spdy.Spdycb
        public void spdyRequestRecvCallback(SpdySession spdySession, long j, Object obj) {
        }

        public a(Request request, RequestCb requestCb) {
            this.b = request;
            this.c = requestCb;
        }

        @Override // org.android.spdy.Spdycb
        public void spdyOnStreamResponse(SpdySession spdySession, long j, Map<String, List<String>> map, Object obj) {
            this.d = HttpHelper.parseStatusCode(map);
            TnetSpdySession.this.D = 0;
            ALog.i("awcn.TnetSpdySession", "", this.b.getSeq(), "statusCode", Integer.valueOf(this.d));
            ALog.i("awcn.TnetSpdySession", "", this.b.getSeq(), "response headers", map);
            RequestCb requestCb = this.c;
            if (requestCb != null) {
                requestCb.onResponseCode(this.d, HttpHelper.cloneMap(map));
            }
            TnetSpdySession.this.a(16, (anet.channel.entity.b) null);
            IHeartbeat iHeartbeat = TnetSpdySession.this.A;
            if (iHeartbeat != null) {
                iHeartbeat.reSchedule();
            }
        }

        @Override // org.android.spdy.Spdycb
        public void spdyDataChunkRecvCB(SpdySession spdySession, boolean z, long j, SpdyByteArray spdyByteArray, Object obj) {
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.TnetSpdySession", "spdyDataChunkRecvCB", this.b.getSeq(), "len", Integer.valueOf(spdyByteArray.getDataLength()), "fin", Boolean.valueOf(z));
            }
            IHeartbeat iHeartbeat = TnetSpdySession.this.A;
            if (iHeartbeat != null) {
                iHeartbeat.reSchedule();
            }
            spdyByteArray.recycle();
            TnetSpdySession.this.a(32, (anet.channel.entity.b) null);
        }

        @Override // org.android.spdy.Spdycb
        public void spdyStreamCloseCallback(SpdySession spdySession, long j, int i, Object obj, SuperviseData superviseData) {
            String msg;
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.TnetSpdySession", "spdyStreamCloseCallback", this.b.getSeq(), "streamId", Long.valueOf(j), "errorCode", Integer.valueOf(i));
            }
            if (i != 0) {
                this.d = -304;
                msg = ErrorConstant.formatMsg(-304, String.valueOf(i));
                ALog.e("awcn.TnetSpdySession", "spdyStreamCloseCallback error", this.b.getSeq(), "session", TnetSpdySession.this.o, "status code", Integer.valueOf(i), "URL", this.b.getHttpUrl().simpleUrlString());
            } else {
                msg = "SUCCESS";
            }
            RequestCb requestCb = this.c;
            if (requestCb != null) {
                requestCb.onFinish(this.d, msg);
            }
            if (i == -2004) {
                if (!TnetSpdySession.this.v) {
                    TnetSpdySession.this.ping(true);
                }
                if (TnetSpdySession.d(TnetSpdySession.this) >= 2) {
                    ConnEvent connEvent = new ConnEvent();
                    connEvent.isSuccess = false;
                    connEvent.isAccs = TnetSpdySession.this.E;
                    StrategyCenter.getInstance().notifyConnEvent(TnetSpdySession.this.d, TnetSpdySession.this.k, connEvent);
                    TnetSpdySession.this.close(true);
                }
            }
        }
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionFailedError(SpdySession spdySession, int i, Object obj) {
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e) {
                ALog.e("awcn.TnetSpdySession", "[spdySessionFailedError]session clean up failed!", null, e, new Object[0]);
            }
        }
        b(2, new anet.channel.entity.b(256, i, "tnet connect fail"));
        ALog.e("awcn.TnetSpdySession", null, this.o, " errorId:", Integer.valueOf(i));
    }

    @Override // org.android.spdy.SessionCb
    public void spdyPingRecvCallback(SpdySession spdySession, long j, Object obj) {
        if (ALog.isPrintLog(2)) {
            ALog.i("awcn.TnetSpdySession", "ping receive", this.o, "Host", this.c, "id", Long.valueOf(j));
        }
        if (j < 0) {
            return;
        }
        this.v = false;
        this.D = 0;
        IHeartbeat iHeartbeat = this.A;
        if (iHeartbeat != null) {
            iHeartbeat.reSchedule();
        }
        a(128, (anet.channel.entity.b) null);
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0090: INVOKE (r14v0 ?? I:anet.channel.session.TnetSpdySession), (r9 I:int), (r1 I:int), (r3 I:boolean), (r0 I:java.lang.String) DIRECT call: anet.channel.session.TnetSpdySession.a(int, int, boolean, java.lang.String):void A[MD:(int, int, boolean, java.lang.String):void (m)] (LINE:50725008), block:B:25:0x0083 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00b2: INVOKE (r14v0 ?? I:anet.channel.session.TnetSpdySession), (r9 I:int), (r0 I:int), (r3 I:boolean), (r1 I:java.lang.String) DIRECT call: anet.channel.session.TnetSpdySession.a(int, int, boolean, java.lang.String):void A[MD:(int, int, boolean, java.lang.String):void (m)] (LINE:50725042), block:B:28:0x0095 */
    @Override // anet.channel.Session
    public void sendCustomFrame(int i, byte[] bArr, int i2) {
        int iA;
        int iA2;
        SpdySession spdySession;
        int length;
        try {
            if (this.z == null) {
                return;
            }
            ALog.e("awcn.TnetSpdySession", "sendCustomFrame", this.o, "dataId", Integer.valueOf(i), "type", Integer.valueOf(i2));
            if (this.f5101m == 4 && (spdySession = this.u) != null) {
                if (bArr != null) {
                    if (bArr.length > 16384) {
                        a(i, -303, false, null);
                        return;
                    }
                    length = bArr.length;
                } else {
                    length = 0;
                }
                spdySession.sendCustomControlFrame(i, i2, 0, length, bArr);
                this.w = System.currentTimeMillis();
                IHeartbeat iHeartbeat = this.A;
                if (iHeartbeat != null) {
                    iHeartbeat.reSchedule();
                    return;
                }
                return;
            }
            String str = this.o;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendCustomFrame con invalid mStatus:");
            sb.append(this.f5101m);
            ALog.e("awcn.TnetSpdySession", "sendCustomFrame", str, StringBuilderCache.release(sb));
            a(i, -301, true, "session invalid");
        } catch (SpdyErrorException e) {
            ALog.e("awcn.TnetSpdySession", "sendCustomFrame error", this.o, e, new Object[0]);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SpdyErrorException: ");
            sb2.append(e.toString());
            a(iA2, -300, true, StringBuilderCache.release(sb2));
        } catch (Exception e2) {
            ALog.e("awcn.TnetSpdySession", "sendCustomFrame error", this.o, e2, new Object[0]);
            a(iA, -101, true, e2.toString());
        }
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i, int i2) {
        ALog.e("awcn.TnetSpdySession", "spdyCustomControlFrameFailCallback", this.o, "dataId", Integer.valueOf(i));
        a(i, i2, true, "tnet error");
    }

    private void a(int i, int i2, boolean z, String str) {
        DataFrameCb dataFrameCb = this.z;
        if (dataFrameCb != null) {
            dataFrameCb.onException(i, i2, z, str);
        }
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i) {
        ALog.e("awcn.TnetSpdySession", "spdySessionCloseCallback", this.o, " errorCode:", Integer.valueOf(i));
        IHeartbeat iHeartbeat = this.A;
        if (iHeartbeat != null) {
            iHeartbeat.stop();
            this.A = null;
        }
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e) {
                ALog.e("awcn.TnetSpdySession", "session clean up failed!", null, e, new Object[0]);
            }
        }
        if (i == -3516) {
            ConnEvent connEvent = new ConnEvent();
            connEvent.isSuccess = false;
            StrategyCenter.getInstance().notifyConnEvent(this.d, this.k, connEvent);
        }
        b(6, new anet.channel.entity.b(2));
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i, int i2, int i3, int i4, byte[] bArr) {
        ALog.e("awcn.TnetSpdySession", "[spdyCustomControlFrameRecvCallback]", this.o, "len", Integer.valueOf(i4), "frameCb", this.z);
        if (ALog.isPrintLog(1)) {
            StringBuilder sb = new StringBuilder();
            if (i4 < 512) {
                for (byte b : bArr) {
                    sb.append(Integer.toHexString(b & 255));
                    sb.append(" ");
                }
                ALog.e("awcn.TnetSpdySession", null, this.o, "str", sb.toString());
            }
        }
        DataFrameCb dataFrameCb = this.z;
        if (dataFrameCb != null) {
            dataFrameCb.onDataReceive(this, bArr, i, i2);
        } else {
            ALog.e("awcn.TnetSpdySession", "AccsFrameCb is null", this.o, new Object[0]);
        }
        IHeartbeat iHeartbeat = this.A;
        if (iHeartbeat != null) {
            iHeartbeat.reSchedule();
        }
    }
}
