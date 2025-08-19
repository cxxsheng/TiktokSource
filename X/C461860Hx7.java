package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.download.api.config.IHttpCallback;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Hx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461860Hx7 {
    public static void LIZIZ(String str, Map<String, Object> map, IHttpCallback iHttpCallback) {
        if (map != null && map.size() != 0) {
            try {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), String.valueOf(entry.getValue()));
                }
                str = builderBuildUpon.build().toString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.do.na.net4", "apqp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        String strExecuteGet = NetworkUtils.executeGet(40800, str, false, true);
        if (iHttpCallback != null) {
            if (!TextUtils.isEmpty(strExecuteGet)) {
                iHttpCallback.onResponse(strExecuteGet);
            } else {
                iHttpCallback.onError(new Throwable("null"));
            }
        }
    }

    public static void LIZJ(String str, Map<String, Object> map, IHttpCallback iHttpCallback) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
        String str2 = (String) url.first;
        String str3 = (String) url.second;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                linkedHashMap2.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        SsResponse<String> ssResponseExecute = ((INetworkApi) RetrofitUtils.createSsService(str2, INetworkApi.class)).doPost(40960, str3, linkedHashMap, linkedHashMap2, null, null).execute();
        if (iHttpCallback != null && ssResponseExecute != null) {
            if (ssResponseExecute.isSuccessful()) {
                iHttpCallback.onResponse(ssResponseExecute.body());
            } else {
                iHttpCallback.onError(new Throwable(ssResponseExecute.body()));
            }
        }
    }

    public static void LIZ(String str, byte[] bArr, String str2, final IHttpCallback iHttpCallback) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
        String str3 = (String) url.first;
        ((INetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str3).needCommonParams(true).build().create(INetworkApi.class)).postBody(-1, (String) url.second, linkedHashMap, new TypedByteArray(str2, bArr, new String[0]), null).enqueue(new Callback<String>() { // from class: X.0Hx9
            @Override // com.bytedance.retrofit2.Callback
            public final void onFailure(Call<String> call, Throwable th) {
                IHttpCallback iHttpCallback2 = iHttpCallback;
                if (iHttpCallback2 != null) {
                    iHttpCallback2.onError(th);
                }
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                if (iHttpCallback != null) {
                    if (ssResponse.body() != null) {
                        iHttpCallback.onResponse(ssResponse.body());
                    } else {
                        iHttpCallback.onError(new Throwable());
                    }
                }
            }
        });
    }
}
