package X;

import android.os.Build;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HmH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455140HmH {
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:3:0x0001, B:6:0x0010, B:8:0x0022, B:10:0x002a), top: B:17:0x0001 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ() {
        /*
            r5 = 0
            java.lang.String r1 = android.os.Build.BRAND     // Catch: java.lang.Throwable -> L3e
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L3e
            r6 = 0
            r4 = 2
            java.lang.String r3 = "huawei"
            java.lang.String r2 = "toLowerCase(...)"
            if (r0 != 0) goto L22
            java.lang.String r0 = "BRAND"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = r1.toLowerCase()     // Catch: java.lang.Throwable -> L3e
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Throwable -> L3e
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r0, r3, r5, r4, r6)     // Catch: java.lang.Throwable -> L3e
            if (r0 != 0) goto L3c
        L22:
            java.lang.String r1 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L3e
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L3e
            if (r0 != 0) goto L3d
            java.lang.String r0 = "MANUFACTURER"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = r1.toLowerCase()     // Catch: java.lang.Throwable -> L3e
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Throwable -> L3e
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r0, r3, r5, r4, r6)     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L3d
        L3c:
            r5 = 1
        L3d:
            return r5
        L3e:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.x.bu.inc2.may"
            java.lang.String r2 = "isHuawei$xrsdk_business_release"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C455140HmH.LIZJ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r8) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "gpro4"
            java.lang.String r3 = "c.b.a.x.bu.inc2.may"
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            java.lang.String r0 = "getprop "
            r1.append(r0)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r1.append(r8)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            java.lang.Process r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(r2, r0)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r0 = 1024(0x400, float:1.435E-42)
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            java.lang.String r1 = r2.readLine()     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L54
            r2.close()     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L54
            r2.close()     // Catch: java.io.IOException -> L41
            goto L49
        L41:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r1
        L49:
            return r1
        L4a:
            r0 = move-exception
            goto L50
        L4c:
            r1 = move-exception
            goto L56
        L4e:
            r0 = move-exception
            r2 = r7
        L50:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L54
            goto L64
        L54:
            r1 = move-exception
            r7 = r2
        L56:
            if (r7 == 0) goto L63
            r7.close()     // Catch: java.io.IOException -> L5c
            throw r1
        L5c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L63:
            throw r1
        L64:
            if (r2 == 0) goto L71
            r2.close()     // Catch: java.io.IOException -> L6a
            return r7
        L6a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L71:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C455140HmH.LIZIZ(java.lang.String):java.lang.String");
    }

    public static boolean LIZ(String rom) {
        Intrinsics.checkNotNullParameter(rom, "rom");
        String str = C455150HmI.LIZIZ;
        if (str != null) {
            return Intrinsics.areEqual(str, rom);
        }
        if (!TextUtils.isEmpty(LIZIZ("ro.miui.ui.version.name"))) {
            C455150HmI.LIZIZ = "MIUI";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.build.version.emui"))) {
            C455150HmI.LIZIZ = "EMUI";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.build.version.opporom"))) {
            C455150HmI.LIZIZ = "OPPO";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.vivo.os.version"))) {
            C455150HmI.LIZIZ = "VIVO";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.smartisan.version"))) {
            C455150HmI.LIZIZ = "SMARTISAN";
        } else {
            String str2 = Build.DISPLAY;
            Intrinsics.checkNotNull(str2);
            String upperCase = str2.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "FLYME", false, 2, (Object) null)) {
                C455150HmI.LIZIZ = "FLYME";
            } else {
                String MANUFACTURER = Build.MANUFACTURER;
                Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                String upperCase2 = MANUFACTURER.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                C455150HmI.LIZIZ = upperCase2;
            }
        }
        return Intrinsics.areEqual(C455150HmI.LIZIZ, rom);
    }
}
