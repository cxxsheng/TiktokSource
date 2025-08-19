package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.ConnectionInfo;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.HandshakeType;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.LoadState;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.Status;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import okhttp3.CipherSuite;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.TlsVersion;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A66, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A66 {
    public TlsVersion LJIJJ;
    public CipherSuite LJIJJLI;
    public Headers LJJ;
    public Socket LJJIIZI;
    public Headers LJJIJ;
    public C2177911A5i LJJJJIZL;
    public BaseRequestContext LJJJJJL;
    public final BaseHttpRequestInfo LJJJJL;
    public final Context LJJJJLI;
    public long LIZ = -1;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public long LJ = -1;
    public long LJFF = -1;
    public long LJI = -1;
    public long LJII = -1;
    public long LJIIIIZZ = -1;
    public long LJIIIZ = -1;
    public long LJIIJ = -1;
    public long LJIIJJI = -1;
    public long LJIIL = -1;
    public long LJIILIIL = -1;
    public final AtomicLong LJIILJJIL = new AtomicLong(-1);
    public long LJIILL = -1;
    public long LJIILLIIL = -1;
    public final List<Pair<InetSocketAddress, Integer>> LJIIZILJ = new ArrayList();
    public Proxy.Type LJIJ = Proxy.Type.DIRECT;
    public HandshakeType LJIJI = HandshakeType.HANDSHAKE_UNKNOWN;
    public long LJIL = 0;
    public int LJJI = -1;
    public long LJJIFFI = 0;
    public Protocol LJJII = null;
    public String LJJIII = "";
    public boolean LJJIIJ = false;
    public boolean LJJIIJZLJL = false;
    public String LJJIIZ = "";
    public String LJJIJIIJI = "";
    public int LJJIJIIJIL = 0;
    public final List<C1A6B> LJJIJIL = new ArrayList();
    public LoadState LJJIJL = LoadState.IDLE;
    public String LJJIJLIJ = "";
    public int LJJIL = -1;
    public Status LJJIZ = Status.UNKNOWN;
    public String LJJJ = "";
    public boolean LJJJI = false;
    public boolean LJJJIL = false;
    public final List<C1894710zIQ> LJJJJ = new ArrayList();
    public int LJJJJI = 0;
    public String LJJJJJ = "";

    public static String LIZIZ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1420745975);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static String LIZJ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1835095934);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static long LJIILIIL(long j, long j2) {
        if (j2 == -1 || j == -1) {
            return -1L;
        }
        return j - j2;
    }

    public final void LJIIIZ() {
        boolean z;
        BaseHttpRequestInfo baseHttpRequestInfo = this.LJJJJL;
        baseHttpRequestInfo.nativeRequestStartTime = -1L;
        baseHttpRequestInfo.metrics.setKernelDns(LJIILIIL(this.LIZJ, this.LIZIZ));
        this.LJJJJL.metrics.setKernelTCPConnect(LJIILIIL(this.LJ, this.LIZLLL));
        this.LJJJJL.metrics.setKernelTls(LJIILIIL(this.LJFF, this.LJ));
        this.LJJJJL.metrics.setKernelSend(LJIILIIL(this.LJII, this.LJI) + LJIILIIL(this.LJIIIZ, this.LJIIIIZZ));
        this.LJJJJL.metrics.setKernelPush(-1L);
        this.LJJJJL.metrics.setKernelTTFB(-1L);
        this.LJJJJL.metrics.setKernelReceiveBody(LJIILIIL(this.LJIILIIL, this.LJIIL));
        this.LJJJJL.metrics.setKernelTotal(LJIILIIL(this.LJIILJJIL.get(), this.LIZ));
        this.LJJJJL.metrics.setNetworkKernelRawRequestLog(LIZLLL(this.LJJJJLI));
        BaseHttpRequestInfo baseHttpRequestInfo2 = this.LJJJJL;
        baseHttpRequestInfo2.remoteIp = this.LJJIIZ;
        if (this.LIZLLL == -1 && this.LJIILL != -1) {
            z = true;
        } else {
            z = false;
        }
        baseHttpRequestInfo2.isSocketReused = z;
        baseHttpRequestInfo2.sentByteCount = this.LJIL;
        long j = this.LJJIFFI;
        baseHttpRequestInfo2.receivedByteCount = j;
        baseHttpRequestInfo2.responseBodyByteCount = j;
        baseHttpRequestInfo2.retryAttempts = -1L;
        Headers headers = this.LJJ;
        if (headers != null) {
            baseHttpRequestInfo2.requestHeaders = LJII(headers);
            this.LJJJJL.sentByteCount += this.LJJ.byteCount();
        }
        Headers headers2 = this.LJJIJ;
        if (headers2 != null) {
            this.LJJJJL.responseHeaders = LJII(headers2);
            this.LJJJJL.receivedByteCount += this.LJJIJ.byteCount();
        }
        BaseHttpRequestInfo baseHttpRequestInfo3 = this.LJJJJL;
        baseHttpRequestInfo3.contentType = this.LJJIJIIJI;
        baseHttpRequestInfo3.metrics.markNetworkKernelLogCollected();
    }

    public static ConnectionInfo LJIIJJI(Protocol protocol) {
        if (protocol == null) {
            return ConnectionInfo.CONNECTION_INFO_UNKNOWN;
        }
        int i = C1A6C.LIZ[protocol.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return ConnectionInfo.CONNECTION_INFO_UNKNOWN;
                        }
                        return ConnectionInfo.CONNECTION_INFO_QUIC_UNKNOWN_VERSION;
                    }
                    return ConnectionInfo.CONNECTION_INFO_DEPRECATED_SPDY3;
                }
                return ConnectionInfo.CONNECTION_INFO_HTTP2;
            }
            return ConnectionInfo.CONNECTION_INFO_HTTP1_1;
        }
        return ConnectionInfo.CONNECTION_INFO_HTTP1_0;
    }

    public static long LJIIL(String str) throws NumberFormatException {
        String[] strArrSplit = str.split("=");
        if (strArrSplit.length == 2) {
            try {
                long j = Long.parseLong(strArrSplit[1]);
                if (j >= 0) {
                    return j;
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.OkHttp3RequestLog", "validateAndGetServerTiming", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return -1L;
            }
        }
        return -1L;
    }

    public final void LIZ(IOException iOException) {
        if (!this.LJIILJJIL.compareAndSet(-1L, System.currentTimeMillis())) {
            return;
        }
        this.LJJIJL = LoadState.IDLE;
        if (iOException != null && !TextUtils.isEmpty(iOException.getMessage()) && iOException.getMessage().contains("Canceled")) {
            this.LJJIZ = Status.CANCELED;
        } else {
            this.LJJIZ = Status.FAILED;
        }
        this.LJJIL = LJI(iOException);
        LJIIIZ();
    }

    public static String LJII(Headers headers) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, List<String>> entry : headers.toMultimap().entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (!TextUtils.isEmpty(key) && value != null && value.size() > 0) {
                    Iterator<String> it = value.iterator();
                    while (it.hasNext()) {
                        jSONObject.put(key, it.next());
                    }
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.OkHttp3RequestLog", "formatJsonHeaders", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static int LJI(IOException iOException) {
        if (iOException instanceof SSLHandshakeException) {
            return -148;
        }
        if (iOException instanceof SSLKeyException) {
            return -149;
        }
        if (iOException instanceof SSLProtocolException) {
            return -107;
        }
        if (iOException instanceof SSLPeerUnverifiedException) {
            return -153;
        }
        if (iOException instanceof UnknownHostException) {
            return -105;
        }
        if (iOException instanceof ConnectException) {
            return LJ(iOException, -104);
        }
        if (iOException instanceof PortUnreachableException) {
            return -108;
        }
        if (iOException instanceof NoRouteToHostException) {
            return -109;
        }
        if (iOException instanceof BindException) {
            return -147;
        }
        if (iOException instanceof SocketException) {
            return LJ(iOException, -15);
        }
        if (iOException instanceof MalformedURLException) {
            return -300;
        }
        if (iOException instanceof SocketTimeoutException) {
            return -118;
        }
        if (iOException instanceof ProtocolException) {
            return -901;
        }
        if (iOException instanceof HttpRetryException) {
            String message = iOException.getMessage();
            if (!TextUtils.isEmpty(message) && message.contains("Too many follow-up requests")) {
                return -310;
            }
            return -196;
        }
        if (iOException instanceof UnknownServiceException) {
            return -902;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0409 A[Catch: JSONException -> 0x066f, TRY_ENTER, TryCatch #12 {JSONException -> 0x066f, blocks: (B:60:0x015d, B:62:0x0172, B:64:0x0178, B:66:0x0182, B:68:0x018c, B:70:0x01ae, B:71:0x01c0, B:72:0x01c5, B:79:0x0200, B:83:0x0213, B:91:0x0242, B:95:0x0251, B:97:0x0258, B:98:0x0267, B:100:0x026d, B:102:0x0275, B:103:0x027c, B:108:0x0294, B:110:0x029c, B:112:0x02ae, B:114:0x02b4, B:116:0x02c0, B:118:0x02c8, B:120:0x02ce, B:122:0x02d6, B:124:0x02de, B:126:0x02e6, B:127:0x02e9, B:128:0x02ec, B:130:0x02f8, B:131:0x02fb, B:133:0x0307, B:134:0x030a, B:137:0x0310, B:145:0x0320, B:146:0x0321, B:148:0x032d, B:149:0x0333, B:151:0x0339, B:153:0x0345, B:154:0x0349, B:158:0x0380, B:160:0x0384, B:164:0x0409, B:166:0x0411, B:169:0x0457, B:171:0x045d, B:173:0x0463, B:174:0x0465, B:176:0x0478, B:184:0x0489, B:186:0x0492, B:179:0x047f, B:181:0x0483, B:190:0x04ae, B:195:0x0512, B:221:0x05f3, B:224:0x0604, B:226:0x060f, B:228:0x0617, B:229:0x0620, B:231:0x0626, B:233:0x062e, B:234:0x0637, B:236:0x063d, B:238:0x0645, B:239:0x064e, B:241:0x0654, B:243:0x065c, B:244:0x0665, B:246:0x066b, B:198:0x0522, B:199:0x0528, B:201:0x052e, B:203:0x053d, B:207:0x055d, B:211:0x0576, B:213:0x0585, B:214:0x058a, B:216:0x0592, B:217:0x0599, B:208:0x0563, B:210:0x056f, B:138:0x0311, B:140:0x0315, B:141:0x031c), top: B:351:0x015d, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0463 A[Catch: JSONException -> 0x066f, TryCatch #12 {JSONException -> 0x066f, blocks: (B:60:0x015d, B:62:0x0172, B:64:0x0178, B:66:0x0182, B:68:0x018c, B:70:0x01ae, B:71:0x01c0, B:72:0x01c5, B:79:0x0200, B:83:0x0213, B:91:0x0242, B:95:0x0251, B:97:0x0258, B:98:0x0267, B:100:0x026d, B:102:0x0275, B:103:0x027c, B:108:0x0294, B:110:0x029c, B:112:0x02ae, B:114:0x02b4, B:116:0x02c0, B:118:0x02c8, B:120:0x02ce, B:122:0x02d6, B:124:0x02de, B:126:0x02e6, B:127:0x02e9, B:128:0x02ec, B:130:0x02f8, B:131:0x02fb, B:133:0x0307, B:134:0x030a, B:137:0x0310, B:145:0x0320, B:146:0x0321, B:148:0x032d, B:149:0x0333, B:151:0x0339, B:153:0x0345, B:154:0x0349, B:158:0x0380, B:160:0x0384, B:164:0x0409, B:166:0x0411, B:169:0x0457, B:171:0x045d, B:173:0x0463, B:174:0x0465, B:176:0x0478, B:184:0x0489, B:186:0x0492, B:179:0x047f, B:181:0x0483, B:190:0x04ae, B:195:0x0512, B:221:0x05f3, B:224:0x0604, B:226:0x060f, B:228:0x0617, B:229:0x0620, B:231:0x0626, B:233:0x062e, B:234:0x0637, B:236:0x063d, B:238:0x0645, B:239:0x064e, B:241:0x0654, B:243:0x065c, B:244:0x0665, B:246:0x066b, B:198:0x0522, B:199:0x0528, B:201:0x052e, B:203:0x053d, B:207:0x055d, B:211:0x0576, B:213:0x0585, B:214:0x058a, B:216:0x0592, B:217:0x0599, B:208:0x0563, B:210:0x056f, B:138:0x0311, B:140:0x0315, B:141:0x031c), top: B:351:0x015d, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x047f A[Catch: JSONException -> 0x066f, TryCatch #12 {JSONException -> 0x066f, blocks: (B:60:0x015d, B:62:0x0172, B:64:0x0178, B:66:0x0182, B:68:0x018c, B:70:0x01ae, B:71:0x01c0, B:72:0x01c5, B:79:0x0200, B:83:0x0213, B:91:0x0242, B:95:0x0251, B:97:0x0258, B:98:0x0267, B:100:0x026d, B:102:0x0275, B:103:0x027c, B:108:0x0294, B:110:0x029c, B:112:0x02ae, B:114:0x02b4, B:116:0x02c0, B:118:0x02c8, B:120:0x02ce, B:122:0x02d6, B:124:0x02de, B:126:0x02e6, B:127:0x02e9, B:128:0x02ec, B:130:0x02f8, B:131:0x02fb, B:133:0x0307, B:134:0x030a, B:137:0x0310, B:145:0x0320, B:146:0x0321, B:148:0x032d, B:149:0x0333, B:151:0x0339, B:153:0x0345, B:154:0x0349, B:158:0x0380, B:160:0x0384, B:164:0x0409, B:166:0x0411, B:169:0x0457, B:171:0x045d, B:173:0x0463, B:174:0x0465, B:176:0x0478, B:184:0x0489, B:186:0x0492, B:179:0x047f, B:181:0x0483, B:190:0x04ae, B:195:0x0512, B:221:0x05f3, B:224:0x0604, B:226:0x060f, B:228:0x0617, B:229:0x0620, B:231:0x0626, B:233:0x062e, B:234:0x0637, B:236:0x063d, B:238:0x0645, B:239:0x064e, B:241:0x0654, B:243:0x065c, B:244:0x0665, B:246:0x066b, B:198:0x0522, B:199:0x0528, B:201:0x052e, B:203:0x053d, B:207:0x055d, B:211:0x0576, B:213:0x0585, B:214:0x058a, B:216:0x0592, B:217:0x0599, B:208:0x0563, B:210:0x056f, B:138:0x0311, B:140:0x0315, B:141:0x031c), top: B:351:0x015d, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0492 A[Catch: JSONException -> 0x066f, TRY_LEAVE, TryCatch #12 {JSONException -> 0x066f, blocks: (B:60:0x015d, B:62:0x0172, B:64:0x0178, B:66:0x0182, B:68:0x018c, B:70:0x01ae, B:71:0x01c0, B:72:0x01c5, B:79:0x0200, B:83:0x0213, B:91:0x0242, B:95:0x0251, B:97:0x0258, B:98:0x0267, B:100:0x026d, B:102:0x0275, B:103:0x027c, B:108:0x0294, B:110:0x029c, B:112:0x02ae, B:114:0x02b4, B:116:0x02c0, B:118:0x02c8, B:120:0x02ce, B:122:0x02d6, B:124:0x02de, B:126:0x02e6, B:127:0x02e9, B:128:0x02ec, B:130:0x02f8, B:131:0x02fb, B:133:0x0307, B:134:0x030a, B:137:0x0310, B:145:0x0320, B:146:0x0321, B:148:0x032d, B:149:0x0333, B:151:0x0339, B:153:0x0345, B:154:0x0349, B:158:0x0380, B:160:0x0384, B:164:0x0409, B:166:0x0411, B:169:0x0457, B:171:0x045d, B:173:0x0463, B:174:0x0465, B:176:0x0478, B:184:0x0489, B:186:0x0492, B:179:0x047f, B:181:0x0483, B:190:0x04ae, B:195:0x0512, B:221:0x05f3, B:224:0x0604, B:226:0x060f, B:228:0x0617, B:229:0x0620, B:231:0x0626, B:233:0x062e, B:234:0x0637, B:236:0x063d, B:238:0x0645, B:239:0x064e, B:241:0x0654, B:243:0x065c, B:244:0x0665, B:246:0x066b, B:198:0x0522, B:199:0x0528, B:201:0x052e, B:203:0x053d, B:207:0x055d, B:211:0x0576, B:213:0x0585, B:214:0x058a, B:216:0x0592, B:217:0x0599, B:208:0x0563, B:210:0x056f, B:138:0x0311, B:140:0x0315, B:141:0x031c), top: B:351:0x015d, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04ae A[Catch: JSONException -> 0x066f, LOOP:5: B:188:0x04a8->B:190:0x04ae, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #12 {JSONException -> 0x066f, blocks: (B:60:0x015d, B:62:0x0172, B:64:0x0178, B:66:0x0182, B:68:0x018c, B:70:0x01ae, B:71:0x01c0, B:72:0x01c5, B:79:0x0200, B:83:0x0213, B:91:0x0242, B:95:0x0251, B:97:0x0258, B:98:0x0267, B:100:0x026d, B:102:0x0275, B:103:0x027c, B:108:0x0294, B:110:0x029c, B:112:0x02ae, B:114:0x02b4, B:116:0x02c0, B:118:0x02c8, B:120:0x02ce, B:122:0x02d6, B:124:0x02de, B:126:0x02e6, B:127:0x02e9, B:128:0x02ec, B:130:0x02f8, B:131:0x02fb, B:133:0x0307, B:134:0x030a, B:137:0x0310, B:145:0x0320, B:146:0x0321, B:148:0x032d, B:149:0x0333, B:151:0x0339, B:153:0x0345, B:154:0x0349, B:158:0x0380, B:160:0x0384, B:164:0x0409, B:166:0x0411, B:169:0x0457, B:171:0x045d, B:173:0x0463, B:174:0x0465, B:176:0x0478, B:184:0x0489, B:186:0x0492, B:179:0x047f, B:181:0x0483, B:190:0x04ae, B:195:0x0512, B:221:0x05f3, B:224:0x0604, B:226:0x060f, B:228:0x0617, B:229:0x0620, B:231:0x0626, B:233:0x062e, B:234:0x0637, B:236:0x063d, B:238:0x0645, B:239:0x064e, B:241:0x0654, B:243:0x065c, B:244:0x0665, B:246:0x066b, B:198:0x0522, B:199:0x0528, B:201:0x052e, B:203:0x053d, B:207:0x055d, B:211:0x0576, B:213:0x0585, B:214:0x058a, B:216:0x0592, B:217:0x0599, B:208:0x0563, B:210:0x056f, B:138:0x0311, B:140:0x0315, B:141:0x031c), top: B:351:0x015d, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x051e A[Catch: JSONException -> 0x07e3, TRY_ENTER, TryCatch #1 {JSONException -> 0x07e3, blocks: (B:77:0x01cf, B:81:0x0207, B:85:0x021a, B:89:0x023b, B:104:0x0281, B:156:0x0351, B:161:0x038a, B:167:0x0414, B:187:0x049b, B:188:0x04a8, B:191:0x04d6, B:219:0x05b7, B:222:0x0600, B:249:0x0672, B:196:0x051e, B:218:0x059d), top: B:330:0x01cf }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05f3 A[Catch: JSONException -> 0x066f, TRY_ENTER, TRY_LEAVE, TryCatch #12 {JSONException -> 0x066f, blocks: (B:60:0x015d, B:62:0x0172, B:64:0x0178, B:66:0x0182, B:68:0x018c, B:70:0x01ae, B:71:0x01c0, B:72:0x01c5, B:79:0x0200, B:83:0x0213, B:91:0x0242, B:95:0x0251, B:97:0x0258, B:98:0x0267, B:100:0x026d, B:102:0x0275, B:103:0x027c, B:108:0x0294, B:110:0x029c, B:112:0x02ae, B:114:0x02b4, B:116:0x02c0, B:118:0x02c8, B:120:0x02ce, B:122:0x02d6, B:124:0x02de, B:126:0x02e6, B:127:0x02e9, B:128:0x02ec, B:130:0x02f8, B:131:0x02fb, B:133:0x0307, B:134:0x030a, B:137:0x0310, B:145:0x0320, B:146:0x0321, B:148:0x032d, B:149:0x0333, B:151:0x0339, B:153:0x0345, B:154:0x0349, B:158:0x0380, B:160:0x0384, B:164:0x0409, B:166:0x0411, B:169:0x0457, B:171:0x045d, B:173:0x0463, B:174:0x0465, B:176:0x0478, B:184:0x0489, B:186:0x0492, B:179:0x047f, B:181:0x0483, B:190:0x04ae, B:195:0x0512, B:221:0x05f3, B:224:0x0604, B:226:0x060f, B:228:0x0617, B:229:0x0620, B:231:0x0626, B:233:0x062e, B:234:0x0637, B:236:0x063d, B:238:0x0645, B:239:0x064e, B:241:0x0654, B:243:0x065c, B:244:0x0665, B:246:0x066b, B:198:0x0522, B:199:0x0528, B:201:0x052e, B:203:0x053d, B:207:0x055d, B:211:0x0576, B:213:0x0585, B:214:0x058a, B:216:0x0592, B:217:0x0599, B:208:0x0563, B:210:0x056f, B:138:0x0311, B:140:0x0315, B:141:0x031c), top: B:351:0x015d, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0604 A[Catch: JSONException -> 0x066f, TRY_ENTER, TryCatch #12 {JSONException -> 0x066f, blocks: (B:60:0x015d, B:62:0x0172, B:64:0x0178, B:66:0x0182, B:68:0x018c, B:70:0x01ae, B:71:0x01c0, B:72:0x01c5, B:79:0x0200, B:83:0x0213, B:91:0x0242, B:95:0x0251, B:97:0x0258, B:98:0x0267, B:100:0x026d, B:102:0x0275, B:103:0x027c, B:108:0x0294, B:110:0x029c, B:112:0x02ae, B:114:0x02b4, B:116:0x02c0, B:118:0x02c8, B:120:0x02ce, B:122:0x02d6, B:124:0x02de, B:126:0x02e6, B:127:0x02e9, B:128:0x02ec, B:130:0x02f8, B:131:0x02fb, B:133:0x0307, B:134:0x030a, B:137:0x0310, B:145:0x0320, B:146:0x0321, B:148:0x032d, B:149:0x0333, B:151:0x0339, B:153:0x0345, B:154:0x0349, B:158:0x0380, B:160:0x0384, B:164:0x0409, B:166:0x0411, B:169:0x0457, B:171:0x045d, B:173:0x0463, B:174:0x0465, B:176:0x0478, B:184:0x0489, B:186:0x0492, B:179:0x047f, B:181:0x0483, B:190:0x04ae, B:195:0x0512, B:221:0x05f3, B:224:0x0604, B:226:0x060f, B:228:0x0617, B:229:0x0620, B:231:0x0626, B:233:0x062e, B:234:0x0637, B:236:0x063d, B:238:0x0645, B:239:0x064e, B:241:0x0654, B:243:0x065c, B:244:0x0665, B:246:0x066b, B:198:0x0522, B:199:0x0528, B:201:0x052e, B:203:0x053d, B:207:0x055d, B:211:0x0576, B:213:0x0585, B:214:0x058a, B:216:0x0592, B:217:0x0599, B:208:0x0563, B:210:0x056f, B:138:0x0311, B:140:0x0315, B:141:0x031c), top: B:351:0x015d, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0698 A[Catch: JSONException -> 0x07e9, TryCatch #7 {JSONException -> 0x07e9, blocks: (B:254:0x068f, B:256:0x0698, B:258:0x06a0, B:259:0x06a5, B:261:0x06af, B:262:0x06b4, B:264:0x06be, B:265:0x06c3, B:267:0x06cd, B:268:0x06d2, B:270:0x06fd, B:272:0x0707, B:273:0x070c, B:275:0x0716, B:276:0x0723, B:278:0x0727, B:284:0x0741, B:286:0x0748, B:287:0x074c, B:289:0x0752, B:291:0x075a, B:292:0x0761, B:293:0x0766, B:295:0x0770, B:297:0x0776, B:298:0x0787, B:301:0x0793, B:303:0x0799, B:305:0x079f, B:306:0x07a8, B:308:0x07ae, B:309:0x07b6, B:310:0x07bb, B:312:0x07c3, B:313:0x07cc, B:315:0x07d2, B:316:0x07da, B:317:0x07df, B:253:0x0686, B:251:0x067a), top: B:332:0x067a, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0716 A[Catch: JSONException -> 0x07e9, TryCatch #7 {JSONException -> 0x07e9, blocks: (B:254:0x068f, B:256:0x0698, B:258:0x06a0, B:259:0x06a5, B:261:0x06af, B:262:0x06b4, B:264:0x06be, B:265:0x06c3, B:267:0x06cd, B:268:0x06d2, B:270:0x06fd, B:272:0x0707, B:273:0x070c, B:275:0x0716, B:276:0x0723, B:278:0x0727, B:284:0x0741, B:286:0x0748, B:287:0x074c, B:289:0x0752, B:291:0x075a, B:292:0x0761, B:293:0x0766, B:295:0x0770, B:297:0x0776, B:298:0x0787, B:301:0x0793, B:303:0x0799, B:305:0x079f, B:306:0x07a8, B:308:0x07ae, B:309:0x07b6, B:310:0x07bb, B:312:0x07c3, B:313:0x07cc, B:315:0x07d2, B:316:0x07da, B:317:0x07df, B:253:0x0686, B:251:0x067a), top: B:332:0x067a, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0727 A[Catch: JSONException -> 0x07e9, TryCatch #7 {JSONException -> 0x07e9, blocks: (B:254:0x068f, B:256:0x0698, B:258:0x06a0, B:259:0x06a5, B:261:0x06af, B:262:0x06b4, B:264:0x06be, B:265:0x06c3, B:267:0x06cd, B:268:0x06d2, B:270:0x06fd, B:272:0x0707, B:273:0x070c, B:275:0x0716, B:276:0x0723, B:278:0x0727, B:284:0x0741, B:286:0x0748, B:287:0x074c, B:289:0x0752, B:291:0x075a, B:292:0x0761, B:293:0x0766, B:295:0x0770, B:297:0x0776, B:298:0x0787, B:301:0x0793, B:303:0x0799, B:305:0x079f, B:306:0x07a8, B:308:0x07ae, B:309:0x07b6, B:310:0x07bb, B:312:0x07c3, B:313:0x07cc, B:315:0x07d2, B:316:0x07da, B:317:0x07df, B:253:0x0686, B:251:0x067a), top: B:332:0x067a, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089 A[Catch: JSONException -> 0x012e, TRY_ENTER, TryCatch #10 {JSONException -> 0x012e, blocks: (B:16:0x0059, B:17:0x005c, B:18:0x0061, B:20:0x0067, B:22:0x0070, B:30:0x0089, B:32:0x0095, B:39:0x00d5, B:43:0x00e6, B:45:0x00ee, B:47:0x00f8, B:49:0x0102, B:51:0x0108), top: B:347:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x067a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x007a A[EDGE_INSN: B:334:0x007a->B:27:0x007a BREAK  A[LOOP:10: B:18:0x0061->B:22:0x0070], EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5 A[Catch: JSONException -> 0x012e, TRY_ENTER, TRY_LEAVE, TryCatch #10 {JSONException -> 0x012e, blocks: (B:16:0x0059, B:17:0x005c, B:18:0x0061, B:20:0x0067, B:22:0x0070, B:30:0x0089, B:32:0x0095, B:39:0x00d5, B:43:0x00e6, B:45:0x00ee, B:47:0x00f8, B:49:0x0102, B:51:0x0108), top: B:347:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0200 A[Catch: JSONException -> 0x066f, TRY_ENTER, TryCatch #12 {JSONException -> 0x066f, blocks: (B:60:0x015d, B:62:0x0172, B:64:0x0178, B:66:0x0182, B:68:0x018c, B:70:0x01ae, B:71:0x01c0, B:72:0x01c5, B:79:0x0200, B:83:0x0213, B:91:0x0242, B:95:0x0251, B:97:0x0258, B:98:0x0267, B:100:0x026d, B:102:0x0275, B:103:0x027c, B:108:0x0294, B:110:0x029c, B:112:0x02ae, B:114:0x02b4, B:116:0x02c0, B:118:0x02c8, B:120:0x02ce, B:122:0x02d6, B:124:0x02de, B:126:0x02e6, B:127:0x02e9, B:128:0x02ec, B:130:0x02f8, B:131:0x02fb, B:133:0x0307, B:134:0x030a, B:137:0x0310, B:145:0x0320, B:146:0x0321, B:148:0x032d, B:149:0x0333, B:151:0x0339, B:153:0x0345, B:154:0x0349, B:158:0x0380, B:160:0x0384, B:164:0x0409, B:166:0x0411, B:169:0x0457, B:171:0x045d, B:173:0x0463, B:174:0x0465, B:176:0x0478, B:184:0x0489, B:186:0x0492, B:179:0x047f, B:181:0x0483, B:190:0x04ae, B:195:0x0512, B:221:0x05f3, B:224:0x0604, B:226:0x060f, B:228:0x0617, B:229:0x0620, B:231:0x0626, B:233:0x062e, B:234:0x0637, B:236:0x063d, B:238:0x0645, B:239:0x064e, B:241:0x0654, B:243:0x065c, B:244:0x0665, B:246:0x066b, B:198:0x0522, B:199:0x0528, B:201:0x052e, B:203:0x053d, B:207:0x055d, B:211:0x0576, B:213:0x0585, B:214:0x058a, B:216:0x0592, B:217:0x0599, B:208:0x0563, B:210:0x056f, B:138:0x0311, B:140:0x0315, B:141:0x031c), top: B:351:0x015d, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0213 A[Catch: JSONException -> 0x066f, TRY_ENTER, TryCatch #12 {JSONException -> 0x066f, blocks: (B:60:0x015d, B:62:0x0172, B:64:0x0178, B:66:0x0182, B:68:0x018c, B:70:0x01ae, B:71:0x01c0, B:72:0x01c5, B:79:0x0200, B:83:0x0213, B:91:0x0242, B:95:0x0251, B:97:0x0258, B:98:0x0267, B:100:0x026d, B:102:0x0275, B:103:0x027c, B:108:0x0294, B:110:0x029c, B:112:0x02ae, B:114:0x02b4, B:116:0x02c0, B:118:0x02c8, B:120:0x02ce, B:122:0x02d6, B:124:0x02de, B:126:0x02e6, B:127:0x02e9, B:128:0x02ec, B:130:0x02f8, B:131:0x02fb, B:133:0x0307, B:134:0x030a, B:137:0x0310, B:145:0x0320, B:146:0x0321, B:148:0x032d, B:149:0x0333, B:151:0x0339, B:153:0x0345, B:154:0x0349, B:158:0x0380, B:160:0x0384, B:164:0x0409, B:166:0x0411, B:169:0x0457, B:171:0x045d, B:173:0x0463, B:174:0x0465, B:176:0x0478, B:184:0x0489, B:186:0x0492, B:179:0x047f, B:181:0x0483, B:190:0x04ae, B:195:0x0512, B:221:0x05f3, B:224:0x0604, B:226:0x060f, B:228:0x0617, B:229:0x0620, B:231:0x0626, B:233:0x062e, B:234:0x0637, B:236:0x063d, B:238:0x0645, B:239:0x064e, B:241:0x0654, B:243:0x065c, B:244:0x0665, B:246:0x066b, B:198:0x0522, B:199:0x0528, B:201:0x052e, B:203:0x053d, B:207:0x055d, B:211:0x0576, B:213:0x0585, B:214:0x058a, B:216:0x0592, B:217:0x0599, B:208:0x0563, B:210:0x056f, B:138:0x0311, B:140:0x0315, B:141:0x031c), top: B:351:0x015d, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0242 A[Catch: JSONException -> 0x066f, TRY_ENTER, TryCatch #12 {JSONException -> 0x066f, blocks: (B:60:0x015d, B:62:0x0172, B:64:0x0178, B:66:0x0182, B:68:0x018c, B:70:0x01ae, B:71:0x01c0, B:72:0x01c5, B:79:0x0200, B:83:0x0213, B:91:0x0242, B:95:0x0251, B:97:0x0258, B:98:0x0267, B:100:0x026d, B:102:0x0275, B:103:0x027c, B:108:0x0294, B:110:0x029c, B:112:0x02ae, B:114:0x02b4, B:116:0x02c0, B:118:0x02c8, B:120:0x02ce, B:122:0x02d6, B:124:0x02de, B:126:0x02e6, B:127:0x02e9, B:128:0x02ec, B:130:0x02f8, B:131:0x02fb, B:133:0x0307, B:134:0x030a, B:137:0x0310, B:145:0x0320, B:146:0x0321, B:148:0x032d, B:149:0x0333, B:151:0x0339, B:153:0x0345, B:154:0x0349, B:158:0x0380, B:160:0x0384, B:164:0x0409, B:166:0x0411, B:169:0x0457, B:171:0x045d, B:173:0x0463, B:174:0x0465, B:176:0x0478, B:184:0x0489, B:186:0x0492, B:179:0x047f, B:181:0x0483, B:190:0x04ae, B:195:0x0512, B:221:0x05f3, B:224:0x0604, B:226:0x060f, B:228:0x0617, B:229:0x0620, B:231:0x0626, B:233:0x062e, B:234:0x0637, B:236:0x063d, B:238:0x0645, B:239:0x064e, B:241:0x0654, B:243:0x065c, B:244:0x0665, B:246:0x066b, B:198:0x0522, B:199:0x0528, B:201:0x052e, B:203:0x053d, B:207:0x055d, B:211:0x0576, B:213:0x0585, B:214:0x058a, B:216:0x0592, B:217:0x0599, B:208:0x0563, B:210:0x056f, B:138:0x0311, B:140:0x0315, B:141:0x031c), top: B:351:0x015d, inners: #11 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL(android.content.Context r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2043
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A66.LIZLLL(android.content.Context):java.lang.String");
    }

    public static int LJ(IOException iOException, int i) {
        if (iOException == null) {
            return i;
        }
        try {
            int iLJFF = LJFF(iOException.getMessage(), i);
            if (iLJFF != i) {
                return iLJFF;
            }
            try {
                Throwable cause = iOException.getCause();
                if (cause == null) {
                    return iLJFF;
                }
                String message = cause.getMessage();
                if (TextUtils.isEmpty(message)) {
                    return iLJFF;
                }
                return LJFF(message, i);
            } catch (Throwable th) {
                th = th;
                i = iLJFF;
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.OkHttp3RequestLog", "convertConnectException", "java/lang/Throwable", ProfileManager.VERSION);
                return i;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public C1A66(BaseHttpRequestInfo baseHttpRequestInfo, Context context) {
        this.LJJJJL = baseHttpRequestInfo;
        this.LJJJJLI = context;
    }

    public static int LJFF(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        if (!str.contains("ECONNRESET") && !str.contains("Connection reset") && !str.contains("reset by peer")) {
            if (str.contains("ECONNREFUSED")) {
                return -102;
            }
            if (!str.contains("CONNECTION_ABORTED") && !str.contains("connection abort")) {
                if (!str.contains("ENETDOWN") && !str.contains("Network is unreachable")) {
                    if (!str.contains("EHOSTUNREACH") && !str.contains("ENETUNREACH")) {
                        if (str.contains("EADDRNOTAVAIL")) {
                            return -108;
                        }
                        if (!str.contains("EADDRINUSE")) {
                            return i;
                        }
                        return -147;
                    }
                    return -109;
                }
                return -106;
            }
            return -103;
        }
        return -101;
    }

    public static void LJIIIIZZ(long j, String str, JSONObject jSONObject) throws JSONException {
        String[] strArrSplit;
        HashMap map = new HashMap();
        C1A6A c1a6a = new C1A6A();
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null) {
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split(";");
                if (strArrSplit2 != null && strArrSplit2.length == 2 && !TextUtils.isEmpty(strArrSplit2[0]) && !TextUtils.isEmpty(strArrSplit2[1])) {
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String strTrim = ((String) entry.getKey()).trim();
            String strTrim2 = ((String) entry.getValue()).trim();
            if (strTrim.equalsIgnoreCase("cdn-cache")) {
                c1a6a.LIZ = true;
                String[] strArrSplit3 = strTrim2.split("=");
                if (strArrSplit3.length == 2 && strArrSplit3[1].equalsIgnoreCase("hit")) {
                    c1a6a.LIZIZ = true;
                } else {
                    c1a6a.LIZIZ = false;
                }
            } else if (strTrim.equalsIgnoreCase("edge")) {
                c1a6a.LIZJ = LJIIL(strTrim2);
            } else if (strTrim.equalsIgnoreCase("origin")) {
                c1a6a.LIZLLL = LJIIL(strTrim2);
            } else if (strTrim.equalsIgnoreCase("inner")) {
                c1a6a.LJ = LJIIL(strTrim2);
            } else if (!TextUtils.isEmpty(strTrim)) {
                jSONObject.put(strTrim, LJIIL(strTrim2));
            }
        }
        if (c1a6a.LIZ) {
            if (c1a6a.LIZIZ) {
                jSONObject.put("edge", c1a6a.LIZJ);
                jSONObject.put("cdn-cache", "hit");
                if (j != -1) {
                    long j2 = c1a6a.LIZJ;
                    if (j > j2) {
                        c1a6a.LJFF = j - j2;
                    }
                }
                jSONObject.put("rtt", c1a6a.LJFF);
                return;
            }
            jSONObject.put("edge", c1a6a.LIZJ);
            jSONObject.put("cdn-cache", "miss");
            long j3 = c1a6a.LIZLLL;
            long j4 = c1a6a.LJ;
            if (j3 > j4) {
                jSONObject.put("origin", j3 - j4);
            } else {
                jSONObject.put("origin", -1);
            }
            jSONObject.put("inner", c1a6a.LJ);
            if (j != -1) {
                long j5 = c1a6a.LIZLLL;
                long j6 = c1a6a.LIZJ;
                if (j > j5 + j6) {
                    c1a6a.LJFF = (j - j5) - j6;
                }
            }
            jSONObject.put("rtt", c1a6a.LJFF);
            return;
        }
        jSONObject.put("inner", c1a6a.LJ);
        if (j != -1) {
            long j7 = c1a6a.LJ;
            if (j > j7) {
                c1a6a.LJFF = j - j7;
            }
        }
        jSONObject.put("rtt", c1a6a.LJFF);
    }

    public final void LJIIJ(boolean z, long j, List list, String str, String str2) {
        C1A6B c1a6b = new C1A6B();
        c1a6b.LIZ = 307;
        c1a6b.LIZLLL = true;
        c1a6b.LIZIZ = str;
        c1a6b.LIZJ = str2;
        ((ArrayList) this.LJJIJIL).add(c1a6b);
        this.LJJIJIIJIL++;
        this.LJIILLIIL = j;
        this.LJJJI = true;
        if (z) {
            this.LJJJIL = true;
            this.LJJJJI = ((ConcurrentHashMap) C1894690zIO.LJI().LJIIIZ).size();
        } else {
            ((ArrayList) this.LJJJJ).addAll(list);
            this.LJJJIL = false;
        }
    }
}
