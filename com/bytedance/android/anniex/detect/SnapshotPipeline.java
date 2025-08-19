package com.bytedance.android.anniex.detect;

import X.C0LTY;
import X.InterfaceC547640LTb;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SnapshotPipeline {
    public final List<InterfaceC547640LTb> LIZ;
    public final Function1<C0LTY, Boolean> LIZIZ;

    public SnapshotPipeline() {
        throw null;
    }

    public SnapshotPipeline(List steps) {
        AFLambdaS367S0000000_13 shouldInterrupt = AFLambdaS367S0000000_13.get$arr$(15);
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(shouldInterrupt, "shouldInterrupt");
        this.LIZ = steps;
        this.LIZIZ = shouldInterrupt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005f -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C547630LTa r8, kotlin.coroutines.Continuation<? super X.C0LTY> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.bytedance.android.anniex.detect.SnapshotPipeline$run$1
            if (r0 == 0) goto L62
            r6 = r9
            com.bytedance.android.anniex.detect.SnapshotPipeline$run$1 r6 = (com.bytedance.android.anniex.detect.SnapshotPipeline$run$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L62
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r0 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r4 = 1
            if (r1 == 0) goto L3d
            if (r1 != r4) goto L68
            java.lang.Object r1 = r6.L$2
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r8 = r6.L$1
            X.0LTa r8 = (X.C547630LTa) r8
            java.lang.Object r3 = r6.L$0
            com.bytedance.android.anniex.detect.SnapshotPipeline r3 = (com.bytedance.android.anniex.detect.SnapshotPipeline) r3
            kotlin.ResultKt.throwOnFailure(r0)
        L2e:
            kotlin.jvm.functions.Function1<X.0LTY, java.lang.Boolean> r2 = r3.LIZIZ
            java.lang.Object r2 = r2.invoke(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L47
            return r0
        L3d:
            kotlin.ResultKt.throwOnFailure(r0)
            java.util.List<X.0LTb> r0 = r7.LIZ
            java.util.Iterator r1 = r0.iterator()
            r3 = r7
        L47:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r0 = r1.next()
            X.0LTb r0 = (X.InterfaceC547640LTb) r0
            r6.L$0 = r3
            r6.L$1 = r8
            r6.L$2 = r1
            r6.label = r4
            java.lang.Object r0 = r0.LIZ(r8, r6)
            if (r0 != r5) goto L2e
            return r5
        L62:
            com.bytedance.android.anniex.detect.SnapshotPipeline$run$1 r6 = new com.bytedance.android.anniex.detect.SnapshotPipeline$run$1
            r6.<init>(r7, r9)
            goto L12
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L70:
            X.0LTY r1 = new X.0LTY
            r0 = 0
            r1.<init>(r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.detect.SnapshotPipeline.LIZ(X.0LTa, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
