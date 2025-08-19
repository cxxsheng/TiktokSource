package X;

import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.ttnet.retrofit.SsRetrofitClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.12LU, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12LU {
    public static final LRUCache<String, Retrofit> LIZ = new LRUCache<>(10);

    public static Retrofit LIZ(Retrofit.Builder builder) {
        if (HeliosOptimize.shouldSkip(8400100, builder)) {
            return builder.build();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(8400100, builder, objArr)) {
            return builder.build();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Lcom/bytedance/retrofit2/Retrofit;");
        extraInfo.setHashTokenValue(1391557430);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400100, "com/bytedance/retrofit2/Retrofit$Builder", "build", builder, objArr, "com.bytedance.retrofit2.Retrofit", extraInfo);
        return resultPreInvoke.isIntercept() ? (Retrofit) resultPreInvoke.getReturnValue() : builder.build();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.12LV] */
    public static synchronized Retrofit LIZLLL(String str) {
        return LIZIZ(str, new Client.Provider() { // from class: X.12LV
            @Override // com.bytedance.retrofit2.client.Client.Provider
            public final Client get() {
                return new SsRetrofitClient();
            }
        });
    }

    public static synchronized Retrofit LJ(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        LRUCache<String, Retrofit> lRUCache = LIZ;
        Retrofit retrofitLIZIZ = lRUCache.LIZIZ(str);
        if (retrofitLIZIZ != null) {
            return retrofitLIZIZ;
        }
        Retrofit retrofitLIZLLL = LIZLLL(str);
        lRUCache.LIZJ(str, retrofitLIZLLL);
        return retrofitLIZLLL;
    }

    public static synchronized Retrofit LIZIZ(String str, C12LV c12lv) {
        return LIZJ(null, null, c12lv, str);
    }

    public static synchronized Retrofit LIZJ(List list, List list2, C12LV c12lv, String str) {
        Retrofit retrofitLIZ;
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.setEndpoint(str);
        builder.client(c12lv);
        builder.httpExecutor(new SsHttpExecutor());
        if (list == null) {
            list = new ArrayList();
        }
        if (list.isEmpty()) {
            list.add(GsonConverterFactory.create());
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builder.addConverterFactory((Converter.Factory) it.next());
        }
        if (list2 != null && !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                builder.addCallAdapterFactory((CallAdapter.Factory) it2.next());
            }
        }
        retrofitLIZ = LIZ(builder);
        retrofitLIZ.interceptors().removeAll(retrofitLIZ.interceptors());
        return retrofitLIZ;
    }
}
