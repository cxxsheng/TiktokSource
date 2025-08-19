package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* renamed from: X.0WTV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WTV {
    public static Activity LIZIZ(Context context) {
        if (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (context instanceof ContextWrapper) {
                return LIZIZ(((ContextWrapper) context).getBaseContext());
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r9) {
        /*
            r8 = 0
            if (r9 != 0) goto L4
            return r8
        L4:
            android.app.Activity r0 = LIZIZ(r9)
            r7 = 1
            if (r0 == 0) goto L4b
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r1 = r0.getDefaultDisplay()
            android.util.DisplayMetrics r0 = new android.util.DisplayMetrics
            r0.<init>()
            r1.getRealMetrics(r0)
            int r3 = r0.heightPixels
            int r2 = r0.widthPixels
            android.util.DisplayMetrics r0 = new android.util.DisplayMetrics
            r0.<init>()
            r1.getMetrics(r0)
            int r1 = r0.heightPixels
            int r0 = r0.widthPixels
            int r2 = r2 - r0
            if (r2 > 0) goto L31
            int r3 = r3 - r1
            if (r3 <= 0) goto L4b
        L31:
            r0 = 1
        L32:
            java.lang.String r4 = "android"
            if (r0 == 0) goto Le5
            java.lang.String r5 = "1"
            android.content.res.Resources r2 = r9.getResources()
            java.lang.String r1 = "bool"
            java.lang.String r0 = "config_showNavigationBar"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(r2, r0, r1, r4)
            if (r0 <= 0) goto L4d
            boolean r6 = r2.getBoolean(r0)
            goto L4e
        L4b:
            r0 = 0
            goto L32
        L4d:
            r6 = 0
        L4e:
            java.lang.String r0 = "android.os.SystemProperties"
            java.lang.Class r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L80
            java.lang.String r2 = "get"
            java.lang.Class[] r1 = new java.lang.Class[r7]     // Catch: java.lang.Exception -> L80
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1[r8] = r0     // Catch: java.lang.Exception -> L80
            java.lang.reflect.Method r2 = r3.getMethod(r2, r1)     // Catch: java.lang.Exception -> L80
            java.lang.Object[] r1 = new java.lang.Object[r7]     // Catch: java.lang.Exception -> L80
            java.lang.String r0 = "qemu.hw.mainkeys"
            r1[r8] = r0     // Catch: java.lang.Exception -> L80
            java.lang.Object r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r3, r1)     // Catch: java.lang.Exception -> L80
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Exception -> L80
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L80
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)     // Catch: java.lang.Exception -> L80
            if (r0 != 0) goto Le5
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)     // Catch: java.lang.Exception -> L80
            if (r0 == 0) goto L8a
            goto L8c
        L80:
            r3 = move-exception
            java.lang.String r2 = "c.b.lo.aw.groupon.bi.hal.nea67"
            java.lang.String r1 = "chdevhanavbar"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r5)
        L8a:
            if (r6 == 0) goto Le5
        L8c:
            android.app.Activity r6 = LIZIZ(r9)
            r5 = 0
            if (r6 == 0) goto L9d
            android.view.Window r0 = r6.getWindow()
            if (r0 == 0) goto L9d
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
        L9d:
            boolean r0 = r5 instanceof android.view.ViewGroup
            if (r0 == 0) goto Le5
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            if (r5 == 0) goto Le5
            int r3 = r5.getChildCount()
            r2 = 0
        Laa:
            if (r2 >= r3) goto Le5
            android.view.View r0 = r5.getChildAt(r2)
            int r1 = r0.getId()
            r0 = -1
            if (r1 == r0) goto Le2
            android.content.res.Resources r1 = r6.getResources()
            android.view.View r0 = r5.getChildAt(r2)
            int r0 = r0.getId()
            java.lang.String r1 = r1.getResourceEntryName(r0)
            java.lang.String r0 = "navigationBarBackground"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Le2
            android.content.res.Resources r2 = r9.getResources()
            java.lang.String r1 = "navigation_bar_height"
            java.lang.String r0 = "dimen"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(r2, r1, r0, r4)
            if (r0 <= 0) goto Le1
            int r8 = r2.getDimensionPixelSize(r0)
        Le1:
            return r8
        Le2:
            int r2 = r2 + 1
            goto Laa
        Le5:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WTV.LIZ(android.content.Context):int");
    }
}
