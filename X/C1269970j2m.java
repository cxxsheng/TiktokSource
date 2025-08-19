package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: X.0j2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269970j2m {
    public static volatile OkHttpClient LIZ;

    public static OkHttpClient LIZ(OkHttpClient okHttpClient) {
        OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
        builderNewBuilder.interceptors().clear();
        builderNewBuilder.networkInterceptors().clear();
        builderNewBuilder.addInterceptor(new C1269930j2i());
        builderNewBuilder.addNetworkInterceptor(new Interceptor() { // from class: X.0j2e
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return C1270290j3I.LIZ(chain, "BlockCallServerInterceptor block");
            }
        });
        builderNewBuilder.connectTimeout(500L, TimeUnit.MILLISECONDS);
        builderNewBuilder.eventListener(new EventListener() { // from class: X.1A69
            @Override // okhttp3.EventListener
            public final void callEnd(Call call) {
                super.callEnd(call);
            }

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
            public final void callStart(Call call) {
                super.callStart(call);
                C997103oM.LIZ.LIZLLL("feed_ok_precon_to_dns", false);
            }

            @Override // okhttp3.EventListener
            public final void secureConnectStart(Call call) {
                super.secureConnectStart(call);
                C1259950imc c1259950imc = C997103oM.LIZ;
                c1259950imc.LJI("feed_ok_precon_connect_to_ssl", false);
                c1259950imc.LIZLLL("feed_ok_precon_ssl_duration", false);
            }

            @Override // okhttp3.EventListener
            public final void connectionReleased(Call call, Connection connection) {
                super.connectionReleased(call, connection);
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
            public final void connectionAcquired(Call call, Connection connection) {
                super.connectionAcquired(call, connection);
                C1269870j2c.LIZIZ = true;
            }

            @Override // okhttp3.EventListener
            public final void callFailed(Call call, IOException iOException) {
                super.callFailed(call, iOException);
                C997103oM.LIZ.LJ(-2L, "feed_ok_pre_connection_result");
                C1241680iJ9.LIZ = true;
            }

            @Override // okhttp3.EventListener
            public final void dnsStart(Call call, String str) {
                super.dnsStart(call, str);
                C1259950imc c1259950imc = C997103oM.LIZ;
                c1259950imc.LJI("feed_ok_precon_to_dns", false);
                c1259950imc.LIZLLL("feed_ok_precon_dns_duration", false);
            }

            @Override // okhttp3.EventListener
            public final void secureConnectEnd(Call call, Handshake handshake) {
                super.secureConnectEnd(call, handshake);
                C1259950imc c1259950imc = C997103oM.LIZ;
                c1259950imc.LJI("feed_ok_precon_ssl_duration", false);
                c1259950imc.LIZLLL("feed_ok_precon_ssl_to_connect_end", false);
            }

            @Override // okhttp3.EventListener
            public final void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
                super.connectStart(call, inetSocketAddress, proxy);
                C1259950imc c1259950imc = C997103oM.LIZ;
                c1259950imc.LJI("feed_ok_precon_dns_to_connect", false);
                c1259950imc.LIZLLL("feed_ok_precon_connect_to_ssl", false);
            }

            @Override // okhttp3.EventListener
            public final void dnsEnd(Call call, String str, List<InetAddress> list) {
                super.dnsEnd(call, str, list);
                C1259950imc c1259950imc = C997103oM.LIZ;
                c1259950imc.LJI("feed_ok_precon_dns_duration", false);
                c1259950imc.LIZLLL("feed_ok_precon_dns_to_connect", false);
            }

            @Override // okhttp3.EventListener
            public final void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
                super.connectEnd(call, inetSocketAddress, proxy, protocol);
                C1259950imc c1259950imc = C997103oM.LIZ;
                c1259950imc.LJI("feed_ok_precon_ssl_to_connect_end", false);
                c1259950imc.LJ(1L, "feed_ok_pre_connection_result");
            }

            @Override // okhttp3.EventListener
            public final void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
                super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
                C997103oM.LIZ.LJ(-1L, "feed_ok_pre_connection_result");
            }
        });
        return GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
    }

    public static OkHttpClient LIZIZ(Context context) {
        if (LIZ == null) {
            synchronized (C1269970j2m.class) {
                if (LIZ == null) {
                    C1280900jKP.LIZIZ = new C1269960j2l();
                    SsOkHttp3Client.inst(context).getClass();
                    C1280900jKP c1280900jKP = SsOkHttp3Client.LJIIJ;
                    if (c1280900jKP != null) {
                        LIZ = LIZ(c1280900jKP.LIZ());
                    } else {
                        throw new IllegalArgumentException("SsOkHttp3Client is not init !!!");
                    }
                }
            }
        }
        return LIZ;
    }
}
