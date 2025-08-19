package X;

import android.content.Context;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.12Z4, reason: invalid class name */
/* loaded from: classes35.dex */
public final /* synthetic */ class C12Z4 implements Interceptor {
    public final /* synthetic */ C21569919Mw a;
    public final /* synthetic */ Context b;

    public /* synthetic */ C12Z4(C21569919Mw c21569919Mw, Context context) {
        this.a = c21569919Mw;
        this.b = context;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        List<String> list;
        C21569919Mw c21569919Mw = this.a;
        Context context = this.b;
        c21569919Mw.getClass();
        Request request = chain.request();
        String url = request.getUrl();
        List<Header> headers = request.getHeaders();
        ArrayList arrayList = new ArrayList();
        if (BdpAppKVUtil.getInstance().getProcessSafeSp(context, C21569919Mw.LJFF()).getBoolean("isDevelopMode", false) && (list = c21569919Mw.LIZIZ) != null) {
            for (String str : list) {
                if (url.contains(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("add sandbox header, path=");
                    sb.append(str);
                    ALog.i("DevelopManager", StringBuilderCache.release(sb));
                    arrayList.add(new Header("rpc-persist-sandbox", ProfileManager.VERSION));
                }
            }
        }
        arrayList.addAll(headers);
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.method(request.getMethod(), request.getBody());
        builderNewBuilder.url(request.getUrl());
        builderNewBuilder.headers(arrayList);
        return chain.proceed(builderNewBuilder.build());
    }
}
