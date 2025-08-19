package com.bytedance.android.anniex.lite.flow.model;

import X.AbstractC1528170plE;
import X.C1528180plF;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes26.dex */
public final class PreTaskSchemaModel extends AbstractC1528170plE<C1528180plF> {
    public final MutableStateFlow<Boolean> LIZIZ;
    public final StateFlow LIZJ;
    public final MutableStateFlow<Boolean> LIZLLL;
    public final StateFlow LJ;
    public final MutableStateFlow<Boolean> LJFF;
    public final StateFlow LJI;

    public PreTaskSchemaModel() {
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this.LIZIZ = MutableStateFlow;
        this.LIZJ = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this.LIZLLL = MutableStateFlow2;
        this.LJ = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<Boolean> MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this.LJFF = MutableStateFlow3;
        this.LJI = FlowKt.asStateFlow(MutableStateFlow3);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C1528180plF r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel$initWithData$1
            if (r0 == 0) goto Lc2
            r4 = r10
            com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel$initWithData$1 r4 = (com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel$initWithData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc2
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 3
            r7 = 2
            r6 = 1
            r2 = 0
            if (r0 == 0) goto L38
            if (r0 == r6) goto L2c
            if (r0 == r7) goto L8e
            if (r0 != r5) goto Lc9
            kotlin.ResultKt.throwOnFailure(r1)
        L29:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2c:
            java.lang.Object r9 = r4.L$1
            X.0plF r9 = (X.C1528180plF) r9
            java.lang.Object r6 = r4.L$0
            com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel r6 = (com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel) r6
            kotlin.ResultKt.throwOnFailure(r1)
            goto L65
        L38:
            kotlin.ResultKt.throwOnFailure(r1)
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r9.LIZ
            if (r0 != 0) goto L45
            java.lang.String r0 = "enablePrefetch"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L45:
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L64
            boolean r0 = r0.booleanValue()
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r1 = r8.LIZIZ
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            r4.L$0 = r8
            r4.L$1 = r9
            r4.label = r6
            java.lang.Object r0 = r1.emit(r0, r4)
            if (r0 != r3) goto L64
            return r3
        L64:
            r6 = r8
        L65:
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r9.LIZIZ
            if (r0 != 0) goto L6f
            java.lang.String r0 = "enableModelPreCreate"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L6f:
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L99
            boolean r0 = r0.booleanValue()
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r1 = r6.LIZLLL
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            r4.L$0 = r6
            r4.L$1 = r9
            r4.label = r7
            java.lang.Object r0 = r1.emit(r0, r4)
            if (r0 != r3) goto L99
            return r3
        L8e:
            java.lang.Object r9 = r4.L$1
            X.0plF r9 = (X.C1528180plF) r9
            java.lang.Object r6 = r4.L$0
            com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel r6 = (com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel) r6
            kotlin.ResultKt.throwOnFailure(r1)
        L99:
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r9.LIZJ
            if (r0 != 0) goto La3
            java.lang.String r0 = "enableEnginePreload"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        La3:
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L29
            boolean r0 = r0.booleanValue()
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r1 = r6.LJFF
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            r4.L$0 = r2
            r4.L$1 = r2
            r4.label = r5
            java.lang.Object r0 = r1.emit(r0, r4)
            if (r0 != r3) goto L29
            return r3
        Lc2:
            com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel$initWithData$1 r4 = new com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel$initWithData$1
            r4.<init>(r8, r10)
            goto L12
        Lc9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel.LIZIZ(X.0plF, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
