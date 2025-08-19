package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.Callable;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.http.HttpEntity;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0je6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293110je6 implements InterfaceC1278810jH2, InterfaceC1293190jeE, InterfaceC1293150jeA {
    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, Integer> LIZIZ(InterceptContext<HttpURLConnection, Integer> interceptContext) {
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1293190jeE
    public final InterceptContext<HttpRequest, HttpResponse> LJ(InterceptContext<HttpRequest, HttpResponse> interceptContext) {
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJII(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, Integer> LJIIIIZZ(InterceptContext<HttpURLConnection, Integer> interceptContext) {
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<URL, URLConnection> LJIIIZ(InterceptContext<URL, URLConnection> interceptContext) {
        return interceptContext;
    }

    @Override // X.InterfaceC1278810jH2
    public final InterceptContext<Request, Response> LJIIJJI(InterceptContext<Request, Response> interceptContext) {
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJIILIIL(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJIILL(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LIZ(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        String strOptString;
        HttpURLConnection request = interceptContext.getRequest();
        JSONObject jSONObject = interceptContext.LIZ;
        if (jSONObject == null) {
            strOptString = "";
        } else {
            strOptString = jSONObject.optString("key", "");
            jSONObject.optString("value", "");
        }
        String simpleName = request.getClass().getSimpleName();
        Object obj = NetWorkMonitorManager.LIZ;
        if (!C1293120je7.LIZIZ(simpleName)) {
            LJIIJ(request.getURL(), strOptString, "");
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJFF(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        HttpURLConnection request = interceptContext.getRequest();
        String simpleName = request.getClass().getSimpleName();
        Object obj = NetWorkMonitorManager.LIZ;
        if (!C1293120je7.LIZIZ(simpleName)) {
            LJIIJ(request.getURL(), null, request.getContentType());
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJI(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        String strOptString;
        HttpURLConnection request = interceptContext.getRequest();
        JSONObject jSONObject = interceptContext.LIZ;
        if (jSONObject == null) {
            strOptString = "";
        } else {
            strOptString = jSONObject.optString("key", "");
            jSONObject.optString("value", "");
        }
        String simpleName = request.getClass().getSimpleName();
        Object obj = NetWorkMonitorManager.LIZ;
        if (!C1293120je7.LIZIZ(simpleName)) {
            LJIIJ(request.getURL(), strOptString, "");
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293190jeE
    public final InterceptContext<HttpRequest, HttpResponse> LIZJ(InterceptContext<HttpRequest, HttpResponse> interceptContext) {
        HttpEntity entity;
        boolean z;
        String value;
        HttpRequest request = interceptContext.getRequest();
        HttpResponse response = interceptContext.getResponse();
        if (request != null && response != null) {
            try {
                URI uri = ((HttpUriRequest) request).getURI();
                if (uri != null && (entity = response.getEntity()) != null) {
                    String host = uri.getHost();
                    String path = uri.getPath();
                    String scheme = uri.getScheme();
                    if (request.getFirstHeader("cookie") != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zEquals = "https".equals(scheme);
                    if (entity.getContentType() == null) {
                        value = null;
                    } else {
                        value = entity.getContentType().getValue();
                    }
                    LJIILJJIL(host, path, value, ProfileManager.VERSION, uri.toString(), z, zEquals);
                    return interceptContext;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.api1", "chre", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1278810jH2
    public final InterceptContext<Request, Response> LJIIL(InterceptContext<Request, Response> interceptContext) {
        Request request;
        boolean z;
        Response response = interceptContext.getResponse();
        if (response != null && (request = response.request()) != null) {
            try {
                HttpUrl httpUrlUrl = request.url();
                if (httpUrlUrl != null) {
                    String strHost = httpUrlUrl.host();
                    String strEncodedPath = httpUrlUrl.encodedPath();
                    boolean zIsHttps = httpUrlUrl.isHttps();
                    if (request.header("cookie") != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    LJIILJJIL(strHost, strEncodedPath, response.header("content-type"), "4", httpUrlUrl.toString(), z, zIsHttps);
                    return interceptContext;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.api1", "chreq3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return interceptContext;
    }

    public static void LJIIJ(URL url, String str, String str2) {
        if (url == null) {
            return;
        }
        try {
            String host = url.getHost();
            String path = url.getPath();
            String protocol = url.getProtocol();
            LJIILJJIL(host, path, str2, "3", url.toString(), "cookie".equalsIgnoreCase(str), "https".equals(protocol));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.api1", "chre", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIILLIIL(String str, String str2, String str3, boolean z, String str4, boolean z2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("host", str);
            jSONObject.put("uri", str2);
            jSONObject.put("cookie", String.valueOf(z));
            jSONObject.put("item_type", str3);
            jSONObject.put("data_protocol", String.valueOf(z2));
            jSONObject.put("netClientType", str4);
            MonitorUtils.monitorCommonLog("native_network_api_log", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.api1", "sen", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIILJJIL(final String str, final String str2, final String str3, final String str4, final String str5, final boolean z, final boolean z2) {
        Task.call(new Callable() { // from class: X.0jeC
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                boolean z3;
                String str6 = str3;
                String str7 = str;
                String str8 = str2;
                String str9 = str5;
                boolean z4 = z2;
                String str10 = str4;
                boolean z5 = z;
                if (!str6.contains(UGCMonitor.TYPE_VIDEO) && !str6.contains("audio") && !str6.contains("image")) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z4) {
                    if (!z3 || z5) {
                        C1293110je6.LJIILLIIL(str7, str9, str6, z5, str10, z4);
                        return null;
                    }
                    return null;
                }
                if ((z3 || str8 == null || str8.contains("v1/play")) && (!z5 || !z3)) {
                    return null;
                }
                C1293110je6.LJIILLIIL(str7, str9, str6, z5, str10, z4);
                return null;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }
}
