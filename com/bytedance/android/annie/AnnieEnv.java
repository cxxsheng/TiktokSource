package com.bytedance.android.annie;

import X.InterfaceC1423030n1e;
import X.InterfaceC646602Xl;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnnieEnv {
    public static final AnnieEnv LIZ = new AnnieEnv();

    @Deprecated(message = "直播业务专用，其他请使用Annie.registerService()", replaceWith = @ReplaceWith(expression = "Annie.registerService(clazz,obj,bizKey)", imports = {"com.bytedance.android.annie.Annie"}))
    @JvmStatic
    public static final void LIZJ(Class clazz, InterfaceC1423030n1e service) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(service, "service");
        LIZLLL(clazz, service, false, 12);
    }

    public static InterfaceC646602Xl LIZIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (Intrinsics.areEqual("webcast", "webcast")) {
            return Annie.LJIIIZ(clazz, "webcast");
        }
        throw new IllegalArgumentException("直播的bizKey必须为webcast");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.C2399231IpK r4) {
        /*
            java.lang.String r0 = "globalPropsParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.app.Application r1 = X.C1482800oa3.LIZ()     // Catch: java.lang.Throwable -> L4e
            r3 = 1
            r2 = 0
            if (r1 == 0) goto L4b
            java.lang.String r0 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> L4e
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1     // Catch: java.lang.Throwable -> L4e
            boolean r0 = r1.isEnabled()     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L4b
            boolean r0 = r1.isTouchExplorationEnabled()     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L4b
        L26:
            r4.LJZ(r3)     // Catch: java.lang.Throwable -> L4e
            android.app.Application r1 = X.C1482800oa3.LIZ()     // Catch: java.lang.Throwable -> L4e
            if (r1 == 0) goto L42
            java.lang.String r0 = "activity"
            java.lang.Object r1 = r1.getSystemService(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "null cannot be cast to non-null type android.app.ActivityManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> L4e
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: java.lang.Throwable -> L4e
            android.content.pm.ConfigurationInfo r0 = r1.getDeviceConfigurationInfo()     // Catch: java.lang.Throwable -> L4e
            int r2 = r0.reqGlEsVersion     // Catch: java.lang.Throwable -> L4e
        L42:
            r4.LLILZIL(r2)     // Catch: java.lang.Throwable -> L4e
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4e
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4e
            goto L4d
        L4b:
            r3 = 0
            goto L26
        L4d:
            return
        L4e:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.ann.ann92"
            java.lang.String r2 = "setGlobalPropsOnce$annie_release"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.AnnieEnv.LJ(X.1IpK):void");
    }

    public static void LIZLLL(Class clazz, InterfaceC646602Xl service, boolean z, int i) {
        String bizKey;
        if ((i & 4) != 0) {
            bizKey = "webcast";
        } else {
            bizKey = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        if (Intrinsics.areEqual(bizKey, "webcast")) {
            if (z) {
                Annie.LJIIL(clazz, service, "host");
            }
            Annie.LJIIL(clazz, service, bizKey);
            return;
        }
        throw new IllegalArgumentException("直播的bizKey必须为webcast");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0161  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C2399231IpK LIZ(android.content.Context r89, java.lang.String r90, java.lang.String r91, java.lang.String r92, boolean r93) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.AnnieEnv.LIZ(android.content.Context, java.lang.String, java.lang.String, java.lang.String, boolean):X.1IpK");
    }
}
