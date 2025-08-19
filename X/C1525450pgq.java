package X;

import com.bytedance.android.live.network.impl.utils.RetrofitProvider;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525450pgq extends RetrofitProvider {
    public final String LIZ;
    public final String LIZIZ;
    public final ConcurrentHashMap<String, Retrofit> LIZJ;

    public static Retrofit LIZJ(Retrofit.Builder builder) {
        if (HeliosOptimize.shouldSkip(8400100, builder)) {
            return builder.build();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(8400100, builder, objArr)) {
            return builder.build();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Lcom/bytedance/retrofit2/Retrofit;");
        extraInfo.setHashTokenValue(1509324143);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400100, "com/bytedance/retrofit2/Retrofit$Builder", "build", builder, objArr, "com.bytedance.retrofit2.Retrofit", extraInfo);
        return resultPreInvoke.isIntercept() ? (Retrofit) resultPreInvoke.getReturnValue() : builder.build();
    }

    @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider, com.bytedance.android.live.IRetrofitProvider
    public final Retrofit getRetrofitInstance() {
        return getRetrofitInstance("");
    }

    @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider
    public final synchronized Retrofit getRetrofitInstance(String str) {
        String str2;
        if (str != null) {
            if (this.LIZJ.get(str) != null) {
                Retrofit retrofit = this.LIZJ.get(str);
                Intrinsics.checkNotNull(retrofit);
                return retrofit;
            }
        }
        final C1277610jF6 c1277610jF6 = new C1277610jF6();
        Retrofit.Builder builder = new Retrofit.Builder();
        if (str != null) {
            str2 = str;
        } else {
            str2 = "";
        }
        builder.setEndpoint(str2);
        builder.addConverterFactory(GsonConverterFactory.create());
        final String str3 = this.LIZ;
        final String str4 = this.LIZIZ;
        builder.addInterceptor(new Interceptor(str3, str4) { // from class: X.12N3
            public final String a;
            public final String b;

            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse intercept(Interceptor.Chain chain) {
                String str5;
                Request request = chain.request();
                ArrayList arrayList = new ArrayList(request.getHeaders());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://tmaservice.developer.toutiao.com?appid=");
                sb.append(this.a);
                sb.append("&version=");
                sb.append(this.b);
                Header header = new Header("Referer", StringBuilderCache.release(sb));
                try {
                    str5 = System.getProperty("http.agent") + " " + ((IHostContext) ServiceManager.getService(IHostContext.class)).appName() + "/" + ((IHostContext) ServiceManager.getService(IHostContext.class)).getVersionCode() + " ToutiaoMicroApp/" + LivePluginProperties.LIVE_OPEN_PLATFORM_JS_SDK_VERSION.LIZ() + " PluginVersion/" + this.b;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.n.ou.hea16", "gusag", "java/lang/Exception", ProfileManager.VERSION);
                    str5 = "android";
                }
                Header header2 = new Header("User-Agent", str5);
                LIZ(arrayList, header);
                LIZ(arrayList, header2);
                Request.Builder builderNewBuilder = request.newBuilder();
                builderNewBuilder.headers(arrayList);
                return chain.proceed(builderNewBuilder.build());
            }

            {
                this.a = "";
                this.b = "";
                this.a = str3;
                this.b = str4;
            }

            public final void LIZ(List<Header> list, Header header) {
                ArrayList arrayList = (ArrayList) list;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Header) it.next()).getName().equals(header.getName())) {
                        it.remove();
                    }
                }
                arrayList.add(header);
            }
        });
        builder.httpExecutor(new SsHttpExecutor());
        builder.client(new Client.Provider() { // from class: X.0pgr
            @Override // com.bytedance.retrofit2.client.Client.Provider
            public final Client get() {
                return c1277610jF6;
            }
        });
        Retrofit retrofitLIZJ = LIZJ(builder);
        if (str != null) {
            this.LIZJ.put(str, retrofitLIZJ);
        }
        Intrinsics.checkNotNull(retrofitLIZJ);
        return retrofitLIZJ;
    }

    public C1525450pgq(String appId, String appVersion) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        this.LIZ = appId;
        this.LIZIZ = appVersion;
        this.LIZJ = new ConcurrentHashMap<>();
    }
}
