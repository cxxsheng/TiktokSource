package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.http.HttpRequestInfo;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import org.json.JSONObject;

/* renamed from: X.1A6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178211A6m {
    public static final Map<String, Map<String, Integer>> LIZ = new HashMap();

    public static int LIZ(Throwable th) {
        int iIntValue = -1;
        if (th == null) {
            return -1;
        }
        Map<String, Map<String, Integer>> map = LIZ;
        HashMap map2 = (HashMap) map;
        if (map2.isEmpty()) {
            HashMap map3 = new HashMap();
            map3.put(" Bad Request", 101);
            map3.put(" Connection timed out", 102);
            map3.put(" Forbidden", 103);
            map3.put(" Gateway Time-out", 104);
            map3.put(" Internal Server Error", 105);
            map3.put(" Not Found", 106);
            map3.put(" Request Time-out", 107);
            map3.put(" Request-URI Too Large", 108);
            map2.put("HttpResponseException", map3);
            HashMap map4 = new HashMap();
            map4.put("ERR_ABORTED", 301);
            map4.put("ERR_ADDRESS_UNREACHABLE", 302);
            map4.put("ERR_CERT_AUTHORITY_INVALID", 303);
            map4.put("ERR_CERT_COMMON_NAME_INVALID", 304);
            map4.put("ERR_CERT_DATE_INVALID", 305);
            map4.put("ERR_CONNECTION_ABORTED", 306);
            map4.put("ERR_CONNECTION_CLOSED", 307);
            map4.put("ERR_CONNECTION_REFUSED", 308);
            map4.put("ERR_CONNECTION_RESET", 309);
            map4.put("ERR_CONNECTION_TIMED_OUT", 310);
            map4.put("ERR_EMPTY_RESPONSE", 311);
            map4.put("ERR_HTTP2_PING_FAILED", 312);
            map4.put("ERR_INCOMPLETE_CHUNKED_ENCODING", 313);
            map4.put("ERR_INTERNET_DISCONNECTED", 314);
            map4.put("ERR_NAME_NOT_RESOLVED", 315);
            map4.put("ERR_NETWORK_ACCESS_DENIED", 316);
            map4.put("ERR_PROXY_CONNECTION_FAILED", 317);
            map4.put("ERR_SOCKET_NOT_CONNECTED", 318);
            map4.put("ERR_SSL_BAD_RECORD_MAC_ALERT", 319);
            map4.put("ERR_SSL_PROTOCOL_ERROR", 320);
            map4.put("ERR_TIMED_OUT", 321);
            map4.put("ERR_TTNET_APP_TIMED_OUT", 322);
            map4.put("ERR_TTNET_APP_UPLOAD_EXCEPTION", 323);
            map4.put("ERR_TUNNEL_CONNECTION_FAILED", 324);
            map2.put("NetworkExceptionImpl", map4);
            HashMap map5 = new HashMap();
            map5.put("ERR_NETWORK_CHANGED", 401);
            map2.put("QuicExceptionImpl", map5);
            HashMap map6 = new HashMap();
            map6.put(" Unexpected end of ZLIB input stream", 501);
            map2.put(EOFException.class.getSimpleName(), map6);
            HashMap map7 = new HashMap();
            map7.put(" unexpected end of stream on Connection", 601);
            map7.put(" Unexpected request usage", 602);
            map2.put(IOException.class.getSimpleName(), map7);
            HashMap map8 = new HashMap();
            map8.put("Cronet internal request fail", 701);
            map2.put(Exception.class.getSimpleName(), map8);
            HashMap map9 = new HashMap();
            map9.put(" Content received is less than Content-Length", 801);
            map9.put(" expected bytes but received", 802);
            map9.put(" unexpected end of stream", 803);
            map2.put(ProtocolException.class.getSimpleName(), map9);
            HashMap map10 = new HashMap();
            map10.put(" Connection closed by peer", 901);
            map10.put(" Read error", 902);
            map10.put(" SSL handshake aborted", 903);
            map2.put(SSLException.class.getSimpleName(), map10);
            HashMap map11 = new HashMap();
            map11.put(" Connection closed by peer", 1001);
            map11.put(" Handshake failed", 1002);
            map11.put(" SSL handshake aborted", 1003);
            map2.put(SSLHandshakeException.class.getSimpleName(), map11);
            HashMap map12 = new HashMap();
            map12.put(" Hostname not verified", 1101);
            map2.put(SSLPeerUnverifiedException.class.getSimpleName(), map12);
            HashMap map13 = new HashMap();
            map13.put(" Read error", 1201);
            map2.put(SSLProtocolException.class.getSimpleName(), map13);
        }
        String message = th.getMessage();
        if (TextUtils.isEmpty(message)) {
            return -1;
        }
        int iIndexOf = message.indexOf(44);
        if (iIndexOf > 0) {
            message = message.substring(0, iIndexOf);
        }
        Map map14 = (Map) ((HashMap) map).get(th.getClass().getSimpleName());
        if (map14 != null && !map14.isEmpty()) {
            Iterator it = map14.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (message.contains((CharSequence) entry.getKey())) {
                    Integer num = (Integer) entry.getValue();
                    if (num != null && (iIntValue = num.intValue()) >= 0) {
                        return iIntValue;
                    }
                }
            }
        }
        if (th instanceof HttpResponseException) {
            return 199;
        }
        if (th instanceof EOFException) {
            return 599;
        }
        if (!(th instanceof IOException)) {
            return iIntValue;
        }
        return 699;
    }

    public static void LIZIZ(HttpRequestInfo httpRequestInfo, JSONObject jSONObject) {
        if (jSONObject != null && httpRequestInfo != null) {
            try {
                jSONObject.put("requestHeader", httpRequestInfo.requestHeaders);
                jSONObject.put("responseHeader", httpRequestInfo.responseHeaders);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.ttn.TTNetUtils", "updateRequestInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
