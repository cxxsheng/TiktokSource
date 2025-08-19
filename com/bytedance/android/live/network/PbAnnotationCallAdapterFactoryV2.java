package com.bytedance.android.live.network;

import com.bytedance.retrofit2.CallAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PbAnnotationCallAdapterFactoryV2 extends CallAdapter.Factory {
    public final CallAdapter.Factory LIZ;

    public PbAnnotationCallAdapterFactoryV2(CallAdapter.Factory originFactory) {
        Intrinsics.checkNotNullParameter(originFactory, "originFactory");
        this.LIZ = originFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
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
            kotlin.sequences.Sequence r1 = kotlin.collections.ArraysKt.asSequence(r7)
            r0 = 52
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = kotlin.jvm.internal.AFLambdaS377S0000000_19.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = (kotlin.jvm.internal.AFLambdaS377S0000000_19) r0
            kotlin.sequences.Sequence r1 = kotlin.sequences.SequencesKt.filter(r1, r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Object r0 = kotlin.sequences.SequencesKt.firstOrNull(r1)
            com.bytedance.android.live.network.annotation.PbRequest r0 = (com.bytedance.android.live.network.annotation.PbRequest) r0
            r2 = 0
            if (r0 == 0) goto L4c
            java.lang.String r1 = r0.value()
            if (r1 == 0) goto L4c
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r5.LIZ
            com.bytedance.retrofit2.CallAdapter r0 = r0.get(r6, r7, r8)
            if (r0 == 0) goto L4b
            com.bytedance.android.live.network.PbRequestCallAdapterV2 r2 = new com.bytedance.android.live.network.PbRequestCallAdapterV2
            r2.<init>(r0, r1)
        L4b:
            return r2
        L4c:
            r0 = r6
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            java.lang.reflect.Type[] r1 = r0.getActualTypeArguments()
            r0 = 0
            r4 = r1[r0]
            boolean r0 = r4 instanceof java.lang.reflect.ParameterizedType
            if (r0 == 0) goto L70
            java.lang.Class<com.bytedance.android.live.network.response.ExtraResponse> r3 = com.bytedance.android.live.network.response.ExtraResponse.class
            r0 = r4
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            java.lang.reflect.Type r1 = r0.getRawType()
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.Class<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r0 = r3.isAssignableFrom(r1)
            if (r0 != 0) goto L7f
        L70:
            java.lang.Class<X.12Ly> r0 = X.AbstractC19783912Ly.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L7f
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r5.LIZ
            com.bytedance.retrofit2.CallAdapter r2 = r0.get(r6, r7, r8)
            return r2
        L7f:
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r5.LIZ
            com.bytedance.retrofit2.CallAdapter r1 = r0.get(r6, r7, r8)
            if (r1 == 0) goto L4b
            com.bytedance.android.live.network.PbRequestCallAdapterV2 r2 = new com.bytedance.android.live.network.PbRequestCallAdapterV2
            java.lang.String r0 = "_global_switch"
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.network.PbAnnotationCallAdapterFactoryV2.get(java.lang.reflect.Type, java.lang.annotation.Annotation[], com.bytedance.retrofit2.Retrofit):com.bytedance.retrofit2.CallAdapter");
    }
}
