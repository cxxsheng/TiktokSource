package com.bytedance.android.ec.core.cps;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.NetworkInterface;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class CyberProtectionCollectorKt {
    public static byte[] LIZ(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(101701, networkInterface)) {
            return networkInterface.getHardwareAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101701, networkInterface, objArr)) {
            return networkInterface.getHardwareAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
        extraInfo.setHashTokenValue(1636302758);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101701, "java/net/NetworkInterface", "getHardwareAddress", networkInterface, objArr, "byte[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (byte[]) resultPreInvoke.getReturnValue() : networkInterface.getHardwareAddress();
    }

    public static final Context LIZJ() {
        return ECAppInfoService.INSTANCE.getApplicationContext();
    }

    public static final String LJIIIZ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"wifi.interface", "wlan0"});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.cps.cy", "gnetint10na", "java/lang/Throwable", ProfileManager.VERSION);
            return "wlan0";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super java.lang.Long> r5) {
        /*
            boolean r0 = r5 instanceof com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$firstInstallTime$1
            if (r0 == 0) goto L21
            r4 = r5
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$firstInstallTime$1 r4 = (com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$firstInstallTime$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 != r2) goto L2b
            goto L27
        L21:
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$firstInstallTime$1 r4 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$firstInstallTime$1
            r4.<init>(r5)
            goto L12
        L27:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L49
            return r1
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L49
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$firstInstallTime$2 r0 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$firstInstallTime$2     // Catch: java.lang.Throwable -> L49
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L49
            r4.label = r2     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)     // Catch: java.lang.Throwable -> L49
            if (r1 != r3) goto L48
            return r3
        L48:
            return r1
        L49:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.cps.cy"
            java.lang.String r0 = "firins2ti"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super java.lang.Long> r5) {
        /*
            boolean r0 = r5 instanceof com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getAvailableStorageTotal$1
            if (r0 == 0) goto L21
            r4 = r5
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getAvailableStorageTotal$1 r4 = (com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getAvailableStorageTotal$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 != r2) goto L2b
            goto L27
        L21:
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getAvailableStorageTotal$1 r4 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getAvailableStorageTotal$1
            r4.<init>(r5)
            goto L12
        L27:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L49
            return r1
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L49
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getAvailableStorageTotal$2 r0 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getAvailableStorageTotal$2     // Catch: java.lang.Throwable -> L49
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L49
            r4.label = r2     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)     // Catch: java.lang.Throwable -> L49
            if (r1 != r3) goto L48
            return r3
        L48:
            return r1
        L49:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.cps.cy"
            java.lang.String r0 = "gavasto2tot"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJ(kotlin.coroutines.Continuation<? super java.lang.Integer> r5) {
        /*
            boolean r0 = r5 instanceof com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryCapacity$1
            if (r0 == 0) goto L21
            r4 = r5
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryCapacity$1 r4 = (com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryCapacity$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 != r2) goto L2b
            goto L27
        L21:
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryCapacity$1 r4 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryCapacity$1
            r4.<init>(r5)
            goto L12
        L27:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L49
            return r1
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L49
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryCapacity$2 r0 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryCapacity$2     // Catch: java.lang.Throwable -> L49
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L49
            r4.label = r2     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)     // Catch: java.lang.Throwable -> L49
            if (r1 != r3) goto L48
            return r3
        L48:
            return r1
        L49:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.cps.cy"
            java.lang.String r0 = "gbat2cap3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJFF(kotlin.coroutines.Continuation<? super java.lang.Float> r5) {
        /*
            boolean r0 = r5 instanceof com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryRemaining$1
            if (r0 == 0) goto L21
            r4 = r5
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryRemaining$1 r4 = (com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryRemaining$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 != r2) goto L2b
            goto L27
        L21:
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryRemaining$1 r4 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryRemaining$1
            r4.<init>(r5)
            goto L12
        L27:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L49
            return r1
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L49
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryRemaining$2 r0 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryRemaining$2     // Catch: java.lang.Throwable -> L49
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L49
            r4.label = r2     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)     // Catch: java.lang.Throwable -> L49
            if (r1 != r3) goto L48
            return r3
        L48:
            return r1
        L49:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.cps.cy"
            java.lang.String r0 = "gbat2rem5"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LJFF(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJI(kotlin.coroutines.Continuation<? super java.lang.String> r8) {
        /*
            boolean r0 = r8 instanceof com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBootId$1
            if (r0 == 0) goto L24
            r7 = r8
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBootId$1 r7 = (com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBootId$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 1
            if (r0 == 0) goto L38
            if (r0 != r4) goto L30
            java.lang.Object r5 = r7.L$0
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref.ObjectRef) r5
            goto L2a
        L24:
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBootId$1 r7 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBootId$1
            r7.<init>(r8)
            goto L12
        L2a:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L2e
            goto L63
        L2e:
            r4 = move-exception
            goto L58
        L30:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L38:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            java.lang.String r3 = "/proc/sys/kernel/random/boot_id"
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L57
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBootId$2 r1 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBootId$2     // Catch: java.lang.Throwable -> L57
            r0 = 0
            r1.<init>(r3, r5, r0)     // Catch: java.lang.Throwable -> L57
            r7.L$0 = r5     // Catch: java.lang.Throwable -> L57
            r7.label = r4     // Catch: java.lang.Throwable -> L57
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r7)     // Catch: java.lang.Throwable -> L57
            if (r0 != r6) goto L63
            return r6
        L57:
            r4 = move-exception
        L58:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.cps.cy"
            java.lang.String r0 = "gboo1id"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L63:
            T r0 = r5.element
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LJI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJII(kotlin.coroutines.Continuation<? super java.lang.String> r5) {
        /*
            boolean r0 = r5 instanceof com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getLibCSoHash$1
            if (r0 == 0) goto L21
            r4 = r5
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getLibCSoHash$1 r4 = (com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getLibCSoHash$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 != r2) goto L2b
            goto L27
        L21:
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getLibCSoHash$1 r4 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getLibCSoHash$1
            r4.<init>(r5)
            goto L12
        L27:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L49
            return r1
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L49
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getLibCSoHash$2 r0 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getLibCSoHash$2     // Catch: java.lang.Throwable -> L49
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L49
            r4.label = r2     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)     // Catch: java.lang.Throwable -> L49
            if (r1 != r3) goto L48
            return r3
        L48:
            return r1
        L49:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.cps.cy"
            java.lang.String r0 = "glib1csohas"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LJII(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJIIJ(kotlin.coroutines.Continuation<? super java.lang.String> r5) {
        /*
            boolean r0 = r5 instanceof com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getSignHash$1
            if (r0 == 0) goto L21
            r4 = r5
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getSignHash$1 r4 = (com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getSignHash$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 != r2) goto L2b
            goto L27
        L21:
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getSignHash$1 r4 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getSignHash$1
            r4.<init>(r5)
            goto L12
        L27:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L49
            return r1
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L49
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getSignHash$2 r0 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getSignHash$2     // Catch: java.lang.Throwable -> L49
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L49
            r4.label = r2     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)     // Catch: java.lang.Throwable -> L49
            if (r1 != r3) goto L48
            return r3
        L48:
            return r1
        L49:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.cps.cy"
            java.lang.String r0 = "gsig2has"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LJIIJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJIIL(kotlin.coroutines.Continuation<? super java.lang.Long> r5) {
        /*
            boolean r0 = r5 instanceof com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getStorageTotal$1
            if (r0 == 0) goto L21
            r4 = r5
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getStorageTotal$1 r4 = (com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getStorageTotal$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 != r2) goto L2b
            goto L27
        L21:
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getStorageTotal$1 r4 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getStorageTotal$1
            r4.<init>(r5)
            goto L12
        L27:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L49
            return r1
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L49
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getStorageTotal$2 r0 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getStorageTotal$2     // Catch: java.lang.Throwable -> L49
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L49
            r4.label = r2     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)     // Catch: java.lang.Throwable -> L49
            if (r1 != r3) goto L48
            return r3
        L48:
            return r1
        L49:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.cps.cy"
            java.lang.String r0 = "gsto2tot"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LJIIL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJIIIIZZ(kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            boolean r0 = r7 instanceof com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$1
            if (r0 == 0) goto L88
            r6 = r7
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$1 r6 = (com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L88
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 2
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L3b
            if (r0 == r3) goto L2f
            if (r0 != r5) goto L8e
            java.lang.Object r2 = r6.L$0
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            r2.element = r1
        L2c:
            T r0 = r2.element
            return r0
        L2f:
            java.lang.Object r0 = r6.L$1
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            java.lang.Object r2 = r6.L$0
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto L5a
        L3b:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$macAddress$1 r0 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$macAddress$1
            r0.<init>(r4)
            r6.L$0 = r2
            r6.L$1 = r2
            r6.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r1 != r7) goto L59
            return r7
        L59:
            r0 = r2
        L5a:
            r0.element = r1
            T r0 = r2.element
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L72
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L72
            T r1 = r2.element
            java.lang.String r0 = "02:00:00:00:00:00"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2c
        L72:
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$2 r0 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$2
            r0.<init>(r4)
            r6.L$0 = r2
            r6.L$1 = r4
            r6.label = r5
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r1 != r7) goto L2a
            return r7
        L88:
            com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$1 r6 = new com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$1
            r6.<init>(r7)
            goto L12
        L8e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LJIIIIZZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ac A[Catch: all -> 0x01b2, TryCatch #0 {all -> 0x01b2, blocks: (B:41:0x0177, B:42:0x017a, B:45:0x017f, B:21:0x00ac, B:26:0x00f0, B:29:0x00f5, B:34:0x0134, B:37:0x0139, B:49:0x01a2, B:33:0x0131, B:25:0x00ed, B:19:0x00a3), top: B:54:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a2 A[Catch: all -> 0x01b2, TryCatch #0 {all -> 0x01b2, blocks: (B:41:0x0177, B:42:0x017a, B:45:0x017f, B:21:0x00ac, B:26:0x00f0, B:29:0x00f5, B:34:0x0134, B:37:0x0139, B:49:0x01a2, B:33:0x0131, B:25:0x00ed, B:19:0x00a3), top: B:54:0x0027 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0173 -> B:42:0x017a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJIIJJI(kotlin.coroutines.Continuation<? super java.lang.String> r24) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt.LJIIJJI(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
