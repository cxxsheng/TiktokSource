package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C18498076f;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class OpenGameCommonRetrofitInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) throws Exception {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String url = request.getUrl();
        String queryParameter = "";
        if (url == null) {
            url = "";
        }
        Uri uri = Uri.parse(url);
        String string = uri.buildUpon().clearQuery().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String method = request.getMethod();
        Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
        String upperCase = method.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (Intrinsics.areEqual(upperCase, "GET")) {
            queryParameter = uri.getQueryParameter(Constants.APP_ID);
        } else {
            Intrinsics.areEqual(upperCase, "POST");
        }
        try {
            SsResponse<?> ssResponseProceed = chain.proceed(request);
            C18498076f.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, string, "0", "", queryParameter);
            Intrinsics.checkNotNull(ssResponseProceed);
            return ssResponseProceed;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.n.ope160", "int", "java/lang/Exception", ProfileManager.VERSION);
            C18498076f.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, string, GeckoXAdapter.INVALID_BUCKET_ID, e.getMessage(), queryParameter);
            throw e;
        }
    }
}
