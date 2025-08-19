package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.RequestHandler;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1A4G, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A4G {
    public static String LIZ(String str, Map<String, String> map, Map<String, List<String>> map2, C1A4H c1a4h) {
        final HttpURLConnection httpURLConnection;
        String str2;
        String str3;
        int i;
        Object obj;
        Map<String, List<String>> headerFields;
        final String string = str;
        HttpURLConnection httpURLConnection2 = null;
        if (StringUtils.isEmpty(string) || !NetworkUtils.isNetworkAvailable(TTNetInit.getTTNetDepend().getContext())) {
            return null;
        }
        try {
            if (c1a4h.LIZJ) {
                String strAddCommonParams = NetworkParams.addCommonParams(string, true, null);
                if (!TextUtils.isEmpty(strAddCommonParams)) {
                    if (strAddCommonParams.equals(string)) {
                        StringBuilder sb = new StringBuilder(strAddCommonParams);
                        if (strAddCommonParams.indexOf(63) < 0) {
                            sb.append("?");
                        } else {
                            sb.append("&");
                        }
                        sb.append("aid=");
                        sb.append(TTNetInit.getTTNetDepend().getAppId());
                        sb.append("&device_platform=android");
                        if (TTNetInit.getCronetProvider() != null) {
                            sb.append("&version_code=");
                            sb.append(TTNetInit.getCronetProvider().getVersionCode());
                            sb.append("&channel=");
                            sb.append(TTNetInit.getCronetProvider().getChannel());
                            sb.append("device_id");
                            sb.append(TTNetInit.getCronetProvider().getDeviceId());
                        }
                        string = sb.toString();
                    } else {
                        string = strAddCommonParams;
                    }
                }
            }
            httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(string));
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(NetworkParams.getConnectTimeout());
            httpURLConnection.setReadTimeout(NetworkParams.getIoTimeout());
            httpURLConnection.setInstanceFollowRedirects(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Accept-Encoding", "gzip");
            if (c1a4h.LIZIZ) {
                str2 = " HttpsURLConnection";
            } else {
                str2 = " HttpURLConnection";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ttnet");
            sb2.append(str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "User-Agent", StringBuilderCache.release(sb2));
            HashMap map3 = (HashMap) map;
            if (map3.size() > 0) {
                for (Map.Entry entry : map3.entrySet()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, (String) entry.getKey(), (String) entry.getValue());
                }
            }
            int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
            if (httpURLConnection.getHeaderFields() != null && (headerFields = httpURLConnection.getHeaderFields()) != null) {
                for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                    String key = entry2.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        ((HashMap) map2).put(key.toLowerCase(), entry2.getValue());
                    }
                }
            }
            if (!c1a4h.LIZIZ) {
                httpURLConnection.getHeaderField("X-SS-SIGN");
            }
            c1a4h.LIZLLL = httpURLConnection.getHeaderField("x-ss-etag");
            c1a4h.LJ = httpURLConnection.getHeaderField("x-tt-tnc-abtest");
            c1a4h.LJFF = httpURLConnection.getHeaderField("x-tt-tnc-control");
            c1a4h.LJI = httpURLConnection.getHeaderField("x-tt-tnc-config");
            c1a4h.LJII = httpURLConnection.getHeaderField("x-ss-canary");
            httpURLConnection.getHeaderField("x-tt-tnc-query-region");
            httpURLConnection.getHeaderField("x-tt-logid");
            if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                boolean zEquals = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"));
                String headerField = httpURLConnection.getHeaderField("Content-Type");
                boolean zTestIsSSBinary = StreamParser.testIsSSBinary(headerField);
                Pair<String, String> contentType = RetrofitUtils.parseContentType(headerField);
                if (contentType != null && (obj = contentType.second) != null && Charset.isSupported((String) obj)) {
                    str3 = (String) contentType.second;
                } else {
                    str3 = null;
                }
                if (str3 == null) {
                    str3 = "UTF-8";
                }
                int[] iArr = {0};
                byte[] bArrResponse2buf = StreamParser.response2buf(zEquals, httpURLConnection.getHeaderFields(), -1, inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream, iArr, new RequestHandler() { // from class: X.0HOX
                    @Override // com.bytedance.frameworks.baselib.network.http.RequestHandler
                    public final void abort() {
                        try {
                            HttpURLConnection httpURLConnection3 = httpURLConnection;
                            if (httpURLConnection3 != null) {
                                httpURLConnection3.disconnect();
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ttn.ht.HttpURLConnClient$1", "abort", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }

                    @Override // com.bytedance.frameworks.baselib.network.http.RequestHandler
                    public final URI getURI() {
                        try {
                            return C443340HJx.LIZIZ(string);
                        } catch (RuntimeException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ttn.ht.HttpURLConnClient$1", "getURI", "java/lang/RuntimeException", ProfileManager.VERSION);
                            return null;
                        }
                    }
                });
                if (bArrResponse2buf != null && (i = iArr[0]) > 0 && i <= bArrResponse2buf.length) {
                    if (zTestIsSSBinary) {
                        StreamParser.decodeSSBinary(bArrResponse2buf, i);
                    }
                    String str4 = new String(bArrResponse2buf, 0, iArr[0], str3);
                    try {
                        httpURLConnection.disconnect();
                        return str4;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ttn.ht.HttpURLConnClient", "exeg", "java/lang/Exception", ProfileManager.VERSION);
                        return str4;
                    }
                }
                try {
                    httpURLConnection.disconnect();
                    return null;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ttn.ht.HttpURLConnClient", "exeg", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("err status = ");
            sb3.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
            throw new IOException(StringBuilderCache.release(sb3));
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            try {
                CatcherTrace.reportThrowable(th, "c.b.ttn.ht.HttpURLConnClient", "exeg", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                throw th;
            } catch (Throwable th3) {
                if (httpURLConnection2 != null) {
                    try {
                        httpURLConnection2.disconnect();
                        throw th3;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ttn.ht.HttpURLConnClient", "exeg", "java/lang/Exception", ProfileManager.VERSION);
                        throw th3;
                    }
                }
                throw th3;
            }
        }
    }
}
