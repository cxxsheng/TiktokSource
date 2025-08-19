package com.bytedance.android.live.network.impl.interceptor;

import X.C279320AqN;
import X.C279330AqO;
import X.C286280B3v;
import com.bytedance.android.livesdk.model.SingleLiveApiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class CoreAPIRetryInterceptor implements Interceptor {
    public static final CoreAPIRetryInterceptor a = new CoreAPIRetryInterceptor();

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Object objCreateFailure;
        Object next;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        try {
            objCreateFailure = chain.proceed(request);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.n.im.int2.cor12", "int", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1873isSuccessimpl(objCreateFailure)) {
            int iLIZ = C286280B3v.LIZ(Result.m1869exceptionOrNullimpl(objCreateFailure));
            C279320AqN.LIZ("error_code is " + iLIZ);
            Integer numValueOf = Integer.valueOf(iLIZ);
            String path = request.getPath();
            C279330AqO c279330AqO = C279330AqO.LIZ;
            if (c279330AqO.getValue().getEnableRetry() && numValueOf != null && path != null && path.length() != 0) {
                List<Integer> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                ArrayList<SingleLiveApiConfig> urls = c279330AqO.getValue().getUrls();
                if (urls != null) {
                    Iterator<SingleLiveApiConfig> it = urls.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        SingleLiveApiConfig next2 = it.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        SingleLiveApiConfig singleLiveApiConfig = next2;
                        if (Intrinsics.areEqual(singleLiveApiConfig.getPath(), path)) {
                            List<Integer> retryableCodes = singleLiveApiConfig.getRetryableCodes();
                            if (retryableCodes != null && (!retryableCodes.isEmpty())) {
                                listEmptyList = retryableCodes;
                            }
                            if (listEmptyList.contains(numValueOf)) {
                                List<Header> headers = request.getHeaders();
                                Intrinsics.checkNotNullExpressionValue(headers, "getHeaders(...)");
                                Iterator<T> it2 = headers.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        if (Intrinsics.areEqual("x-retry-type", ((Header) next).getName())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                Header header = (Header) next;
                                if (header == null || header.getValue() == null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(request.getPath());
                                    sb.append(" auto retry. error_code is ");
                                    sb.append(iLIZ);
                                    C279320AqN.LIZ(StringBuilderCache.release(sb));
                                    ArrayList arrayList = new ArrayList(request.getHeaders());
                                    Header header2 = new Header("x-retry-type", ProfileManager.VERSION);
                                    Iterator it3 = arrayList.iterator();
                                    while (it3.hasNext()) {
                                        if (Intrinsics.areEqual(((Header) it3.next()).getName(), header2.getName())) {
                                            it3.remove();
                                        }
                                    }
                                    arrayList.add(header2);
                                    Request.Builder builderNewBuilder = request.newBuilder();
                                    builderNewBuilder.headers(arrayList);
                                    SsResponse<?> ssResponseProceed = chain.proceed(builderNewBuilder.build());
                                    Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
                                    return ssResponseProceed;
                                }
                            }
                        }
                    }
                }
            }
            ResultKt.throwOnFailure(objCreateFailure);
            Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrThrow(...)");
            return (SsResponse) objCreateFailure;
        }
        ResultKt.throwOnFailure(objCreateFailure);
        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrThrow(...)");
        return (SsResponse) objCreateFailure;
    }
}
