package com.amap.api.mapcore2d;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.er;
import com.amap.api.mapcore2d.et;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class eu {
    public int a;
    public int b;
    public boolean c;
    public SSLContext d;
    public Proxy e;
    public volatile boolean f;
    public long g;
    public long h;
    public String i;
    public a j;
    public er.a k;

    /* renamed from: com_amap_api_mapcore2d_eu_-558824129_java_net_URL_openConnection, reason: not valid java name */
    public static URLConnection m189com_amap_api_mapcore2d_eu_558824129_java_net_URL_openConnection(URL url, Proxy proxy) {
        if (HeliosOptimize.shouldSkip(8400103, url)) {
            return url.openConnection(proxy);
        }
        Object[] objArr = {proxy};
        if (HeliosOptimize.shouldSkip(8400103, url, objArr)) {
            return url.openConnection(proxy);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/net/Proxy;)Ljava/net/URLConnection;");
        extraInfo.setHashTokenValue(-558824129);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400103, "java/net/URL", "openConnection", url, objArr, "java.net.URLConnection", extraInfo);
        return resultPreInvoke.isIntercept() ? (URLConnection) resultPreInvoke.getReturnValue() : url.openConnection(proxy);
    }

    public static class a {
        public Vector<b> a;
        public volatile b b;

        public b a() {
            return this.b;
        }

        public a() {
            this.a = new Vector<>();
            this.b = new b();
        }

        public void b(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.b.a(str);
        }

        public b a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.b;
            }
            for (int i = 0; i < this.a.size(); i++) {
                b bVar = this.a.get(i);
                if (bVar != null && bVar.a().equals(str)) {
                    return bVar;
                }
            }
            b bVar2 = new b();
            bVar2.b(str);
            this.a.add(bVar2);
            return bVar2;
        }
    }

    public static class b implements HostnameVerifier {
        public String a;
        public String b;

        public b() {
        }

        public String a() {
            return this.b;
        }

        public void b(String str) {
            this.b = str;
        }

        public void a(String str) {
            this.a = str;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            if (!TextUtils.isEmpty(this.a)) {
                return this.a.equals(str);
            }
            if (!TextUtils.isEmpty(this.b)) {
                return defaultHostnameVerifier.verify(this.b, sSLSession);
            }
            return defaultHostnameVerifier.verify(str, sSLSession);
        }
    }

    public void a(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, byte[] bArr, et.a aVar) {
        HttpURLConnection httpURLConnectionA;
        int i;
        if (aVar == null) {
            return;
        }
        InputStream inputStream = null;
        try {
            try {
                String strA = a(map2);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                if (strA != null) {
                    stringBuffer.append("?");
                    stringBuffer.append(strA);
                }
                boolean z2 = bArr != null && bArr.length > 0;
                httpURLConnectionA = a(stringBuffer.toString(), z, str2, map, z2);
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bytes=");
                    sb.append(this.h);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnectionA, "RANGE", StringBuilderCache.release(sb));
                    if (z2) {
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnectionA.getOutputStream());
                        dataOutputStream.write(bArr);
                        dataOutputStream.close();
                    }
                    httpURLConnectionA.connect();
                    int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionA);
                    if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode != 200) {
                        if (true & (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode != 206)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("网络异常原因：");
                            sb2.append(httpURLConnectionA.getResponseMessage());
                            sb2.append(" 网络异常状态码：");
                            sb2.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                            aVar.a(new cp(StringBuilderCache.release(sb2)));
                        }
                    }
                    InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionA);
                    byte[] bArr2 = new byte[1024];
                    while (!Thread.interrupted() && !this.f && (i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read(bArr2, 0, 1024)) > 0) {
                        long j = this.g;
                        if (j != -1 && this.h >= j) {
                            break;
                        }
                        if (i == 1024) {
                            aVar.a(bArr2, this.h);
                        } else {
                            byte[] bArr3 = new byte[i];
                            System.arraycopy(bArr2, 0, bArr3, 0, i);
                            aVar.a(bArr3, this.h);
                        }
                        this.h += i;
                    }
                    if (this.f) {
                        aVar.b();
                    } else {
                        aVar.c();
                    }
                    if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                        try {
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                        } catch (IOException e) {
                            dl.a(e, "ht", "mdr");
                        } catch (Throwable th) {
                            dl.a(th, "ht", "mdr");
                        }
                    }
                    httpURLConnectionA.disconnect();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        aVar.a(th);
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (IOException e2) {
                                dl.a(e2, "ht", "mdr");
                            } catch (Throwable th3) {
                                dl.a(th3, "ht", "mdr");
                            }
                        }
                        if (httpURLConnectionA != null) {
                            httpURLConnectionA.disconnect();
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (IOException e3) {
                                dl.a(e3, "ht", "mdr");
                            } catch (Throwable th5) {
                                dl.a(th5, "ht", "mdr");
                            }
                        }
                        if (httpURLConnectionA == null) {
                            throw th4;
                        }
                        try {
                            httpURLConnectionA.disconnect();
                            throw th4;
                        } catch (Throwable th6) {
                            dl.a(th6, "ht", "mdr");
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th7) {
                dl.a(th7, "ht", "mdr");
            }
        } catch (Throwable th8) {
            th = th8;
            httpURLConnectionA = null;
        }
    }

    public static String a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(URLEncoder.encode(key));
            sb.append("=");
            sb.append(URLEncoder.encode(value));
        }
        return sb.toString();
    }

    private void a() {
        try {
            this.i = UUID.randomUUID().toString().replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toLowerCase();
        } catch (Throwable th) {
            dl.a(th, "ht", "ic");
        }
    }

    public void a(long j) {
        this.h = j;
    }

    public void b(long j) {
        this.g = j;
    }

    private void a(Map<String, String> map, HttpURLConnection httpURLConnection) throws JSONException {
        if (map != null) {
            for (String str : map.keySet()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, str, map.get(str));
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "csid", this.i);
        } catch (Throwable th) {
            dl.a(th, "ht", "adh");
        }
        httpURLConnection.setConnectTimeout(this.a);
        httpURLConnection.setReadTimeout(this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.zip.GZIPInputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.amap.api.mapcore2d.ey a(java.net.HttpURLConnection r13, boolean r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.eu.a(java.net.HttpURLConnection, boolean):com.amap.api.mapcore2d.ey");
    }

    private String a(int i, String str, Map<String, String> map) {
        String str2;
        if (i != 1) {
            str2 = "";
        } else {
            str2 = er.b;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        String string = uri.buildUpon().encodedAuthority(str2).build().toString();
        if (map != null) {
            map.put("targetHost", host);
        }
        if (this.c) {
            this.j.b(str2);
        }
        return string;
    }

    public eu(int i, int i2, Proxy proxy, boolean z) {
        this(i, i2, proxy, z, null);
    }

    public eu(int i, int i2, Proxy proxy, boolean z, er.a aVar) {
        this.g = -1L;
        this.a = i;
        this.b = i2;
        this.e = proxy;
        this.c = cw.a().b(z);
        if (cw.c()) {
            this.c = false;
        }
        this.k = aVar;
        a();
        if (this.c) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                this.d = sSLContext;
            } catch (Throwable th) {
                dl.a(th, "ht", "ne");
            }
        }
        this.j = new a();
    }

    public HttpURLConnection a(String str, boolean z, String str2, Map<String, String> map, boolean z2) throws JSONException, ProtocolException {
        URLConnection uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
        HttpURLConnection httpURLConnection;
        cu.b();
        if (map == null) {
            map = new HashMap<>();
        }
        b bVarA = this.j.a();
        if (z && !TextUtils.isEmpty(str2)) {
            bVarA = this.j.a(str2);
        }
        String strA = a(er.a, str, map);
        if (this.c) {
            strA = cw.a(strA);
        }
        URL url = new URL(strA);
        er.a aVar = this.k;
        if (aVar == null || (uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = aVar.a(this.e, url)) == null) {
            Proxy proxy = this.e;
            if (proxy != null) {
                uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = m189com_amap_api_mapcore2d_eu_558824129_java_net_URL_openConnection(url, proxy);
            } else {
                uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
            }
        }
        if (this.c) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
            httpsURLConnection.setSSLSocketFactory(this.d.getSocketFactory());
            httpsURLConnection.setHostnameVerifier(bVarA);
            httpURLConnection = httpsURLConnection;
        } else {
            httpURLConnection = (HttpURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
        }
        if (Build.VERSION.SDK != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Connection", "close");
        }
        a(map, httpURLConnection);
        if (z2) {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            return httpURLConnection;
        }
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    public ey a(String str, boolean z, String str2, Map<String, String> map, byte[] bArr, boolean z2) {
        HttpURLConnection httpURLConnectionA = null;
        try {
            try {
                try {
                    httpURLConnectionA = a(str, z, str2, map, true);
                    if (bArr != null && bArr.length > 0) {
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnectionA.getOutputStream());
                        dataOutputStream.write(bArr);
                        dataOutputStream.close();
                    }
                    try {
                        ey eyVarA = a(httpURLConnectionA, z2);
                        if (httpURLConnectionA != null) {
                            try {
                                httpURLConnectionA.disconnect();
                                return eyVarA;
                            } catch (Throwable th) {
                                dl.a(th, "ht", "mPt");
                            }
                        }
                        return eyVarA;
                    } catch (cp e) {
                        e = e;
                        dl.a(e, "ht", "mPt");
                        throw e;
                    } catch (ConnectException e2) {
                        e = e2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        throw new cp("http连接失败 - ConnectionException");
                    } catch (MalformedURLException e3) {
                        e = e3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        throw new cp("url异常 - MalformedURLException");
                    } catch (SocketException e4) {
                        e = e4;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        throw new cp("socket 连接异常 - SocketException");
                    } catch (SocketTimeoutException e5) {
                        e = e5;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        throw new cp("socket 连接超时 - SocketTimeoutException");
                    } catch (UnknownHostException e6) {
                        e = e6;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        throw new cp("未知主机 - UnKnowHostException");
                    } catch (IOException e7) {
                        e = e7;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        throw new cp("IO 操作异常 - IOException");
                    } catch (Throwable th2) {
                        th = th2;
                        dl.a(th, "ht", "mPt");
                        throw new cp("未知的错误");
                    }
                } catch (InterruptedIOException unused) {
                    throw new cp("未知的错误");
                }
            } catch (cp e8) {
                e = e8;
            } catch (ConnectException e9) {
                e = e9;
            } catch (MalformedURLException e10) {
                e = e10;
            } catch (SocketException e11) {
                e = e11;
            } catch (SocketTimeoutException e12) {
                e = e12;
            } catch (UnknownHostException e13) {
                e = e13;
            } catch (IOException e14) {
                e = e14;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            if (httpURLConnectionA != null) {
                try {
                    httpURLConnectionA.disconnect();
                    throw th4;
                } catch (Throwable th5) {
                    dl.a(th5, "ht", "mPt");
                    throw th4;
                }
            }
            throw th4;
        }
    }

    public ey a(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, boolean z2) throws cp {
        HttpURLConnection httpURLConnectionA = null;
        try {
            try {
                try {
                    try {
                        try {
                            String strA = a(map2);
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append(str);
                            if (strA != null) {
                                stringBuffer.append("?");
                                stringBuffer.append(strA);
                            }
                            httpURLConnectionA = a(stringBuffer.toString(), z, str2, map, false);
                            try {
                                ey eyVarA = a(httpURLConnectionA, z2);
                                if (httpURLConnectionA != null) {
                                    try {
                                        httpURLConnectionA.disconnect();
                                        return eyVarA;
                                    } catch (Throwable th) {
                                        dl.a(th, "ht", "mgr");
                                    }
                                }
                                return eyVarA;
                            } catch (cp e) {
                                throw e;
                            } catch (Throwable th2) {
                                th = th2;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                throw new cp("未知的错误");
                            }
                        } catch (Throwable th3) {
                            if (httpURLConnectionA != null) {
                                try {
                                    httpURLConnectionA.disconnect();
                                    throw th3;
                                } catch (Throwable th4) {
                                    dl.a(th4, "ht", "mgr");
                                    throw th3;
                                }
                            }
                            throw th3;
                        }
                    } catch (cp e2) {
                        throw e2;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (ConnectException unused) {
                    throw new cp("http连接失败 - ConnectionException");
                } catch (IOException unused2) {
                    throw new cp("IO 操作异常 - IOException");
                }
            } catch (SocketException unused3) {
                throw new cp("socket 连接异常 - SocketException");
            } catch (SocketTimeoutException unused4) {
                throw new cp("socket 连接超时 - SocketTimeoutException");
            }
        } catch (InterruptedIOException unused5) {
            throw new cp("未知的错误");
        } catch (MalformedURLException unused6) {
            throw new cp("url异常 - MalformedURLException");
        } catch (UnknownHostException unused7) {
            throw new cp("未知主机 - UnKnowHostException");
        }
    }
}
