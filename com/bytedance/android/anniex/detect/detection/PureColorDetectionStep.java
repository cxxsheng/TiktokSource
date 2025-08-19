package com.bytedance.android.anniex.detect.detection;

import X.C0LTV;

/* loaded from: classes6.dex */
public final class PureColorDetectionStep implements C0LTV {
    public final long LIZ;
    public final float LIZIZ;

    public PureColorDetectionStep(long j, float f) {
        this.LIZ = j;
        this.LIZIZ = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009e  */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4, types: [X.0IUF] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    @Override // X.C0LTV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C0LTX r13, kotlin.coroutines.Continuation<? super X.C0IUD> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.bytedance.android.anniex.detect.detection.PureColorDetectionStep$execute$1
            if (r0 == 0) goto L9e
            r10 = r14
            com.bytedance.android.anniex.detect.detection.PureColorDetectionStep$execute$1 r10 = (com.bytedance.android.anniex.detect.detection.PureColorDetectionStep$execute$1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9e
            int r2 = r2 - r1
            r10.label = r2
        L12:
            java.lang.Object r11 = r10.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            java.lang.String r8 = "AnnieXBlankDetect"
            r7 = 0
            r5 = 1
            if (r0 == 0) goto L6e
            if (r0 != r5) goto La5
            long r3 = r10.J$0
            java.lang.Object r6 = r10.L$2
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            java.lang.Object r9 = r10.L$1
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref.ObjectRef) r9
            java.lang.Object r13 = r10.L$0
            X.0LTX r13 = (X.C0LTX) r13
            kotlin.ResultKt.throwOnFailure(r11)
        L33:
            if (r11 != 0) goto L44
            X.0IUF r11 = new X.0IUF
            com.bytedance.android.anniex.detect.FailureStage r2 = com.bytedance.android.anniex.detect.FailureStage.PureColorDetection
            r1 = 1002(0x3ea, float:1.404E-42)
            java.lang.String r0 = "PureColorDetection timeout"
            r11.<init>(r1, r0, r2)
            X.0LTc r0 = r13.LIZIZ
            r0.LJFF = r5
        L44:
            r6.element = r11
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r2 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "纯色检测结束，检测耗时为 ："
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.getClass()
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger.LIZIZ(r8, r0, r7, r7)
            X.0LTc r1 = r13.LIZIZ
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
            r1.LJI = r0
            T r0 = r9.element
            return r0
        L6e:
            kotlin.ResultKt.throwOnFailure(r11)
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r1 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r0 = "开启纯色检测"
            r1.getClass()
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger.LIZIZ(r8, r0, r7, r7)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            long r3 = java.lang.System.currentTimeMillis()
            long r1 = r12.LIZ
            com.bytedance.android.anniex.detect.detection.PureColorDetectionStep$execute$duration$1$1 r0 = new com.bytedance.android.anniex.detect.detection.PureColorDetectionStep$execute$duration$1$1
            r0.<init>(r13, r12, r7)
            r10.L$0 = r13
            r10.L$1 = r6
            r10.L$2 = r6
            r10.J$0 = r3
            r10.label = r5
            java.lang.Object r11 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r1, r0, r10)
            if (r11 != r9) goto L9c
            return r9
        L9c:
            r9 = r6
            goto L33
        L9e:
            com.bytedance.android.anniex.detect.detection.PureColorDetectionStep$execute$1 r10 = new com.bytedance.android.anniex.detect.detection.PureColorDetectionStep$execute$1
            r10.<init>(r12, r14)
            goto L12
        La5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.detect.detection.PureColorDetectionStep.LIZ(X.0LTX, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
