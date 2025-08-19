package com.bytedance.android.gamecp.common.network.biz.impl.interceptor;

import X.C1EWE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class SendGiftSourceInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        String path = request.getPath();
        if (path != null && !path.isEmpty() && !path.endsWith("/")) {
            HashMap map = new HashMap();
            try {
                if (path.indexOf(63) != -1) {
                    String[] strArrSplit = path.substring(path.indexOf(63) + 1).split("&");
                    for (int i = 0; i < strArrSplit.length; i++) {
                        String str = strArrSplit[i];
                        String strSubstring = str.substring(0, str.indexOf("="));
                        String str2 = strArrSplit[i];
                        map.put(strSubstring, str2.substring(str2.indexOf("=") + 1));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.im.int2.sen42", "pa", "java/lang/Exception", ProfileManager.VERSION);
                C1EWE.LIZIZ(3, "SendGiftSourceInterceptor", "parse path error " + e.toString());
            }
            if ("UnKnow".equals(map.get("send_gift_source"))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send gift without source: ");
                sb.append(path);
                C1EWE.LIZIZ(6, "SendGiftSourceInterceptor", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("send gift with source: ");
                sb2.append((String) map.get("send_gift_source"));
                C1EWE.LIZIZ(6, "SendGiftSourceInterceptor", StringBuilderCache.release(sb2));
            }
        }
        return chain.proceed(request);
    }
}
