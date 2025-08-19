package X;

import android.text.TextUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.cjpay.hostimpl.init.CJAwemeDeviceInterceptorHostConfig;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.0Vpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813940Vpd implements Interceptor {
    public C813940Vpd() {
        CJAwemeDeviceInterceptorHostConfig cJAwemeDeviceInterceptorHostConfig = CJAwemeDeviceInterceptorHostConfig.LIZ;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        ArrayList arrayList = new ArrayList(request.getHeaders());
        if (CJAwemeDeviceInterceptorHostConfig.LIZ.LIZ(request.getUrl())) {
            Map<String, String> requestHeader = DeviceRegisterManager.getRequestHeader();
            if (requestHeader != null && !requestHeader.isEmpty()) {
                for (Map.Entry<String, String> entry : requestHeader.entrySet()) {
                    if (entry != null && !TextUtils.isEmpty(entry.getKey()) && entry.getValue() != null) {
                        arrayList.add(new Header(entry.getKey(), entry.getValue()));
                    }
                }
            }
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.headers(arrayList);
            return chain.proceed(builderNewBuilder.build());
        }
        return chain.proceed(request);
    }
}
