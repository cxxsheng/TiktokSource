package X;

import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0jfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293940jfR {
    public static final Map<String, Retrofit> LIZ = new ConcurrentHashMap();

    public static synchronized <S> S LIZ(Class<S> cls) {
        Retrofit retrofitCreateSsRetrofit;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LuckyCatConfigManager.getInstance().getHost());
        sb.append("/");
        String strRelease = StringBuilderCache.release(sb);
        Map<String, Retrofit> map = LIZ;
        retrofitCreateSsRetrofit = (Retrofit) ((ConcurrentHashMap) map).get(strRelease);
        if (retrofitCreateSsRetrofit == null) {
            retrofitCreateSsRetrofit = RetrofitUtils.createSsRetrofit(strRelease, null, GsonConverterFactory.create());
            ((ConcurrentHashMap) map).put(strRelease, retrofitCreateSsRetrofit);
        }
        return (S) retrofitCreateSsRetrofit.create(cls);
    }
}
