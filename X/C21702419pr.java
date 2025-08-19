package X;

import android.os.Build;
import android.os.Trace;
import android.util.AndroidRuntimeException;
import android.webkit.WebViewDelegate;
import android.webkit.WebViewFactoryProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* renamed from: X.19pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21702419pr {
    public static WebViewFactoryProvider LIZ() {
        WebViewFactoryProvider webViewFactoryProviderLIZIZ;
        try {
            synchronized (C21702519ps.LIZ()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    webViewFactoryProviderLIZIZ = LIZJ();
                } else {
                    webViewFactoryProviderLIZIZ = LIZIZ();
                }
            }
            return webViewFactoryProviderLIZIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.SysProviderCreator", "c", "java/lang/Exception", ProfileManager.VERSION);
            C21704019q7.LIZJ("[Load] SysProviderCreator create SysProvider failed: ", e);
            return null;
        }
    }

    public static WebViewFactoryProvider LIZIZ() {
        Constructor declaredConstructor;
        Trace.beginSection("WebViewFactory.getProvider()");
        try {
            Method method = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class), (Class) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("forName", String.class), null, new Object[]{"android.webkit.WebViewFactory"}), new Object[]{"getProviderClass", new Class[0]});
            method.setAccessible(true);
            try {
                declaredConstructor = ((Class) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0])).getDeclaredConstructor(WebViewDelegate.class);
            } catch (Exception e) {
                e = e;
                declaredConstructor = null;
            }
            try {
                try {
                    try {
                        declaredConstructor.setAccessible(true);
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.ly.we.in.SysProviderCreator", "getSysProviderForM", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[Load] SysProviderCreator: error instantiating provider with static factory method: ");
                        sb.append(e);
                        C21704019q7.LIZIZ(StringBuilderCache.release(sb));
                        Trace.beginSection("WebViewFactoryProvider invocation");
                        Constructor declaredConstructor2 = WebViewDelegate.class.getDeclaredConstructor(new Class[0]);
                        declaredConstructor2.setAccessible(true);
                        WebViewFactoryProvider webViewFactoryProvider = (WebViewFactoryProvider) declaredConstructor.newInstance(declaredConstructor2.newInstance(new Object[0]));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[Load] SysProviderCreator: Loaded provider: ");
                        sb2.append(webViewFactoryProvider);
                        C21704019q7.LIZ(StringBuilderCache.release(sb2));
                        Trace.endSection();
                        return webViewFactoryProvider;
                    }
                    Constructor declaredConstructor22 = WebViewDelegate.class.getDeclaredConstructor(new Class[0]);
                    declaredConstructor22.setAccessible(true);
                    WebViewFactoryProvider webViewFactoryProvider2 = (WebViewFactoryProvider) declaredConstructor.newInstance(declaredConstructor22.newInstance(new Object[0]));
                    StringBuilder sb22 = StringBuilderCache.get();
                    sb22.append("[Load] SysProviderCreator: Loaded provider: ");
                    sb22.append(webViewFactoryProvider2);
                    C21704019q7.LIZ(StringBuilderCache.release(sb22));
                    Trace.endSection();
                    return webViewFactoryProvider2;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.ly.we.in.SysProviderCreator", "getSysProviderForM", "java/lang/Exception", ProfileManager.VERSION);
                    C21704019q7.LIZJ("[Load] SysProviderCreator: error instantiating provider: ", e3);
                    throw new AndroidRuntimeException(e3);
                }
            } finally {
            }
            Trace.beginSection("WebViewFactoryProvider invocation");
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ly.we.in.SysProviderCreator", "getSysProviderForM", "java/lang/Exception", ProfileManager.VERSION);
            C21704019q7.LIZJ("[Load] SysProviderCreator: getSysProviderForM Create system provider error: ", e4);
            EventStatistics.LJ(EventType.LOAD_LOAD_SYSTEM_PROVIDER_ERROR, null);
            return null;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f A[Catch: Exception -> 0x00b3, all -> 0x00c5, Merged into TryCatch #4 {all -> 0x00c5, Exception -> 0x00b3, blocks: (B:3:0x000e, B:15:0x002f, B:16:0x0038, B:17:0x0040, B:20:0x0065, B:22:0x0098, B:29:0x00af, B:30:0x00b2, B:19:0x004e, B:12:0x0026, B:32:0x00b4), top: B:46:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.webkit.WebViewFactoryProvider LIZJ() {
        /*
            java.lang.String r7 = "java/lang/Exception"
            java.lang.String r6 = "1"
            java.lang.String r5 = "getSysProviderForO"
            java.lang.String r4 = "c.b.ly.we.in.SysProviderCreator"
            java.lang.String r0 = "WebViewFactory.getProvider()"
            android.os.Trace.beginSection(r0)
            r3 = 0
            boolean r0 = com.bytedance.lynx.webview.internal.TTWebContext.LJJIJLIJ     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            java.lang.String r2 = "getProviderClass"
            r10 = 1
            r8 = 0
            if (r0 == 0) goto L2c
            java.lang.Class<android.webkit.WebViewFactory> r1 = android.webkit.WebViewFactory.class
            java.lang.Class[] r0 = new java.lang.Class[r8]     // Catch: java.lang.Throwable -> L24
            java.lang.reflect.Method r2 = r1.getDeclaredMethod(r2, r0)     // Catch: java.lang.Throwable -> L24
            r2.setAccessible(r10)     // Catch: java.lang.Throwable -> L22
            goto L2d
        L22:
            r1 = move-exception
            goto L26
        L24:
            r1 = move-exception
            r2 = r3
        L26:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            goto L2d
        L2c:
            r2 = r3
        L2d:
            if (r2 != 0) goto L38
            java.lang.Class[] r0 = new java.lang.Class[r8]     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            java.lang.reflect.Method r2 = com.bytedance.lynx.webview.util.flipped.ModifiedFlipped.LIZIZ(r0)     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            r2.setAccessible(r10)     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
        L38:
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            java.lang.Object r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r3, r0)     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            java.lang.Class r9 = (java.lang.Class) r9     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            java.lang.String r2 = "create"
            java.lang.Class[] r1 = new java.lang.Class[r10]     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> Lc5
            java.lang.Class<android.webkit.WebViewDelegate> r0 = android.webkit.WebViewDelegate.class
            r1[r8] = r0     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> Lc5
            java.lang.reflect.Method r9 = r9.getMethod(r2, r1)     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> Lc5
            goto L65
        L4d:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r7, r6)     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            java.lang.String r0 = "[Load] SysProviderCreator: error instantiating provider with static factory method: "
            r1.append(r0)     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            r1.append(r2)     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            X.C21704019q7.LIZIZ(r0)     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            r9 = r3
        L65:
            java.lang.String r0 = "WebViewFactoryProvider invocation"
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            java.lang.Class<android.webkit.WebViewDelegate> r1 = android.webkit.WebViewDelegate.class
            java.lang.Class[] r0 = new java.lang.Class[r8]     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            java.lang.reflect.Constructor r2 = r1.getDeclaredConstructor(r0)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            r2.setAccessible(r10)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            java.lang.Object[] r1 = new java.lang.Object[r10]     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            java.lang.Object r0 = r2.newInstance(r0)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            r1[r8] = r0     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            java.lang.Object r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r9, r3, r1)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            android.webkit.WebViewFactoryProvider r2 = (android.webkit.WebViewFactoryProvider) r2     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            java.lang.String r0 = "[Load] SysProviderCreator: Loaded provider: "
            r1.append(r0)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            r1.append(r2)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            X.C21704019q7.LIZ(r0)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lae
            android.os.Trace.endSection()     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            android.os.Trace.endSection()
            return r2
        L9f:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r7, r6)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "[Load] SysProviderCreator: error instantiating provider: "
            X.C21704019q7.LIZJ(r0, r1)     // Catch: java.lang.Throwable -> Lae
            android.util.AndroidRuntimeException r0 = new android.util.AndroidRuntimeException     // Catch: java.lang.Throwable -> Lae
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lae
            throw r0     // Catch: java.lang.Throwable -> Lae
        Lae:
            r0 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
            throw r0     // Catch: java.lang.Exception -> Lb3 java.lang.Throwable -> Lc5
        Lb3:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r7, r6)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "[Load] SysProviderCreator: getSysProviderForO Create system provider error: "
            X.C21704019q7.LIZJ(r0, r1)     // Catch: java.lang.Throwable -> Lc5
            com.bytedance.lynx.webview.internal.EventType r0 = com.bytedance.lynx.webview.internal.EventType.LOAD_LOAD_SYSTEM_PROVIDER_ERROR     // Catch: java.lang.Throwable -> Lc5
            com.bytedance.lynx.webview.internal.EventStatistics.LJ(r0, r3)     // Catch: java.lang.Throwable -> Lc5
            android.os.Trace.endSection()
            return r3
        Lc5:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21702419pr.LIZJ():android.webkit.WebViewFactoryProvider");
    }
}
