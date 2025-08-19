package com.bytedance.android.anniex.detect;

import X.C0IUD;
import X.C0LTV;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DetectionPipeline {
    public final List<C0LTV> LIZ;
    public final boolean LIZIZ;
    public final Function1<C0IUD, Boolean> LIZJ;

    public DetectionPipeline(List steps, Function1 shouldInterrupt) {
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(shouldInterrupt, "shouldInterrupt");
        this.LIZ = steps;
        this.LIZIZ = false;
        this.LIZJ = shouldInterrupt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004c -> B:22:0x005e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C0LTX r8, kotlin.coroutines.Continuation<? super X.C0IUD> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.bytedance.android.anniex.detect.DetectionPipeline$run$1
            if (r0 == 0) goto L7c
            r4 = r9
            com.bytedance.android.anniex.detect.DetectionPipeline$run$1 r4 = (com.bytedance.android.anniex.detect.DetectionPipeline$run$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7c
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r6 = 1
            r3 = 2
            if (r0 == 0) goto L26
            if (r0 == r6) goto L4f
            if (r0 != r3) goto L82
            kotlin.ResultKt.throwOnFailure(r2)
        L25:
            return r2
        L26:
            kotlin.ResultKt.throwOnFailure(r2)
            boolean r0 = r7.LIZIZ
            if (r0 != 0) goto L6d
            java.util.List<X.0LTV> r0 = r7.LIZ
            java.util.Iterator r3 = r0.iterator()
            r1 = r7
        L34:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r3.next()
            X.0LTV r0 = (X.C0LTV) r0
            r4.L$0 = r1
            r4.L$1 = r8
            r4.L$2 = r3
            r4.label = r6
            java.lang.Object r2 = r0.LIZ(r8, r4)
            if (r2 != r5) goto L5e
            return r5
        L4f:
            java.lang.Object r3 = r4.L$2
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r8 = r4.L$1
            X.0LTX r8 = (X.C0LTX) r8
            java.lang.Object r1 = r4.L$0
            com.bytedance.android.anniex.detect.DetectionPipeline r1 = (com.bytedance.android.anniex.detect.DetectionPipeline) r1
            kotlin.ResultKt.throwOnFailure(r2)
        L5e:
            kotlin.jvm.functions.Function1<X.0IUD, java.lang.Boolean> r0 = r1.LIZJ
            java.lang.Object r0 = r0.invoke(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L34
            return r2
        L6d:
            com.bytedance.android.anniex.detect.DetectionPipeline$run$2 r1 = new com.bytedance.android.anniex.detect.DetectionPipeline$run$2
            r0 = 0
            r1.<init>(r7, r8, r0)
            r4.label = r3
            java.lang.Object r2 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r1, r4)
            if (r2 != r5) goto L25
            return r5
        L7c:
            com.bytedance.android.anniex.detect.DetectionPipeline$run$1 r4 = new com.bytedance.android.anniex.detect.DetectionPipeline$run$1
            r4.<init>(r7, r9)
            goto L12
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8a:
            X.0IUE r0 = new X.0IUE
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.detect.DetectionPipeline.LIZ(X.0LTX, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
