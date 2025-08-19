package com.bytedance.android.gamecp.common.network.networklib;

import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PbAnnotationCallAdapterFactory extends CallAdapter.Factory {
    public final CallAdapter.Factory LIZ;

    public PbAnnotationCallAdapterFactory(RxJava2CallAdapterFactory originFactory) {
        Intrinsics.checkNotNullParameter(originFactory, "originFactory");
        this.LIZ = originFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    @Override // com.bytedance.retrofit2.CallAdapter.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.CallAdapter<?, ?> get(java.lang.reflect.Type r6, java.lang.annotation.Annotation[] r7, com.bytedance.retrofit2.Retrofit r8) {
        /*
            r5 = this;
            java.lang.String r0 = "returnType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "annotations"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "retrofit"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r6 instanceof java.lang.reflect.ParameterizedType
            if (r0 != 0) goto L1a
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r5.LIZ
            com.bytedance.retrofit2.CallAdapter r0 = r0.get(r6, r7, r8)
            return r0
        L1a:
            r0 = r6
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            java.lang.reflect.Type[] r1 = r0.getActualTypeArguments()
            r0 = 0
            r4 = r1[r0]
            boolean r0 = r4 instanceof java.lang.reflect.ParameterizedType
            r2 = 0
            if (r0 == 0) goto L3f
            java.lang.Class<com.bytedance.android.gamecp.common.network.networklib.response.ExtraResponse> r3 = com.bytedance.android.gamecp.common.network.networklib.response.ExtraResponse.class
            r0 = r4
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            java.lang.reflect.Type r1 = r0.getRawType()
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.Class<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r0 = r3.isAssignableFrom(r1)
            if (r0 != 0) goto L7f
        L3f:
            java.lang.Class<X.12Lj> r0 = X.AbstractC19782412Lj.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L7f
            kotlin.sequences.Sequence r1 = kotlin.collections.ArraysKt.asSequence(r7)
            r0 = 143(0x8f, float:2.0E-43)
            kotlin.jvm.internal.AFLambdaS397S0000000_39 r0 = kotlin.jvm.internal.AFLambdaS397S0000000_39.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS397S0000000_39 r0 = (kotlin.jvm.internal.AFLambdaS397S0000000_39) r0
            kotlin.sequences.Sequence r1 = kotlin.sequences.SequencesKt.filter(r1, r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Object r0 = kotlin.sequences.SequencesKt.firstOrNull(r1)
            com.bytedance.android.gamecp.base.network.annotation.PbRequest r0 = (com.bytedance.android.gamecp.base.network.annotation.PbRequest) r0
            if (r0 == 0) goto L78
            java.lang.String r1 = r0.value()
            if (r1 == 0) goto L78
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r5.LIZ
            com.bytedance.retrofit2.CallAdapter r0 = r0.get(r6, r7, r8)
            if (r0 == 0) goto L77
            com.bytedance.android.gamecp.common.network.networklib.PbRequestCallAdapter r2 = new com.bytedance.android.gamecp.common.network.networklib.PbRequestCallAdapter
            r2.<init>(r0, r1)
        L77:
            return r2
        L78:
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r5.LIZ
            com.bytedance.retrofit2.CallAdapter r2 = r0.get(r6, r7, r8)
            return r2
        L7f:
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r5.LIZ
            com.bytedance.retrofit2.CallAdapter r1 = r0.get(r6, r7, r8)
            if (r1 == 0) goto L8e
            com.bytedance.android.gamecp.common.network.networklib.PbRequestCallAdapter r2 = new com.bytedance.android.gamecp.common.network.networklib.PbRequestCallAdapter
            java.lang.String r0 = "_global_switch"
            r2.<init>(r1, r0)
        L8e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.common.network.networklib.PbAnnotationCallAdapterFactory.get(java.lang.reflect.Type, java.lang.annotation.Annotation[], com.bytedance.retrofit2.Retrofit):com.bytedance.retrofit2.CallAdapter");
    }
}
