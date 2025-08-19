package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0gxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189850gxY {
    public static final ConcurrentHashMap<String, C1189860gxZ> LIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface LIZ(android.content.Context r4, int r5) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3 = 401(0x191, float:5.62E-43)
            r2 = 0
            r0 = 1
            if (r0 > r5) goto L39
            if (r5 >= r3) goto L39
            r0 = 1
        Le:
            if (r0 != 0) goto L36
            r1 = 501(0x1f5, float:7.02E-43)
            if (r3 > r5) goto L34
            if (r5 >= r1) goto L34
            r0 = 1
        L17:
            if (r0 == 0) goto L28
            java.lang.String r5 = "fonts/douyin_number_abc_bold.otf"
        L1b:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0gxZ> r0 = X.C1189850gxY.LIZ
            java.lang.Object r0 = r0.get(r5)
            X.0gxZ r0 = (X.C1189860gxZ) r0
            if (r0 == 0) goto L3b
            android.graphics.Typeface r2 = r0.LIZ
            return r2
        L28:
            if (r1 > r5) goto L2f
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r5 >= r0) goto L2f
            r2 = 1
        L2f:
            if (r2 == 0) goto L36
            java.lang.String r5 = "fonts/douyin_number_abc_extra_bold.otf"
            goto L1b
        L34:
            r0 = 0
            goto L17
        L36:
            java.lang.String r5 = "fonts/douyin_number_abc_medium.otf"
            goto L1b
        L39:
            r0 = 0
            goto Le
        L3b:
            android.content.res.AssetManager r0 = r4.getAssets()     // Catch: java.lang.Throwable -> L44
            android.graphics.Typeface r2 = android.graphics.Typeface.createFromAsset(r0, r5)     // Catch: java.lang.Throwable -> L44
            goto L54
        L44:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.d.com5.fon.dou64"
            java.lang.String r0 = "gfonsy"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            r2 = 0
        L54:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0gxZ> r1 = X.C1189850gxY.LIZ
            X.0gxZ r0 = new X.0gxZ
            r0.<init>(r2)
            r1.put(r5, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1189850gxY.LIZ(android.content.Context, int):android.graphics.Typeface");
    }
}
