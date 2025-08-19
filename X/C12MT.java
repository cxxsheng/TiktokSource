package X;

import android.net.Uri;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.retrofit.SsRetrofitClient;
import com.module.effect_resource_downloader.EffectNetworkAPI;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.effectmanager.common.EffectRequest;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.12MT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12MT implements IEffectNetWorker {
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
        extraInfo.setHashTokenValue(-1955114630);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400100, "com/bytedance/retrofit2/Retrofit$Builder", "build", builder, objArr, "com.bytedance.retrofit2.Retrofit", extraInfo);
        return resultPreInvoke.isIntercept() ? (Retrofit) resultPreInvoke.getReturnValue() : builder.build();
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker
    public final InputStream execute(EffectRequest effectRequest) {
        SsResponse<TypedInput> ssResponseExecute;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InputStream inputStreamIn = null;
        try {
            Pair pairLIZIZ = LIZIZ(effectRequest.getUrl(), linkedHashMap);
            String str = (String) pairLIZIZ.first;
            String str2 = (String) pairLIZIZ.second;
            boolean zIsUseCommonParams = effectRequest.isUseCommonParams();
            Retrofit.Builder builder = new Retrofit.Builder();
            builder.httpExecutor(new SsHttpExecutor());
            builder.setEndpoint(str);
            builder.client(new Client.Provider() { // from class: X.12MU
                @Override // com.bytedance.retrofit2.client.Client.Provider
                public final Client get() {
                    return new SsRetrofitClient();
                }
            });
            EffectNetworkAPI effectNetworkAPI = (EffectNetworkAPI) LIZ(builder).create(EffectNetworkAPI.class);
            if (zIsUseCommonParams) {
                linkedHashMap.size();
            }
            if ("POST".equals(effectRequest.getHttpMethod())) {
                ssResponseExecute = effectNetworkAPI.doPost(zIsUseCommonParams, UserPublishActiveness.INVALID_VALUE, str2, effectRequest.getParams()).execute();
            } else {
                ssResponseExecute = effectNetworkAPI.doGet(zIsUseCommonParams, UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap).execute();
            }
            if (ssResponseExecute.isSuccessful()) {
                inputStreamIn = ssResponseExecute.body().in();
                effectRequest.setContentLength(ssResponseExecute.body().length());
                return inputStreamIn;
            }
        } catch (IOException e) {
            effectRequest.setErrorMsg(e.getMessage());
            return inputStreamIn;
        } catch (Exception e2) {
            effectRequest.setErrorMsg(e2.getMessage());
        }
        return inputStreamIn;
    }

    public static Pair LIZIZ(String str, Map map) throws IOException {
        if (str != null && str.length() != 0) {
            try {
                Uri uri = Uri.parse(str);
                StringBuilder sb = new StringBuilder();
                String scheme = uri.getScheme();
                String host = uri.getHost();
                int port = uri.getPort();
                if (host != null) {
                    if (scheme != null) {
                        sb.append(scheme);
                        sb.append("://");
                    }
                    sb.append(host);
                    if (port > 0) {
                        sb.append(':');
                        sb.append(port);
                    }
                }
                String string = sb.toString();
                String encodedPath = uri.getEncodedPath();
                String encodedQuery = uri.getEncodedQuery();
                if (encodedQuery != null) {
                    for (String str2 : encodedQuery.split("&")) {
                        int iIndexOf = str2.indexOf("=");
                        if (iIndexOf >= 0) {
                            map.put(URLDecoder.decode(str2.substring(0, iIndexOf), "UTF-8"), URLDecoder.decode(str2.substring(iIndexOf + 1), "UTF-8"));
                        } else {
                            map.put(URLDecoder.decode(str2, "UTF-8"), "");
                        }
                    }
                }
                return new Pair(string, encodedPath);
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                throw new IOException("parseUrl url is fail !!!");
            }
        }
        throw new IOException("parseUrl url is null !!!");
    }
}
