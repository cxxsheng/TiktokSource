package X;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.hamlet.impl.net.HamletHeaderInjector;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444950HQc {
    public static C0HN5 LIZ;

    public static String LIZ(SsResponse ssResponse) {
        Response responseRaw;
        Header firstHeader;
        if (ssResponse != null && (responseRaw = ssResponse.raw()) != null && (firstHeader = responseRaw.getFirstHeader("X-Tt-Logid")) != null) {
            return firstHeader.getValue();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0HN5, com.bytedance.retrofit2.intercept.Interceptor] */
    public static void LIZIZ(final Map map) {
        if (!C12TL.LIZJ()) {
            LogUtil.LIZIZ("NetUtil", "setGlobalHeader only supported in local test");
            return;
        }
        C0HN5 c0hn5 = LIZ;
        if (c0hn5 != null) {
            RetrofitUtils.removeInterceptor(c0hn5);
            LIZ = null;
        }
        if (map == null) {
            return;
        }
        ?? r0 = new HamletHeaderInjector() { // from class: X.0HN5
            @Override // com.ss.android.ugc.aweme.hamlet.impl.net.HamletHeaderInjector
            public final void LIZ(List<Header> headers) {
                Intrinsics.checkNotNullParameter(headers, "headers");
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    ((ArrayList) headers).add(new Header(entry.getKey(), entry.getValue()));
                }
            }
        };
        LIZ = r0;
        RetrofitUtils.addInterceptor(r0);
    }
}
