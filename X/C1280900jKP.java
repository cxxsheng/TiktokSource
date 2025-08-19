package X;

import O.O;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.Connection;
import okhttp3.ConnectionPool;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

/* renamed from: X.0jKP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280900jKP {
    public static InterfaceC1269980j2n LIZIZ;
    public static int LIZJ;
    public OkHttpClient LIZ;

    public final OkHttpClient LIZ() {
        synchronized (NetworkParams.class) {
            OkHttpClient okHttpClient = this.LIZ;
            if (okHttpClient != null) {
                int i = LIZJ;
                if (i > 0 && i < 4) {
                    OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
                    LIZIZ(builderNewBuilder);
                    GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
                }
                return this.LIZ;
            }
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            int i2 = LIZJ;
            if (i2 > 0 && i2 < 4) {
                LIZIZ(builder);
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builder.connectionPool(new ConnectionPool(15, 180000L, timeUnit));
            builder.connectTimeout(NetworkParams.getConnectTimeout(), timeUnit);
            builder.readTimeout(NetworkParams.getIoTimeout(), timeUnit);
            builder.writeTimeout(NetworkParams.getIoTimeout(), timeUnit);
            builder.addNetworkInterceptor(new Interceptor() { // from class: X.0jL6
                public static String LIZ(InetAddress inetAddress) {
                    if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                        return inetAddress.getHostAddress();
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                        return inetAddress.getHostAddress();
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                    extraInfo.setHashTokenValue(-1338881143);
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

                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) throws IOException {
                    Route route;
                    Request request = chain.request();
                    InetSocketAddress inetSocketAddressSocketAddress = null;
                    try {
                        Connection connection = chain.connection();
                        if (connection != null && (route = connection.route()) != null) {
                            inetSocketAddressSocketAddress = route.socketAddress();
                        }
                        Logger.debug();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.OkHttp3Builder$1", "int", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    try {
                        Response responseProceed = chain.proceed(request);
                        if (inetSocketAddressSocketAddress != null) {
                            try {
                                Response.Builder builderNewBuilder2 = responseProceed.newBuilder();
                                builderNewBuilder2.addHeader("x-net-info.remoteaddr", LIZ(inetSocketAddressSocketAddress.getAddress()));
                                responseProceed = builderNewBuilder2.build();
                                return responseProceed;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.fr.bas.n.ht.ok3.im.OkHttp3Builder$1", "int", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        return responseProceed;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.OkHttp3Builder$1", "int", "java/io/IOException", ProfileManager.VERSION);
                        if (inetSocketAddressSocketAddress != null) {
                            try {
                                String message = e.getMessage();
                                new StringBuilder();
                                String strLIZ = LIZ(inetSocketAddressSocketAddress.getAddress());
                                if (message == null) {
                                    message = "null";
                                }
                                Reflect.on(e).set("detailMessage", O.C(strLIZ, "|", message));
                                throw e;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.fr.bas.n.ht.ok3.im.OkHttp3Builder$1", "int", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                throw e;
                            }
                        }
                        throw e;
                    }
                }
            });
            builder.ttnetDns(C1A3T.LIZIZ());
            builder.cookieJar(CookieJar.NO_COOKIES);
            builder.addNetworkInterceptor(new Interceptor() { // from class: X.0jKS
                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) {
                    URI uriLIZ;
                    Set<String> setNames;
                    boolean zEquals;
                    Map<String, List<String>> map;
                    Set<String> setNames2;
                    Request request = chain.request();
                    if (request != null && request.headers() != null && "0".equals(request.header("x-ttnet-bypass-cookie"))) {
                        Request.Builder builderNewBuilder2 = request.newBuilder();
                        builderNewBuilder2.removeHeader("x-ttnet-bypass-cookie");
                        return chain.proceed(builderNewBuilder2.build());
                    }
                    try {
                        uriLIZ = request.url().uri();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.OkHttp3CookieInterceptor", "int", "java/lang/Exception", ProfileManager.VERSION);
                        uriLIZ = C443340HJx.LIZ(request.url().toString());
                    }
                    Request.Builder builderNewBuilder3 = request.newBuilder();
                    CookieHandler cookieHandler = CookieHandler.getDefault();
                    Headers headers = request.headers();
                    String strReplaceFirst = null;
                    if (uriLIZ != null) {
                        String string = uriLIZ.toString();
                        if (C442610HHc.LIZJ && C442610HHc.LIZLLL && string != null && string.contains(C442610HHc.LIZ)) {
                            String scheme = Uri.parse(string).getScheme();
                            if ("http".equals(scheme)) {
                                string = string.replaceFirst("http", "https");
                            } else if ("ws".equals(scheme)) {
                                string = string.replaceFirst("ws", "wss");
                            }
                            strReplaceFirst = string.replaceFirst(C442610HHc.LIZ, "");
                        }
                    }
                    try {
                        HashMap map2 = new HashMap();
                        if (headers != null && (setNames2 = headers.names()) != null && !setNames2.isEmpty()) {
                            for (String str : setNames2) {
                                map2.put(str, headers.values(str));
                            }
                        }
                        if (request.headers() != null) {
                            zEquals = ProfileManager.VERSION.equals(request.header("x-metasec-bypass-okhttp-cookie"));
                            if (ProfileManager.VERSION.equals(request.header("x-metasec-ok-bypass-downgrade-cookie"))) {
                                zEquals = true;
                            }
                        } else {
                            zEquals = false;
                        }
                        if (cookieHandler != null && !zEquals) {
                            try {
                                if (strReplaceFirst != null) {
                                    map = cookieHandler.get(new URI(strReplaceFirst), map2);
                                } else {
                                    map = cookieHandler.get(uriLIZ, map2);
                                }
                                if (map != null && map.size() > 0) {
                                    for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                                        String key = entry.getKey();
                                        StringBuilder sb = new StringBuilder();
                                        if ("X-SS-Cookie".equalsIgnoreCase(key) || "Cookie".equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                                            if (!entry.getValue().isEmpty()) {
                                                int i3 = 0;
                                                for (String str2 : entry.getValue()) {
                                                    if (i3 > 0) {
                                                        sb.append("; ");
                                                    }
                                                    sb.append(str2);
                                                    i3++;
                                                }
                                                builderNewBuilder3.addHeader(key, sb.toString());
                                            }
                                        }
                                    }
                                }
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.ok3.im.OkHttp3CookieInterceptor", "int", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.OkHttp3CookieInterceptor", "int", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    try {
                        request = builderNewBuilder3.build();
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.fr.bas.n.ht.ok3.im.OkHttp3CookieInterceptor", "int", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    }
                    Response responseProceed = chain.proceed(request);
                    HashMap map3 = new HashMap();
                    Headers headers2 = responseProceed.headers();
                    if (headers2 != null && (setNames = headers2.names()) != null && !setNames.isEmpty()) {
                        for (String str3 : setNames) {
                            map3.put(str3, headers2.values(str3));
                        }
                    }
                    if (cookieHandler != null) {
                        try {
                            if (strReplaceFirst != null) {
                                cookieHandler.put(new URI(strReplaceFirst), map3);
                                return responseProceed;
                            }
                            cookieHandler.put(uriLIZ, map3);
                            return responseProceed;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.fr.bas.n.ht.ok3.im.OkHttp3CookieInterceptor", "int", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                        }
                    }
                    return responseProceed;
                }
            });
            builder.addInterceptor(new C1270780j45());
            builder.addInterceptor(new Interceptor() { // from class: X.0jKQ
                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) {
                    return chain.proceed(chain.request());
                }
            });
            builder.addNetworkInterceptor(new Interceptor() { // from class: X.0ig9
                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) {
                    boolean zEquals;
                    Request request = chain.request();
                    if (request != null && request.headers() != null && request.headers().get("x-metasec-bypass-ttnet-features") != null) {
                        zEquals = ProfileManager.VERSION.equals(request.headers().get("x-metasec-bypass-ttnet-features"));
                    } else {
                        zEquals = false;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<Map.Entry<String, List<String>>> it = request.headers().toMultimap().entrySet().iterator();
                    while (it.hasNext()) {
                        String key = it.next().getKey();
                        if ((key.equals("x-tt-bypass-dp") && zEquals) || key.startsWith("x-metasec")) {
                            arrayList.add(key);
                        }
                    }
                    if (arrayList.size() > 0) {
                        Request.Builder builderNewBuilder2 = request.newBuilder();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            builderNewBuilder2.removeHeader((String) it2.next());
                        }
                        request = builderNewBuilder2.build();
                    }
                    return chain.proceed(request);
                }
            });
            builder.followRedirects(true);
            InterfaceC1269980j2n interfaceC1269980j2n = LIZIZ;
            if (interfaceC1269980j2n != null) {
                ((C1269960j2l) interfaceC1269980j2n).LIZ(builder);
            }
            OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
            this.LIZ = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
            return okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
        }
    }

    public static void LIZIZ(OkHttpClient.Builder builder) {
        if (builder == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = LIZJ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    arrayList.add(Protocol.HTTP_2);
                    arrayList.add(Protocol.SPDY_3);
                }
            } else {
                arrayList.add(Protocol.SPDY_3);
            }
        } else {
            arrayList.add(Protocol.HTTP_2);
        }
        LIZJ = 4;
        arrayList.add(Protocol.HTTP_1_1);
        builder.protocols(Collections.unmodifiableList(arrayList));
    }
}
