package cn.ever.cloud.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes6.dex */
public final class MeasureKt {

    @DebugMetadata(c = "cn.ever.cloud.utils.MeasureKt", f = "Measure.kt", i = {0, 0, 0}, l = {18}, m = "measureTimeForMonitor", n = {"serviceName", "signature", "monitorReport"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: cn.ever.cloud.utils.MeasureKt$measureTimeForMonitor$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MeasureKt.measureTimeForMonitor(null, null, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object measureTimeForMonitor(java.lang.String r5, java.lang.String r6, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r7, kotlin.jvm.functions.Function1<? super cn.ever.cloud.utils.MeasureReport, kotlin.Unit> r8, kotlin.coroutines.Continuation<? super T> r9) {
        /*
            boolean r0 = r9 instanceof cn.ever.cloud.utils.MeasureKt.AnonymousClass1
            if (r0 == 0) goto L2f
            r4 = r9
            cn.ever.cloud.utils.MeasureKt$measureTimeForMonitor$1 r4 = (cn.ever.cloud.utils.MeasureKt.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L3d
            if (r0 != r1) goto L35
            java.lang.Object r8 = r4.L$2
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r6 = r4.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r4.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r3)
            goto L54
        L2f:
            cn.ever.cloud.utils.MeasureKt$measureTimeForMonitor$1 r4 = new cn.ever.cloud.utils.MeasureKt$measureTimeForMonitor$1
            r4.<init>(r9)
            goto L12
        L35:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3d:
            kotlin.ResultKt.throwOnFailure(r3)
            cn.ever.cloud.utils.monitor.MonitorKit r0 = cn.ever.cloud.utils.monitor.MonitorKit.INSTANCE
            r0.serviceStart(r5, r6)
            r4.L$0 = r5
            r4.L$1 = r6
            r4.L$2 = r8
            r4.label = r1
            java.lang.Object r3 = r7.invoke(r4)
            if (r3 != r2) goto L54
            return r2
        L54:
            cn.ever.cloud.utils.monitor.MonitorKit r0 = cn.ever.cloud.utils.monitor.MonitorKit.INSTANCE     // Catch: java.lang.Exception -> L5b
            long r1 = r0.serviceEndAndGetDuration(r5, r6)     // Catch: java.lang.Exception -> L5b
            goto L5d
        L5b:
            r1 = -1
        L5d:
            cn.ever.cloud.utils.MeasureReport r0 = new cn.ever.cloud.utils.MeasureReport
            r0.<init>(r1)
            r8.invoke(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.utils.MeasureKt.measureTimeForMonitor(java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
