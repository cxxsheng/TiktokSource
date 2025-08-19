package com.bytedance.android.ec.core.cps;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$2", f = "CyberProtectionCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CyberProtectionCollectorKt$getMac$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public int label;

    public CyberProtectionCollectorKt$getMac$2(Continuation<? super CyberProtectionCollectorKt$getMac$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CyberProtectionCollectorKt$getMac$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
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
            if (r0 != 0) goto L9b
            kotlin.ResultKt.throwOnFailure(r13)
            com.bytedance.bpea.entry.api.device.info.NetworkInterfaceEntry$Companion r2 = com.bytedance.bpea.entry.api.device.info.NetworkInterfaceEntry.Companion     // Catch: java.lang.Throwable -> L8d
            com.bytedance.bpea.cert.token.TokenCert$Companion r1 = com.bytedance.bpea.cert.token.TokenCert.Companion     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = "bpea-commercialize_utils_HardwareUtils_net"
            com.bytedance.bpea.cert.token.TokenCert r0 = r1.with(r0)     // Catch: java.lang.Throwable -> L8d
            java.util.Enumeration r11 = r2.getNetworkInterfaces(r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r4 = com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LJIIIZ()     // Catch: java.lang.Throwable -> L8d
        L1c:
            r8 = 1
            r10 = 0
            if (r11 == 0) goto L28
            boolean r0 = r11.hasMoreElements()     // Catch: java.lang.Throwable -> L8d
            if (r0 != r8) goto L28
            r0 = 1
            goto L29
        L28:
            r0 = 0
        L29:
            if (r0 == 0) goto L99
            java.lang.Object r6 = r11.nextElement()     // Catch: java.lang.Throwable -> L8d
            java.net.NetworkInterface r6 = (java.net.NetworkInterface) r6     // Catch: java.lang.Throwable -> L8d
            byte[] r9 = com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LIZ(r6)     // Catch: java.lang.Throwable -> L8d
            if (r9 == 0) goto L1c
            int r0 = r9.length     // Catch: java.lang.Throwable -> L8d
            if (r0 != 0) goto L3c
            r0 = 1
            goto L3d
        L3c:
            r0 = 0
        L3d:
            if (r0 != 0) goto L1c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8d
            r7.<init>()     // Catch: java.lang.Throwable -> L8d
            int r5 = r9.length     // Catch: java.lang.Throwable -> L8d
            r3 = 0
        L46:
            if (r3 >= r5) goto L67
            r0 = r9[r3]     // Catch: java.lang.Throwable -> L8d
            java.lang.String r2 = "%02X:"
            java.lang.Object[] r1 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> L8d
            java.lang.Byte r0 = java.lang.Byte.valueOf(r0)     // Catch: java.lang.Throwable -> L8d
            r1[r10] = r0     // Catch: java.lang.Throwable -> L8d
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r8)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r1 = java.lang.String.format(r2, r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L8d
            r7.append(r1)     // Catch: java.lang.Throwable -> L8d
            int r3 = r3 + 1
            goto L46
        L67:
            int r0 = r7.length()     // Catch: java.lang.Throwable -> L8d
            if (r0 <= 0) goto L6e
            r10 = 1
        L6e:
            if (r10 == 0) goto L78
            int r0 = r7.length()     // Catch: java.lang.Throwable -> L8d
            int r0 = r0 - r8
            r7.deleteCharAt(r0)     // Catch: java.lang.Throwable -> L8d
        L78:
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = r6.getName()     // Catch: java.lang.Throwable -> L8d
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)     // Catch: java.lang.Throwable -> L8d
            if (r0 == 0) goto L1c
            return r1
        L8d:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.e.co.cps.cy"
            java.lang.String r2 = "gnetint25mac"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L99:
            r1 = 0
            return r1
        L9b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
