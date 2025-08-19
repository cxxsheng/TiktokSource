package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0HO0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HO0 implements C0HQO {
    @Override // X.C0HQO
    public final byte[] get(String url, Map<String, String> map) throws Throwable {
        HttpURLConnection httpURLConnectionLIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        byte[] bytes = new byte[0];
        HttpURLConnection httpURLConnection = null;
        Throwable th = null;
        httpURLConnection = null;
        httpURLConnection = null;
        try {
            try {
                httpURLConnectionLIZ = LIZ("GET", map, url, null);
            } catch (Throwable th2) {
                th = th2;
                httpURLConnectionLIZ = httpURLConnection;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionLIZ) == 200) {
                InputStream it = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionLIZ);
                try {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    bytes = ByteStreamsKt.readBytes(it);
                    CloseableKt.closeFinally(it, null);
                } finally {
                }
            }
            httpURLConnectionLIZ.disconnect();
        } catch (Exception e2) {
            e = e2;
            httpURLConnection = httpURLConnectionLIZ;
            CatcherTrace.reportThrowable(e, "c.b.acc10.ne.DefaultHttpClient", "g", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                return bytes;
            }
            return bytes;
        } catch (Throwable th3) {
            th = th3;
            if (httpURLConnectionLIZ != null) {
                httpURLConnectionLIZ.disconnect();
            }
            throw th;
        }
        return bytes;
    }

    @Override // X.C0HQO
    public final byte[] post(String url, Map<String, String> map, byte[] body) throws Throwable {
        HttpURLConnection httpURLConnectionLIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(body, "body");
        byte[] bytes = new byte[0];
        HttpURLConnection httpURLConnection = null;
        Throwable th = null;
        httpURLConnection = null;
        try {
            try {
                httpURLConnectionLIZ = LIZ("POST", map, url, body);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnectionLIZ = httpURLConnection;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionLIZ) == 200) {
                InputStream it = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionLIZ);
                try {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    bytes = ByteStreamsKt.readBytes(it);
                    CloseableKt.closeFinally(it, null);
                } finally {
                }
            }
            httpURLConnectionLIZ.disconnect();
        } catch (Exception e2) {
            e = e2;
            httpURLConnection = httpURLConnectionLIZ;
            CatcherTrace.reportThrowable(e, "c.b.acc10.ne.DefaultHttpClient", "po", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                return bytes;
            }
            return bytes;
        } catch (Throwable th3) {
            th = th3;
            if (httpURLConnectionLIZ != null) {
                httpURLConnectionLIZ.disconnect();
            }
            throw th;
        }
        return bytes;
    }

    public static HttpURLConnection LIZ(String str, Map map, String str2, byte[] bArr) throws JSONException, IOException {
        URLConnection uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str2));
        if (uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection != null) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, (String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.setRequestMethod(str);
            httpURLConnection.setDoOutput(Intrinsics.areEqual("POST", str));
            httpURLConnection.setUseCaches(false);
            httpURLConnection.connect();
            if (Intrinsics.areEqual("POST", str) && bArr != null) {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                Throwable th = null;
                try {
                    outputStream.write(bArr);
                    outputStream.flush();
                    CloseableKt.closeFinally(outputStream, null);
                } finally {
                }
            }
            return httpURLConnection;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
    }
}
