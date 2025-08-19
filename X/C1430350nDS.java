package X;

import android.app.Activity;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.MinorExtra;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.core.verify.interceptor.MinorInterceptor;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.impl.interceptor.LiveRechargeInterceptor;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.revenue.network.NetworkApi;
import com.bytedance.android.livesdk.revenue.network.ProxyRetrofitQueryMap;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nDS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430350nDS implements InterfaceC1430390nDW, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1430390nDW
    public final <T> T getService(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        return (T) LiveClient.get().getService(cls);
    }

    @Override // X.InterfaceC1430390nDW
    public final String xy(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return C1812906we.LIZ(path);
    }

    @Override // X.InterfaceC1430390nDW
    public final <T> IProtoDecoder<T> getProtoDecoder(Class<T> cls) {
        IProtoDecoder<T> protoDecoder = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(INetworkService.class)).getProtoDecoder(cls);
        Intrinsics.checkNotNullExpressionValue(protoDecoder, "getProtoDecoder(...)");
        return protoDecoder;
    }

    @Override // X.InterfaceC1430390nDW
    public final C19778912Ka d30(int i, String url, Map headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        INetworkService iNetworkService = (INetworkService) ServiceManager.LJIIJ(INetworkService.class);
        HashMap map = (HashMap) headers;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new NameValuePair((String) entry.getKey(), (String) entry.getValue()));
        }
        InterfaceC1430280nDL<HttpResponse> interfaceC1430280nDLDownloadFile = iNetworkService.downloadFile(false, i, url, arrayList, null);
        Intrinsics.checkNotNullExpressionValue(interfaceC1430280nDLDownloadFile, "downloadFile(...)");
        return new C19778912Ka(interfaceC1430280nDLDownloadFile, AFLambdaS388S0000000_30.get$arr$(324));
    }

    @Override // X.InterfaceC1430390nDW
    public final void Ag1(int i, Extra extra, RequestError error, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (extra instanceof MinorExtra) {
            MinorInterceptor.LIZ.LIZJ(i, extra, error);
        } else {
            MinorInterceptor.LIZ.LIZJ(i, null, error);
        }
    }

    @Override // X.InterfaceC1430390nDW
    public final Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> BB(String path, Map<String, String> headerMap, Map<String, String> queryMap, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return ((NetworkApi) LiveClient.get().getService(NetworkApi.class)).postJsonRequest(path, queryMap, headerMap, jsonObject);
    }

    @Override // X.InterfaceC1430390nDW
    public final Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> nF0(String path, Map<String, String> headerMap, Map<String, String> queryMap, Map<String, ? extends List<String>> queryListMap) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Intrinsics.checkNotNullParameter(queryListMap, "queryListMap");
        if (queryListMap.isEmpty()) {
            return ((NetworkApi) LiveClient.get().getService(NetworkApi.class)).getRequest(path, queryMap, headerMap);
        }
        return ((NetworkApi) LiveClient.get().getService(NetworkApi.class)).getRequest(path, queryMap, new ProxyRetrofitQueryMap(queryListMap), headerMap);
    }

    @Override // X.InterfaceC1430390nDW
    public final Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> Y70(String path, Map<String, String> headerMap, Map<String, String> queryMap, Map<String, ? extends List<String>> queryListMap, Map<String, String> fieldMap, Map<String, ? extends List<String>> fieldListMap) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Intrinsics.checkNotNullParameter(queryListMap, "queryListMap");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        Intrinsics.checkNotNullParameter(fieldListMap, "fieldListMap");
        if (queryListMap.isEmpty() && fieldListMap.isEmpty()) {
            return ((NetworkApi) LiveClient.get().getService(NetworkApi.class)).postRequest(path, queryMap, fieldMap, headerMap);
        }
        return ((NetworkApi) LiveClient.get().getService(NetworkApi.class)).postRequest(path, queryMap, new ProxyRetrofitQueryMap(queryListMap), fieldMap, new ProxyRetrofitQueryMap(fieldListMap), headerMap);
    }

    @Override // X.InterfaceC1430390nDW
    public final void hQ(Activity activity, int i, String str, final InterfaceC1430380nDV interfaceC1430380nDV, String str2, String str3, String str4, RequestError requestError, boolean z) {
        switch (i) {
            case 42201:
            case 42202:
                MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
                Intrinsics.checkNotNull(str);
                minorInterceptor.LIZLLL(activity, i, str, requestError, new InterfaceC1415590mpe() { // from class: X.0nDT
                    @Override // X.InterfaceC1415590mpe
                    public final void LIZ(int i2) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                InterfaceC1430380nDV interfaceC1430380nDV2 = interfaceC1430380nDV;
                                if (interfaceC1430380nDV2 != null) {
                                    interfaceC1430380nDV2.onVerifyFail();
                                    return;
                                }
                                return;
                            }
                            InterfaceC1430380nDV interfaceC1430380nDV3 = interfaceC1430380nDV;
                            if (interfaceC1430380nDV3 == null) {
                                return;
                            }
                            interfaceC1430380nDV3.onVerifySuccess();
                            return;
                        }
                        InterfaceC1430380nDV interfaceC1430380nDV4 = interfaceC1430380nDV;
                        if (interfaceC1430380nDV4 == null) {
                            return;
                        }
                        interfaceC1430380nDV4.LIZ();
                    }
                }, str2, str3, str4, z);
                break;
            case 4005177:
            case 4005178:
                LiveRechargeInterceptor.LIZLLL(i, null, new InterfaceC1415590mpe() { // from class: X.0nDU
                    @Override // X.InterfaceC1415590mpe
                    public final void LIZ(int i2) {
                        if (i2 == 3) {
                            InterfaceC1430380nDV interfaceC1430380nDV2 = interfaceC1430380nDV;
                            if (interfaceC1430380nDV2 != null) {
                                interfaceC1430380nDV2.onVerifySuccess();
                                return;
                            }
                            return;
                        }
                        InterfaceC1430380nDV interfaceC1430380nDV3 = interfaceC1430380nDV;
                        if (interfaceC1430380nDV3 == null) {
                            return;
                        }
                        interfaceC1430380nDV3.onVerifyFail();
                    }
                });
                break;
        }
    }
}
