package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.launcher.config.impl.VerifyInterceptorServiceImpl;
import com.ss.android.ugc.aweme.sec.IVerifyInterceptorService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.io.IOException;
import java.net.CookieHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Dispatcher;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONException;

/* renamed from: X.0jKK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280850jKK {
    public static final C1280850jKK LIZLLL = new C1280850jKK();
    public OkHttpClient LIZ;
    public OkHttpClient LIZIZ;
    public final OkHttpClient LIZJ = new OkHttpClient();

    public final OkHttpClient LIZIZ() {
        OkHttpClient okHttpClient = this.LIZIZ;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        OkHttpClient.Builder builderNewBuilder = LIZLLL.LIZ().newBuilder();
        builderNewBuilder.interceptors().add(0, new Interceptor() { // from class: X.0j3E
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Request request = chain.request();
                HttpUrl.Builder builderNewBuilder2 = request.url().newBuilder();
                HashMap map = new HashMap();
                NetworkCommonParams.LIZ(request.url().encodedPath(), request.url().host(), map, true);
                for (Map.Entry entry : map.entrySet()) {
                    builderNewBuilder2.addQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                HttpUrl httpUrlBuild = builderNewBuilder2.build();
                Request.Builder builderNewBuilder3 = request.newBuilder();
                builderNewBuilder3.url(httpUrlBuild);
                return chain.proceed(builderNewBuilder3.build());
            }
        });
        OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
        this.LIZIZ = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
        return okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
    }

    public final OkHttpClient LIZ() {
        IVerifyInterceptorService verifyInterceptorServiceImpl;
        OkHttpClient okHttpClient = this.LIZ;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        AbstractC1280880jKN.LIZ.LIZ();
        OkHttpClient.Builder builderNewBuilder = this.LIZJ.newBuilder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builderNewBuilder.connectTimeout(60000L, timeUnit);
        builderNewBuilder.readTimeout(60000L, timeUnit);
        builderNewBuilder.retryOnConnectionFailure(true);
        if (C1280890jKO.LIZ == null) {
            C1280890jKO.LIZ = ThreadPoolHelper.getIOExecutor();
        }
        if (C1280890jKO.LIZ != null) {
            if (C1280890jKO.LIZ == null) {
                C1280890jKO.LIZ = ThreadPoolHelper.getIOExecutor();
            }
            builderNewBuilder.dispatcher(new Dispatcher(C1280890jKO.LIZ));
        }
        if (ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext())) {
            final CookieHandler cookieHandler = CookieHandler.getDefault();
            builderNewBuilder.cookieJar(new CookieJar(cookieHandler) { // from class: X.0jKR
                public final CookieHandler LIZ;

                {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?<=Domain=)([^;]*)", 2);
                    this.LIZ = cookieHandler;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection] */
                /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
                @Override // okhttp3.CookieJar
                public final List<Cookie> loadForRequest(HttpUrl httpUrl) throws IOException {
                    ?? arrayList;
                    if (httpUrl == null) {
                        return Collections.emptyList();
                    }
                    try {
                        Map<String, List<String>> map = this.LIZ.get(httpUrl.uri(), Collections.emptyMap());
                        if (map != null && !map.isEmpty()) {
                            ArrayList arrayList2 = null;
                            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                                String key = entry.getKey();
                                if ("Cookie".equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                                    if (entry.getValue() != null && !entry.getValue().isEmpty()) {
                                        for (String str : entry.getValue()) {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            if (TextUtils.isEmpty(str)) {
                                                arrayList = Collections.emptyList();
                                            } else {
                                                arrayList = new ArrayList();
                                                String[] strArrSplit = str.split(";");
                                                for (String str2 : strArrSplit) {
                                                    Cookie cookie = Cookie.parse(httpUrl, str2);
                                                    if (cookie != null) {
                                                        arrayList.add(cookie);
                                                    }
                                                }
                                            }
                                            arrayList2.addAll(arrayList);
                                        }
                                    }
                                }
                            }
                            if (arrayList2 != null) {
                                return Collections.unmodifiableList(arrayList2);
                            }
                            return Collections.emptyList();
                        }
                        return Collections.emptyList();
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.ne.pro71.ssc1", "lofore", "java/io/IOException", ProfileManager.VERSION);
                        return Collections.emptyList();
                    }
                }

                @Override // okhttp3.CookieJar
                public final void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) throws IOException {
                    if (httpUrl != null && !Lists.isEmpty(list)) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<Cookie> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().toString());
                        }
                        try {
                            this.LIZ.put(httpUrl.uri(), Collections.singletonMap("Set-Cookie", arrayList));
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.ne.pro71.ssc1", "safres1", "java/io/IOException", ProfileManager.VERSION);
                        }
                    }
                }
            });
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVerifyInterceptorService.class, false);
        if (serviceFromMap != null) {
            verifyInterceptorServiceImpl = (IVerifyInterceptorService) serviceFromMap;
        } else {
            verifyInterceptorServiceImpl = new VerifyInterceptorServiceImpl();
        }
        C1280940jKT c1280940jKTLIZ = verifyInterceptorServiceImpl.LIZ();
        if (c1280940jKTLIZ != null) {
            builderNewBuilder.addInterceptor(c1280940jKTLIZ);
        }
        builderNewBuilder.addNetworkInterceptor(new Interceptor() { // from class: X.1A6i
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Request request = chain.request();
                C2178161A6h c2178161A6h = C2178181A6j.LIZ;
                if (c2178161A6h.LIZIZ.getAndIncrement() == 0) {
                    c2178161A6h.LIZJ.sendEmptyMessage(1);
                    c2178161A6h.LIZLLL = SystemClock.elapsedRealtime();
                }
                Response responseProceed = chain.proceed(request);
                if (c2178161A6h.LIZIZ.decrementAndGet() == 0) {
                    c2178161A6h.LIZJ.sendEmptyMessage(2);
                }
                return responseProceed;
            }
        });
        builderNewBuilder.addNetworkInterceptor(new C1270780j45());
        builderNewBuilder.addNetworkInterceptor(new Interceptor() { // from class: X.0igA
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) throws JSONException {
                Map<String, String> map;
                System.currentTimeMillis();
                Request request = chain.request();
                C0VZK c0vzkLIZIZ = TTTokenManager.LIZIZ(request.url().toString());
                ArrayList arrayList = null;
                if (c0vzkLIZIZ != null) {
                    map = c0vzkLIZIZ.LIZ;
                } else {
                    map = null;
                }
                Headers headers = request.headers();
                if (map != null && !map.isEmpty()) {
                    if (headers == null) {
                        headers = Headers.of(map);
                    } else {
                        Headers.Builder builderNewBuilder2 = headers.newBuilder();
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            builderNewBuilder2.add(entry.getKey(), entry.getValue());
                        }
                        headers = builderNewBuilder2.build();
                    }
                }
                Request.Builder builderNewBuilder3 = request.newBuilder();
                if (headers == null) {
                    headers = request.headers();
                }
                builderNewBuilder3.headers(headers);
                Response responseProceed = chain.proceed(builderNewBuilder3.build());
                System.currentTimeMillis();
                Headers headers2 = responseProceed.headers();
                if (headers2 != null) {
                    arrayList = new ArrayList();
                    for (String str : headers2.names()) {
                        arrayList.add(new C0VXG(str, headers2.get(str)));
                    }
                }
                TTTokenManager.LJIIIIZZ(request.url().toString(), c0vzkLIZIZ, null, arrayList, 0L);
                return responseProceed;
            }
        });
        builderNewBuilder.addInterceptor(new Interceptor() { // from class: X.0j2g
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Request request = chain.request();
                if (TextUtils.equals("", request.url().queryParameter("device_id"))) {
                    Request.Builder builderNewBuilder2 = request.newBuilder();
                    HttpUrl.Builder builderNewBuilder3 = request.url().newBuilder();
                    builderNewBuilder3.removeAllQueryParameters("device_id");
                    builderNewBuilder2.url(builderNewBuilder3.build());
                    request = builderNewBuilder2.build();
                }
                return chain.proceed(request);
            }
        });
        builderNewBuilder.addInterceptor(new Interceptor() { // from class: X.0j5q
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Request request = chain.request();
                HttpUrl httpUrlUrl = request.url();
                if (httpUrlUrl != null) {
                    C1271880j5r.LIZIZ().getClass();
                    try {
                        C1271880j5r.LIZLLL(httpUrlUrl.encodedPath());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.sec3", "mo", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    HttpUrl.Builder builderNewBuilder2 = httpUrlUrl.newBuilder();
                    for (String str : C1271880j5r.LIZIZ) {
                        String strQueryParameter = httpUrlUrl.queryParameter(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sec_");
                        sb.append(str);
                        if (TextUtils.isEmpty(httpUrlUrl.queryParameter(StringBuilderCache.release(sb)))) {
                            String strLIZJ = C1271880j5r.LIZIZ().LIZJ(strQueryParameter);
                            if (!TextUtils.isEmpty(strLIZJ)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("sec_");
                                sb2.append(str);
                                builderNewBuilder2.setQueryParameter(StringBuilderCache.release(sb2), strLIZJ);
                            }
                        }
                    }
                    Request.Builder builderNewBuilder3 = request.newBuilder();
                    builderNewBuilder3.url(builderNewBuilder2.build().toString());
                    request = builderNewBuilder3.build();
                }
                return chain.proceed(request);
            }
        });
        builderNewBuilder.addInterceptor(new Interceptor() { // from class: X.0jKL
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                NetworkParams.tryNecessaryInit();
                return chain.proceed(chain.request());
            }
        });
        builderNewBuilder.protocols(Collections.singletonList(Protocol.HTTP_1_1));
        OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
        this.LIZ = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
        return okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
    }
}
