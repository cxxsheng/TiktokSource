package com.bytedance.android.live.broadcastgame.opengame.cloud;

import X.C1428370nAG;
import X.C1475960oP1;
import X.C19779012Kb;
import X.C423401e1;
import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS775S0100000_30;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.impl.utils.RetrofitProvider;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class CloudNetworkExecutor {
    public final /* synthetic */ C1428370nAG LIZ = new C1428370nAG();
    public long LIZIZ = 60000;
    public final ConcurrentHashMap<String, ICloudNetworkApi> LIZJ = new ConcurrentHashMap<>();

    public static JSONObject LJ(List list) {
        JSONObject jSONObject = new JSONObject();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NameValuePair nameValuePair = (NameValuePair) it.next();
            jSONObject.put(nameValuePair.getName(), nameValuePair.getValue());
        }
        return jSONObject;
    }

    public final ICloudNetworkApi LIZLLL(String str, String str2, boolean z) {
        ConcurrentHashMap<String, ICloudNetworkApi> concurrentHashMap = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        ICloudNetworkApi iCloudNetworkApi = concurrentHashMap.get(StringBuilderCache.release(sb));
        if (iCloudNetworkApi == null) {
            if (z) {
                iCloudNetworkApi = (ICloudNetworkApi) new RetrofitProvider().getRetrofitInstance(str).create(ICloudNetworkApi.class);
            } else {
                iCloudNetworkApi = (ICloudNetworkApi) RetrofitUtils.getSsRetrofit(str).create(ICloudNetworkApi.class);
            }
            ConcurrentHashMap<String, ICloudNetworkApi> concurrentHashMap2 = this.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(str2);
            concurrentHashMap2.put(StringBuilderCache.release(sb2), iCloudNetworkApi);
            Intrinsics.checkNotNullExpressionValue(iCloudNetworkApi, "also(...)");
        }
        return iCloudNetworkApi;
    }

    public final void LIZ(Call<?> call, long j, Function4<? super Integer, ? super String, ? super JSONObject, ? super String, Unit> function4, Function1<? super Throwable, Unit> function1) {
        C19779012Kb c19779012Kb = new C19779012Kb(call);
        if (j > 60000) {
            j = 60000;
        } else if (j <= 0) {
            j = this.LIZIZ;
        }
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS775S0100000_30(c19779012Kb, 0)).timeout(j, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, (CloudNetworkExecutor) function4, (Function4<? super Integer, ? super String, ? super JSONObject, ? super String, Unit>) 61), 236), new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(function1, (Function1<? super String, Unit>) 76), 236));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZ.LIZ(disposableSubscribe);
    }

    public final void LIZIZ(String str, CloudConstant$Method method, String relativeUrl, Map<String, String> headerMap, Map<String, String> queryMap, byte[] bArr, long j, boolean z, Function4<? super Integer, ? super String, ? super JSONObject, ? super String, Unit> onSuccess, Function1<? super Throwable, Unit> onError) {
        TypedByteArray typedByteArray;
        Call<?> callDoDelete;
        String domain = str;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(relativeUrl, "relativeUrl");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        try {
            ALogger.i("CloudNetworkExecutor_doRequest", "request start");
            String host = new URL(domain).getHost();
            Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
            if (!C423401e1.LIZ(host) && ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).isBoe()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(domain);
                sb.append(".boe-gateway.byted.org");
                domain = StringBuilderCache.release(sb);
            }
            if (bArr != null) {
                String str2 = headerMap.get("Content-Type");
                if (str2 == null) {
                    str2 = "application/json";
                }
                typedByteArray = new TypedByteArray(str2, bArr, new String[0]);
            } else {
                typedByteArray = new TypedByteArray("", new byte[0], new String[0]);
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            ICloudNetworkApi iCloudNetworkApiLIZLLL = LIZLLL(domain, relativeUrl, z);
            switch (C1475960oP1.LIZ[method.ordinal()]) {
                case 1:
                    callDoDelete = iCloudNetworkApiLIZLLL.doGet(z, UserPublishActiveness.INVALID_VALUE, relativeUrl, headerMap, queryMap);
                    break;
                case 2:
                    callDoDelete = iCloudNetworkApiLIZLLL.doHead(z, UserPublishActiveness.INVALID_VALUE, relativeUrl, headerMap, queryMap);
                    break;
                case 3:
                    callDoDelete = iCloudNetworkApiLIZLLL.doPost(z, UserPublishActiveness.INVALID_VALUE, relativeUrl, headerMap, queryMap, typedByteArray);
                    break;
                case 4:
                    callDoDelete = iCloudNetworkApiLIZLLL.doPut(z, UserPublishActiveness.INVALID_VALUE, relativeUrl, headerMap, queryMap, typedByteArray);
                    break;
                case 5:
                    callDoDelete = iCloudNetworkApiLIZLLL.doOptions(z, UserPublishActiveness.INVALID_VALUE, relativeUrl, headerMap, queryMap, typedByteArray);
                    break;
                case 6:
                    callDoDelete = iCloudNetworkApiLIZLLL.doDelete(z, UserPublishActiveness.INVALID_VALUE, relativeUrl, headerMap, queryMap, typedByteArray);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("do request: url = ");
            sb2.append(callDoDelete.request().getUrl());
            sb2.append(", method = ");
            sb2.append(callDoDelete.request().getMethod());
            sb2.append(", headers = ");
            sb2.append(callDoDelete.request().getHeaders());
            sb2.append(", body = ");
            sb2.append(callDoDelete.request().getRequestBody());
            ALogger.i("CloudNetworkExecutor_doRequest", StringBuilderCache.release(sb2));
            LIZ(callDoDelete, j, onSuccess, onError);
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.clo3.clo82", "dore", "java/lang/Throwable", ProfileManager.VERSION);
            onError.invoke(th);
            ALogger.e("CloudNetworkExecutor_doRequest", "onError", th);
        }
    }
}
