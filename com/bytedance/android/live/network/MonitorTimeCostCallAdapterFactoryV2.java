package com.bytedance.android.live.network;

import com.bytedance.android.live.network.MonitorTimeCostCallAdapterFactoryV2;
import com.bytedance.android.live.network.annotation.MonitorTimeCost;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Request;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes35.dex */
public final class MonitorTimeCostCallAdapterFactoryV2 extends CallAdapter.Factory {
    public static final Map<String, String> LIZIZ = new ConcurrentHashMap();
    public final CallAdapter.Factory LIZ;

    public MonitorTimeCostCallAdapterFactoryV2(PbAnnotationCallAdapterFactoryV2 originalFactory) {
        Intrinsics.checkNotNullParameter(originalFactory, "originalFactory");
        this.LIZ = originalFactory;
    }

    @Override // com.bytedance.retrofit2.CallAdapter.Factory
    public final CallAdapter<?, ?> get(Type returnType, Annotation[] annotations, Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Sequence sequenceFilter = SequencesKt___SequencesKt.filter(ArraysKt___ArraysKt.asSequence(annotations), AFLambdaS377S0000000_19.get$arr$(49));
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        MonitorTimeCost monitorTimeCost = (MonitorTimeCost) SequencesKt___SequencesKt.firstOrNull(sequenceFilter);
        if (monitorTimeCost == null) {
            return this.LIZ.get(returnType, annotations, retrofit);
        }
        final CallAdapter<?, ?> callAdapter = this.LIZ.get(returnType, annotations, retrofit);
        if (callAdapter != null) {
            final String strKey = monitorTimeCost.key();
            return new CallAdapter<R, T>(callAdapter, strKey) { // from class: X.0VX8
                public final CallAdapter<R, T> LIZ;
                public final String LIZIZ;

                @Override // com.bytedance.retrofit2.CallAdapter
                public final Type responseType() {
                    return this.LIZ.responseType();
                }

                @Override // com.bytedance.retrofit2.CallAdapter
                /* renamed from: adapt */
                public final T adapt2(Call<R> call) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Map<String, String> map = MonitorTimeCostCallAdapterFactoryV2.LIZIZ;
                    Request request = call.request();
                    Intrinsics.checkNotNullExpressionValue(request, "request(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(request.getUrl());
                    sb.append(", ");
                    sb.append(request.getMethod());
                    ((ConcurrentHashMap) map).put(StringBuilderCache.release(sb), this.LIZIZ);
                    return this.LIZ.adapt2(call);
                }

                {
                    Intrinsics.checkNotNullParameter(callAdapter, "originalAdapter");
                    Intrinsics.checkNotNullParameter(strKey, "key");
                    this.LIZ = callAdapter;
                    this.LIZIZ = strKey;
                }
            };
        }
        return null;
    }
}
