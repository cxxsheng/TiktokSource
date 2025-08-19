package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionSpec;
import okhttp3.FormBody;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.Version;
import org.json.JSONException;

/* renamed from: X.0IGC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IGC {
    public static C0IGC LIZJ;
    public C0IG0 LIZ;
    public C0IGP LIZIZ;

    public static C0IGC LIZ() {
        if (LIZJ == null) {
            synchronized (C0IGC.class) {
                if (LIZJ == null) {
                    LIZJ = new C0IGC();
                }
            }
        }
        LIZJ.LIZLLL();
        return LIZJ;
    }

    public final void LIZLLL() {
        C0IG0 c0ig0 = this.LIZ;
        if (c0ig0 == null) {
            return;
        }
        int iLIZ = c0ig0.LIZ("Common_HttpConnectionTimeout");
        if (iLIZ == 0) {
            iLIZ = 15000;
        }
        int iLIZ2 = this.LIZ.LIZ("Common_SocketConnectionTimeout");
        if (iLIZ2 == 0) {
            iLIZ2 = 30000;
        }
        long j = iLIZ;
        long j2 = iLIZ2;
        C0IGP c0igp = this.LIZIZ;
        if (c0igp != null) {
            c0igp.a(j, j2);
        }
    }

    public C0IGC() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AndroidSDK_");
        sb.append(Build.VERSION.SDK);
        sb.append("_");
        sb.append(C0IGT.LIZ.LIZ);
        sb.append("_");
        sb.append(Build.VERSION.RELEASE);
        final String strRelease = StringBuilderCache.release(sb);
        try {
            this.LIZIZ = new C0IGP(strRelease) { // from class: X.0jKb
                public OkHttpClient LIZ;

                {
                    String strUserAgent = Version.userAgent();
                    if (strUserAgent != null && strUserAgent.startsWith("okhttp/3")) {
                        Interceptor interceptor = new Interceptor(strRelease) { // from class: X.0jJI
                            public final String LIZ;

                            {
                                this.LIZ = strRelease;
                            }

                            @Override // okhttp3.Interceptor
                            public final Response intercept(Interceptor.Chain chain) {
                                Request.Builder builderNewBuilder = chain.request().newBuilder();
                                builderNewBuilder.header("User-Agent", this.LIZ);
                                return chain.proceed(builderNewBuilder.build());
                            }
                        };
                        OkHttpClient.Builder builder = new OkHttpClient.Builder();
                        builder.connectionSpecs(Arrays.asList(ConnectionSpec.MODERN_TLS, ConnectionSpec.COMPATIBLE_TLS));
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        builder.connectTimeout(15000L, timeUnit);
                        builder.readTimeout(30000L, timeUnit);
                        builder.writeTimeout(30000L, timeUnit);
                        builder.cache(null);
                        builder.addInterceptor(interceptor);
                        this.LIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
                        return;
                    }
                    throw new NoClassDefFoundError();
                }

                @Override // X.C0IGP
                public final void a(long j, long j2) {
                    if (j > 0 && j2 > 0) {
                        if (this.LIZ.connectTimeoutMillis() != j || this.LIZ.readTimeoutMillis() != j2) {
                            C0IFT.LJFF("OkHttpServiceImpl", "setTimeout changed.");
                            OkHttpClient.Builder builderNewBuilder = this.LIZ.newBuilder();
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            builderNewBuilder.connectTimeout(j, timeUnit);
                            builderNewBuilder.readTimeout(j2, timeUnit);
                            builderNewBuilder.writeTimeout(j2, timeUnit);
                            this.LIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
                        }
                    }
                }

                @Override // X.C0IGP
                public final C0IGS a(String str, Map<String, String> map) {
                    C0IFT.LJFF("OkHttpServiceImpl", "post data");
                    FormBody.Builder builder = new FormBody.Builder();
                    if (map != null && map.size() > 0) {
                        for (String str2 : map.keySet()) {
                            String str3 = map.get(str2);
                            if (str3 != null) {
                                builder.add(str2, str3);
                            }
                        }
                    }
                    FormBody formBodyBuild = builder.build();
                    Request.Builder builder2 = new Request.Builder();
                    builder2.url(str);
                    builder2.post(formBodyBuild);
                    return new C0IH8(this.LIZ.newCall(builder2.build()).execute(), (int) formBodyBuild.contentLength());
                }

                @Override // X.C0IGP
                public final C0IGS a(String str, String str2) {
                    C0IFT.LJFF("OkHttpServiceImpl", "get.");
                    if (!TextUtils.isEmpty(str2)) {
                        int iIndexOf = str2.indexOf("?");
                        if (iIndexOf == -1) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append("?");
                            str = StringBuilderCache.release(sb2);
                        } else if (iIndexOf != str.length() - 1) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str);
                            sb3.append("&");
                            str = StringBuilderCache.release(sb3);
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(str);
                        sb4.append(str2);
                        str = StringBuilderCache.release(sb4);
                    }
                    Request.Builder builder = new Request.Builder();
                    builder.url(str);
                    builder.get();
                    return new C0IH8(this.LIZ.newCall(builder.build()).execute(), str2.length());
                }

                @Override // X.C0IGP
                public final C0IGS LIZ(String str, Map<String, String> map, Map<String, byte[]> map2) {
                    HashMap map3 = (HashMap) map2;
                    if (map3.size() == 0) {
                        return a(str, map);
                    }
                    C0IFT.LJFF("OkHttpServiceImpl", "post data, has byte data");
                    MultipartBody.Builder builder = new MultipartBody.Builder();
                    HashMap map4 = (HashMap) map;
                    if (map4.size() > 0) {
                        for (String str2 : map4.keySet()) {
                            String str3 = (String) map4.get(str2);
                            if (str3 != null) {
                                builder.addFormDataPart(str2, str3);
                            }
                        }
                    }
                    for (String str4 : map3.keySet()) {
                        byte[] bArr = (byte[]) map3.get(str4);
                        if (bArr != null && bArr.length > 0) {
                            builder.addFormDataPart(str4, str4, RequestBody.create(MediaType.get("content/unknown"), bArr));
                            C0IFT.LJIIIIZZ("OkHttpServiceImpl", "post byte data.");
                        }
                    }
                    MultipartBody multipartBodyBuild = builder.build();
                    Request.Builder builder2 = new Request.Builder();
                    builder2.url(str);
                    builder2.post(multipartBodyBuild);
                    return new C0IH8(this.LIZ.newCall(builder2.build()).execute(), (int) multipartBodyBuild.contentLength());
                }
            };
        } catch (NoClassDefFoundError e) {
            C0IFT.LIZLLL("openSDK_LOG.OpenHttpService", "initClient okHttp catch error", e);
        } catch (Throwable th) {
            C0IFT.LIZLLL("openSDK_LOG.OpenHttpService", "initClient okHttp catch throwable", th);
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new C0IGP(strRelease) { // from class: X.0HNo
                public int LIZ = 15000;
                public int LIZIZ = 30000;
                public final String LIZJ;

                public static void LIZIZ(Closeable closeable) {
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (Throwable unused) {
                        }
                    }
                }

                public static void LIZLLL(HttpURLConnection httpURLConnection) {
                    if (httpURLConnection == null) {
                        return;
                    }
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception unused) {
                    }
                }

                {
                    this.LIZJ = strRelease;
                }

                public final void LIZJ(HttpURLConnection httpURLConnection) throws JSONException {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "User-Agent", this.LIZJ);
                    httpURLConnection.setConnectTimeout(this.LIZ);
                    httpURLConnection.setReadTimeout(this.LIZIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Accept-Language", "zh-CN");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Connection", "Keep-Alive");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Charset", "UTF-8");
                }

                @Override // X.C0IGP
                public final void a(long j, long j2) {
                    if (j > 0 && j2 > 0) {
                        this.LIZ = (int) j;
                        this.LIZIZ = (int) j2;
                    }
                }

                @Override // X.C0IGP
                public final C0IGS a(String str, String str2) throws Throwable {
                    HttpURLConnection httpURLConnection;
                    InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
                    ByteArrayOutputStream byteArrayOutputStream;
                    C0IFT.LJFF("DefaultHttpServiceImpl", "get. ");
                    if (!TextUtils.isEmpty(str2)) {
                        int iIndexOf = str2.indexOf("?");
                        if (iIndexOf == -1) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append("?");
                            str = StringBuilderCache.release(sb2);
                        } else if (iIndexOf != str.length() - 1) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str);
                            sb3.append("&");
                            str = StringBuilderCache.release(sb3);
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(str);
                        sb4.append(str2);
                        str = StringBuilderCache.release(sb4);
                    }
                    int length = str2.length();
                    ByteArrayOutputStream byteArrayOutputStream2 = null;
                    try {
                        httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                        try {
                            httpURLConnection.setRequestMethod("GET");
                            LIZJ(httpURLConnection);
                            httpURLConnection.setDoInput(true);
                            httpURLConnection.setDoOutput(false);
                            httpURLConnection.setUseCaches(false);
                            httpURLConnection.connect();
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                                try {
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read(bArr);
                                        if (i != -1) {
                                            byteArrayOutputStream.write(bArr, 0, i);
                                        } else {
                                            C0HNH c0hnh = new C0HNH(httpURLConnection, byteArrayOutputStream.toString(), httpURLConnection.getContentLength(), length, GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection), "");
                                            LIZIZ(byteArrayOutputStream);
                                            LIZIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                            LIZLLL(httpURLConnection);
                                            return c0hnh;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    byteArrayOutputStream2 = byteArrayOutputStream;
                                    LIZIZ(byteArrayOutputStream2);
                                    LIZIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                    LIZLLL(httpURLConnection);
                                    throw th;
                                }
                            } else {
                                String responseMessage = httpURLConnection.getResponseMessage();
                                if (responseMessage == null) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("请求失败 code:");
                                    sb5.append(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection));
                                    responseMessage = StringBuilderCache.release(sb5);
                                }
                                C0HNH c0hnh2 = new C0HNH(httpURLConnection, "", httpURLConnection.getContentLength(), length, GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection), responseMessage);
                                LIZLLL(httpURLConnection);
                                return c0hnh2;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        httpURLConnection = null;
                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                    }
                }

                @Override // X.C0IGP
                public final C0IGS a(String str, Map<String, String> map) throws Throwable {
                    InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
                    HttpURLConnection httpURLConnection;
                    C0HNH c0hnh;
                    ByteArrayOutputStream byteArrayOutputStream;
                    C0IFT.LJFF("DefaultHttpServiceImpl", "post. ");
                    StringBuilder sb2 = new StringBuilder();
                    boolean z = true;
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (z) {
                            z = false;
                        } else {
                            sb2.append('&');
                        }
                        sb2.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                        sb2.append('=');
                        sb2.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
                    }
                    String string = sb2.toString();
                    int length = string.length();
                    ByteArrayOutputStream byteArrayOutputStream2 = null;
                    try {
                        httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                        try {
                            httpURLConnection.setRequestMethod("POST");
                            try {
                                LIZJ(httpURLConnection);
                                httpURLConnection.setDoInput(true);
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setUseCaches(false);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Content-Type", "application/x-www-form-urlencoded");
                                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
                                outputStreamWriter.write(string);
                                outputStreamWriter.flush();
                                httpURLConnection.connect();
                                int contentLength = httpURLConnection.getContentLength();
                                if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                                    try {
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    try {
                                        byte[] bArr = new byte[1024];
                                        while (true) {
                                            int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read(bArr);
                                            if (i == -1) {
                                                break;
                                            }
                                            byteArrayOutputStream.write(bArr, 0, i);
                                        }
                                        c0hnh = new C0HNH(httpURLConnection, byteArrayOutputStream.toString(), contentLength, length, GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection), "");
                                        LIZIZ(byteArrayOutputStream);
                                        LIZIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        byteArrayOutputStream2 = byteArrayOutputStream;
                                        LIZIZ(byteArrayOutputStream2);
                                        LIZIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                        LIZLLL(httpURLConnection);
                                        throw th;
                                    }
                                } else {
                                    String responseMessage = httpURLConnection.getResponseMessage();
                                    if (responseMessage == null) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("Unknown fail: ");
                                        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection));
                                        responseMessage = StringBuilderCache.release(sb3);
                                    }
                                    c0hnh = new C0HNH(httpURLConnection, "", 0, length, GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection), responseMessage);
                                }
                                LIZLLL(httpURLConnection);
                                return c0hnh;
                            } catch (Throwable th4) {
                                th = th4;
                                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                                LIZIZ(byteArrayOutputStream2);
                                LIZIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                LIZLLL(httpURLConnection);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                        httpURLConnection = null;
                    }
                }

                @Override // X.C0IGP
                public final C0IGS LIZ(String str, Map<String, String> map, Map<String, byte[]> map2) throws Throwable {
                    HttpURLConnection httpURLConnection;
                    DataOutputStream dataOutputStream;
                    ByteArrayOutputStream byteArrayOutputStream;
                    InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
                    int length;
                    String strRelease2;
                    HashMap map3 = (HashMap) map2;
                    if (map3.size() <= 0) {
                        return a(str, map);
                    }
                    Iterator it = map3.entrySet().iterator();
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str2 = (String) entry.getKey();
                        byte[] bArr = (byte[]) entry.getValue();
                        C0IFT.LJFF("DefaultHttpServiceImpl", "文件上传");
                        String string = UUID.randomUUID().toString();
                        try {
                            httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                        } catch (Throwable th2) {
                            th = th2;
                            httpURLConnection = null;
                        }
                        try {
                            httpURLConnection.setDoInput(true);
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setRequestMethod("POST");
                            httpURLConnection.setUseCaches(false);
                            httpURLConnection.setInstanceFollowRedirects(false);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("multipart/form-data");
                            sb2.append(";boundary=");
                            sb2.append(string);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Content-Type", StringBuilderCache.release(sb2));
                            LIZJ(httpURLConnection);
                            httpURLConnection.connect();
                            dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                            try {
                                HashMap map4 = (HashMap) map;
                                if (map4.size() > 0) {
                                    Iterator it2 = map4.keySet().iterator();
                                    while (it2.hasNext()) {
                                        StringBuffer stringBuffer = new StringBuffer();
                                        String strEncode = URLEncoder.encode((String) it2.next(), "UTF-8");
                                        String strEncode2 = URLEncoder.encode((String) map4.get(strEncode), "UTF-8");
                                        stringBuffer.append("--");
                                        stringBuffer.append(string);
                                        stringBuffer.append("\r\n");
                                        stringBuffer.append("Content-Disposition: form-data; name=\"");
                                        stringBuffer.append(strEncode);
                                        stringBuffer.append("\"");
                                        stringBuffer.append("\r\n");
                                        stringBuffer.append("\r\n");
                                        stringBuffer.append(strEncode2);
                                        stringBuffer.append("\r\n");
                                        String string2 = stringBuffer.toString();
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(strEncode);
                                        sb3.append("=");
                                        sb3.append(string2);
                                        sb3.append("##");
                                        C0IFT.LJFF("DefaultHttpServiceImpl", StringBuilderCache.release(sb3));
                                        dataOutputStream.write(string2.getBytes());
                                    }
                                }
                                if (bArr == null || bArr.length <= 0) {
                                    length = 0;
                                } else {
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    stringBuffer2.append("--");
                                    stringBuffer2.append(string);
                                    stringBuffer2.append("\r\n");
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("Content-Disposition: form-data; name=\"");
                                    sb4.append(str2);
                                    sb4.append("\"; filename=\"");
                                    sb4.append(str2);
                                    sb4.append("\"");
                                    sb4.append("\r\n");
                                    stringBuffer2.append(StringBuilderCache.release(sb4));
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("Content-Type: application/octet-stream; charset=UTF-8");
                                    sb5.append("\r\n");
                                    stringBuffer2.append(StringBuilderCache.release(sb5));
                                    stringBuffer2.append("\r\n");
                                    dataOutputStream.write(stringBuffer2.toString().getBytes());
                                    dataOutputStream.write(bArr, 0, bArr.length);
                                    dataOutputStream.write("\r\n".getBytes());
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("--");
                                    sb6.append(string);
                                    sb6.append("--");
                                    sb6.append("\r\n");
                                    byte[] bytes = StringBuilderCache.release(sb6).getBytes();
                                    dataOutputStream.write(bytes);
                                    length = bytes.length;
                                    dataOutputStream.flush();
                                }
                                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                                sb7.append("");
                                C0IFT.LJFF("DefaultHttpServiceImpl", StringBuilderCache.release(sb7));
                                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                                    try {
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        try {
                                            byte[] bArr2 = new byte[1024];
                                            while (true) {
                                                int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read(bArr2);
                                                if (i == -1) {
                                                    break;
                                                }
                                                byteArrayOutputStream.write(bArr2, 0, i);
                                            }
                                            strRelease2 = byteArrayOutputStream.toString();
                                        } catch (Throwable th3) {
                                            th = th3;
                                            LIZIZ(dataOutputStream);
                                            LIZIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                            LIZIZ(byteArrayOutputStream);
                                            LIZLLL(httpURLConnection);
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        byteArrayOutputStream = null;
                                    }
                                } else {
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection));
                                    sb8.append("");
                                    strRelease2 = StringBuilderCache.release(sb8);
                                    byteArrayOutputStream = null;
                                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                                }
                                try {
                                    try {
                                        C0HNH c0hnh = new C0HNH(httpURLConnection, strRelease2, httpURLConnection.getContentLength(), length, GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection), "");
                                        LIZIZ(dataOutputStream);
                                        LIZIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                        LIZIZ(byteArrayOutputStream);
                                        LIZLLL(httpURLConnection);
                                        return c0hnh;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        LIZIZ(dataOutputStream);
                                        LIZIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                        LIZIZ(byteArrayOutputStream);
                                        LIZLLL(httpURLConnection);
                                        throw th;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                byteArrayOutputStream = null;
                                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                                LIZIZ(dataOutputStream);
                                LIZIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                LIZIZ(byteArrayOutputStream);
                                LIZLLL(httpURLConnection);
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            dataOutputStream = null;
                            byteArrayOutputStream = null;
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                            LIZIZ(dataOutputStream);
                            LIZIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                            LIZIZ(byteArrayOutputStream);
                            LIZLLL(httpURLConnection);
                            throw th;
                        }
                    } else {
                        return null;
                    }
                }
            };
        }
    }

    public final C0IGS LIZJ(String str, Map<String, String> map) {
        C0IFT.LJFF("openSDK_LOG.OpenHttpService", "post data");
        return this.LIZIZ.a(str, map);
    }

    public final C0IGS LIZIZ(String str, Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder("");
            for (String str2 : map.keySet()) {
                String str3 = map.get(str2);
                if (str3 != null) {
                    sb.append(URLEncoder.encode(str2, "UTF-8"));
                    sb.append("=");
                    sb.append(URLEncoder.encode(str3, "UTF-8"));
                    sb.append("&");
                }
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            String string = sb.toString();
            C0IFT.LJFF("openSDK_LOG.OpenHttpService", "get.");
            return this.LIZIZ.a(str, string);
        }
        C0IFT.LJFF("openSDK_LOG.OpenHttpService", "get.");
        return this.LIZIZ.a(str, "");
    }
}
