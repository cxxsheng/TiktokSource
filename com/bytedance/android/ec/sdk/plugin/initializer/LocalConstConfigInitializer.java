package com.bytedance.android.ec.sdk.plugin.initializer;

import com.bytedance.android.ec.sdk.initalizer.ECBizInitializer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class LocalConstConfigInitializer extends ECBizInitializer {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS311S0000000_14.get$arr$(109));

    @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
    public final Object LIZ() {
        return Boxing.boxBoolean(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:12:0x002e, B:21:0x005a, B:18:0x0049, B:23:0x005e, B:16:0x003d), top: B:28:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #0 {all -> 0x0064, blocks: (B:12:0x002e, B:21:0x005a, B:18:0x0049, B:23:0x005e, B:16:0x003d), top: B:28:0x001b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0057 -> B:21:0x005a). Please report as a decompilation issue!!! */
    @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.bytedance.android.ec.sdk.plugin.initializer.LocalConstConfigInitializer$init$1
            if (r0 == 0) goto L28
            r7 = r9
            com.bytedance.android.ec.sdk.plugin.initializer.LocalConstConfigInitializer$init$1 r7 = (com.bytedance.android.ec.sdk.plugin.initializer.LocalConstConfigInitializer$init$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r6 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 1
            if (r0 == 0) goto L3a
            if (r0 != r4) goto L32
            int r3 = r7.I$1
            int r2 = r7.I$0
            java.lang.Object r1 = r7.L$0
            X.0GCN[] r1 = (X.C0GCN[]) r1
            goto L2e
        L28:
            com.bytedance.android.ec.sdk.plugin.initializer.LocalConstConfigInitializer$init$1 r7 = new com.bytedance.android.ec.sdk.plugin.initializer.LocalConstConfigInitializer$init$1
            r7.<init>(r8, r9)
            goto L12
        L2e:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L64
            goto L5a
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Lazy r0 = r8.LIZIZ     // Catch: java.lang.Throwable -> L64
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L64
            X.0GCN[] r1 = (X.C0GCN[]) r1     // Catch: java.lang.Throwable -> L64
            int r3 = r1.length     // Catch: java.lang.Throwable -> L64
            r2 = 0
        L47:
            if (r2 >= r3) goto L5e
            r0 = r1[r2]     // Catch: java.lang.Throwable -> L64
            r7.L$0 = r1     // Catch: java.lang.Throwable -> L64
            r7.I$0 = r2     // Catch: java.lang.Throwable -> L64
            r7.I$1 = r3     // Catch: java.lang.Throwable -> L64
            r7.label = r4     // Catch: java.lang.Throwable -> L64
            java.lang.Object r0 = r0.LIZ(r7)     // Catch: java.lang.Throwable -> L64
            if (r0 != r5) goto L5a
            goto L5d
        L5a:
            int r2 = r2 + 1
            goto L47
        L5d:
            return r5
        L5e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L64
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L64
            goto L77
        L64:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.e.sd.plu.ini2.LocalConstConfigInitializer"
            java.lang.String r2 = "in"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L77:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.sdk.plugin.initializer.LocalConstConfigInitializer.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
