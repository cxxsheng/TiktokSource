package com.bytedance.android.ec.core.cps;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$firstInstallTime$2", f = "CyberProtectionCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CyberProtectionCollectorKt$firstInstallTime$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    public int label;

    public CyberProtectionCollectorKt$firstInstallTime$2(Continuation<? super CyberProtectionCollectorKt$firstInstallTime$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CyberProtectionCollectorKt$firstInstallTime$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            if (r0 != 0) goto L85
            kotlin.ResultKt.throwOnFailure(r13)
            android.content.Context r0 = com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LIZJ()
            if (r0 == 0) goto L83
            android.content.pm.PackageManager r1 = r0.getPackageManager()
            java.lang.String r0 = r0.getPackageName()
            r2 = 0
            android.content.pm.PackageInfo r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r1, r0, r2)
            r1 = 101325(0x18bcd, float:1.41987E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r7)
            if (r0 != 0) goto L80
            java.lang.Object[] r8 = new java.lang.Object[r2]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r7, r8)
            if (r0 != 0) goto L80
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "J"
            r10.<init>(r2, r0)
            r0 = -1945758031(0xffffffff8c0616b1, float:-1.0329813E-31)
            r10.setHashTokenValue(r0)
            r0 = 1
            r10.psm = r0
            r4 = 101325(0x18bcd, float:1.41987E-40)
            java.lang.String r5 = "android/content/pm/PackageInfo"
            java.lang.String r6 = "firstInstallTime"
            java.lang.String r9 = "long"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L71
            java.lang.String r5 = "android/content/pm/PackageInfo"
            java.lang.String r6 = "firstInstallTime"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
        L6c:
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            return r0
        L71:
            long r0 = r7.firstInstallTime
            java.lang.String r5 = "android/content/pm/PackageInfo"
            java.lang.String r6 = "firstInstallTime"
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L6c
        L80:
            long r0 = r7.firstInstallTime
            goto L6c
        L83:
            r0 = 0
            return r0
        L85:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$firstInstallTime$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
