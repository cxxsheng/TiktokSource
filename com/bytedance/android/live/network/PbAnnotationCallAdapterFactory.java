package com.bytedance.android.live.network;

import com.bytedance.retrofit2.CallAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PbAnnotationCallAdapterFactory extends CallAdapter.Factory {
    public final CallAdapter.Factory LIZ;

    public PbAnnotationCallAdapterFactory(CallAdapter.Factory originFactory) {
        Intrinsics.checkNotNullParameter(originFactory, "originFactory");
        this.LIZ = originFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    @Override // com.bytedance.retrofit2.CallAdapter.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.CallAdapter<?, ?> get(java.lang.reflect.Type r7, java.lang.annotation.Annotation[] r8, com.bytedance.retrofit2.Retrofit r9) {
        /*
            r6 = this;
            java.lang.String r0 = "returnType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "annotations"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "retrofit"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r7 instanceof java.lang.reflect.ParameterizedType
            if (r0 != 0) goto L1a
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r6.LIZ
            com.bytedance.retrofit2.CallAdapter r0 = r0.get(r7, r8, r9)
            return r0
        L1a:
            kotlin.sequences.Sequence r1 = kotlin.collections.ArraysKt.asSequence(r8)
            r0 = 192(0xc0, float:2.69E-43)
            kotlin.jvm.internal.AFLambdaS388S0000000_30 r0 = kotlin.jvm.internal.AFLambdaS388S0000000_30.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS388S0000000_30 r0 = (kotlin.jvm.internal.AFLambdaS388S0000000_30) r0
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.filter(r1, r0)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            java.lang.Object r0 = kotlin.sequences.SequencesKt.firstOrNull(r0)
            if (r0 == 0) goto L3c
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r6.LIZ
            com.bytedance.retrofit2.CallAdapter r0 = r0.get(r7, r8, r9)
            return r0
        L3c:
            kotlin.sequences.Sequence r1 = kotlin.collections.ArraysKt.asSequence(r8)
            r0 = 51
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = kotlin.jvm.internal.AFLambdaS377S0000000_19.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = (kotlin.jvm.internal.AFLambdaS377S0000000_19) r0
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.filter(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            java.lang.Object r0 = kotlin.sequences.SequencesKt.firstOrNull(r0)
            com.bytedance.android.live.network.annotation.PbRequest r0 = (com.bytedance.android.live.network.annotation.PbRequest) r0
            r2 = 0
            if (r0 == 0) goto L6c
            java.lang.String r1 = r0.value()
            if (r1 == 0) goto L6c
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r6.LIZ
            com.bytedance.retrofit2.CallAdapter r0 = r0.get(r7, r8, r9)
            if (r0 == 0) goto L6b
            com.bytedance.android.live.network.PbRequestCallAdapter r2 = new com.bytedance.android.live.network.PbRequestCallAdapter
            r2.<init>(r0, r1)
        L6b:
            return r2
        L6c:
            r0 = r7
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            java.lang.reflect.Type[] r1 = r0.getActualTypeArguments()
            r0 = 0
            r5 = r1[r0]
            boolean r0 = r5 instanceof java.lang.reflect.ParameterizedType
            if (r0 == 0) goto La1
            java.lang.Class<com.bytedance.android.live.network.response.ExtraResponse> r1 = com.bytedance.android.live.network.response.ExtraResponse.class
            r4 = r5
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            java.lang.reflect.Type r0 = r4.getRawType()
            java.lang.String r3 = "null cannot be cast to non-null type java.lang.Class<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r1.isAssignableFrom(r0)
            if (r0 != 0) goto Lb0
            java.lang.Class<com.bytedance.android.live.network.chunk.LiveNetXChunkSource> r1 = com.bytedance.android.live.network.chunk.LiveNetXChunkSource.class
            java.lang.reflect.Type r0 = r4.getRawType()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r1.isAssignableFrom(r0)
            if (r0 != 0) goto Lb0
        La1:
            java.lang.Class<X.12Ly> r0 = X.AbstractC19783912Ly.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto Lb0
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r6.LIZ
            com.bytedance.retrofit2.CallAdapter r2 = r0.get(r7, r8, r9)
            return r2
        Lb0:
            com.bytedance.retrofit2.CallAdapter$Factory r0 = r6.LIZ
            com.bytedance.retrofit2.CallAdapter r1 = r0.get(r7, r8, r9)
            if (r1 == 0) goto L6b
            com.bytedance.android.live.network.PbRequestCallAdapter r2 = new com.bytedance.android.live.network.PbRequestCallAdapter
            java.lang.String r0 = "_global_switch"
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.network.PbAnnotationCallAdapterFactory.get(java.lang.reflect.Type, java.lang.annotation.Annotation[], com.bytedance.retrofit2.Retrofit):com.bytedance.retrofit2.CallAdapter");
    }
}
