package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.keva.Keva;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.experiment.OpenPushFeedRequestExp;
import com.ss.android.ugc.aweme.net.OpaqueData;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: X.0j2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1269960j2l implements InterfaceC1269980j2n {
    public final void LIZ(OkHttpClient.Builder builder) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, KeyManagementException {
        if (C1238920iEh.LIZ()) {
            builder.addInterceptor(new C1269880j2d() { // from class: X.0j2a
                @Override // X.C1269880j2d
                public final boolean LIZIZ() {
                    C997103oM.LIZ.LJI("feed_network_to_ensure_main_interceptor", false);
                    return !C1238510iE2.LIZIZ;
                }

                @Override // X.C1269880j2d
                public final Response LIZ(Interceptor.Chain chain) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1238510iE2.LIZ();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    C997103oM.LIZ.LJ(jCurrentTimeMillis2, "ensure_main_activity_interceptor_duration");
                    if (jCurrentTimeMillis2 >= 5000) {
                        return C1270290j3I.LIZ(chain, "ensure_main_interceptor");
                    }
                    return chain.proceed(chain.request());
                }
            });
            builder.addInterceptor(new C1269870j2c());
            builder.addInterceptor(new C1269880j2d() { // from class: X.0j2W
                @Override // X.C1269880j2d
                public final Response LIZ(Interceptor.Chain chain) {
                    HttpUrl.Builder builderNewBuilder;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1240550iHK.LIZ();
                    Request request = chain.request();
                    String strLJI = SplashAdServices.getSplashAdService().getPreloadManager().LJI();
                    Long lLIZIZ = SplashAdServices.getSplashAdService().getPreloadManager().LIZIZ(strLJI);
                    if (TextUtils.isEmpty(strLJI) && lLIZIZ == null) {
                        builderNewBuilder = null;
                    } else {
                        builderNewBuilder = request.url().newBuilder();
                        if (!TextUtils.isEmpty(strLJI)) {
                            builderNewBuilder.setQueryParameter("top_view_cid", strLJI);
                        }
                        if (lLIZIZ != null) {
                            builderNewBuilder.setQueryParameter("top_view_aid", String.valueOf(lLIZIZ));
                        }
                    }
                    if (OpenPushFeedRequestExp.LIZIZ() && !OpenPushFeedRequestExp.LIZLLL) {
                        if (builderNewBuilder == null) {
                            builderNewBuilder = request.url().newBuilder();
                        }
                        OpenPushFeedRequestExp.LIZ(builderNewBuilder);
                    }
                    if (builderNewBuilder != null) {
                        HttpUrl httpUrlBuild = builderNewBuilder.build();
                        Request.Builder builderNewBuilder2 = request.newBuilder();
                        builderNewBuilder2.url(httpUrlBuild);
                        request = builderNewBuilder2.build();
                    }
                    C997103oM.LIZ.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "aweme_splash_params_interceptor_duration");
                    return chain.proceed(request);
                }
            });
            builder.addInterceptor(new C1269880j2d() { // from class: X.0j2X
                @Override // X.C1269880j2d
                public final Response LIZ(Interceptor.Chain chain) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    System.currentTimeMillis();
                    FeedCacheLoader.LIZ.getClass();
                    FeedCacheLoader.LIZJ(500L);
                    Request request = chain.request();
                    String strLJFF = FeedCacheLoader.LJFF();
                    if (!TextUtils.isEmpty(strLJFF)) {
                        HttpUrl.Builder builderNewBuilder = request.url().newBuilder();
                        builderNewBuilder.setQueryParameter("local_cache", strLJFF);
                        HttpUrl httpUrlBuild = builderNewBuilder.build();
                        Request.Builder builderNewBuilder2 = request.newBuilder();
                        builderNewBuilder2.url(httpUrlBuild);
                        request = builderNewBuilder2.build();
                    }
                    C997103oM.LIZ.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "feed_cache_params_interceptor_duration");
                    return chain.proceed(request);
                }
            });
            builder.addInterceptor(new C1269880j2d() { // from class: X.0j2Y
                @Override // X.C1269880j2d
                public final Response LIZ(Interceptor.Chain chain) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Request request = chain.request();
                    C1269860j2b.LIZ();
                    String str = C1269860j2b.LIZ;
                    if (!TextUtils.isEmpty(str)) {
                        HttpUrl.Builder builderNewBuilder = request.url().newBuilder();
                        builderNewBuilder.setQueryParameter("download_sdk_info", str);
                        HttpUrl httpUrlBuild = builderNewBuilder.build();
                        Request.Builder builderNewBuilder2 = request.newBuilder();
                        builderNewBuilder2.url(httpUrlBuild);
                        request = builderNewBuilder2.build();
                    }
                    C997103oM.LIZ.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "download_sdk_info_interceptor_duration");
                    return chain.proceed(request);
                }
            });
            builder.addInterceptor(new C1269880j2d() { // from class: X.0j2f
                @Override // X.C1269880j2d
                public final Response LIZ(Interceptor.Chain chain) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Request request = chain.request();
                    Map<String, String> mapAddRequestHeader = TTTokenManager.addRequestHeader(request.url().toString());
                    if (mapAddRequestHeader != null && !mapAddRequestHeader.isEmpty()) {
                        Request.Builder builderNewBuilder = null;
                        for (Map.Entry<String, String> entry : mapAddRequestHeader.entrySet()) {
                            if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue()) && !TextUtils.equals(request.header(entry.getKey()), entry.getValue())) {
                                String key = entry.getKey();
                                String value = entry.getValue();
                                request.header(key);
                                if (builderNewBuilder == null) {
                                    builderNewBuilder = request.newBuilder();
                                }
                                builderNewBuilder.header(key, value);
                            }
                        }
                        if (builderNewBuilder != null) {
                            request = builderNewBuilder.build();
                        }
                    }
                    C997103oM.LIZ.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "ensure_tt_token_interceptor_duration");
                    return chain.proceed(request);
                }
            });
        }
        builder.addInterceptor(new C1269930j2i());
        builder.eventListener(new EventListener() { // from class: X.1A68
            @Override // okhttp3.EventListener
            public final void requestBodyStart(Call call) {
                super.requestBodyStart(call);
            }

            @Override // okhttp3.EventListener
            public final void requestHeadersStart(Call call) {
                super.requestHeadersStart(call);
            }

            @Override // okhttp3.EventListener
            public final void responseBodyStart(Call call) {
                super.responseBodyStart(call);
            }

            @Override // okhttp3.EventListener
            public final void responseHeadersStart(Call call) {
                super.responseHeadersStart(call);
            }

            @Override // okhttp3.EventListener
            public final void secureConnectStart(Call call) {
                super.secureConnectStart(call);
            }

            @Override // okhttp3.EventListener
            public final void callEnd(Call call) {
                super.callEnd(call);
                if (LIZ(call)) {
                    C997103oM.LIZ.LJI("feed_ok_connection_to_end", false);
                }
            }

            public static boolean LIZ(Call call) {
                if (call != null && call.request() != null && call.request().url() != null && C1290670jaA.LIZIZ(call.request().url().toString())) {
                    return true;
                }
                return false;
            }

            @Override // okhttp3.EventListener
            public final void callStart(Call call) {
                super.callStart(call);
                if (LIZ(call)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1259950imc c1259950imc = C997103oM.LIZ;
                    c1259950imc.LJ(jCurrentTimeMillis - c1259950imc.LJIIIIZZ, "feed_boot_to_ok_start");
                    c1259950imc.LIZLLL("feed_ok_start_to_security_interceptor", false);
                    c1259950imc.LIZLLL("feed_ok_start_to_connection", false);
                }
            }

            @Override // okhttp3.EventListener
            public final void callFailed(Call call, IOException iOException) {
                super.callFailed(call, iOException);
            }

            @Override // okhttp3.EventListener
            public final void connectionReleased(Call call, Connection connection) {
                super.connectionReleased(call, connection);
            }

            @Override // okhttp3.EventListener
            public final void dnsStart(Call call, String str) {
                super.dnsStart(call, str);
            }

            @Override // okhttp3.EventListener
            public final void requestBodyEnd(Call call, long j) {
                super.requestBodyEnd(call, j);
            }

            @Override // okhttp3.EventListener
            public final void requestHeadersEnd(Call call, Request request) {
                super.requestHeadersEnd(call, request);
            }

            @Override // okhttp3.EventListener
            public final void responseBodyEnd(Call call, long j) {
                super.responseBodyEnd(call, j);
            }

            @Override // okhttp3.EventListener
            public final void responseHeadersEnd(Call call, Response response) {
                super.responseHeadersEnd(call, response);
            }

            @Override // okhttp3.EventListener
            public final void secureConnectEnd(Call call, Handshake handshake) {
                super.secureConnectEnd(call, handshake);
            }

            @Override // okhttp3.EventListener
            public final void connectionAcquired(Call call, Connection connection) {
                super.connectionAcquired(call, connection);
                if (LIZ(call)) {
                    C1259950imc c1259950imc = C997103oM.LIZ;
                    c1259950imc.LJI("feed_ok_start_to_connection", false);
                    c1259950imc.LIZLLL("feed_ok_connection_to_end", false);
                    c1259950imc.LJI("feed_ok_security_interceptor_to_connection", false);
                }
            }

            @Override // okhttp3.EventListener
            public final void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
                super.connectStart(call, inetSocketAddress, proxy);
            }

            @Override // okhttp3.EventListener
            public final void dnsEnd(Call call, String str, List<InetAddress> list) {
                super.dnsEnd(call, str, list);
            }

            @Override // okhttp3.EventListener
            public final void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
                super.connectEnd(call, inetSocketAddress, proxy, protocol);
            }

            @Override // okhttp3.EventListener
            public final void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
                super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
            }
        });
        List<Interceptor> listInterceptors = builder.interceptors();
        if (listInterceptors != null) {
            Iterator<Interceptor> it = listInterceptors.iterator();
            final Interceptor interceptor = null;
            while (it.hasNext()) {
                Interceptor next = it.next();
                if (next != null && (next instanceof C1270780j45)) {
                    it.remove();
                    interceptor = next;
                }
            }
            if (interceptor != null) {
                listInterceptors.add(new Interceptor(interceptor) { // from class: X.0j2k
                    public final Interceptor LIZ;

                    {
                        this.LIZ = interceptor;
                    }

                    @Override // okhttp3.Interceptor
                    public final Response intercept(Interceptor.Chain chain) {
                        if (C1269880j2d.LIZJ(chain.request())) {
                            C1259950imc c1259950imc = C997103oM.LIZ;
                            c1259950imc.LJI("feed_ok_start_to_security_interceptor", false);
                            c1259950imc.LIZLLL("feed_ok_security_interceptor_duration", false);
                        }
                        Interceptor interceptor2 = this.LIZ;
                        if (interceptor2 != null) {
                            return interceptor2.intercept(chain);
                        }
                        return chain.proceed(chain.request());
                    }
                });
                listInterceptors.add(new Interceptor() { // from class: X.0j2j
                    @Override // okhttp3.Interceptor
                    public final Response intercept(Interceptor.Chain chain) {
                        if (C1269880j2d.LIZJ(chain.request())) {
                            C1259950imc c1259950imc = C997103oM.LIZ;
                            c1259950imc.LJI("feed_ok_security_interceptor_duration", false);
                            c1259950imc.LIZLLL("feed_ok_security_interceptor_to_connection", false);
                        }
                        return chain.proceed(chain.request());
                    }
                });
            }
        }
        if (C01G6.LIZ) {
            if (C1A3N.LIZ == null) {
                synchronized (C1A3N.class) {
                    if (C1A3N.LIZ == null) {
                        C1A3N.LIZ = new C1A3N();
                    }
                }
            }
            builder.dns(C1A3N.LIZ);
        }
        C997103oM.LIZ.LIZLLL("feed_ok_init_keystore", false);
        if (ABManager.getInstance().getBooleanValue(true, "ttnet_enable_ca", 31744, true) && Keva.getRepo("network_keva").getBoolean("opaque_data_enabled", true)) {
            ArrayList<String> arrayList = OpaqueData.LIZ;
            KeyStore keyStoreLIZ = OpaqueData.LIZ((ArrayList) OpaqueData.LIZIZ.getValue());
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStoreLIZ);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerFactory.getTrustManagers(), new SecureRandom());
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            Intrinsics.checkNotNullExpressionValue(trustManagers, "getTrustManagers(...)");
            ArrayList arrayList2 = new ArrayList();
            for (TrustManager trustManager : trustManagers) {
                if (trustManager instanceof X509TrustManager) {
                    arrayList2.add(trustManager);
                }
            }
            builder.sslSocketFactory(socketFactory, (X509TrustManager) arrayList2.get(0));
        }
        C997103oM.LIZ.LJI("feed_ok_init_keystore", false);
    }
}
