package com.bytedance.android.ec.sdk.initalizer;

import X.C23468091j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes45.dex */
public abstract class ECBizInitializer {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C23468091j();
    }

    public abstract Object LIZ();

    public abstract Object LIZIZ(Continuation<? super Unit> continuation);

    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.bytedance.android.ec.sdk.initalizer.ECBizInitializer$run$1
            if (r0 == 0) goto L65
            r8 = r10
            com.bytedance.android.ec.sdk.initalizer.ECBizInitializer$run$1 r8 = (com.bytedance.android.ec.sdk.initalizer.ECBizInitializer$run$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L65
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r2 = r8.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r6 = 2
            r0 = 1
            if (r1 == 0) goto L2d
            if (r1 == r0) goto L28
            if (r1 != r6) goto L6b
            kotlin.ResultKt.throwOnFailure(r2)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r5 = r8.L$0
            com.bytedance.android.ec.sdk.initalizer.ECBizInitializer r5 = (com.bytedance.android.ec.sdk.initalizer.ECBizInitializer) r5
            goto L3d
        L2d:
            kotlin.ResultKt.throwOnFailure(r2)
            r8.L$0 = r9     // Catch: java.lang.Throwable -> L49
            r8.label = r0     // Catch: java.lang.Throwable -> L49
            java.lang.Object r2 = r9.LIZ()     // Catch: java.lang.Throwable -> L49
            if (r2 != r7) goto L3b
            goto L73
        L3b:
            r5 = r9
            goto L40
        L3d:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Throwable -> L47
        L40:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L47
            boolean r0 = r2.booleanValue()     // Catch: java.lang.Throwable -> L47
            goto L57
        L47:
            r4 = move-exception
            goto L4b
        L49:
            r4 = move-exception
            r5 = r9
        L4b:
            java.lang.String r3 = "c.b.a.e.sd.ini4.ecb6"
            java.lang.String r2 = "ru"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r0 = 0
        L57:
            if (r0 == 0) goto L74
            r0 = 0
            r8.L$0 = r0
            r8.label = r6
            java.lang.Object r0 = r5.LIZIZ(r8)
            if (r0 != r7) goto L25
            return r7
        L65:
            com.bytedance.android.ec.sdk.initalizer.ECBizInitializer$run$1 r8 = new com.bytedance.android.ec.sdk.initalizer.ECBizInitializer$run$1
            r8.<init>(r9, r10)
            goto L12
        L6b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L73:
            return r7
        L74:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.sdk.initalizer.ECBizInitializer.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
